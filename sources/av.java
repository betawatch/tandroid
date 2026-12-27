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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.SurfaceViewRenderer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ av(nd4 nd4Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 7;
        this.d = nd4Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        rle rleVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (b2) {
            case 0:
                cy0 cy0Var = (cy0) obj;
                while (i < i3 - i2) {
                    cy0Var.goBack();
                    i++;
                }
                break;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", mfe.h(i3).e());
                bundle.putInt("message_id", i2);
                ((e) obj).presentFragment(new rx1(bundle));
                break;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (an.M(44.0f) * i3) - (i2 / 2)));
                break;
            case 3:
                og2 og2Var = (og2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences = kq7.w1(i2).c4;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                og2Var.w(i3);
                break;
            case 4:
                ig2 ig2Var = (ig2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences2 = kq7.w1(i2).c4;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                ig2Var.a(Integer.valueOf(i3));
                break;
            case 5:
                wr3 wr3Var = (wr3) obj;
                try {
                    SQLiteCursor queryFinalized = at7.b0(i3).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    fv6 fv6Var = new fv6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (dm3.B(longValue)) {
                            if (i2 == 0 || i2 == 3) {
                                int i4 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i4))) {
                                    arrayList3.add(Integer.valueOf(i4));
                                    b = b3;
                                    xr3 xr3Var = new xr3();
                                    xr3Var.c = longValue;
                                    xr3Var.b = queryFinalized.intValue(1);
                                    arrayList4.add(xr3Var);
                                    fv6Var.k(xr3Var.c, xr3Var);
                                }
                            }
                            b = b3;
                        } else if (dm3.D(longValue)) {
                            if (i2 != b3 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                b = b3;
                                xr3 xr3Var2 = new xr3();
                                xr3Var2.c = longValue;
                                xr3Var2.b = queryFinalized.intValue(1);
                                arrayList4.add(xr3Var2);
                                fv6Var.k(xr3Var2.c, xr3Var2);
                            }
                            b = b3;
                        } else {
                            long j = -longValue;
                            b = b3;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                xr3 xr3Var22 = new xr3();
                                xr3Var22.c = longValue;
                                xr3Var22.b = queryFinalized.intValue(1);
                                arrayList4.add(xr3Var22);
                                fv6Var.k(xr3Var22.c, xr3Var22);
                            }
                        }
                        b3 = b;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        at7.b0(i3).W(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                            xr3 xr3Var3 = (xr3) fv6Var.f(dm3.E(((TLRPC.EncryptedChat) arrayList6.get(i5)).id));
                            if (xr3Var3 != null) {
                                xr3Var3.a = (TLObject) arrayList6.get(i5);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        at7.b0(i3).S(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i6);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                xr3 xr3Var4 = (xr3) fv6Var.f(j2);
                                fv6Var.l(j2);
                                if (xr3Var4 != null) {
                                    arrayList4.remove(xr3Var4);
                                }
                            } else {
                                xr3 xr3Var5 = (xr3) fv6Var.f(j2);
                                if (xr3Var5 != null) {
                                    xr3Var5.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        at7.b0(i3).n0(arrayList, arrayList5, false);
                        while (i < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i);
                            xr3 xr3Var6 = (xr3) fv6Var.f(user.id);
                            if (xr3Var6 != null) {
                                xr3Var6.a = user;
                            }
                            i++;
                        }
                    }
                    Collections.sort(arrayList4, new v43((byte) 13));
                    an.h3(new p33(wr3Var, arrayList4, fv6Var, (byte) 7));
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
                break;
            case 6:
                td4 td4Var = (td4) obj;
                td4Var.m.e(24, new ho0(i3, i2, b3));
                td4Var.n1(2, 14, new w5b(i3, i2));
                break;
            case 7:
                ((nd4) obj).a.g1(i3, i2);
                break;
            case 8:
                fn6 fn6Var = (fn6) obj;
                if (fn6Var.d != i3 || fn6Var.e != i2) {
                    fn6Var.d = i3;
                    fn6Var.e = i2;
                    fn6Var.requestLayout();
                    ((zm6) fn6Var.a.b).n = 0L;
                    break;
                }
                break;
            case 9:
                MediaController mediaController = (MediaController) ((re) obj).c;
                if (i3 == mediaController.o0 && i2 == 4 && (rleVar = mediaController.n0) != null) {
                    try {
                        rleVar.l0();
                        mediaController.n0 = null;
                        break;
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                        return;
                    }
                }
                break;
            case 10:
                ((q57) obj).c0[i3] = i2;
                break;
            case 11:
                ri7 ri7Var = (ri7) ((cw) obj).j3;
                View b4 = ri7Var.b();
                cw cwVar = ri7Var.f;
                if (b4 != null) {
                    int top = b4.getTop() + i3;
                    int top2 = b4.getTop() + i2;
                    int i7 = top2 - top;
                    int paddingTop = cwVar.getPaddingTop();
                    int height = cwVar.getHeight() - cwVar.getPaddingBottom();
                    if (i7 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i8 = top - paddingTop;
                    if (i8 < 0) {
                        cwVar.scrollBy(0, i8);
                        break;
                    }
                }
                break;
            case 12:
                ((bx7) ((kc5) obj).b).d.i(i3, i2);
                break;
            case 13:
                PushListenerController.lambda$sendRegistrationToServer$0(i3, i2, (String) obj);
                break;
            case 14:
                ((k5b) ((gl2) obj).c).d.i(i3, i2);
                break;
            case 15:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i3, i2);
                break;
            case 16:
                ((SurfaceViewRenderer) obj).lambda$onFrameResolutionChanged$0(i3, i2);
                break;
            case 17:
                rqd rqdVar = (rqd) obj;
                rqdVar.M = null;
                rqdVar.e = i3;
                rqdVar.f = i2;
                rqdVar.g();
                rqdVar.requestLayout();
                break;
            case 18:
                VoIPGroupNotification.decline((Context) obj, i3, i2);
                break;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i3, i2);
                break;
        }
    }

    public /* synthetic */ av(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public /* synthetic */ av(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
