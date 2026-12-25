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
import org.telegram.ui.b0;
import org.telegram.ui.v;
import org.telegram.ui.z;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uo8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ju1 ju1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vo8 vo8Var = (vo8) obj;
                vo8Var.r = false;
                vo8Var.invalidate();
                break;
            case 1:
                gp8 gp8Var = (gp8) ((bp0) obj).c;
                gp8Var.n0(gp8Var.T.getSearchField());
                break;
            case 2:
                ((bp8) obj).d0.P.f();
                break;
            case 3:
                ((ys8) obj).invalidate();
                break;
            case 4:
                r11 r11Var = (r11) obj;
                PhotoViewer photoViewer = (PhotoViewer) r11Var.d;
                long j = r11Var.a;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.D1(j);
                if (photoViewer.g2 == 1) {
                    long j2 = r11Var.a;
                    photoViewer.h8 = j2;
                    if (photoViewer.g8 != j2) {
                        photoViewer.g8 = -1L;
                    }
                }
                r11Var.c = null;
                break;
            case 5:
                PhotoViewer photoViewer2 = (PhotoViewer) ((dm3) obj).b;
                ImageView imageView = photoViewer2.H3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.H3.getParent()).removeView(photoViewer2.H3);
                    if (photoViewer2.G3 != null) {
                        ImageView imageView2 = photoViewer2.H3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        cn.A2(photoViewer2.G3);
                        photoViewer2.G3 = null;
                    }
                    photoViewer2.H3 = null;
                    break;
                }
                break;
            case 6:
                wx1 wx1Var = ((rr8) obj).V2.n4;
                if (wx1Var != null && (ju1Var = wx1Var.e0) != null) {
                    ju1Var.u1();
                    break;
                }
                break;
            case 7:
                PhotoViewer photoViewer3 = (PhotoViewer) ((fg8) ((a58) obj).b).c;
                photoViewer3.K2 = false;
                a1d a1dVar = photoViewer3.J2;
                if (a1dVar != null) {
                    a1dVar.g0();
                }
                photoViewer3.L2 = null;
                break;
            case 8:
                PhotoViewer photoViewer4 = ((rq8) obj).a;
                photoViewer4.K2 = false;
                a1d a1dVar2 = photoViewer4.J2;
                if (a1dVar2 != null) {
                    a1dVar2.g0();
                }
                photoViewer4.L2 = null;
                break;
            case 9:
                PhotoViewer photoViewer5 = ((v) ((a58) obj).b).r;
                photoViewer5.u7.e();
                Runnable runnable = photoViewer5.r4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.r4 = null;
                }
                photoViewer5.I1(true);
                break;
            case 10:
                PhotoViewer photoViewer6 = ((ur8) obj).b;
                Runnable runnable2 = photoViewer6.r4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.r4 = null;
                    break;
                }
                break;
            case 11:
                ((ts8) obj).y.e(true);
                break;
            case 12:
                ((xs8) obj).d = true;
                break;
            case 13:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.R0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = k09.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = zVar.a;
                int i = E + (!photoViewer7.s ? cn.m : 0);
                if (i != layoutParams.topMargin) {
                    layoutParams.topMargin = i;
                    photoViewer7.R0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.S0.getLayoutParams();
                int E2 = k09.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = zVar.a;
                int i2 = E2 + (photoViewer8.s ? 0 : cn.m);
                if (layoutParams2.topMargin != i2) {
                    layoutParams2.topMargin = i2;
                    photoViewer8.S0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            case 14:
                ((jt8) obj).h = null;
                break;
            case 15:
                jt8 jt8Var = (jt8) ((at4) obj).c;
                jt8Var.d.p0(jt8Var.e, false);
                break;
            case 16:
                ls8 ls8Var = (ls8) obj;
                if (ls8Var.y) {
                    ls8Var.h("pollPosition();");
                }
                if (ls8Var.K) {
                    cn.h3(ls8Var.P, 500L);
                    break;
                }
                break;
            case 17:
                xh3 xh3Var = (xh3) obj;
                ArrayList arrayList = (ArrayList) xh3Var.c;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    lu8 lu8Var = (lu8) arrayList.get(i3);
                    qu4 qu4Var = lu8Var.e;
                    if (qu4Var != null && lu8Var.c == 1 && qu4Var.i && !qu4Var.O) {
                        if ((!qu4Var.d && qu4Var.b.y() && Settings.canDrawOverlays(qu4Var.c)) != qu4Var.h) {
                            qu4Var.m();
                            qu4Var.a();
                        }
                    }
                }
                xh3Var.d();
                break;
            case 18:
                ((iu8) obj).g0();
                break;
            case 19:
                lu8 lu8Var2 = (lu8) obj;
                if (lu8Var2.c == 1) {
                    lu8Var2.a.n0();
                    break;
                }
                break;
            case 20:
                ((yv8) obj).u--;
                break;
            case 21:
                ((qw8) obj).f();
                break;
            case 22:
                cn.I3(((yw8) obj).a);
                break;
            case 23:
                ((a19) ((x09) obj).c).z0();
                break;
            case 24:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new eq5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (x0) null));
                break;
            case 25:
                h29 h29Var = (h29) obj;
                int size = 1073741823 - (1073741823 % h29Var.i3.size());
                bi6 bi6Var = h29Var.j3;
                h29Var.w3 = size;
                bi6Var.g1(size, (h29Var.getMeasuredHeight() - h29Var.getChildAt(0).getMeasuredHeight()) >> 1);
                h29Var.I1(null, false);
                break;
            case 26:
                w49 w49Var = (w49) obj;
                mg6 mg6Var = w49Var.f;
                if (w49Var.b == 0) {
                    w49Var.c = true;
                    mg6Var.e(ag6.ON_PAUSE);
                }
                if (w49Var.a == 0 && w49Var.c) {
                    mg6Var.e(ag6.ON_STOP);
                    w49Var.d = true;
                    break;
                }
                break;
            case 27:
                RectF rectF = ProfileActivity.o7;
                ((f69) obj).a(0);
                break;
            case 28:
                g69 g69Var = (g69) obj;
                g69Var.Z0(g69Var.getTabProgress());
                break;
            default:
                k69 k69Var = (k69) obj;
                k69Var.G.getNotificationCenter().j(k69Var.F);
                break;
        }
    }
}
