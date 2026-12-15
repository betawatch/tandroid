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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hl8(Object obj, byte b) {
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
                PhotoViewer photoViewer = ((ok8) obj).b;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer.o4 = null;
                    break;
                }
                break;
            case 1:
                ((pl8) obj).y.e(true);
                break;
            case 2:
                ((tl8) obj).d = true;
                break;
            case 3:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = dt8.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer2 = zVar.a;
                int i = E + (!photoViewer2.s ? bm.m : 0);
                if (i != layoutParams.topMargin) {
                    layoutParams.topMargin = i;
                    photoViewer2.O0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.P0.getLayoutParams();
                int E2 = dt8.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer3 = zVar.a;
                int i2 = E2 + (photoViewer3.s ? 0 : bm.m);
                if (layoutParams2.topMargin != i2) {
                    layoutParams2.topMargin = i2;
                    photoViewer3.P0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            case 4:
                ((fm8) obj).h = null;
                break;
            case 5:
                fm8 fm8Var = (fm8) ((yt4) obj).c;
                fm8Var.d.p0(fm8Var.e, false);
                break;
            case 6:
                gl8 gl8Var = (gl8) obj;
                if (gl8Var.y) {
                    gl8Var.h("pollPosition();");
                }
                if (gl8Var.H) {
                    bm.g3(gl8Var.M, 500L);
                    break;
                }
                break;
            case 7:
                bf3 bf3Var = (bf3) obj;
                ArrayList arrayList = (ArrayList) bf3Var.c;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    hn8 hn8Var = (hn8) arrayList.get(i3);
                    up4 up4Var = hn8Var.e;
                    if (up4Var != null && hn8Var.c == 1 && up4Var.h && !up4Var.N) {
                        if ((!up4Var.d && up4Var.b.S() && Settings.canDrawOverlays(up4Var.c)) != up4Var.g) {
                            up4Var.m();
                            up4Var.a();
                        }
                    }
                }
                bf3Var.d();
                break;
            case 8:
                ((en8) obj).v1();
                break;
            case 9:
                hn8 hn8Var2 = (hn8) obj;
                if (hn8Var2.c == 1) {
                    hn8Var2.a.O1();
                    break;
                }
                break;
            case 10:
                ((so8) obj).m--;
                break;
            case 11:
                ((kp8) obj).f();
                break;
            case 12:
                bm.H3(((sp8) obj).a);
                break;
            case 13:
                hb9 hb9Var = ((jt8) obj).G;
                hb9Var.getAnimatedDrawable().J(0, true, false);
                hb9Var.d();
                break;
            case 14:
                ((st8) ((pt8) obj).c).y0();
                break;
            case 15:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new hk5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                break;
            case 16:
                av8 av8Var = (av8) obj;
                int size = 1073741823 - (1073741823 % av8Var.g3.size());
                ob6 ob6Var = av8Var.h3;
                av8Var.u3 = size;
                ob6Var.g1(size, (av8Var.getMeasuredHeight() - av8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                av8Var.G1(null, false);
                break;
            case 17:
                ((mlb) obj).r();
                break;
            case 18:
                mx8 mx8Var = (mx8) obj;
                aa6 aa6Var = mx8Var.f;
                if (mx8Var.b == 0) {
                    mx8Var.c = true;
                    aa6Var.e(o96.ON_PAUSE);
                }
                if (mx8Var.a == 0 && mx8Var.c) {
                    aa6Var.e(o96.ON_STOP);
                    mx8Var.d = true;
                    break;
                }
                break;
            case 19:
                RectF rectF = ProfileActivity.s7;
                ((yx8) obj).a(0);
                break;
            case 20:
                xy8 xy8Var = (xy8) obj;
                xy8Var.X0(xy8Var.getTabProgress());
                break;
            case 21:
                az8 az8Var = (az8) obj;
                az8Var.G.getNotificationCenter().j(az8Var.F);
                break;
            case 22:
                ProfileActivity profileActivity = (ProfileActivity) ((n7a) obj).c;
                if (profileActivity.t5 != 1.0f) {
                    jz8 jz8Var = profileActivity.o0;
                    while (jz8Var.E0.k(r2) != jz8Var.getRealCount() - 1) {
                        r2++;
                    }
                    jz8Var.x(r2, true);
                    break;
                }
                break;
            case 23:
                ProfileActivity profileActivity2 = ((g09) obj).b;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity2.getMessagesController().s5(profileActivity2.e1, 0, true, new zq2(profileActivity2, true, b2));
                break;
            case 24:
                ((c19) obj).c();
                break;
            case 25:
                ((t19) obj).a();
                break;
            case 26:
                q19 q19Var = (q19) obj;
                q19Var.f.add(q19Var.c);
                q19Var.a();
                break;
            case 27:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                break;
            case 28:
                ((g49) obj).invalidate();
                break;
            default:
                h49 h49Var = (h49) obj;
                if (h49Var.getParent() instanceof eg9) {
                    ((eg9) h49Var.getParent()).getOnItemClickListener().c(RecyclerView.T(h49Var), h49Var);
                    break;
                } else {
                    h49Var.callOnClick();
                    break;
                }
        }
    }
}
