// default package

import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.r;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.webrtc.ScreenCapturerAndroid;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n99(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0205  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((p99) obj).I.a.setVisibility(4);
                break;
            case 1:
                ((bb9) obj).c.g3.O(true);
                break;
            case 2:
                ((ab9) obj).a();
                break;
            case 3:
                eb9 eb9Var = (eb9) ((bz0) obj).q;
                eb9Var.R = System.currentTimeMillis();
                eb9Var.S = 0L;
                eb9Var.s0 = true;
                ((ogb) eb9Var.a).a.K0.a(0L, true);
                eb9Var.invalidate();
                break;
            case 4:
                ((ky1) obj).a();
                break;
            case 5:
                gb9 gb9Var = (gb9) obj;
                mlc mlcVar = gb9Var.n;
                if (mlcVar != null) {
                    boolean c0 = mlcVar.c0();
                    float S = gb9Var.n.S() / gb9Var.n.U();
                    float f = gb9Var.s;
                    if (S < f) {
                        gb9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > gb9Var.w || (gb9Var.d0 && !c0 && gb9Var.x && gb9Var.n.S() >= gb9Var.n.U() - 50)) {
                        gb9Var.setPlaying(false);
                        if (z) {
                            pl.f3(gb9Var.y, 16L);
                        }
                        if (gb9Var.d0) {
                            gb9Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (gb9Var.d0) {
                    }
                }
                gb9Var.invalidate();
                break;
            case 6:
                mc9 mc9Var = (mc9) obj;
                mc9Var.U1 = null;
                mc9Var.T1 = null;
                fg0 fg0Var = mc9Var.C1;
                if (fg0Var != null) {
                    Drawable current = fg0Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                fg0 fg0Var2 = mc9Var.C1;
                if (fg0Var2 != null && fg0Var2.isStateful()) {
                    mc9Var.C1.setState(StateSet.NOTHING);
                    break;
                }
                break;
            case 7:
                ((xf9) ((a97) obj).b).E.a.g();
                break;
            case 8:
                ((pi9) obj).d.a(Boolean.TRUE);
                break;
            case 9:
                pl.G3(((gk9) obj).V1.d);
                break;
            case 10:
                ((nk9) obj).invalidate();
                break;
            case 11:
                o3c o3cVar = (o3c) obj;
                o3cVar.c = null;
                o3cVar.d = null;
                o3cVar.e = null;
                o3cVar.f = null;
                o3cVar.c(null);
                break;
            case 12:
                ((em9) obj).invalidateSelf();
                break;
            case 13:
                ((lm9) obj).c();
                break;
            case 14:
                jp9 jp9Var = (jp9) obj;
                rq9 rq9Var = jp9Var.e;
                if (rq9Var == null || !rq9Var.G()) {
                    jp9Var.w.k0();
                    break;
                }
                break;
            case 15:
                View view = ((pp9) obj).Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 16:
                View view2 = ((qp9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 17:
                gd2 gd2Var = ((rq9) obj).F;
                if (gd2Var != null) {
                    gd2Var.h();
                    break;
                }
                break;
            case 18:
                qq9 qq9Var = (qq9) obj;
                qq9Var.K = null;
                if (qq9Var.R == null) {
                    if (qq9Var.N != null) {
                        qq9Var.L = true;
                        View view3 = qq9Var.T;
                        if (view3 != null) {
                            try {
                                view3.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                        }
                        qq9Var.g(qq9Var.N, true);
                        la6 la6Var = qq9Var.J;
                        if (la6Var != null) {
                            la6Var.e(true);
                            break;
                        }
                    }
                } else {
                    qq9Var.L = true;
                    View view4 = qq9Var.T;
                    if (view4 != null) {
                        try {
                            view4.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    qp9 qp9Var = qq9Var.R;
                    rq9 rq9Var2 = qq9Var.a;
                    md2 md2Var = rq9Var2.E;
                    gd2 gd2Var2 = rq9Var2.F;
                    qp9Var.getClass();
                    if (md2Var != null && gd2Var2 != null) {
                        gd2Var2.l0(md2Var, qp9Var.b);
                        break;
                    }
                }
                break;
            case 19:
                xr9 xr9Var = (xr9) obj;
                if (xr9Var.h0 && xr9Var.l0() != xr9Var.l0) {
                    xr9Var.r0("on screen, settled after start", true);
                    break;
                }
                break;
            case 20:
                ((kk3) obj).invalidate();
                break;
            case 21:
                xc1 xc1Var = (xc1) obj;
                if (xc1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) xc1Var.getParent()).removeView(xc1Var);
                    break;
                }
                break;
            case 22:
                r rVar = (r) ((do4) obj).b;
                rVar.s0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                ve4.b(sb.toString());
                rVar.n(true);
                rVar.q();
                break;
            case 23:
                ((kv9) obj).a.C(false);
                break;
            case 24:
                nv9 nv9Var = ((mv9) obj).a;
                if (!nv9Var.w && nv9Var.V != null) {
                    ve4.b("[LivePlayer] stream asks to rejoin");
                    nv9Var.X = true;
                    nv9Var.n();
                    break;
                }
                break;
            case 25:
                uv9 uv9Var = ((sv9) obj).a;
                if (!uv9Var.w && uv9Var.O != null) {
                    ve4.b("[LivePlayer] stream asks to rejoin");
                    uv9Var.K();
                    break;
                }
                break;
            case 26:
                ae6 ae6Var = ((tv9) obj).a.Y;
                if (ae6Var != null) {
                    ae6Var.run();
                    break;
                }
                break;
            case 27:
                tw9 tw9Var = ((qw9) obj).h;
                sj8 sj8Var = tw9Var.a;
                if (sj8Var != null) {
                    sj8Var.e();
                }
                sw9 sw9Var = tw9Var.f;
                if (sw9Var != null) {
                    sw9Var.a();
                    break;
                }
                break;
            case 28:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.e0();
                break;
            default:
                ((ScreenCapturerAndroid) obj).updateVirtualDisplay();
                break;
        }
    }
}
