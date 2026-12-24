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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ aq8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lu1 lu1Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bq8) obj).d0.P.f();
                break;
            case 1:
                ((yt8) obj).invalidate();
                break;
            case 2:
                s11 s11Var = (s11) obj;
                PhotoViewer photoViewer = (PhotoViewer) s11Var.d;
                long j = s11Var.a;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.D1(j);
                if (photoViewer.g2 == 1) {
                    long j2 = s11Var.a;
                    photoViewer.h8 = j2;
                    if (photoViewer.g8 != j2) {
                        photoViewer.g8 = -1L;
                    }
                }
                s11Var.c = null;
                break;
            case 3:
                PhotoViewer photoViewer2 = (PhotoViewer) ((fm3) obj).b;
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
            case 4:
                yx1 yx1Var = ((rs8) obj).V2.n4;
                if (yx1Var != null && (lu1Var = yx1Var.e0) != null) {
                    lu1Var.u1();
                    break;
                }
                break;
            case 5:
                PhotoViewer photoViewer3 = (PhotoViewer) ((fh8) ((o58) obj).b).c;
                photoViewer3.K2 = false;
                m2d m2dVar = photoViewer3.J2;
                if (m2dVar != null) {
                    m2dVar.g0();
                }
                photoViewer3.L2 = null;
                break;
            case 6:
                PhotoViewer photoViewer4 = ((rr8) obj).a;
                photoViewer4.K2 = false;
                m2d m2dVar2 = photoViewer4.J2;
                if (m2dVar2 != null) {
                    m2dVar2.g0();
                }
                photoViewer4.L2 = null;
                break;
            case 7:
                PhotoViewer photoViewer5 = ((v) ((o58) obj).b).r;
                photoViewer5.u7.e();
                Runnable runnable = photoViewer5.r4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.r4 = null;
                }
                photoViewer5.I1(true);
                break;
            case 8:
                PhotoViewer photoViewer6 = ((us8) obj).b;
                Runnable runnable2 = photoViewer6.r4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.r4 = null;
                    break;
                }
                break;
            case 9:
                ((tt8) obj).y.e(true);
                break;
            case 10:
                ((xt8) obj).d = true;
                break;
            case 11:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.R0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = j19.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = zVar.a;
                int i = E + (!photoViewer7.s ? cn.m : 0);
                if (i != layoutParams.topMargin) {
                    layoutParams.topMargin = i;
                    photoViewer7.R0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.S0.getLayoutParams();
                int E2 = j19.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = zVar.a;
                int i2 = E2 + (photoViewer8.s ? 0 : cn.m);
                if (layoutParams2.topMargin != i2) {
                    layoutParams2.topMargin = i2;
                    photoViewer8.S0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            case 12:
                ((ju8) obj).h = null;
                break;
            case 13:
                ju8 ju8Var = (ju8) ((ct4) obj).c;
                ju8Var.d.p0(ju8Var.e, false);
                break;
            case 14:
                lt8 lt8Var = (lt8) obj;
                if (lt8Var.y) {
                    lt8Var.h("pollPosition();");
                }
                if (lt8Var.K) {
                    cn.h3(lt8Var.P, 500L);
                    break;
                }
                break;
            case 15:
                zh3 zh3Var = (zh3) obj;
                ArrayList arrayList = (ArrayList) zh3Var.c;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    lv8 lv8Var = (lv8) arrayList.get(i3);
                    su4 su4Var = lv8Var.e;
                    if (su4Var != null && lv8Var.c == 1 && su4Var.i && !su4Var.O) {
                        if ((!su4Var.d && su4Var.b.y() && Settings.canDrawOverlays(su4Var.c)) != su4Var.h) {
                            su4Var.m();
                            su4Var.a();
                        }
                    }
                }
                zh3Var.d();
                break;
            case 16:
                ((iv8) obj).h0();
                break;
            case 17:
                lv8 lv8Var2 = (lv8) obj;
                if (lv8Var2.c == 1) {
                    lv8Var2.a.n0();
                    break;
                }
                break;
            case 18:
                ((yw8) obj).u--;
                break;
            case 19:
                ((qx8) obj).f();
                break;
            case 20:
                cn.I3(((yx8) obj).a);
                break;
            case 21:
                ((z19) ((w19) obj).c).z0();
                break;
            case 22:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new iq5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (x0) null));
                break;
            case 23:
                h39 h39Var = (h39) obj;
                int size = 1073741823 - (1073741823 % h39Var.i3.size());
                di6 di6Var = h39Var.j3;
                h39Var.w3 = size;
                di6Var.g1(size, (h39Var.getMeasuredHeight() - h39Var.getChildAt(0).getMeasuredHeight()) >> 1);
                h39Var.H1(null, false);
                break;
            case 24:
                v59 v59Var = (v59) obj;
                pg6 pg6Var = v59Var.f;
                if (v59Var.b == 0) {
                    v59Var.c = true;
                    pg6Var.e(dg6.ON_PAUSE);
                }
                if (v59Var.a == 0 && v59Var.c) {
                    pg6Var.e(dg6.ON_STOP);
                    v59Var.d = true;
                    break;
                }
                break;
            case 25:
                RectF rectF = ProfileActivity.o7;
                ((e79) obj).a(0);
                break;
            case 26:
                f79 f79Var = (f79) obj;
                f79Var.Z0(f79Var.getTabProgress());
                break;
            case 27:
                i79 i79Var = (i79) obj;
                i79Var.G.getNotificationCenter().j(i79Var.F);
                break;
            case 28:
                ProfileActivity profileActivity = (ProfileActivity) ((wga) obj).c;
                if (profileActivity.C5 != 1.0f) {
                    r79 r79Var = profileActivity.r0;
                    while (r79Var.H0.k(r1) != r79Var.getRealCount() - 1) {
                        r1++;
                    }
                    r79Var.x(r1, true);
                    break;
                }
                break;
            default:
                ProfileActivity profileActivity2 = ((k89) obj).b;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity2.getMessagesController().w5(profileActivity2.h1, 0, true, new it2(profileActivity2, true, b2));
                break;
        }
    }
}
