// default package

import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class u79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u79(Object obj, byte b) {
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
                ((ov0) obj).a(Boolean.FALSE);
                break;
            case 1:
                yt7.f(((d89) obj).a).k(yt7.H1, new Object[0]);
                break;
            case 2:
                ((RLottieNative) obj).d();
                break;
            case 3:
                ib9 ib9Var = (ib9) obj;
                ib9Var.y0 = null;
                ib9Var.g();
                hb9 hb9Var = ib9Var.h0;
                if (hb9Var != null) {
                    hb9Var.z();
                    break;
                }
                break;
            case 4:
                ((fb9) obj).I.a.setVisibility(4);
                break;
            case 5:
                ((rc9) obj).c.h3.O(true);
                break;
            case 6:
                ((qc9) obj).a();
                break;
            case 7:
                uc9 uc9Var = (uc9) ((gz0) obj).q;
                uc9Var.R = System.currentTimeMillis();
                uc9Var.S = 0L;
                uc9Var.s0 = true;
                ((kib) uc9Var.a).a.K0.a(0L, true);
                uc9Var.invalidate();
                break;
            case 8:
                ((oy1) obj).a();
                break;
            case 9:
                wc9 wc9Var = (wc9) obj;
                inc incVar = wc9Var.n;
                if (incVar != null) {
                    boolean c0 = incVar.c0();
                    float S = wc9Var.n.S() / wc9Var.n.U();
                    float f = wc9Var.s;
                    if (S < f) {
                        wc9Var.n.p0((long) (f * r1.U()), false);
                    } else if (S > wc9Var.w || (wc9Var.d0 && !c0 && wc9Var.x && wc9Var.n.S() >= wc9Var.n.U() - 50)) {
                        wc9Var.setPlaying(false);
                        if (z) {
                            ul.f3(wc9Var.y, 16L);
                        }
                        if (wc9Var.d0) {
                            wc9Var.i(true);
                        }
                    }
                    z = c0;
                    if (z) {
                    }
                    if (wc9Var.d0) {
                    }
                }
                wc9Var.invalidate();
                break;
            case 10:
                ce9 ce9Var = (ce9) obj;
                ce9Var.U1 = null;
                ce9Var.T1 = null;
                kg0 kg0Var = ce9Var.C1;
                if (kg0Var != null) {
                    Drawable current = kg0Var.getCurrent();
                    if (current instanceof TransitionDrawable) {
                        ((TransitionDrawable) current).resetTransition();
                    }
                }
                kg0 kg0Var2 = ce9Var.C1;
                if (kg0Var2 != null && kg0Var2.isStateful()) {
                    ce9Var.C1.setState(StateSet.NOTHING);
                    break;
                }
                break;
            case 11:
                ((nh9) ((q97) obj).b).E.a.m();
                break;
            case 12:
                ((gk9) obj).d.a(Boolean.TRUE);
                break;
            case 13:
                ul.G3(((xl9) obj).V1.d);
                break;
            case 14:
                ((em9) obj).invalidate();
                break;
            case 15:
                j5c j5cVar = (j5c) obj;
                j5cVar.c = null;
                j5cVar.d = null;
                j5cVar.e = null;
                j5cVar.f = null;
                j5cVar.c(null);
                break;
            case 16:
                ((vn9) obj).invalidateSelf();
                break;
            case 17:
                ((co9) obj).c();
                break;
            case 18:
                yq9 yq9Var = (yq9) obj;
                gs9 gs9Var = yq9Var.e;
                if (gs9Var == null || !gs9Var.G()) {
                    yq9Var.w.k0();
                    break;
                }
                break;
            case 19:
                View view = ((er9) obj).Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 20:
                View view2 = ((fr9) obj).h;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 21:
                kd2 kd2Var = ((gs9) obj).F;
                if (kd2Var != null) {
                    kd2Var.g();
                    break;
                }
                break;
            case 22:
                fs9 fs9Var = (fs9) obj;
                fs9Var.K = null;
                if (fs9Var.R == null) {
                    if (fs9Var.N != null) {
                        fs9Var.L = true;
                        View view3 = fs9Var.T;
                        if (view3 != null) {
                            try {
                                view3.performHapticFeedback(0);
                            } catch (Exception unused) {
                            }
                        }
                        fs9Var.g(fs9Var.N, true);
                        ab6 ab6Var = fs9Var.J;
                        if (ab6Var != null) {
                            ab6Var.e(true);
                            break;
                        }
                    }
                } else {
                    fs9Var.L = true;
                    View view4 = fs9Var.T;
                    if (view4 != null) {
                        try {
                            view4.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                    }
                    fr9 fr9Var = fs9Var.R;
                    gs9 gs9Var2 = fs9Var.a;
                    qd2 qd2Var = gs9Var2.E;
                    kd2 kd2Var2 = gs9Var2.F;
                    fr9Var.getClass();
                    if (qd2Var != null && kd2Var2 != null) {
                        kd2Var2.k0(qd2Var, fr9Var.b);
                        break;
                    }
                }
                break;
            case 23:
                nt9 nt9Var = (nt9) obj;
                if (nt9Var.h0 && nt9Var.l0() != nt9Var.l0) {
                    nt9Var.r0("on screen, settled after start", true);
                    break;
                }
                break;
            case 24:
                ((pk3) obj).invalidate();
                break;
            case 25:
                cd1 cd1Var = (cd1) obj;
                if (cd1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) cd1Var.getParent()).removeView(cd1Var);
                    break;
                }
                break;
            case 26:
                r rVar = (r) ((kt4) obj).b;
                rVar.s0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                if4.b(sb.toString());
                rVar.n(true);
                rVar.q();
                break;
            case 27:
                ((cx9) obj).a.C(false);
                break;
            case 28:
                fx9 fx9Var = ((ex9) obj).a;
                if (!fx9Var.w && fx9Var.V != null) {
                    if4.b("[LivePlayer] stream asks to rejoin");
                    fx9Var.X = true;
                    fx9Var.n();
                    break;
                }
                break;
            default:
                nx9 nx9Var = ((kx9) obj).a;
                if (!nx9Var.w && nx9Var.O != null) {
                    if4.b("[LivePlayer] stream asks to rejoin");
                    nx9Var.K();
                    break;
                }
                break;
        }
    }
}
