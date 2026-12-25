// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.SurfaceViewRenderer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cv implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cv(sd4 sd4Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = sd4Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        a1d a1dVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (b2) {
            case 0:
                gy0 gy0Var = (gy0) obj;
                while (i < i3 - i2) {
                    gy0Var.goBack();
                    i++;
                }
                break;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", yuc.h(i3).e());
                bundle.putInt("message_id", i2);
                ((e) obj).presentFragment(new wx1(bundle));
                break;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (cn.M(44.0f) * i3) - (i2 / 2)));
                break;
            case 3:
                vg2 vg2Var = (vg2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences = cq7.w1(i2).c4;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                vg2Var.x(i3);
                break;
            case 4:
                pg2 pg2Var = (pg2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences2 = cq7.w1(i2).c4;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                pg2Var.a(Integer.valueOf(i3));
                break;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i3, i2);
                break;
            case 6:
                as3 as3Var = (as3) obj;
                try {
                    SQLiteCursor queryFinalized = qs7.a0(i3).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    jv6 jv6Var = new jv6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (im3.B(longValue)) {
                            if (i2 == 0 || i2 == 3) {
                                int i4 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i4))) {
                                    arrayList3.add(Integer.valueOf(i4));
                                    b = b3;
                                    bs3 bs3Var = new bs3();
                                    bs3Var.c = longValue;
                                    bs3Var.b = queryFinalized.intValue(1);
                                    arrayList4.add(bs3Var);
                                    jv6Var.k(bs3Var.c, bs3Var);
                                }
                            }
                            b = b3;
                        } else if (im3.D(longValue)) {
                            if (i2 != b3 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                b = b3;
                                bs3 bs3Var2 = new bs3();
                                bs3Var2.c = longValue;
                                bs3Var2.b = queryFinalized.intValue(1);
                                arrayList4.add(bs3Var2);
                                jv6Var.k(bs3Var2.c, bs3Var2);
                            }
                            b = b3;
                        } else {
                            long j = -longValue;
                            b = b3;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                bs3 bs3Var22 = new bs3();
                                bs3Var22.c = longValue;
                                bs3Var22.b = queryFinalized.intValue(1);
                                arrayList4.add(bs3Var22);
                                jv6Var.k(bs3Var22.c, bs3Var22);
                            }
                        }
                        b3 = b;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        qs7.a0(i3).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                            bs3 bs3Var3 = (bs3) jv6Var.f(im3.E(((TLRPC.EncryptedChat) arrayList6.get(i5)).id));
                            if (bs3Var3 != null) {
                                bs3Var3.a = (TLObject) arrayList6.get(i5);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        qs7.a0(i3).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i6);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                bs3 bs3Var4 = (bs3) jv6Var.f(j2);
                                jv6Var.l(j2);
                                if (bs3Var4 != null) {
                                    arrayList4.remove(bs3Var4);
                                }
                            } else {
                                bs3 bs3Var5 = (bs3) jv6Var.f(j2);
                                if (bs3Var5 != null) {
                                    bs3Var5.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        qs7.a0(i3).m0(arrayList, arrayList5, false);
                        while (i < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i);
                            bs3 bs3Var6 = (bs3) jv6Var.f(user.id);
                            if (bs3Var6 != null) {
                                bs3Var6.a = user;
                            }
                            i++;
                        }
                    }
                    Collections.sort(arrayList4, new b53((byte) 13));
                    cn.g3(new v33(as3Var, arrayList4, jv6Var, (byte) 7));
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
                break;
            case 7:
                yd4 yd4Var = (yd4) obj;
                yd4Var.m.e(24, new ko0(i3, i2, b3));
                yd4Var.n1(2, 14, new e5b(i3, i2));
                break;
            case 8:
                ((sd4) obj).a.g1(i3, i2);
                break;
            case 9:
                jn6 jn6Var = (jn6) obj;
                if (jn6Var.d != i3 || jn6Var.e != i2) {
                    jn6Var.d = i3;
                    jn6Var.e = i2;
                    jn6Var.requestLayout();
                    ((dn6) jn6Var.a.b).n = 0L;
                    break;
                }
                break;
            case 10:
                MediaController mediaController = (MediaController) ((re) obj).c;
                if (i3 == mediaController.o0 && i2 == 4 && (a1dVar = mediaController.n0) != null) {
                    try {
                        a1dVar.l0();
                        mediaController.n0 = null;
                        break;
                    } catch (Exception e2) {
                        rk4.g(e2, true);
                        return;
                    }
                }
                break;
            case 11:
                ((i57) obj).c0[i3] = i2;
                break;
            case 12:
                mi7 mi7Var = (mi7) ((ew) obj).j3;
                View b4 = mi7Var.b();
                ew ewVar = mi7Var.f;
                if (b4 != null) {
                    int top = b4.getTop() + i3;
                    int top2 = b4.getTop() + i2;
                    int i7 = top2 - top;
                    int paddingTop = ewVar.getPaddingTop();
                    int height = ewVar.getHeight() - ewVar.getPaddingBottom();
                    if (i7 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i8 = top - paddingTop;
                    if (i8 < 0) {
                        ewVar.scrollBy(0, i8);
                        break;
                    }
                }
                break;
            case 13:
                ((rw7) ((jo4) obj).b).d.g(i3, i2);
                break;
            case 14:
                PushListenerController.lambda$sendRegistrationToServer$0(i3, i2, (String) obj);
                break;
            case 15:
                ((s4b) ((nl2) obj).c).d.g(i3, i2);
                break;
            case 16:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i3, i2);
                break;
            case 17:
                ((SurfaceViewRenderer) obj).lambda$onFrameResolutionChanged$0(i3, i2);
                break;
            case 18:
                g6c g6cVar = (g6c) obj;
                g6cVar.M = null;
                g6cVar.e = i3;
                g6cVar.f = i2;
                g6cVar.g();
                g6cVar.requestLayout();
                break;
            case 19:
                VoIPGroupNotification.decline((Context) obj, i3, i2);
                break;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i3, i2);
                break;
        }
    }

    public /* synthetic */ cv(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public /* synthetic */ cv(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
