// default package

import android.content.SharedPreferences;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.p;
import org.telegram.ui.v;
import org.telegram.ui.z;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f58(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:197:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x034e A[LOOP:2: B:209:0x0348->B:211:0x034e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0316  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        dtb O0;
        String[] strArr;
        SparseIntArray R0;
        int[] iArr;
        int i2;
        ctb i3;
        k88 k88Var;
        boolean z;
        Drawable drawable;
        int i4;
        as1 as1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                double currentTimeMillis = System.currentTimeMillis();
                h58 h58Var = (h58) ((ey3) obj).b;
                double d = currentTimeMillis - h58Var.H;
                h58Var.H = currentTimeMillis;
                int i5 = (int) (h58Var.F - d);
                h58Var.F = i5;
                if (i5 <= 1000) {
                    h58Var.r.setVisibility(0);
                    h58Var.n.setVisibility(8);
                    h58Var.q();
                    break;
                }
                break;
            case 1:
                g58 g58Var = (g58) obj;
                h58 h58Var2 = g58Var.a;
                int i6 = h58Var2.E;
                i58 i58Var = h58Var2.s;
                wb wbVar = h58Var2.n;
                if (i6 >= 1000) {
                    int i7 = i6 / 1000;
                    int i8 = i7 / 60;
                    int i9 = i7 - (i8 * 60);
                    int i10 = h58Var2.N;
                    if (i10 == 4 || i10 == 3) {
                        wbVar.setText(ue6.a0("CallText", null, 2131752574, Integer.valueOf(i8), Integer.valueOf(i9)));
                    } else if (i10 == 2) {
                        wbVar.setText(ue6.a0("SmsText", null, 2131745013, Integer.valueOf(i8), Integer.valueOf(i9)));
                    }
                    if (i58Var != null) {
                        i58Var.c = 1.0f - (h58Var2.E / h58Var2.Q);
                        i58Var.invalidate();
                        break;
                    }
                } else {
                    if (i58Var != null) {
                        i58Var.c = 1.0f;
                        i58Var.invalidate();
                    }
                    h58Var2.r();
                    int i11 = h58Var2.M;
                    if (i11 == 3) {
                        gl.y3(false);
                        or7.e().n(h58Var2, or7.k4);
                        h58Var2.J = false;
                        h58Var2.q();
                        h58Var2.s();
                        break;
                    } else if (i11 == 2 || i11 == 4) {
                        int i12 = h58Var2.N;
                        if (i12 == 4) {
                            wbVar.setText(ue6.M0(2131752570, null));
                        } else if (i12 == 2) {
                            wbVar.setText(ue6.M0(2131745295, null));
                        } else if (i12 == 3) {
                            gl.z3(false);
                            or7.e().n(h58Var2, or7.j4);
                            h58Var2.J = false;
                            h58Var2.q();
                            h58Var2.s();
                            break;
                        }
                        h58Var2.o();
                        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                        tL_auth_resendCode.phone_number = h58Var2.a;
                        tL_auth_resendCode.phone_code_hash = h58Var2.b;
                        i = ((e) h58Var2.R).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new l45(g58Var, (byte) 17), 2);
                        break;
                    }
                }
                break;
            case 2:
                y01.u(((x68) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 3:
                p pVar = (p) ((eo3) obj).b;
                pVar.i0();
                pVar.N0(true, false);
                pVar.J0(false);
                break;
            case 4:
                y01.u(((x68) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 5:
                r88 r88Var = (r88) obj;
                r88Var.T = !r88Var.T;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (etb.O0(string) == null || etb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (etb.O0(string2) == null || !etb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                dtb dtbVar = etb.I;
                if (string.equals(string2)) {
                    if (dtbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        O0 = !r88Var.T ? etb.O0(str2) : etb.O0(str);
                        r88Var.w.clear();
                        strArr = new String[1];
                        String str3 = O0.d;
                        R0 = str3 == null ? etb.R0(null, str3, strArr) : etb.R0(new File(O0.b), null, strArr);
                        iArr = etb.hm;
                        if (iArr != null) {
                            for (int i13 = 0; i13 < iArr.length; i13++) {
                                r88Var.w.put(i13, iArr[i13]);
                            }
                        }
                        for (i2 = 0; i2 < R0.size(); i2++) {
                            r88Var.w.put(R0.keyAt(i2), R0.valueAt(i2));
                        }
                        i3 = O0.i(false);
                        if (i3 != null) {
                            i3.d(R0, r88Var.w);
                        }
                        k88Var = r88Var.h;
                        if (k88Var != null && k88Var.w != null) {
                            dn2 I = etb.I(O0, r88Var.w, strArr[0], 0, true);
                            f88 f88Var = r88Var.h.w;
                            drawable = (BitmapDrawable) I.c;
                            if (drawable == null) {
                                drawable = (Drawable) I.b;
                            }
                            f88Var.setOverrideBackground(drawable);
                        }
                        z = r88Var.T;
                        if (r88Var.b0 != z) {
                            r88Var.b0 = z;
                            t69 t69Var = r88Var.U;
                            t69Var.K(z ? t69Var.e[0] : 0);
                            t69 t69Var2 = r88Var.U;
                            if (t69Var2 != null) {
                                t69Var2.start();
                            }
                        }
                        r88Var.J0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!r88Var.T) {
                }
                r88Var.w.clear();
                strArr = new String[1];
                String str32 = O0.d;
                if (str32 == null) {
                }
                iArr = etb.hm;
                if (iArr != null) {
                }
                while (i2 < R0.size()) {
                }
                i3 = O0.i(false);
                if (i3 != null) {
                }
                k88Var = r88Var.h;
                if (k88Var != null) {
                    dn2 I2 = etb.I(O0, r88Var.w, strArr[0], 0, true);
                    f88 f88Var2 = r88Var.h.w;
                    drawable = (BitmapDrawable) I2.c;
                    if (drawable == null) {
                    }
                    f88Var2.setOverrideBackground(drawable);
                }
                z = r88Var.T;
                if (r88Var.b0 != z) {
                }
                r88Var.J0();
                break;
            case 6:
                i88 i88Var = (i88) obj;
                k88 k88Var2 = i88Var.c;
                q88 q88Var = k88Var2.F;
                r88 r88Var2 = k88Var2.q0;
                if (q88Var != null && k88Var2.M.size() > 1) {
                    q88Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) k88Var2.N.get(1);
                    k88Var2.L = starGift;
                    zh9 zh9Var = k88Var2.K;
                    if (starGift == null) {
                        if (zh9Var != null) {
                            zh9Var.i();
                            k88Var2.K = null;
                        }
                    } else if (zh9Var == null || !zh9Var.b.contains(Long.valueOf(starGift.id))) {
                        i4 = ((e) r88Var2).currentAccount;
                        zh9 zh9Var2 = new zh9(i4, k88Var2.L.id, new vl7(i88Var, (byte) 12));
                        zh9Var2.x = true;
                        k88Var2.K = zh9Var2;
                        zh9Var2.o(false);
                    }
                    k88Var2.e();
                    (r88Var2.J.getCurrentPosition() == 1 ? r88Var2.n : r88Var2.h).d();
                    break;
                }
                break;
            case 7:
                ((aa8) obj).a.K0();
                break;
            case 8:
                ya8 ya8Var = ((da8) obj).y;
                ta8 ta8Var = ya8Var.G1;
                if (ta8Var != null) {
                    if (!ya8Var.J1 && !ya8Var.K1 && !ya8Var.L1) {
                        ohb ohbVar = ((fhb) ta8Var).d;
                        if (!ohbVar.o0.getCurrentPeerView().Z0(true) && !ohbVar.o0.E(true)) {
                            ohbVar.o(true);
                            break;
                        }
                    } else if (ya8Var.E1.e) {
                        ((nhb) ya8Var.C2.c).loopBack();
                        break;
                    } else {
                        ya8Var.M0 = 0L;
                        break;
                    }
                }
                break;
            case 9:
                ((gb8) obj).j1.start();
                break;
            case 10:
                ((nc8) obj).a.invalidate();
                break;
            case 11:
                qh4 qh4Var = ((id8) obj).c.m0;
                if (qh4Var != null) {
                    qh4Var.b(false, true, false);
                    break;
                }
                break;
            case 12:
                kd8 kd8Var = (kd8) obj;
                kd8Var.r = false;
                kd8Var.invalidate();
                break;
            case 13:
                ud8 ud8Var = (ud8) ((nm0) obj).c;
                ud8Var.g0(ud8Var.Q.getSearchField());
                break;
            case 14:
                ((pd8) obj).p0.M.f();
                break;
            case 15:
                ((nh8) obj).invalidate();
                break;
            case 16:
                hz0 hz0Var = (hz0) obj;
                PhotoViewer photoViewer = (PhotoViewer) hz0Var.d;
                long j = hz0Var.a;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.C1(j);
                if (photoViewer.d2 == 1) {
                    long j2 = hz0Var.a;
                    photoViewer.d8 = j2;
                    if (photoViewer.c8 != j2) {
                        photoViewer.c8 = -1L;
                    }
                }
                hz0Var.c = null;
                break;
            case 17:
                PhotoViewer photoViewer2 = (PhotoViewer) ((wg3) obj).b;
                ImageView imageView = photoViewer2.E3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.E3.getParent()).removeView(photoViewer2.E3);
                    if (photoViewer2.D3 != null) {
                        ImageView imageView2 = photoViewer2.E3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        gl.x2(photoViewer2.D3);
                        photoViewer2.D3 = null;
                    }
                    photoViewer2.E3 = null;
                    break;
                }
                break;
            case 18:
                ov1 ov1Var = ((gg8) obj).S2.k4;
                if (ov1Var != null && (as1Var = ov1Var.a0) != null) {
                    as1Var.o1();
                    break;
                }
                break;
            case 19:
                PhotoViewer photoViewer3 = (PhotoViewer) ((v5) ((ua8) obj).b).c;
                photoViewer3.H2 = false;
                rkc rkcVar = photoViewer3.G2;
                if (rkcVar != null) {
                    rkcVar.g0();
                }
                photoViewer3.I2 = null;
                break;
            case 20:
                PhotoViewer photoViewer4 = ((gf8) obj).a;
                photoViewer4.H2 = false;
                rkc rkcVar2 = photoViewer4.G2;
                if (rkcVar2 != null) {
                    rkcVar2.g0();
                }
                photoViewer4.I2 = null;
                break;
            case 21:
                PhotoViewer photoViewer5 = ((v) ((ua8) obj).b).r;
                photoViewer5.r7.e();
                Runnable runnable = photoViewer5.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.o4 = null;
                }
                photoViewer5.H1(true);
                break;
            case 22:
                PhotoViewer photoViewer6 = ((jg8) obj).b;
                Runnable runnable2 = photoViewer6.o4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.o4 = null;
                    break;
                }
                break;
            case 23:
                ((ih8) obj).y.e(true);
                break;
            case 24:
                ((mh8) obj).d = true;
                break;
            case 25:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int D = zo8.D(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = zVar.a;
                int i14 = D + (!photoViewer7.s ? gl.m : 0);
                if (i14 != layoutParams.topMargin) {
                    layoutParams.topMargin = i14;
                    photoViewer7.O0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.P0.getLayoutParams();
                int D2 = zo8.D(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = zVar.a;
                int i15 = D2 + (photoViewer8.s ? 0 : gl.m);
                if (layoutParams2.topMargin != i15) {
                    layoutParams2.topMargin = i15;
                    photoViewer8.P0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            case 26:
                ((yh8) obj).h = null;
                break;
            case 27:
                yh8 yh8Var = (yh8) ((zo4) obj).c;
                yh8Var.d.p0(yh8Var.e, false);
                break;
            case 28:
                ah8 ah8Var = (ah8) obj;
                if (ah8Var.y) {
                    ah8Var.h("pollPosition();");
                }
                if (ah8Var.H) {
                    gl.e3(ah8Var.M, 500L);
                    break;
                }
                break;
            default:
                ld3 ld3Var = (ld3) obj;
                ArrayList arrayList = (ArrayList) ld3Var.c;
                for (int i16 = 0; i16 < arrayList.size(); i16++) {
                    cj8 cj8Var = (cj8) arrayList.get(i16);
                    wn4 wn4Var = cj8Var.e;
                    if (wn4Var != null && cj8Var.c == 1 && wn4Var.h && !wn4Var.N) {
                        if ((!wn4Var.d && wn4Var.b.B() && Settings.canDrawOverlays(wn4Var.c)) != wn4Var.g) {
                            wn4Var.m();
                            wn4Var.a();
                        }
                    }
                }
                ld3Var.d();
                break;
        }
    }
}
