// default package

import android.graphics.RectF;
import android.provider.Settings;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.b0;
import org.telegram.ui.z;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dl8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = ((kk8) obj).b;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer.o4 = null;
                    break;
                }
                break;
            case 1:
                ((ll8) obj).y.e(true);
                break;
            case 2:
                ((pl8) obj).d = true;
                break;
            case 3:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = zs8.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer2 = zVar.a;
                int i = E + (!photoViewer2.s ? bm.m : 0);
                if (i != layoutParams.topMargin) {
                    layoutParams.topMargin = i;
                    photoViewer2.O0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.P0.getLayoutParams();
                int E2 = zs8.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer3 = zVar.a;
                int i2 = E2 + (photoViewer3.s ? 0 : bm.m);
                if (layoutParams2.topMargin != i2) {
                    layoutParams2.topMargin = i2;
                    photoViewer3.P0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            case 4:
                ((bm8) obj).h = null;
                break;
            case 5:
                bm8 bm8Var = (bm8) ((vt4) obj).c;
                bm8Var.d.p0(bm8Var.e, false);
                break;
            case 6:
                cl8 cl8Var = (cl8) obj;
                if (cl8Var.y) {
                    cl8Var.h("pollPosition();");
                }
                if (cl8Var.H) {
                    bm.g3(cl8Var.M, 500L);
                    break;
                }
                break;
            case 7:
                bf3 bf3Var = (bf3) obj;
                ArrayList arrayList = (ArrayList) bf3Var.c;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    dn8 dn8Var = (dn8) arrayList.get(i3);
                    rp4 rp4Var = dn8Var.e;
                    if (rp4Var != null && dn8Var.c == 1 && rp4Var.h && !rp4Var.N) {
                        if ((!rp4Var.d && rp4Var.b.S() && Settings.canDrawOverlays(rp4Var.c)) != rp4Var.g) {
                            rp4Var.m();
                            rp4Var.a();
                        }
                    }
                }
                bf3Var.d();
                break;
            case 8:
                ((an8) obj).v1();
                break;
            case 9:
                dn8 dn8Var2 = (dn8) obj;
                if (dn8Var2.c == 1) {
                    dn8Var2.a.O1();
                    break;
                }
                break;
            case 10:
                ((oo8) obj).m--;
                break;
            case 11:
                ((gp8) obj).f();
                break;
            case 12:
                bm.H3(((op8) obj).a);
                break;
            case 13:
                db9 db9Var = ((ft8) obj).G;
                db9Var.getAnimatedDrawable().J(0, true, false);
                db9Var.d();
                break;
            case 14:
                ((ot8) ((lt8) obj).c).y0();
                break;
            case 15:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new ek5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                break;
            case 16:
                wu8 wu8Var = (wu8) obj;
                int size = 1073741823 - (1073741823 % wu8Var.g3.size());
                lb6 lb6Var = wu8Var.h3;
                wu8Var.u3 = size;
                lb6Var.g1(size, (wu8Var.getMeasuredHeight() - wu8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                wu8Var.G1(null, false);
                break;
            case 17:
                ((clb) obj).r();
                break;
            case 18:
                ix8 ix8Var = (ix8) obj;
                x96 x96Var = ix8Var.f;
                if (ix8Var.b == 0) {
                    ix8Var.c = true;
                    x96Var.e(l96.ON_PAUSE);
                }
                if (ix8Var.a == 0 && ix8Var.c) {
                    x96Var.e(l96.ON_STOP);
                    ix8Var.d = true;
                    break;
                }
                break;
            case 19:
                RectF rectF = ProfileActivity.s7;
                ((ux8) obj).a(0);
                break;
            case 20:
                sy8 sy8Var = (sy8) obj;
                sy8Var.X0(sy8Var.getTabProgress());
                break;
            case 21:
                vy8 vy8Var = (vy8) obj;
                vy8Var.G.getNotificationCenter().j(vy8Var.F);
                break;
            case 22:
                ProfileActivity profileActivity = (ProfileActivity) ((j7a) obj).c;
                if (profileActivity.t5 != 1.0f) {
                    ez8 ez8Var = profileActivity.o0;
                    while (ez8Var.E0.k(r2) != ez8Var.getRealCount() - 1) {
                        r2++;
                    }
                    ez8Var.x(r2, true);
                    break;
                }
                break;
            case 23:
                ProfileActivity profileActivity2 = ((a09) obj).b;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity2.getMessagesController().s5(profileActivity2.e1, 0, true, new zq2(profileActivity2, true, b2));
                break;
            case 24:
                ((y09) obj).c();
                break;
            case 25:
                ((p19) obj).a();
                break;
            case 26:
                m19 m19Var = (m19) obj;
                m19Var.f.add(m19Var.c);
                m19Var.a();
                break;
            case 27:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                break;
            case 28:
                ((c49) obj).invalidate();
                break;
            default:
                d49 d49Var = (d49) obj;
                if (d49Var.getParent() instanceof ag9) {
                    ((ag9) d49Var.getParent()).getOnItemClickListener().c(RecyclerView.T(d49Var), d49Var);
                    break;
                } else {
                    d49Var.callOnClick();
                    break;
                }
        }
    }
}
