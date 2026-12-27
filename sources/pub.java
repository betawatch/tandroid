// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class pub extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gvb b;

    public /* synthetic */ pub(gvb gvbVar, byte b) {
        this.a = b;
        this.b = gvbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        fm8 x;
        vi9 vi9Var;
        byte b = this.a;
        gvb gvbVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                dvb dvbVar = gvbVar.w0;
                vub vubVar = gvbVar.w;
                if (vubVar != null) {
                    vubVar.a(true);
                }
                gvbVar.l();
                gvbVar.M0.e();
                av9 av9Var = gvbVar.x1;
                if (av9Var != null) {
                    av9Var.b();
                    an.F2(gvbVar.x1);
                    gvbVar.x1 = null;
                }
                ImageReceiver imageReceiver = dvbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.u0(true, true);
                    dvbVar.b = null;
                }
                ImageReceiver imageReceiver2 = dvbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    dvbVar.c.u0(true, true);
                }
                if (dvbVar.d != null && (x = gvbVar.x()) != null && (vi9Var = x.S0.d) != null) {
                    vi9 vi9Var2 = dvbVar.d;
                    vi9Var2.getClass();
                    vi9Var2.c = vi9Var.c;
                    vi9Var2.f = vi9Var.f;
                    vi9Var2.b = vi9Var.b;
                    vi9Var2.a = System.currentTimeMillis();
                    vi9Var2.c();
                }
                s50 s50Var = gvbVar.J0;
                if (s50Var != null) {
                    s50Var.m();
                }
                SurfaceView surfaceView = gvbVar.G0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                gvbVar.M();
                try {
                    an.h3(new ptb(this, (byte) 3));
                } catch (Exception unused) {
                }
                gvbVar.q0 = false;
                gvbVar.d = false;
                pl8 pl8Var = gvbVar.r1;
                if (pl8Var != null) {
                    pl8Var.run();
                    gvbVar.r1 = null;
                    break;
                }
                break;
            case 1:
                gvbVar.L = null;
                gvbVar.d0 = 0.0f;
                gvbVar.h0 = 0.0f;
                wub wubVar = gvbVar.r0;
                fm8 currentPeerView = wubVar != null ? wubVar.getCurrentPeerView() : null;
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                dvb dvbVar2 = gvbVar.w0;
                gvbVar.Y = 1.0f;
                gvbVar.l();
                gvb.A1 = false;
                vub vubVar2 = gvbVar.w;
                if (vubVar2 != null) {
                    vubVar2.a(true);
                }
                uub uubVar = gvbVar.s;
                if (uubVar != null) {
                    uubVar.invalidate();
                }
                ImageReceiver imageReceiver3 = dvbVar2.b;
                if (imageReceiver3 != null && !gvbVar.d) {
                    imageReceiver3.u0(true, true);
                    dvbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = dvbVar2.c;
                if (imageReceiver4 != null && !gvbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    dvbVar2.c.u0(true, true);
                    dvbVar2.c = null;
                }
                fm8 x2 = gvbVar.x();
                if (x2 != null) {
                    x2.W0(false);
                }
                wm6 wm6Var = gvbVar.E0;
                if (wm6Var != null) {
                    wm6Var.F((1.0f - gvbVar.Z) * gvbVar.Y);
                }
                if (gvbVar.z1) {
                    gvbVar.z1 = false;
                    gvbVar.n();
                    an.i3(new pl8(gvbVar, b2), 30L);
                } else if (!pwa.S) {
                    if (gvbVar.x1 == null && gvbVar.w != null) {
                        av9 av9Var2 = new av9(gvbVar.w.getContext(), gvbVar.s);
                        gvbVar.x1 = av9Var2;
                        av9Var2.setAlpha(0.0f);
                        gvbVar.w.addView(gvbVar.x1);
                    }
                    av9 av9Var3 = gvbVar.x1;
                    if (av9Var3 != null) {
                        av9Var3.setOnClickListener(new nsa(this, (byte) 23));
                        gvbVar.x1.animate().alpha(1.0f).setDuration(150L).setListener(new zub(this, b2)).start();
                    }
                    pwa.H(true);
                }
                gvbVar.U();
                gvbVar.M0.e();
                break;
        }
    }
}
