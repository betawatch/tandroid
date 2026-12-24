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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cv implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cv(ud4 ud4Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = ud4Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        m2d m2dVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (b2) {
            case 0:
                hy0 hy0Var = (hy0) obj;
                while (i < i3 - i2) {
                    hy0Var.goBack();
                    i++;
                }
                break;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", hwc.h(i3).e());
                bundle.putInt("message_id", i2);
                ((e) obj).presentFragment(new yx1(bundle));
                break;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (cn.M(44.0f) * i3) - (i2 / 2)));
                break;
            case 3:
                xg2 xg2Var = (xg2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences = pq7.v1(i2).c4;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                xg2Var.x(i3);
                break;
            case 4:
                rg2 rg2Var = (rg2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences2 = pq7.v1(i2).c4;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                rg2Var.a(Integer.valueOf(i3));
                break;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i3, i2);
                break;
            case 6:
                cs3 cs3Var = (cs3) obj;
                try {
                    SQLiteCursor queryFinalized = et7.a0(i3).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    mv6 mv6Var = new mv6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (km3.B(longValue)) {
                            if (i2 == 0 || i2 == 3) {
                                int i4 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i4))) {
                                    arrayList3.add(Integer.valueOf(i4));
                                    b = b3;
                                    ds3 ds3Var = new ds3();
                                    ds3Var.c = longValue;
                                    ds3Var.b = queryFinalized.intValue(1);
                                    arrayList4.add(ds3Var);
                                    mv6Var.k(ds3Var.c, ds3Var);
                                }
                            }
                            b = b3;
                        } else if (km3.D(longValue)) {
                            if (i2 != b3 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                b = b3;
                                ds3 ds3Var2 = new ds3();
                                ds3Var2.c = longValue;
                                ds3Var2.b = queryFinalized.intValue(1);
                                arrayList4.add(ds3Var2);
                                mv6Var.k(ds3Var2.c, ds3Var2);
                            }
                            b = b3;
                        } else {
                            long j = -longValue;
                            b = b3;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                ds3 ds3Var22 = new ds3();
                                ds3Var22.c = longValue;
                                ds3Var22.b = queryFinalized.intValue(1);
                                arrayList4.add(ds3Var22);
                                mv6Var.k(ds3Var22.c, ds3Var22);
                            }
                        }
                        b3 = b;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        et7.a0(i3).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                            ds3 ds3Var3 = (ds3) mv6Var.f(km3.E(((TLRPC.EncryptedChat) arrayList6.get(i5)).id));
                            if (ds3Var3 != null) {
                                ds3Var3.a = (TLObject) arrayList6.get(i5);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        et7.a0(i3).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i6);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                ds3 ds3Var4 = (ds3) mv6Var.f(j2);
                                mv6Var.l(j2);
                                if (ds3Var4 != null) {
                                    arrayList4.remove(ds3Var4);
                                }
                            } else {
                                ds3 ds3Var5 = (ds3) mv6Var.f(j2);
                                if (ds3Var5 != null) {
                                    ds3Var5.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        et7.a0(i3).m0(arrayList, arrayList5, false);
                        while (i < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i);
                            ds3 ds3Var6 = (ds3) mv6Var.f(user.id);
                            if (ds3Var6 != null) {
                                ds3Var6.a = user;
                            }
                            i++;
                        }
                    }
                    Collections.sort(arrayList4, new d53((byte) 13));
                    cn.g3(new x33(cs3Var, arrayList4, mv6Var, (byte) 7));
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
                break;
            case 7:
                ae4 ae4Var = (ae4) obj;
                ae4Var.m.e(24, new lo0(i3, i2, b3));
                ae4Var.n1(2, 14, new d6b(i3, i2));
                break;
            case 8:
                ((ud4) obj).a.g1(i3, i2);
                break;
            case 9:
                mn6 mn6Var = (mn6) obj;
                if (mn6Var.d != i3 || mn6Var.e != i2) {
                    mn6Var.d = i3;
                    mn6Var.e = i2;
                    mn6Var.requestLayout();
                    ((gn6) mn6Var.a.b).n = 0L;
                    break;
                }
                break;
            case 10:
                MediaController mediaController = (MediaController) ((re) obj).c;
                if (i3 == mediaController.o0 && i2 == 4 && (m2dVar = mediaController.n0) != null) {
                    try {
                        m2dVar.l0();
                        mediaController.n0 = null;
                        break;
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                        return;
                    }
                }
                break;
            case 11:
                ((x57) obj).c0[i3] = i2;
                break;
            case 12:
                aj7 aj7Var = (aj7) ((ew) obj).j3;
                View b4 = aj7Var.b();
                ew ewVar = aj7Var.f;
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
                ((fx7) ((lo4) obj).b).d.g(i3, i2);
                break;
            case 14:
                PushListenerController.lambda$sendRegistrationToServer$0(i3, i2, (String) obj);
                break;
            case 15:
                ((r5b) ((pl2) obj).c).d.g(i3, i2);
                break;
            case 16:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i3, i2);
                break;
            case 17:
                ((SurfaceViewRenderer) obj).lambda$onFrameResolutionChanged$0(i3, i2);
                break;
            case 18:
                n7c n7cVar = (n7c) obj;
                n7cVar.M = null;
                n7cVar.e = i3;
                n7cVar.f = i2;
                n7cVar.g();
                n7cVar.requestLayout();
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
