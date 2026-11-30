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
import org.telegram.ui.v;
import org.telegram.ui.z;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h58(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x029d, code lost:
    
        if (r6.b.contains(java.lang.Long.valueOf(r4.id)) == false) goto L161;
     */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0372 A[LOOP:2: B:222:0x036c->B:224:0x0372, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x033a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        oqb O0;
        String[] strArr;
        SparseIntArray R0;
        int[] iArr;
        int i;
        nqb i2;
        z58 z58Var;
        boolean z;
        Drawable drawable;
        int i3;
        pr1 pr1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                g68 g68Var = (g68) obj;
                g68Var.T = !g68Var.T;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (pqb.O0(string) == null || pqb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (pqb.O0(string2) == null || !pqb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                oqb oqbVar = pqb.I;
                if (string.equals(string2)) {
                    if (oqbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        O0 = !g68Var.T ? pqb.O0(str2) : pqb.O0(str);
                        g68Var.w.clear();
                        strArr = new String[1];
                        String str3 = O0.d;
                        R0 = str3 == null ? pqb.R0(null, str3, strArr) : pqb.R0(new File(O0.b), null, strArr);
                        iArr = pqb.hm;
                        if (iArr != null) {
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                g68Var.w.put(i4, iArr[i4]);
                            }
                        }
                        for (i = 0; i < R0.size(); i++) {
                            g68Var.w.put(R0.keyAt(i), R0.valueAt(i));
                        }
                        i2 = O0.i(false);
                        if (i2 != null) {
                            i2.d(R0, g68Var.w);
                        }
                        z58Var = g68Var.h;
                        if (z58Var != null && z58Var.w != null) {
                            jm2 I = pqb.I(O0, g68Var.w, strArr[0], 0, true);
                            u58 u58Var = g68Var.h.w;
                            drawable = (BitmapDrawable) I.c;
                            if (drawable == null) {
                                drawable = (Drawable) I.b;
                            }
                            u58Var.setOverrideBackground(drawable);
                        }
                        z = g68Var.T;
                        if (g68Var.b0 != z) {
                            g68Var.b0 = z;
                            j49 j49Var = g68Var.U;
                            j49Var.K(z ? j49Var.e[0] : 0);
                            j49 j49Var2 = g68Var.U;
                            if (j49Var2 != null) {
                                j49Var2.start();
                            }
                        }
                        g68Var.I0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!g68Var.T) {
                }
                g68Var.w.clear();
                strArr = new String[1];
                String str32 = O0.d;
                if (str32 == null) {
                }
                iArr = pqb.hm;
                if (iArr != null) {
                }
                while (i < R0.size()) {
                }
                i2 = O0.i(false);
                if (i2 != null) {
                }
                z58Var = g68Var.h;
                if (z58Var != null) {
                    jm2 I2 = pqb.I(O0, g68Var.w, strArr[0], 0, true);
                    u58 u58Var2 = g68Var.h.w;
                    drawable = (BitmapDrawable) I2.c;
                    if (drawable == null) {
                    }
                    u58Var2.setOverrideBackground(drawable);
                }
                z = g68Var.T;
                if (g68Var.b0 != z) {
                }
                g68Var.I0();
                break;
            case 1:
                x58 x58Var = (x58) obj;
                z58 z58Var2 = x58Var.c;
                f68 f68Var = z58Var2.F;
                g68 g68Var2 = z58Var2.q0;
                if (f68Var != null && z58Var2.M.size() > 1) {
                    f68Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) z58Var2.N.get(1);
                    z58Var2.L = starGift;
                    of9 of9Var = z58Var2.K;
                    if (starGift != null) {
                        if (of9Var != null) {
                            break;
                        }
                        i3 = ((e) g68Var2).currentAccount;
                        of9 of9Var2 = new of9(i3, z58Var2.L.id, new sj7(x58Var, (byte) 12));
                        of9Var2.x = true;
                        z58Var2.K = of9Var2;
                        of9Var2.o(false);
                    } else if (of9Var != null) {
                        of9Var.i();
                        z58Var2.K = null;
                    }
                    z58Var2.e();
                    (g68Var2.J.getCurrentPosition() == 1 ? g68Var2.n : g68Var2.h).d();
                    break;
                }
                break;
            case 2:
                ((p78) obj).a.K0();
                break;
            case 3:
                m88 m88Var = ((s78) obj).y;
                i88 i88Var = m88Var.A1;
                if (i88Var != null) {
                    if (!m88Var.D1 && !m88Var.E1 && !m88Var.F1) {
                        cfb cfbVar = ((teb) i88Var).d;
                        if (!cfbVar.o0.getCurrentPeerView().Z0(true) && !cfbVar.o0.E(true)) {
                            cfbVar.o(true);
                            break;
                        }
                    } else if (m88Var.y1.e) {
                        ((bfb) m88Var.w2.c).loopBack();
                        break;
                    } else {
                        m88Var.G0 = 0L;
                        break;
                    }
                }
                break;
            case 4:
                ((u88) obj).n1.start();
                break;
            case 5:
                ((ba8) obj).a.invalidate();
                break;
            case 6:
                og4 og4Var = ((xa8) obj).c.m0;
                if (og4Var != null) {
                    og4Var.b(false, true, false);
                    break;
                }
                break;
            case 7:
                za8 za8Var = (za8) obj;
                za8Var.r = false;
                za8Var.invalidate();
                break;
            case 8:
                jb8 jb8Var = (jb8) ((cm0) obj).c;
                jb8Var.e0(jb8Var.Q.getSearchField());
                break;
            case 9:
                ((eb8) obj).j0.M.f();
                break;
            case 10:
                ((af8) obj).invalidate();
                break;
            case 11:
                wy0 wy0Var = (wy0) obj;
                PhotoViewer photoViewer = (PhotoViewer) wy0Var.d;
                long j = wy0Var.a;
                Drawable[] drawableArr = PhotoViewer.d9;
                photoViewer.C1(j);
                if (photoViewer.d2 == 1) {
                    long j2 = wy0Var.a;
                    photoViewer.c8 = j2;
                    if (photoViewer.b8 != j2) {
                        photoViewer.b8 = -1L;
                    }
                }
                wy0Var.c = null;
                break;
            case 12:
                PhotoViewer photoViewer2 = (PhotoViewer) ((ag3) obj).b;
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
            case 13:
                cv1 cv1Var = ((td8) obj).W2.k4;
                if (cv1Var != null && (pr1Var = cv1Var.a0) != null) {
                    pr1Var.o1();
                    break;
                }
                break;
            case 14:
                PhotoViewer photoViewer3 = (PhotoViewer) ((v5) ((la8) obj).b).c;
                photoViewer3.H2 = false;
                bic bicVar = photoViewer3.G2;
                if (bicVar != null) {
                    bicVar.g0();
                }
                photoViewer3.I2 = null;
                break;
            case 15:
                PhotoViewer photoViewer4 = ((tc8) obj).a;
                photoViewer4.H2 = false;
                bic bicVar2 = photoViewer4.G2;
                if (bicVar2 != null) {
                    bicVar2.g0();
                }
                photoViewer4.I2 = null;
                break;
            case 16:
                PhotoViewer photoViewer5 = ((v) ((la8) obj).b).r;
                photoViewer5.q7.e();
                Runnable runnable = photoViewer5.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.o4 = null;
                }
                photoViewer5.H1(true);
                break;
            case 17:
                PhotoViewer photoViewer6 = ((wd8) obj).b;
                Runnable runnable2 = photoViewer6.o4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.o4 = null;
                    break;
                }
                break;
            case 18:
                ((ve8) obj).y.e(true);
                break;
            case 19:
                ((ze8) obj).d = true;
                break;
            case 20:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int D = km8.D(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = zVar.a;
                int i5 = D + (!photoViewer7.s ? gl.m : 0);
                if (i5 != layoutParams.topMargin) {
                    layoutParams.topMargin = i5;
                    photoViewer7.O0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.P0.getLayoutParams();
                int D2 = km8.D(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = zVar.a;
                int i6 = D2 + (photoViewer8.s ? 0 : gl.m);
                if (layoutParams2.topMargin != i6) {
                    layoutParams2.topMargin = i6;
                    photoViewer8.P0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            case 21:
                ((lf8) obj).h = null;
                break;
            case 22:
                lf8 lf8Var = (lf8) ((rn4) obj).c;
                lf8Var.d.p0(lf8Var.e, false);
                break;
            case 23:
                ne8 ne8Var = (ne8) obj;
                if (ne8Var.y) {
                    ne8Var.h("pollPosition();");
                }
                if (ne8Var.H) {
                    gl.e3(ne8Var.M, 500L);
                    break;
                }
                break;
            case 24:
                oc3 oc3Var = (oc3) obj;
                ArrayList arrayList = (ArrayList) oc3Var.c;
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    og8 og8Var = (og8) arrayList.get(i7);
                    um4 um4Var = og8Var.e;
                    if (um4Var != null && og8Var.c == 1 && um4Var.h && !um4Var.N) {
                        if ((!um4Var.d && um4Var.b.E() && Settings.canDrawOverlays(um4Var.c)) != um4Var.g) {
                            um4Var.m();
                            um4Var.a();
                        }
                    }
                }
                oc3Var.d();
                break;
            case 25:
                ((lg8) obj).g0();
                break;
            case 26:
                og8 og8Var2 = (og8) obj;
                if (og8Var2.c == 1) {
                    og8Var2.a.p0();
                    break;
                }
                break;
            case 27:
                ((zh8) obj).m--;
                break;
            case 28:
                ((ri8) obj).f();
                break;
            default:
                gl.F3(((zi8) obj).a);
                break;
        }
    }
}
