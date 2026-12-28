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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hh8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hh8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rs1 rs1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ih8 ih8Var = (ih8) obj;
                ih8Var.r = false;
                ih8Var.invalidate();
                break;
            case 1:
                sh8 sh8Var = (sh8) ((co0) obj).c;
                sh8Var.o0(sh8Var.T.getSearchField());
                break;
            case 2:
                ((nh8) obj).d0.P.f();
                break;
            case 3:
                ((jl8) obj).invalidate();
                break;
            case 4:
                l01 l01Var = (l01) obj;
                PhotoViewer photoViewer = (PhotoViewer) l01Var.e;
                long j = l01Var.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.D1(j);
                if (photoViewer.g2 == 1) {
                    long j2 = l01Var.c;
                    photoViewer.h8 = j2;
                    if (photoViewer.g8 != j2) {
                        photoViewer.g8 = -1L;
                    }
                }
                l01Var.d = null;
                break;
            case 5:
                PhotoViewer photoViewer2 = (PhotoViewer) ((aj3) obj).b;
                ImageView imageView = photoViewer2.H3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.H3.getParent()).removeView(photoViewer2.H3);
                    if (photoViewer2.G3 != null) {
                        ImageView imageView2 = photoViewer2.H3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        nm.A2(photoViewer2.G3);
                        photoViewer2.G3 = null;
                    }
                    photoViewer2.H3 = null;
                    break;
                }
                break;
            case 6:
                yv1 yv1Var = ((dk8) obj).V2.n4;
                if (yv1Var != null && (rs1Var = yv1Var.e0) != null) {
                    rs1Var.u1();
                    break;
                }
                break;
            case 7:
                PhotoViewer photoViewer3 = (PhotoViewer) ((e98) ((gx7) obj).b).c;
                photoViewer3.K2 = false;
                ccf ccfVar = photoViewer3.J2;
                if (ccfVar != null) {
                    ccfVar.g0();
                }
                photoViewer3.L2 = null;
                break;
            case 8:
                PhotoViewer photoViewer4 = ((dj8) obj).a;
                photoViewer4.K2 = false;
                ccf ccfVar2 = photoViewer4.J2;
                if (ccfVar2 != null) {
                    ccfVar2.g0();
                }
                photoViewer4.L2 = null;
                break;
            case 9:
                PhotoViewer photoViewer5 = ((s) ((gx7) obj).b).r;
                photoViewer5.u7.e();
                Runnable runnable = photoViewer5.r4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.r4 = null;
                }
                photoViewer5.I1(true);
                break;
            case 10:
                PhotoViewer photoViewer6 = ((gk8) obj).b;
                Runnable runnable2 = photoViewer6.r4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.r4 = null;
                    break;
                }
                break;
            case 11:
                ((fl8) obj).y.e(true);
                break;
            case 12:
                ((il8) obj).d = true;
                break;
            case 13:
                w wVar = (w) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wVar.a.R0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = vs8.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = wVar.a;
                int i = E + (!photoViewer7.s ? nm.m : 0);
                if (i != layoutParams.topMargin) {
                    layoutParams.topMargin = i;
                    photoViewer7.R0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) wVar.a.S0.getLayoutParams();
                int E2 = vs8.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = wVar.a;
                int i2 = E2 + (photoViewer8.s ? 0 : nm.m);
                if (layoutParams2.topMargin != i2) {
                    layoutParams2.topMargin = i2;
                    photoViewer8.S0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            case 14:
                ((ul8) obj).h = null;
                break;
            case 15:
                ul8 ul8Var = (ul8) ((dy3) obj).c;
                ul8Var.d.p0(ul8Var.e, false);
                break;
            case 16:
                xk8 xk8Var = (xk8) obj;
                if (xk8Var.y) {
                    xk8Var.g("pollPosition();");
                }
                if (xk8Var.K) {
                    nm.i3(xk8Var.P, 500L);
                    break;
                }
                break;
            case 17:
                we3 we3Var = (we3) obj;
                ArrayList arrayList = (ArrayList) we3Var.c;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    xm8 xm8Var = (xm8) arrayList.get(i3);
                    oq4 oq4Var = xm8Var.e;
                    if (oq4Var != null && xm8Var.c == 1 && oq4Var.i && !oq4Var.O) {
                        if ((!oq4Var.d && oq4Var.b.u() && Settings.canDrawOverlays(oq4Var.c)) != oq4Var.h) {
                            oq4Var.m();
                            oq4Var.a();
                        }
                    }
                }
                we3Var.d();
                break;
            case 18:
                ((um8) obj).U();
                break;
            case 19:
                xm8 xm8Var2 = (xm8) obj;
                if (xm8Var2.c == 1) {
                    xm8Var2.a.Y();
                    break;
                }
                break;
            case 20:
                ((jo8) obj).u--;
                break;
            case 21:
                ((bp8) obj).f();
                break;
            case 22:
                nm.J3(((jp8) obj).a);
                break;
            case 23:
                ((lt8) ((it8) obj).c).z0();
                break;
            case 24:
                PremiumPreviewFragment premiumPreviewFragment = ((y) obj).c;
                premiumPreviewFragment.showDialog(new lk5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (x0) null));
                break;
            case 25:
                qu8 qu8Var = (qu8) obj;
                int size = 1073741823 - (1073741823 % qu8Var.i3.size());
                tb6 tb6Var = qu8Var.j3;
                qu8Var.w3 = size;
                tb6Var.g1(size, (qu8Var.getMeasuredHeight() - qu8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                qu8Var.I1(null, false);
                break;
            case 26:
                ((mjb) obj).r();
                break;
            case 27:
                cx8 cx8Var = (cx8) obj;
                fa6 fa6Var = cx8Var.f;
                if (cx8Var.b == 0) {
                    cx8Var.c = true;
                    fa6Var.e(t96.ON_PAUSE);
                }
                if (cx8Var.a == 0 && cx8Var.c) {
                    fa6Var.e(t96.ON_STOP);
                    cx8Var.d = true;
                    break;
                }
                break;
            case 28:
                RectF rectF = ProfileActivity.o7;
                ((ly8) obj).a(0);
                break;
            default:
                my8 my8Var = (my8) obj;
                my8Var.a1(my8Var.getTabProgress());
                break;
        }
    }
}
