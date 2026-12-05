// default package

import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l79(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ca  */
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
                ((jv0) obj).a(Boolean.FALSE);
                break;
            case 1:
                rt7.f(((u79) obj).a).k(rt7.H1, new Object[0]);
                break;
            case 2:
                ((RLottieNative) obj).d();
                break;
            case 3:
                za9 za9Var = (za9) obj;
                za9Var.y0 = null;
                za9Var.g();
                ya9 ya9Var = za9Var.h0;
                if (ya9Var != null) {
                    ya9Var.s();
                    break;
                }
                break;
            case 4:
                ((wa9) obj).I.a.setVisibility(4);
                break;
            case 5:
                ((ic9) obj).c.g3.O(true);
                break;
            case 6:
                ((hc9) obj).a();
                break;
            case 7:
                lc9 lc9Var = (lc9) ((bz0) obj).q;
                lc9Var.R = System.currentTimeMillis();
                lc9Var.S = 0L;
                lc9Var.s0 = true;
                ((bib) lc9Var.a).a.K0.a(0L, true);
                lc9Var.invalidate();
                break;
            case 8:
                ((jy1) obj).a();
                break;
            case 9:
                oc9 oc9Var = (oc9) obj;
                bnc bncVar = oc9Var.n;
                if (bncVar != null) {
                    boolean c0 = bncVar.c0();
                    float S = oc9Var.n.S() / oc9Var.n.U();
                    float f = oc9Var.s;
                    if (S < f) {
                        oc9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > oc9Var.w || (oc9Var.d0 && !c0 && oc9Var.x && oc9Var.n.S() >= oc9Var.n.U() - 50)) {
                        oc9Var.setPlaying(false);
                        if (z) {
                            pl.f3(oc9Var.y, 16L);
                        }
                        if (oc9Var.d0) {
                            oc9Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (oc9Var.d0) {
                    }
                }
                oc9Var.invalidate();
                break;
            case 10:
                td9 td9Var = (td9) obj;
                td9Var.U1 = null;
                td9Var.T1 = null;
                fg0 fg0Var = td9Var.C1;
                if (fg0Var != null) {
                    Drawable current = fg0Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                fg0 fg0Var2 = td9Var.C1;
                if (fg0Var2 != null && fg0Var2.isStateful()) {
                    td9Var.C1.setState(StateSet.NOTHING);
                    break;
                }
                break;
            case 11:
                ((ch9) ((k97) obj).b).E.a.g();
                break;
            case 12:
                ((vj9) obj).d.a(Boolean.TRUE);
                break;
            case 13:
                pl.G3(((ml9) obj).V1.d);
                break;
            case 14:
                ((tl9) obj).invalidate();
                break;
            case 15:
                c5c c5cVar = (c5c) obj;
                c5cVar.c = null;
                c5cVar.d = null;
                c5cVar.e = null;
                c5cVar.f = null;
                c5cVar.c(null);
                break;
            case 16:
                ((kn9) obj).invalidateSelf();
                break;
            case 17:
                ((rn9) obj).c();
                break;
            case 18:
                nq9 nq9Var = (nq9) obj;
                vr9 vr9Var = nq9Var.e;
                if (vr9Var == null || !vr9Var.G()) {
                    nq9Var.w.k0();
                    break;
                }
                break;
            case 19:
                View view = ((tq9) obj).Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 20:
                View view2 = ((uq9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 21:
                fd2 fd2Var = ((vr9) obj).F;
                if (fd2Var != null) {
                    fd2Var.h();
                    break;
                }
                break;
            case 22:
                ur9 ur9Var = (ur9) obj;
                ur9Var.K = null;
                if (ur9Var.R == null) {
                    if (ur9Var.N != null) {
                        ur9Var.L = true;
                        View view3 = ur9Var.T;
                        if (view3 != null) {
                            try {
                                view3.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                        }
                        ur9Var.g(ur9Var.N, true);
                        va6 va6Var = ur9Var.J;
                        if (va6Var != null) {
                            va6Var.e(true);
                            break;
                        }
                    }
                } else {
                    ur9Var.L = true;
                    View view4 = ur9Var.T;
                    if (view4 != null) {
                        try {
                            view4.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    uq9 uq9Var = ur9Var.R;
                    vr9 vr9Var2 = ur9Var.a;
                    ld2 ld2Var = vr9Var2.E;
                    fd2 fd2Var2 = vr9Var2.F;
                    uq9Var.getClass();
                    if (ld2Var != null && fd2Var2 != null) {
                        fd2Var2.l0(ld2Var, uq9Var.b);
                        break;
                    }
                }
                break;
            case 23:
                ct9 ct9Var = (ct9) obj;
                if (ct9Var.h0 && ct9Var.l0() != ct9Var.l0) {
                    ct9Var.r0("on screen, settled after start", true);
                    break;
                }
                break;
            case 24:
                ((jk3) obj).invalidate();
                break;
            case 25:
                xc1 xc1Var = (xc1) obj;
                if (xc1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) xc1Var.getParent()).removeView(xc1Var);
                    break;
                }
                break;
            case 26:
                r rVar = (r) ((yi4) obj).b;
                rVar.s0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                ef4.b(sb.toString());
                rVar.n(true);
                rVar.q();
                break;
            case 27:
                ((rw9) obj).a.C(false);
                break;
            case 28:
                uw9 uw9Var = ((tw9) obj).a;
                if (!uw9Var.w && uw9Var.V != null) {
                    ef4.b("[LivePlayer] stream asks to rejoin");
                    uw9Var.X = true;
                    uw9Var.n();
                    break;
                }
                break;
            default:
                cx9 cx9Var = ((zw9) obj).a;
                if (!cx9Var.w && cx9Var.O != null) {
                    ef4.b("[LivePlayer] stream asks to rejoin");
                    cx9Var.K();
                    break;
                }
                break;
        }
    }
}
