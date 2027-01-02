// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.s;
import org.telegram.ui.w;
import org.telegram.ui.y;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rb8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pr1 pr1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((sb8) obj).d0.P.f();
                break;
            case 1:
                ((mf8) obj).invalidate();
                break;
            case 2:
                vz0 vz0Var = (vz0) obj;
                PhotoViewer photoViewer = (PhotoViewer) vz0Var.e;
                long j = vz0Var.c;
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.D1(j);
                if (photoViewer.g2 == 1) {
                    long j2 = vz0Var.c;
                    photoViewer.l8 = j2;
                    if (photoViewer.k8 != j2) {
                        photoViewer.k8 = -1L;
                    }
                }
                vz0Var.d = null;
                break;
            case 3:
                PhotoViewer photoViewer2 = (PhotoViewer) ((ig3) obj).b;
                ImageView imageView = photoViewer2.H3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.H3.getParent()).removeView(photoViewer2.H3);
                    if (photoViewer2.G3 != null) {
                        ImageView imageView2 = photoViewer2.H3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        pm.A2(photoViewer2.G3);
                        photoViewer2.G3 = null;
                    }
                    photoViewer2.H3 = null;
                    break;
                }
                break;
            case 4:
                ku1 ku1Var = ((ge8) obj).V2.n4;
                if (ku1Var != null && (pr1Var = ku1Var.e0) != null) {
                    pr1Var.v1();
                    break;
                }
                break;
            case 5:
                PhotoViewer photoViewer3 = (PhotoViewer) ((t38) ((rr7) obj).b).c;
                photoViewer3.K2 = false;
                aof aofVar = photoViewer3.J2;
                if (aofVar != null) {
                    aofVar.g0();
                }
                photoViewer3.L2 = null;
                break;
            case 6:
                PhotoViewer photoViewer4 = ((ud8) obj).a;
                photoViewer4.K2 = false;
                aof aofVar2 = photoViewer4.J2;
                if (aofVar2 != null) {
                    aofVar2.g0();
                }
                photoViewer4.L2 = null;
                break;
            case 7:
                PhotoViewer photoViewer5 = ((s) ((rr7) obj).b).r;
                photoViewer5.y7.e();
                Runnable runnable = photoViewer5.r4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.r4 = null;
                }
                photoViewer5.I1(true);
                break;
            case 8:
                PhotoViewer photoViewer6 = ((je8) obj).b;
                Runnable runnable2 = photoViewer6.r4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.r4 = null;
                    break;
                }
                break;
            case 9:
                ((if8) obj).y.f(true);
                break;
            case 10:
                ((lf8) obj).d = true;
                break;
            case 11:
                w wVar = (w) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wVar.a.R0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = qm8.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = wVar.a;
                int i = E + (!photoViewer7.s ? pm.m : 0);
                if (i != layoutParams.topMargin) {
                    layoutParams.topMargin = i;
                    photoViewer7.R0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) wVar.a.S0.getLayoutParams();
                int E2 = qm8.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = wVar.a;
                int i2 = E2 + (photoViewer8.s ? 0 : pm.m);
                if (layoutParams2.topMargin != i2) {
                    layoutParams2.topMargin = i2;
                    photoViewer8.S0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            case 12:
                ((xf8) obj).h = null;
                break;
            case 13:
                xf8 xf8Var = (xf8) ((u38) obj).c;
                xf8Var.d.p0(xf8Var.e, false);
                break;
            case 14:
                af8 af8Var = (af8) obj;
                if (af8Var.y) {
                    af8Var.g("pollPosition();");
                }
                if (af8Var.K) {
                    pm.i3(af8Var.P, 500L);
                    break;
                }
                break;
            case 15:
                cc3 cc3Var = (cc3) obj;
                ArrayList arrayList = (ArrayList) cc3Var.c;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    bh8 bh8Var = (bh8) arrayList.get(i3);
                    jm4 jm4Var = bh8Var.e;
                    if (jm4Var != null && bh8Var.c == 1 && jm4Var.i && !jm4Var.O) {
                        if ((!jm4Var.d && jm4Var.b.v() && Settings.canDrawOverlays(jm4Var.c)) != jm4Var.h) {
                            jm4Var.m();
                            jm4Var.a();
                        }
                    }
                }
                cc3Var.c();
                break;
            case 16:
                ((yg8) obj).X();
                break;
            case 17:
                bh8 bh8Var2 = (bh8) obj;
                if (bh8Var2.c == 1) {
                    bh8Var2.a.e0();
                    break;
                }
                break;
            case 18:
                ((ni8) obj).u--;
                break;
            case 19:
                ((fj8) obj).f();
                break;
            case 20:
                pm.J3(((nj8) obj).a);
                break;
            case 21:
                ((gn8) ((dn8) obj).c).z0();
                break;
            case 22:
                PremiumPreviewFragment premiumPreviewFragment = ((y) obj).c;
                premiumPreviewFragment.showDialog(new pf5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (x0) null));
                break;
            case 23:
                ho8 ho8Var = (ho8) obj;
                int size = 1073741823 - (1073741823 % ho8Var.i3.size());
                h66 h66Var = ho8Var.j3;
                ho8Var.w3 = size;
                h66Var.g1(size, (ho8Var.getMeasuredHeight() - ho8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                ho8Var.I1(null, false);
                break;
            case 24:
                ((u8b) obj).r();
                break;
            case 25:
                qq8 qq8Var = (qq8) obj;
                t46 t46Var = qq8Var.f;
                if (qq8Var.b == 0) {
                    qq8Var.c = true;
                    t46Var.e(h46.ON_PAUSE);
                }
                if (qq8Var.a == 0 && qq8Var.c) {
                    t46Var.e(h46.ON_STOP);
                    qq8Var.d = true;
                    break;
                }
                break;
            case 26:
                RectF rectF = ProfileActivity.o7;
                ((er8) obj).a(0);
                break;
            case 27:
                as8 as8Var = (as8) obj;
                as8Var.a1(as8Var.getTabProgress());
                break;
            case 28:
                es8 es8Var = (es8) obj;
                es8Var.G.getNotificationCenter().j(es8Var.F);
                break;
            default:
                ProfileActivity profileActivity = (ProfileActivity) ((ey9) obj).c;
                if (profileActivity.C5 != 1.0f) {
                    ja5 ja5Var = profileActivity.r0;
                    while (ja5Var.H0.k(r1) != ja5Var.getRealCount() - 1) {
                        r1++;
                    }
                    ja5Var.x(r1, true);
                    break;
                }
                break;
        }
    }
}
