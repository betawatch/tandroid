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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a68(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x0295, code lost:
    
        if (r6.b.contains(java.lang.Long.valueOf(r4.id)) == false) goto L159;
     */
    /* JADX WARN: Removed duplicated region for block: B:208:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x036a A[LOOP:2: B:220:0x0364->B:222:0x036a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0332  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        wrb O0;
        String[] strArr;
        SparseIntArray R0;
        int[] iArr;
        int i;
        vrb i2;
        g78 g78Var;
        boolean z;
        Drawable drawable;
        int i3;
        pr1 pr1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                n01.u(((s58) obj).c.getParentActivity(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 1:
                n78 n78Var = (n78) obj;
                n78Var.T = !n78Var.T;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (xrb.O0(string) == null || xrb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (xrb.O0(string2) == null || !xrb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                wrb wrbVar = xrb.I;
                if (string.equals(string2)) {
                    if (wrbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                        str2 = string2;
                        O0 = !n78Var.T ? xrb.O0(str2) : xrb.O0(str);
                        n78Var.w.clear();
                        strArr = new String[1];
                        String str3 = O0.d;
                        R0 = str3 == null ? xrb.R0(null, str3, strArr) : xrb.R0(new File(O0.b), null, strArr);
                        iArr = xrb.hm;
                        if (iArr != null) {
                            for (int i4 = 0; i4 < iArr.length; i4++) {
                                n78Var.w.put(i4, iArr[i4]);
                            }
                        }
                        for (i = 0; i < R0.size(); i++) {
                            n78Var.w.put(R0.keyAt(i), R0.valueAt(i));
                        }
                        i2 = O0.i(false);
                        if (i2 != null) {
                            i2.d(R0, n78Var.w);
                        }
                        g78Var = n78Var.h;
                        if (g78Var != null && g78Var.w != null) {
                            km2 I = xrb.I(O0, n78Var.w, strArr[0], 0, true);
                            b78 b78Var = n78Var.h.w;
                            drawable = (BitmapDrawable) I.c;
                            if (drawable == null) {
                                drawable = (Drawable) I.b;
                            }
                            b78Var.setOverrideBackground(drawable);
                        }
                        z = n78Var.T;
                        if (n78Var.b0 != z) {
                            n78Var.b0 = z;
                            p59 p59Var = n78Var.U;
                            p59Var.K(z ? p59Var.e[0] : 0);
                            p59 p59Var2 = n78Var.U;
                            if (p59Var2 != null) {
                                p59Var2.start();
                            }
                        }
                        n78Var.I0();
                        break;
                    }
                } else {
                    str2 = string2;
                }
                str = string;
                if (!n78Var.T) {
                }
                n78Var.w.clear();
                strArr = new String[1];
                String str32 = O0.d;
                if (str32 == null) {
                }
                iArr = xrb.hm;
                if (iArr != null) {
                }
                while (i < R0.size()) {
                }
                i2 = O0.i(false);
                if (i2 != null) {
                }
                g78Var = n78Var.h;
                if (g78Var != null) {
                    km2 I2 = xrb.I(O0, n78Var.w, strArr[0], 0, true);
                    b78 b78Var2 = n78Var.h.w;
                    drawable = (BitmapDrawable) I2.c;
                    if (drawable == null) {
                    }
                    b78Var2.setOverrideBackground(drawable);
                }
                z = n78Var.T;
                if (n78Var.b0 != z) {
                }
                n78Var.I0();
                break;
            case 2:
                e78 e78Var = (e78) obj;
                g78 g78Var2 = e78Var.c;
                m78 m78Var = g78Var2.F;
                n78 n78Var2 = g78Var2.q0;
                if (m78Var != null && g78Var2.M.size() > 1) {
                    m78Var.a(1, true);
                    TL_stars.StarGift starGift = (TL_stars.StarGift) g78Var2.N.get(1);
                    g78Var2.L = starGift;
                    vg9 vg9Var = g78Var2.K;
                    if (starGift != null) {
                        if (vg9Var != null) {
                            break;
                        }
                        i3 = ((e) n78Var2).currentAccount;
                        vg9 vg9Var2 = new vg9(i3, g78Var2.L.id, new uk7(e78Var, (byte) 12));
                        vg9Var2.x = true;
                        g78Var2.K = vg9Var2;
                        vg9Var2.o(false);
                    } else if (vg9Var != null) {
                        vg9Var.i();
                        g78Var2.K = null;
                    }
                    g78Var2.e();
                    (n78Var2.J.getCurrentPosition() == 1 ? n78Var2.n : n78Var2.h).d();
                    break;
                }
                break;
            case 3:
                ((w88) obj).a.K0();
                break;
            case 4:
                t98 t98Var = ((z88) obj).y;
                p98 p98Var = t98Var.G1;
                if (p98Var != null) {
                    if (!t98Var.J1 && !t98Var.K1 && !t98Var.L1) {
                        jgb jgbVar = ((agb) p98Var).d;
                        if (!jgbVar.o0.getCurrentPeerView().Z0(true) && !jgbVar.o0.E(true)) {
                            jgbVar.o(true);
                            break;
                        }
                    } else if (t98Var.E1.e) {
                        ((igb) t98Var.C2.c).loopBack();
                        break;
                    } else {
                        t98Var.M0 = 0L;
                        break;
                    }
                }
                break;
            case 5:
                ((ba8) obj).n1.start();
                break;
            case 6:
                ((ib8) obj).a.invalidate();
                break;
            case 7:
                ug4 ug4Var = ((ec8) obj).c.m0;
                if (ug4Var != null) {
                    ug4Var.b(false, true, false);
                    break;
                }
                break;
            case 8:
                gc8 gc8Var = (gc8) obj;
                gc8Var.r = false;
                gc8Var.invalidate();
                break;
            case 9:
                qc8 qc8Var = (qc8) ((cm0) obj).c;
                qc8Var.f0(qc8Var.Q.getSearchField());
                break;
            case 10:
                ((lc8) obj).p0.M.f();
                break;
            case 11:
                ((ig8) obj).invalidate();
                break;
            case 12:
                wy0 wy0Var = (wy0) obj;
                PhotoViewer photoViewer = (PhotoViewer) wy0Var.d;
                long j = wy0Var.a;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.C1(j);
                if (photoViewer.d2 == 1) {
                    long j2 = wy0Var.a;
                    photoViewer.d8 = j2;
                    if (photoViewer.c8 != j2) {
                        photoViewer.c8 = -1L;
                    }
                }
                wy0Var.c = null;
                break;
            case 13:
                PhotoViewer photoViewer2 = (PhotoViewer) ((dg3) obj).b;
                ImageView imageView = photoViewer2.E3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.E3.getParent()).removeView(photoViewer2.E3);
                    if (photoViewer2.D3 != null) {
                        ImageView imageView2 = photoViewer2.E3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        hl.x2(photoViewer2.D3);
                        photoViewer2.D3 = null;
                    }
                    photoViewer2.E3 = null;
                    break;
                }
                break;
            case 14:
                cv1 cv1Var = ((bf8) obj).W2.k4;
                if (cv1Var != null && (pr1Var = cv1Var.a0) != null) {
                    pr1Var.o1();
                    break;
                }
                break;
            case 15:
                PhotoViewer photoViewer3 = (PhotoViewer) ((v5) ((sb8) obj).b).c;
                photoViewer3.H2 = false;
                jjc jjcVar = photoViewer3.G2;
                if (jjcVar != null) {
                    jjcVar.g0();
                }
                photoViewer3.I2 = null;
                break;
            case 16:
                PhotoViewer photoViewer4 = ((be8) obj).a;
                photoViewer4.H2 = false;
                jjc jjcVar2 = photoViewer4.G2;
                if (jjcVar2 != null) {
                    jjcVar2.g0();
                }
                photoViewer4.I2 = null;
                break;
            case 17:
                PhotoViewer photoViewer5 = ((v) ((sb8) obj).b).r;
                photoViewer5.r7.e();
                Runnable runnable = photoViewer5.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.o4 = null;
                }
                photoViewer5.H1(true);
                break;
            case 18:
                PhotoViewer photoViewer6 = ((ef8) obj).b;
                Runnable runnable2 = photoViewer6.o4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.o4 = null;
                    break;
                }
                break;
            case 19:
                ((dg8) obj).y.e(true);
                break;
            case 20:
                ((hg8) obj).d = true;
                break;
            case 21:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int D = tn8.D(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = zVar.a;
                int i5 = D + (!photoViewer7.s ? hl.m : 0);
                if (i5 != layoutParams.topMargin) {
                    layoutParams.topMargin = i5;
                    photoViewer7.O0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.P0.getLayoutParams();
                int D2 = tn8.D(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = zVar.a;
                int i6 = D2 + (photoViewer8.s ? 0 : hl.m);
                if (layoutParams2.topMargin != i6) {
                    layoutParams2.topMargin = i6;
                    photoViewer8.P0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            case 22:
                ((tg8) obj).h = null;
                break;
            case 23:
                tg8 tg8Var = (tg8) ((wn4) obj).c;
                tg8Var.d.p0(tg8Var.e, false);
                break;
            case 24:
                vf8 vf8Var = (vf8) obj;
                if (vf8Var.y) {
                    vf8Var.h("pollPosition();");
                }
                if (vf8Var.H) {
                    hl.e3(vf8Var.M, 500L);
                    break;
                }
                break;
            case 25:
                rc3 rc3Var = (rc3) obj;
                ArrayList arrayList = (ArrayList) rc3Var.c;
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    wh8 wh8Var = (wh8) arrayList.get(i7);
                    zm4 zm4Var = wh8Var.e;
                    if (zm4Var != null && wh8Var.c == 1 && zm4Var.h && !zm4Var.N) {
                        if ((!zm4Var.d && zm4Var.b.D() && Settings.canDrawOverlays(zm4Var.c)) != zm4Var.g) {
                            zm4Var.m();
                            zm4Var.a();
                        }
                    }
                }
                rc3Var.d();
                break;
            case 26:
                ((th8) obj).e0();
                break;
            case 27:
                wh8 wh8Var2 = (wh8) obj;
                if (wh8Var2.c == 1) {
                    wh8Var2.a.n0();
                    break;
                }
                break;
            case 28:
                ((hj8) obj).m--;
                break;
            default:
                ((zj8) obj).f();
                break;
        }
    }
}
