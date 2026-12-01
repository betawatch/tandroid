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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.p;
import org.telegram.ui.v;
import org.telegram.ui.z;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a78(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x028f, code lost:
    
        if (r6.b.contains(java.lang.Long.valueOf(r4.id)) == false) goto L157;
     */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0364 A[LOOP:2: B:218:0x035e->B:220:0x0364, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x032c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        btb O0;
        String[] strArr;
        SparseIntArray R0;
        int[] iArr;
        int i;
        atb i2;
        j88 j88Var;
        boolean z;
        Drawable drawable;
        int i3;
        as1 as1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p pVar = (p) ((fo3) obj).b;
                pVar.h0();
                pVar.M0(true, false);
                pVar.I0(false);
                break;
            case 1:
                y01.u(((v68) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 2:
                q88 q88Var = (q88) obj;
                q88Var.T = !q88Var.T;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (ctb.O0(string) == null || ctb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (ctb.O0(string2) == null || !ctb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                btb btbVar = ctb.I;
                if (string.equals(string2)) {
                    if (btbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        O0 = !q88Var.T ? ctb.O0(str2) : ctb.O0(str);
                        q88Var.w.clear();
                        strArr = new String[1];
                        String str3 = O0.d;
                        R0 = str3 == null ? ctb.R0(null, str3, strArr) : ctb.R0(new File(O0.b), null, strArr);
                        iArr = ctb.hm;
                        if (iArr != null) {
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                q88Var.w.put(i4, iArr[i4]);
                            }
                        }
                        for (i = 0; i < R0.size(); i++) {
                            q88Var.w.put(R0.keyAt(i), R0.valueAt(i));
                        }
                        i2 = O0.i(false);
                        if (i2 != null) {
                            i2.d(R0, q88Var.w);
                        }
                        j88Var = q88Var.h;
                        if (j88Var != null && j88Var.w != null) {
                            dn2 I = ctb.I(O0, q88Var.w, strArr[0], 0, true);
                            e88 e88Var = q88Var.h.w;
                            drawable = (BitmapDrawable) I.c;
                            if (drawable == null) {
                                drawable = (Drawable) I.b;
                            }
                            e88Var.setOverrideBackground(drawable);
                        }
                        z = q88Var.T;
                        if (q88Var.b0 != z) {
                            q88Var.b0 = z;
                            r69 r69Var = q88Var.U;
                            r69Var.K(z ? r69Var.e[0] : 0);
                            r69 r69Var2 = q88Var.U;
                            if (r69Var2 != null) {
                                r69Var2.start();
                            }
                        }
                        q88Var.I0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!q88Var.T) {
                }
                q88Var.w.clear();
                strArr = new String[1];
                String str32 = O0.d;
                if (str32 == null) {
                }
                iArr = ctb.hm;
                if (iArr != null) {
                }
                while (i < R0.size()) {
                }
                i2 = O0.i(false);
                if (i2 != null) {
                }
                j88Var = q88Var.h;
                if (j88Var != null) {
                    dn2 I2 = ctb.I(O0, q88Var.w, strArr[0], 0, true);
                    e88 e88Var2 = q88Var.h.w;
                    drawable = (BitmapDrawable) I2.c;
                    if (drawable == null) {
                    }
                    e88Var2.setOverrideBackground(drawable);
                }
                z = q88Var.T;
                if (q88Var.b0 != z) {
                }
                q88Var.I0();
                break;
            case 3:
                h88 h88Var = (h88) obj;
                j88 j88Var2 = h88Var.c;
                p88 p88Var = j88Var2.F;
                q88 q88Var2 = j88Var2.q0;
                if (p88Var != null && j88Var2.M.size() > 1) {
                    p88Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) j88Var2.N.get(1);
                    j88Var2.L = starGift;
                    zh9 zh9Var = j88Var2.K;
                    if (starGift != null) {
                        if (zh9Var != null) {
                            break;
                        }
                        i3 = ((e) q88Var2).currentAccount;
                        zh9 zh9Var2 = new zh9(i3, j88Var2.L.id, new vl7(h88Var, (byte) 12));
                        zh9Var2.x = true;
                        j88Var2.K = zh9Var2;
                        zh9Var2.o(false);
                    } else if (zh9Var != null) {
                        zh9Var.i();
                        j88Var2.K = null;
                    }
                    j88Var2.e();
                    (q88Var2.J.getCurrentPosition() == 1 ? q88Var2.n : q88Var2.h).d();
                    break;
                }
                break;
            case 4:
                ((z98) obj).a.K0();
                break;
            case 5:
                xa8 xa8Var = ((ca8) obj).y;
                sa8 sa8Var = xa8Var.G1;
                if (sa8Var != null) {
                    if (!xa8Var.J1 && !xa8Var.K1 && !xa8Var.L1) {
                        nhb nhbVar = ((ehb) sa8Var).d;
                        if (!nhbVar.o0.getCurrentPeerView().Z0(true) && !nhbVar.o0.E(true)) {
                            nhbVar.o(true);
                            break;
                        }
                    } else if (xa8Var.E1.e) {
                        ((mhb) xa8Var.C2.c).loopBack();
                        break;
                    } else {
                        xa8Var.M0 = 0L;
                        break;
                    }
                }
                break;
            case 6:
                ((fb8) obj).j1.start();
                break;
            case 7:
                ((mc8) obj).a.invalidate();
                break;
            case 8:
                rh4 rh4Var = ((hd8) obj).c.m0;
                if (rh4Var != null) {
                    rh4Var.b(false, true, false);
                    break;
                }
                break;
            case 9:
                jd8 jd8Var = (jd8) obj;
                jd8Var.r = false;
                jd8Var.invalidate();
                break;
            case 10:
                td8 td8Var = (td8) ((nm0) obj).c;
                td8Var.f0(td8Var.Q.getSearchField());
                break;
            case 11:
                ((od8) obj).p0.M.f();
                break;
            case 12:
                ((mh8) obj).invalidate();
                break;
            case 13:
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
            case 14:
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
            case 15:
                ov1 ov1Var = ((fg8) obj).S2.k4;
                if (ov1Var != null && (as1Var = ov1Var.a0) != null) {
                    as1Var.o1();
                    break;
                }
                break;
            case 16:
                PhotoViewer photoViewer3 = (PhotoViewer) ((v5) ((ta8) obj).b).c;
                photoViewer3.H2 = false;
                okc okcVar = photoViewer3.G2;
                if (okcVar != null) {
                    okcVar.g0();
                }
                photoViewer3.I2 = null;
                break;
            case 17:
                PhotoViewer photoViewer4 = ((ff8) obj).a;
                photoViewer4.H2 = false;
                okc okcVar2 = photoViewer4.G2;
                if (okcVar2 != null) {
                    okcVar2.g0();
                }
                photoViewer4.I2 = null;
                break;
            case 18:
                PhotoViewer photoViewer5 = ((v) ((ta8) obj).b).r;
                photoViewer5.r7.e();
                Runnable runnable = photoViewer5.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.o4 = null;
                }
                photoViewer5.H1(true);
                break;
            case 19:
                PhotoViewer photoViewer6 = ((ig8) obj).b;
                Runnable runnable2 = photoViewer6.o4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.o4 = null;
                    break;
                }
                break;
            case 20:
                ((hh8) obj).y.e(true);
                break;
            case 21:
                ((lh8) obj).d = true;
                break;
            case 22:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int D = yo8.D(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = zVar.a;
                int i5 = D + (!photoViewer7.s ? gl.m : 0);
                if (i5 != layoutParams.topMargin) {
                    layoutParams.topMargin = i5;
                    photoViewer7.O0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.P0.getLayoutParams();
                int D2 = yo8.D(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = zVar.a;
                int i6 = D2 + (photoViewer8.s ? 0 : gl.m);
                if (layoutParams2.topMargin != i6) {
                    layoutParams2.topMargin = i6;
                    photoViewer8.P0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            case 23:
                ((xh8) obj).h = null;
                break;
            case 24:
                xh8 xh8Var = (xh8) ((ap4) obj).c;
                xh8Var.d.p0(xh8Var.e, false);
                break;
            case 25:
                zg8 zg8Var = (zg8) obj;
                if (zg8Var.y) {
                    zg8Var.h("pollPosition();");
                }
                if (zg8Var.H) {
                    gl.e3(zg8Var.M, 500L);
                    break;
                }
                break;
            case 26:
                ld3 ld3Var = (ld3) obj;
                ArrayList arrayList = (ArrayList) ld3Var.c;
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    aj8 aj8Var = (aj8) arrayList.get(i7);
                    xn4 xn4Var = aj8Var.e;
                    if (xn4Var != null && aj8Var.c == 1 && xn4Var.h && !xn4Var.N) {
                        if ((!xn4Var.d && xn4Var.b.B() && Settings.canDrawOverlays(xn4Var.c)) != xn4Var.g) {
                            xn4Var.m();
                            xn4Var.a();
                        }
                    }
                }
                ld3Var.d();
                break;
            case 27:
                ((xi8) obj).d0();
                break;
            case 28:
                aj8 aj8Var2 = (aj8) obj;
                if (aj8Var2.c == 1) {
                    aj8Var2.a.m0();
                    break;
                }
                break;
            default:
                ((lk8) obj).m--;
                break;
        }
    }
}
