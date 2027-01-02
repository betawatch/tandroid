// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class g9b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v9b b;

    public /* synthetic */ g9b(v9b v9bVar, byte b) {
        this.a = b;
        this.b = v9bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        f98 x;
        r39 r39Var;
        byte b = this.a;
        v9b v9bVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                s9b s9bVar = v9bVar.w0;
                l9b l9bVar = v9bVar.w;
                if (l9bVar != null) {
                    l9bVar.a(true);
                }
                v9bVar.l();
                v9bVar.M0.e();
                ef9 ef9Var = v9bVar.x1;
                if (ef9Var != null) {
                    ef9Var.b();
                    pm.F2(v9bVar.x1);
                    v9bVar.x1 = null;
                }
                ImageReceiver imageReceiver = s9bVar.b;
                if (imageReceiver != null) {
                    imageReceiver.t0(true, true);
                    s9bVar.b = null;
                }
                ImageReceiver imageReceiver2 = s9bVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    s9bVar.c.t0(true, true);
                }
                if (s9bVar.d != null && (x = v9bVar.x()) != null && (r39Var = x.S0.d) != null) {
                    r39 r39Var2 = s9bVar.d;
                    r39Var2.getClass();
                    r39Var2.c = r39Var.c;
                    r39Var2.f = r39Var.f;
                    r39Var2.b = r39Var.b;
                    r39Var2.a = System.currentTimeMillis();
                    r39Var2.c();
                }
                x40 x40Var = v9bVar.J0;
                if (x40Var != null) {
                    x40Var.m();
                }
                SurfaceView surfaceView = v9bVar.G0;
                byte b3 = 4;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                v9bVar.M();
                try {
                    pm.h3(new x7b(this, b3));
                } catch (Exception unused) {
                }
                v9bVar.q0 = false;
                v9bVar.d = false;
                p88 p88Var = v9bVar.r1;
                if (p88Var != null) {
                    p88Var.run();
                    v9bVar.r1 = null;
                    break;
                }
                break;
            case 1:
                v9bVar.L = null;
                v9bVar.d0 = 0.0f;
                v9bVar.h0 = 0.0f;
                m9b m9bVar = v9bVar.r0;
                f98 currentPeerView = m9bVar != null ? m9bVar.getCurrentPeerView() : null;
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                s9b s9bVar2 = v9bVar.w0;
                v9bVar.Y = 1.0f;
                v9bVar.l();
                v9b.A1 = false;
                l9b l9bVar2 = v9bVar.w;
                if (l9bVar2 != null) {
                    l9bVar2.a(true);
                }
                k9b k9bVar = v9bVar.s;
                if (k9bVar != null) {
                    k9bVar.invalidate();
                }
                ImageReceiver imageReceiver3 = s9bVar2.b;
                if (imageReceiver3 != null && !v9bVar.d) {
                    imageReceiver3.t0(true, true);
                    s9bVar2.b = null;
                }
                ImageReceiver imageReceiver4 = s9bVar2.c;
                if (imageReceiver4 != null && !v9bVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    s9bVar2.c.t0(true, true);
                    s9bVar2.c = null;
                }
                f98 x2 = v9bVar.x();
                if (x2 != null) {
                    x2.W0(false);
                }
                gb6 gb6Var = v9bVar.E0;
                if (gb6Var != null) {
                    gb6Var.F((1.0f - v9bVar.Z) * v9bVar.Y);
                }
                if (v9bVar.z1) {
                    v9bVar.z1 = false;
                    v9bVar.n();
                    pm.i3(new p88(v9bVar, b2), 30L);
                } else if (!yda.S) {
                    if (v9bVar.x1 == null && v9bVar.w != null) {
                        ef9 ef9Var2 = new ef9(v9bVar.w.getContext(), v9bVar.s);
                        v9bVar.x1 = ef9Var2;
                        ef9Var2.setAlpha(0.0f);
                        v9bVar.w.addView(v9bVar.x1);
                    }
                    ef9 ef9Var3 = v9bVar.x1;
                    if (ef9Var3 != null) {
                        ef9Var3.setOnClickListener(new baa(this, (byte) 23));
                        v9bVar.x1.animate().alpha(1.0f).setDuration(150L).setListener(new o9b(this, b2)).start();
                    }
                    yda.H(true);
                }
                v9bVar.U();
                v9bVar.M0.e();
                break;
        }
    }
}
