// default package

import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.r;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.webrtc.ScreenCapturerAndroid;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ua9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0219  */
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
                ((bb9) obj).c.g3.O(true);
                break;
            case 1:
                ((ab9) obj).a();
                break;
            case 2:
                eb9 eb9Var = (eb9) ((az0) obj).q;
                eb9Var.R = System.currentTimeMillis();
                eb9Var.S = 0L;
                eb9Var.s0 = true;
                ((ogb) eb9Var.a).a.K0.a(0L, true);
                eb9Var.invalidate();
                break;
            case 3:
                ((jy1) obj).a();
                break;
            case 4:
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
                            ol.e3(gb9Var.y, 16L);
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
            case 5:
                mc9 mc9Var = (mc9) obj;
                mc9Var.U1 = null;
                mc9Var.T1 = null;
                eg0 eg0Var = mc9Var.C1;
                if (eg0Var != null) {
                    Drawable current = eg0Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                eg0 eg0Var2 = mc9Var.C1;
                if (eg0Var2 != null && eg0Var2.isStateful()) {
                    mc9Var.C1.setState(StateSet.NOTHING);
                    break;
                }
                break;
            case 6:
                ((xf9) ((z87) obj).b).E.a.g();
                break;
            case 7:
                ((pi9) obj).d.a(Boolean.TRUE);
                break;
            case 8:
                ol.F3(((gk9) obj).V1.d);
                break;
            case 9:
                ((nk9) obj).invalidate();
                break;
            case 10:
                o3c o3cVar = (o3c) obj;
                o3cVar.c = null;
                o3cVar.d = null;
                o3cVar.e = null;
                o3cVar.f = null;
                o3cVar.c(null);
                break;
            case 11:
                ((em9) obj).invalidateSelf();
                break;
            case 12:
                ((lm9) obj).c();
                break;
            case 13:
                jp9 jp9Var = (jp9) obj;
                rq9 rq9Var = jp9Var.e;
                if (rq9Var == null || !rq9Var.G()) {
                    jp9Var.w.k0();
                    break;
                }
                break;
            case 14:
                View view = ((pp9) obj).Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 15:
                View view2 = ((qp9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 16:
                fd2 fd2Var = ((rq9) obj).F;
                if (fd2Var != null) {
                    fd2Var.h();
                    break;
                }
                break;
            case 17:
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
                        ka6 ka6Var = qq9Var.J;
                        if (ka6Var != null) {
                            ka6Var.e(true);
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
                    ld2 ld2Var = rq9Var2.E;
                    fd2 fd2Var2 = rq9Var2.F;
                    qp9Var.getClass();
                    if (ld2Var != null && fd2Var2 != null) {
                        fd2Var2.l0(ld2Var, qp9Var.b);
                        break;
                    }
                }
                break;
            case 18:
                xr9 xr9Var = (xr9) obj;
                if (xr9Var.h0 && xr9Var.l0() != xr9Var.l0) {
                    xr9Var.r0("on screen, settled after start", true);
                    break;
                }
                break;
            case 19:
                ((jk3) obj).invalidate();
                break;
            case 20:
                wc1 wc1Var = (wc1) obj;
                if (wc1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) wc1Var.getParent()).removeView(wc1Var);
                    break;
                }
                break;
            case 21:
                r rVar = (r) ((co4) obj).b;
                rVar.s0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                ve4.b(sb.toString());
                rVar.n(true);
                rVar.q();
                break;
            case 22:
                ((kv9) obj).a.C(false);
                break;
            case 23:
                nv9 nv9Var = ((mv9) obj).a;
                if (!nv9Var.w && nv9Var.V != null) {
                    ve4.b("[LivePlayer] stream asks to rejoin");
                    nv9Var.X = true;
                    nv9Var.n();
                    break;
                }
                break;
            case 24:
                uv9 uv9Var = ((sv9) obj).a;
                if (!uv9Var.w && uv9Var.O != null) {
                    ve4.b("[LivePlayer] stream asks to rejoin");
                    uv9Var.K();
                    break;
                }
                break;
            case 25:
                zd6 zd6Var = ((tv9) obj).a.Y;
                if (zd6Var != null) {
                    zd6Var.run();
                    break;
                }
                break;
            case 26:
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
            case 27:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.e0();
                break;
            case 28:
                ((ScreenCapturerAndroid) obj).updateVirtualDisplay();
                break;
            default:
                rh5 rh5Var = (rh5) obj;
                rh5Var.dismiss();
                k11.u(rh5Var.getContext(), pf6.M0(2131746332, null));
                break;
        }
    }
}
