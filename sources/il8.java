// default package

import android.graphics.RectF;
import android.provider.Settings;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.b0;
import org.telegram.ui.v;
import org.telegram.ui.z;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class il8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ il8(Object obj, byte b) {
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
                PhotoViewer photoViewer = ((v) ((e48) obj).b).r;
                photoViewer.r7.e();
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer.o4 = null;
                }
                photoViewer.H1(true);
                break;
            case 1:
                PhotoViewer photoViewer2 = ((qk8) obj).b;
                Runnable runnable2 = photoViewer2.o4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer2.o4 = null;
                    break;
                }
                break;
            case 2:
                ((rl8) obj).y.e(true);
                break;
            case 3:
                ((vl8) obj).d = true;
                break;
            case 4:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = ft8.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer3 = zVar.a;
                int i = E + (!photoViewer3.s ? bm.m : 0);
                if (i != layoutParams.topMargin) {
                    layoutParams.topMargin = i;
                    photoViewer3.O0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.P0.getLayoutParams();
                int E2 = ft8.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer4 = zVar.a;
                int i2 = E2 + (photoViewer4.s ? 0 : bm.m);
                if (layoutParams2.topMargin != i2) {
                    layoutParams2.topMargin = i2;
                    photoViewer4.P0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            case 5:
                ((hm8) obj).h = null;
                break;
            case 6:
                hm8 hm8Var = (hm8) ((yt4) obj).c;
                hm8Var.d.p0(hm8Var.e, false);
                break;
            case 7:
                jl8 jl8Var = (jl8) obj;
                if (jl8Var.y) {
                    jl8Var.h("pollPosition();");
                }
                if (jl8Var.H) {
                    bm.g3(jl8Var.M, 500L);
                    break;
                }
                break;
            case 8:
                bf3 bf3Var = (bf3) obj;
                ArrayList arrayList = (ArrayList) bf3Var.c;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    jn8 jn8Var = (jn8) arrayList.get(i3);
                    up4 up4Var = jn8Var.e;
                    if (up4Var != null && jn8Var.c == 1 && up4Var.h && !up4Var.N) {
                        if ((!up4Var.d && up4Var.b.S() && Settings.canDrawOverlays(up4Var.c)) != up4Var.g) {
                            up4Var.m();
                            up4Var.a();
                        }
                    }
                }
                bf3Var.d();
                break;
            case 9:
                ((gn8) obj).v1();
                break;
            case 10:
                jn8 jn8Var2 = (jn8) obj;
                if (jn8Var2.c == 1) {
                    jn8Var2.a.O1();
                    break;
                }
                break;
            case 11:
                ((uo8) obj).m--;
                break;
            case 12:
                ((mp8) obj).f();
                break;
            case 13:
                bm.H3(((up8) obj).a);
                break;
            case 14:
                jb9 jb9Var = ((lt8) obj).G;
                jb9Var.getAnimatedDrawable().J(0, true, false);
                jb9Var.d();
                break;
            case 15:
                ((ut8) ((rt8) obj).c).y0();
                break;
            case 16:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new jk5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                break;
            case 17:
                cv8 cv8Var = (cv8) obj;
                int size = 1073741823 - (1073741823 % cv8Var.g3.size());
                qb6 qb6Var = cv8Var.h3;
                cv8Var.u3 = size;
                qb6Var.g1(size, (cv8Var.getMeasuredHeight() - cv8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                cv8Var.G1(null, false);
                break;
            case 18:
                ((olb) obj).r();
                break;
            case 19:
                ox8 ox8Var = (ox8) obj;
                ca6 ca6Var = ox8Var.f;
                if (ox8Var.b == 0) {
                    ox8Var.c = true;
                    ca6Var.e(q96.ON_PAUSE);
                }
                if (ox8Var.a == 0 && ox8Var.c) {
                    ca6Var.e(q96.ON_STOP);
                    ox8Var.d = true;
                    break;
                }
                break;
            case 20:
                RectF rectF = ProfileActivity.s7;
                ((ay8) obj).a(0);
                break;
            case 21:
                zy8 zy8Var = (zy8) obj;
                zy8Var.X0(zy8Var.getTabProgress());
                break;
            case 22:
                cz8 cz8Var = (cz8) obj;
                cz8Var.G.getNotificationCenter().j(cz8Var.F);
                break;
            case 23:
                ProfileActivity profileActivity = (ProfileActivity) ((p7a) obj).c;
                if (profileActivity.t5 != 1.0f) {
                    lz8 lz8Var = profileActivity.o0;
                    while (lz8Var.E0.k(r2) != lz8Var.getRealCount() - 1) {
                        r2++;
                    }
                    lz8Var.x(r2, true);
                    break;
                }
                break;
            case 24:
                ProfileActivity profileActivity2 = ((i09) obj).b;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity2.getMessagesController().s5(profileActivity2.e1, 0, true, new zq2(profileActivity2, true, b2));
                break;
            case 25:
                ((e19) obj).c();
                break;
            case 26:
                ((v19) obj).a();
                break;
            case 27:
                s19 s19Var = (s19) obj;
                s19Var.f.add(s19Var.c);
                s19Var.a();
                break;
            case 28:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                break;
            default:
                ((i49) obj).invalidate();
                break;
        }
    }
}
