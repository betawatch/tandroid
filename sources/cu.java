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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class cu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cu(pc4 pc4Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = pc4Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        b0d b0dVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (b2) {
            case 0:
                ix0 ix0Var = (ix0) obj;
                while (i < i3 - i2) {
                    ix0Var.goBack();
                    i++;
                }
                break;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ztc.h(i3).e());
                bundle.putInt("message_id", i2);
                ((e) obj).presentFragment(new zw1(bundle));
                break;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (cm.M(44.0f) * i3) - (i2 / 2)));
                break;
            case 3:
                tf2 tf2Var = (tf2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences = ep7.s1(i2).c4;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                tf2Var.B(i3);
                break;
            case 4:
                nf2 nf2Var = (nf2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences2 = ep7.s1(i2).c4;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                nf2Var.a(Integer.valueOf(i3));
                break;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i3, i2);
                break;
            case 6:
                yq3 yq3Var = (yq3) obj;
                try {
                    SQLiteCursor queryFinalized = sr7.a0(i3).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    cu6 cu6Var = new cu6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (gl3.B(longValue)) {
                            if (i2 == 0 || i2 == 3) {
                                int i4 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i4))) {
                                    arrayList3.add(Integer.valueOf(i4));
                                    b = b3;
                                    zq3 zq3Var = new zq3();
                                    zq3Var.c = longValue;
                                    zq3Var.b = queryFinalized.intValue(1);
                                    arrayList4.add(zq3Var);
                                    cu6Var.k(zq3Var.c, zq3Var);
                                }
                            }
                            b = b3;
                        } else if (gl3.D(longValue)) {
                            if (i2 != b3 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                b = b3;
                                zq3 zq3Var2 = new zq3();
                                zq3Var2.c = longValue;
                                zq3Var2.b = queryFinalized.intValue(1);
                                arrayList4.add(zq3Var2);
                                cu6Var.k(zq3Var2.c, zq3Var2);
                            }
                            b = b3;
                        } else {
                            long j = -longValue;
                            b = b3;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                zq3 zq3Var22 = new zq3();
                                zq3Var22.c = longValue;
                                zq3Var22.b = queryFinalized.intValue(1);
                                arrayList4.add(zq3Var22);
                                cu6Var.k(zq3Var22.c, zq3Var22);
                            }
                        }
                        b3 = b;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        sr7.a0(i3).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                            zq3 zq3Var3 = (zq3) cu6Var.f(gl3.E(((TLRPC.EncryptedChat) arrayList6.get(i5)).id));
                            if (zq3Var3 != null) {
                                zq3Var3.a = (TLObject) arrayList6.get(i5);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        sr7.a0(i3).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i6);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                zq3 zq3Var4 = (zq3) cu6Var.f(j2);
                                cu6Var.l(j2);
                                if (zq3Var4 != null) {
                                    arrayList4.remove(zq3Var4);
                                }
                            } else {
                                zq3 zq3Var5 = (zq3) cu6Var.f(j2);
                                if (zq3Var5 != null) {
                                    zq3Var5.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        sr7.a0(i3).m0(arrayList, arrayList5, false);
                        while (i < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i);
                            zq3 zq3Var6 = (zq3) cu6Var.f(user.id);
                            if (zq3Var6 != null) {
                                zq3Var6.a = user;
                            }
                            i++;
                        }
                    }
                    Collections.sort(arrayList4, new a43((byte) 13));
                    cm.f3(new l43(yq3Var, arrayList4, cu6Var, (byte) 6));
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
                break;
            case 7:
                vc4 vc4Var = (vc4) obj;
                vc4Var.m.e(24, new ln0(i3, i2, b3));
                vc4Var.n1(2, 14, new h4b(i3, i2));
                break;
            case 8:
                ((pc4) obj).a.g1(i3, i2);
                break;
            case 9:
                dm6 dm6Var = (dm6) obj;
                if (dm6Var.d != i3 || dm6Var.e != i2) {
                    dm6Var.d = i3;
                    dm6Var.e = i2;
                    dm6Var.requestLayout();
                    ((xl6) dm6Var.a.b).n = 0L;
                    break;
                }
                break;
            case 10:
                MediaController mediaController = (MediaController) ((rd) obj).c;
                if (i3 == mediaController.o0 && i2 == 4 && (b0dVar = mediaController.n0) != null) {
                    try {
                        b0dVar.l0();
                        mediaController.n0 = null;
                        break;
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                        return;
                    }
                }
                break;
            case 11:
                ((l47) obj).c0[i3] = i2;
                break;
            case 12:
                ph7 ph7Var = (ph7) ((ev) obj).k3;
                View b4 = ph7Var.b();
                ev evVar = ph7Var.f;
                if (b4 != null) {
                    int top = b4.getTop() + i3;
                    int top2 = b4.getTop() + i2;
                    int i7 = top2 - top;
                    int paddingTop = evVar.getPaddingTop();
                    int height = evVar.getHeight() - evVar.getPaddingBottom();
                    if (i7 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i8 = top - paddingTop;
                    if (i8 < 0) {
                        evVar.scrollBy(0, i8);
                        break;
                    }
                }
                break;
            case 13:
                ((uv7) ((hn4) obj).b).d.g(i3, i2);
                break;
            case 14:
                PushListenerController.lambda$sendRegistrationToServer$0(i3, i2, (String) obj);
                break;
            case 15:
                ((v3b) ((mk2) obj).c).d.g(i3, i2);
                break;
            case 16:
                ((ppb) obj).g(i3 + 1, i2 + 1);
                break;
            case 17:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i3, i2);
                break;
            case 18:
                ((SurfaceViewRenderer) obj).lambda$onFrameResolutionChanged$0(i3, i2);
                break;
            case 19:
                l5c l5cVar = (l5c) obj;
                l5cVar.M = null;
                l5cVar.e = i3;
                l5cVar.f = i2;
                l5cVar.g();
                l5cVar.requestLayout();
                break;
            case 20:
                VoIPGroupNotification.decline((Context) obj, i3, i2);
                break;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i3, i2);
                break;
        }
    }

    public /* synthetic */ cu(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public /* synthetic */ cu(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
