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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class au implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ au(m94 m94Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = m94Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        xpc xpcVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (b2) {
            case 0:
                uw0 uw0Var = (uw0) obj;
                while (i < i3 - i2) {
                    uw0Var.goBack();
                    i++;
                }
                break;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ilc.h(i3).e());
                bundle.putInt("message_id", i2);
                ((e) obj).presentFragment(new gw1(bundle));
                break;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (bm.M(44.0f) * i3) - (i2 / 2)));
                break;
            case 3:
                re2 re2Var = (re2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences = oj7.s1(i2).Z3;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                re2Var.t(i3);
                break;
            case 4:
                ke2 ke2Var = (ke2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences2 = oj7.s1(i2).Z3;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                ke2Var.a(Integer.valueOf(i3));
                break;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i3, i2);
                break;
            case 6:
                jo3 jo3Var = (jo3) obj;
                try {
                    SQLiteCursor queryFinalized = cm7.a0(i3).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    wo6 wo6Var = new wo6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (si3.B(longValue)) {
                            if (i2 == 0 || i2 == 3) {
                                int i4 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i4))) {
                                    arrayList3.add(Integer.valueOf(i4));
                                    b = b3;
                                    ko3 ko3Var = new ko3();
                                    ko3Var.c = longValue;
                                    ko3Var.b = queryFinalized.intValue(1);
                                    arrayList4.add(ko3Var);
                                    wo6Var.k(ko3Var.c, ko3Var);
                                }
                            }
                            b = b3;
                        } else if (si3.D(longValue)) {
                            if (i2 != b3 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                b = b3;
                                ko3 ko3Var2 = new ko3();
                                ko3Var2.c = longValue;
                                ko3Var2.b = queryFinalized.intValue(1);
                                arrayList4.add(ko3Var2);
                                wo6Var.k(ko3Var2.c, ko3Var2);
                            }
                            b = b3;
                        } else {
                            long j = -longValue;
                            b = b3;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                ko3 ko3Var22 = new ko3();
                                ko3Var22.c = longValue;
                                ko3Var22.b = queryFinalized.intValue(1);
                                arrayList4.add(ko3Var22);
                                wo6Var.k(ko3Var22.c, ko3Var22);
                            }
                        }
                        b3 = b;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        cm7.a0(i3).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                            ko3 ko3Var3 = (ko3) wo6Var.f(si3.E(((TLRPC.EncryptedChat) arrayList6.get(i5)).id));
                            if (ko3Var3 != null) {
                                ko3Var3.a = (TLObject) arrayList6.get(i5);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        cm7.a0(i3).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i6);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                ko3 ko3Var4 = (ko3) wo6Var.f(j2);
                                wo6Var.l(j2);
                                if (ko3Var4 != null) {
                                    arrayList4.remove(ko3Var4);
                                }
                            } else {
                                ko3 ko3Var5 = (ko3) wo6Var.f(j2);
                                if (ko3Var5 != null) {
                                    ko3Var5.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        cm7.a0(i3).m0(arrayList, arrayList5, false);
                        while (i < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i);
                            ko3 ko3Var6 = (ko3) wo6Var.f(user.id);
                            if (ko3Var6 != null) {
                                ko3Var6.a = user;
                            }
                            i++;
                        }
                    }
                    Collections.sort(arrayList4, new v23((byte) 13));
                    bm.f3(new g33(jo3Var, arrayList4, wo6Var, (byte) 6));
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
                break;
            case 7:
                r94 r94Var = (r94) obj;
                r94Var.m.e(24, new vm0(i3, i2, b3));
                r94Var.m1(2, 14, new lwa(i3, i2));
                break;
            case 8:
                ((m94) obj).a.f1(i3, i2);
                break;
            case 9:
                zg6 zg6Var = (zg6) obj;
                if (zg6Var.d != i3 || zg6Var.e != i2) {
                    zg6Var.d = i3;
                    zg6Var.e = i2;
                    zg6Var.requestLayout();
                    ((tg6) zg6Var.a.b).n = 0L;
                    break;
                }
                break;
            case 10:
                MediaController mediaController = (MediaController) ((qd) obj).c;
                if (i3 == mediaController.l0 && i2 == 4 && (xpcVar = mediaController.k0) != null) {
                    try {
                        xpcVar.l0();
                        mediaController.k0 = null;
                        break;
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                        return;
                    }
                }
                break;
            case 11:
                ((sy6) obj).Z[i3] = i2;
                break;
            case 12:
                zb7 zb7Var = (zb7) ((cv) obj).h3;
                View b4 = zb7Var.b();
                cv cvVar = zb7Var.f;
                if (b4 != null) {
                    int top = b4.getTop() + i3;
                    int top2 = b4.getTop() + i2;
                    int i7 = top2 - top;
                    int paddingTop = cvVar.getPaddingTop();
                    int height = cvVar.getHeight() - cvVar.getPaddingBottom();
                    if (i7 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i8 = top - paddingTop;
                    if (i8 < 0) {
                        cvVar.scrollBy(0, i8);
                        break;
                    }
                }
                break;
            case 13:
                PushListenerController.lambda$sendRegistrationToServer$0(i3, i2, (String) obj);
                break;
            case 14:
                ((xhb) obj).g(i3 + 1, i2 + 1);
                break;
            case 15:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i3, i2);
                break;
            case 16:
                ((SurfaceViewRenderer) obj).lambda$onFrameResolutionChanged$0(i3, i2);
                break;
            case 17:
                jxb jxbVar = (jxb) obj;
                jxbVar.J = null;
                jxbVar.e = i3;
                jxbVar.f = i2;
                jxbVar.g();
                jxbVar.requestLayout();
                break;
            case 18:
                VoIPGroupNotification.decline((Context) obj, i3, i2);
                break;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i3, i2);
                break;
        }
    }

    public /* synthetic */ au(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public /* synthetic */ au(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
