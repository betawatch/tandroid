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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mu implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mu(z94 z94Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 7;
        this.d = z94Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        yff yffVar;
        byte b2 = this.a;
        byte b3 = 2;
        int i = 0;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (b2) {
            case 0:
                dx0 dx0Var = (dx0) obj;
                while (i < i3 - i2) {
                    dx0Var.goBack();
                    i++;
                }
                break;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", t9f.h(i3).e());
                bundle.putInt("message_id", i2);
                ((e) obj).presentFragment(new yv1(bundle));
                break;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (nm.M(44.0f) * i3) - (i2 / 2)));
                break;
            case 3:
                he2 he2Var = (he2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences = mk7.w1(i2).c4;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                he2Var.z(i3);
                break;
            case 4:
                be2 be2Var = (be2) obj;
                if (i3 != 0) {
                    SharedPreferences sharedPreferences2 = mk7.w1(i2).c4;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i3).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                be2Var.a(Integer.valueOf(i3));
                break;
            case 5:
                wo3 wo3Var = (wo3) obj;
                try {
                    SQLiteCursor queryFinalized = cn7.c0(i3).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    sp6 sp6Var = new sp6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (gj3.B(longValue)) {
                            if (i2 == 0 || i2 == 3) {
                                int i4 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i4))) {
                                    arrayList3.add(Integer.valueOf(i4));
                                    b = b3;
                                    xo3 xo3Var = new xo3();
                                    xo3Var.c = longValue;
                                    xo3Var.b = queryFinalized.intValue(1);
                                    arrayList4.add(xo3Var);
                                    sp6Var.k(xo3Var.c, xo3Var);
                                }
                            }
                            b = b3;
                        } else if (gj3.D(longValue)) {
                            if (i2 != b3 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                b = b3;
                                xo3 xo3Var2 = new xo3();
                                xo3Var2.c = longValue;
                                xo3Var2.b = queryFinalized.intValue(1);
                                arrayList4.add(xo3Var2);
                                sp6Var.k(xo3Var2.c, xo3Var2);
                            }
                            b = b3;
                        } else {
                            long j = -longValue;
                            b = b3;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                xo3 xo3Var22 = new xo3();
                                xo3Var22.c = longValue;
                                xo3Var22.b = queryFinalized.intValue(1);
                                arrayList4.add(xo3Var22);
                                sp6Var.k(xo3Var22.c, xo3Var22);
                            }
                        }
                        b3 = b;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        cn7.c0(i3).X(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                            xo3 xo3Var3 = (xo3) sp6Var.f(gj3.E(((TLRPC.EncryptedChat) arrayList6.get(i5)).id));
                            if (xo3Var3 != null) {
                                xo3Var3.a = (TLObject) arrayList6.get(i5);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        cn7.c0(i3).T(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i6 = 0; i6 < arrayList7.size(); i6++) {
                            bxb bxbVar = (bxb) arrayList7.get(i6);
                            long j2 = -bxbVar.id;
                            if (bxbVar.migrated_to != null) {
                                xo3 xo3Var4 = (xo3) sp6Var.f(j2);
                                sp6Var.l(j2);
                                if (xo3Var4 != null) {
                                    arrayList4.remove(xo3Var4);
                                }
                            } else {
                                xo3 xo3Var5 = (xo3) sp6Var.f(j2);
                                if (xo3Var5 != null) {
                                    xo3Var5.a = bxbVar;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        cn7.c0(i3).o0(arrayList, arrayList5, false);
                        while (i < arrayList5.size()) {
                            k2d k2dVar = (k2d) arrayList5.get(i);
                            xo3 xo3Var6 = (xo3) sp6Var.f(k2dVar.id);
                            if (xo3Var6 != null) {
                                xo3Var6.a = k2dVar;
                            }
                            i++;
                        }
                    }
                    Collections.sort(arrayList4, new b23((byte) 13));
                    nm.h3(new ex2(wo3Var, arrayList4, sp6Var, (byte) 8));
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
                break;
            case 6:
                fa4 fa4Var = (fa4) obj;
                fa4Var.m.e(24, new ln0(i3, i2, b3));
                fa4Var.n1(2, 14, new pwa(i3, i2));
                break;
            case 7:
                ((z94) obj).a.g1(i3, i2);
                break;
            case 8:
                dh6 dh6Var = (dh6) obj;
                if (dh6Var.d != i3 || dh6Var.e != i2) {
                    dh6Var.d = i3;
                    dh6Var.e = i2;
                    dh6Var.requestLayout();
                    ((xg6) dh6Var.a.a).n = 0L;
                    break;
                }
                break;
            case 9:
                MediaController mediaController = (MediaController) ((ne) obj).c;
                if (i3 == mediaController.o0 && i2 == 4 && (yffVar = mediaController.n0) != null) {
                    try {
                        yffVar.l0();
                        mediaController.n0 = null;
                        break;
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                        return;
                    }
                }
                break;
            case 10:
                ((zz6) obj).c0[i3] = i2;
                break;
            case 11:
                wc7 wc7Var = (wc7) ((ov) obj).j3;
                View b4 = wc7Var.b();
                ov ovVar = wc7Var.f;
                if (b4 != null) {
                    int top = b4.getTop() + i3;
                    int top2 = b4.getTop() + i2;
                    int i7 = top2 - top;
                    int paddingTop = ovVar.getPaddingTop();
                    int height = ovVar.getHeight() - ovVar.getPaddingBottom();
                    if (i7 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i8 = top - paddingTop;
                    if (i8 < 0) {
                        ovVar.scrollBy(0, i8);
                        break;
                    }
                }
                break;
            case 12:
                ((cr7) ((nk4) obj).a).d.f(i3, i2);
                break;
            case 13:
                PushListenerController.lambda$sendRegistrationToServer$0(i3, i2, (String) obj);
                break;
            case 14:
                ((dwa) ((ui2) obj).c).d.f(i3, i2);
                break;
            case 15:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i3, i2);
                break;
            case 16:
                ((SurfaceViewRenderer) obj).lambda$onFrameResolutionChanged$0(i3, i2);
                break;
            case 17:
                ble bleVar = (ble) obj;
                bleVar.M = null;
                bleVar.e = i3;
                bleVar.f = i2;
                bleVar.g();
                bleVar.requestLayout();
                break;
            case 18:
                VoIPGroupNotification.decline((Context) obj, i3, i2);
                break;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i3, i2);
                break;
        }
    }

    public /* synthetic */ mu(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public /* synthetic */ mu(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
