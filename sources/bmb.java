// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class bmb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ smb b;

    public /* synthetic */ bmb(smb smbVar, byte b) {
        this.a = b;
        this.b = smbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        hf8 w;
        lb9 lb9Var;
        byte b = this.a;
        smb smbVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                pmb pmbVar = smbVar.t0;
                hmb hmbVar = smbVar.w;
                if (hmbVar != null) {
                    hmbVar.a(true);
                }
                smbVar.l();
                smbVar.J0.e();
                pn9 pn9Var = smbVar.u1;
                if (pn9Var != null) {
                    pn9Var.b();
                    bm.E2(smbVar.u1);
                    smbVar.u1 = null;
                }
                ImageReceiver imageReceiver = pmbVar.b;
                if (imageReceiver != null) {
                    imageReceiver.v0(true, true);
                    pmbVar.b = null;
                }
                ImageReceiver imageReceiver2 = pmbVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    pmbVar.c.v0(true, true);
                }
                if (pmbVar.d != null && (w = smbVar.w()) != null && (lb9Var = w.P0.d) != null) {
                    lb9 lb9Var2 = pmbVar.d;
                    lb9Var2.getClass();
                    lb9Var2.c = lb9Var.c;
                    lb9Var2.f = lb9Var.f;
                    lb9Var2.b = lb9Var.b;
                    lb9Var2.a = System.currentTimeMillis();
                    lb9Var2.c();
                }
                k40 k40Var = smbVar.G0;
                if (k40Var != null) {
                    k40Var.m();
                }
                SurfaceView surfaceView = smbVar.D0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                smbVar.M();
                try {
                    bm.f3(new g8b((Object) this, (byte) 25));
                } catch (Exception unused) {
                }
                smbVar.n0 = false;
                smbVar.d = false;
                qe8 qe8Var = smbVar.o1;
                if (qe8Var != null) {
                    qe8Var.run();
                    smbVar.o1 = null;
                    break;
                }
                break;
            case 1:
                smbVar.I = null;
                smbVar.a0 = 0.0f;
                smbVar.e0 = 0.0f;
                imb imbVar = smbVar.o0;
                hf8 currentPeerView = imbVar != null ? imbVar.getCurrentPeerView() : null;
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                pmb pmbVar2 = smbVar.t0;
                smbVar.V = 1.0f;
                smbVar.l();
                smb.x1 = false;
                hmb hmbVar2 = smbVar.w;
                if (hmbVar2 != null) {
                    hmbVar2.a(true);
                }
                gmb gmbVar = smbVar.s;
                if (gmbVar != null) {
                    gmbVar.invalidate();
                }
                ImageReceiver imageReceiver3 = pmbVar2.b;
                if (imageReceiver3 != null && !smbVar.d) {
                    imageReceiver3.v0(true, true);
                    pmbVar2.b = null;
                }
                ImageReceiver imageReceiver4 = pmbVar2.c;
                if (imageReceiver4 != null && !smbVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    pmbVar2.c.v0(true, true);
                    pmbVar2.c = null;
                }
                hf8 w2 = smbVar.w();
                if (w2 != null) {
                    w2.W0(false);
                }
                sg6 sg6Var = smbVar.B0;
                if (sg6Var != null) {
                    sg6Var.F((1.0f - smbVar.W) * smbVar.V);
                }
                if (smbVar.w1) {
                    smbVar.w1 = false;
                    smbVar.m();
                    bm.g3(new qe8(smbVar, b2), 30L);
                } else if (!joa.T) {
                    if (smbVar.u1 == null && smbVar.w != null) {
                        pn9 pn9Var2 = new pn9(smbVar.w.getContext(), smbVar.s);
                        smbVar.u1 = pn9Var2;
                        pn9Var2.setAlpha(0.0f);
                        smbVar.w.addView(smbVar.u1);
                    }
                    pn9 pn9Var3 = smbVar.u1;
                    if (pn9Var3 != null) {
                        pn9Var3.setOnClickListener(new pra(this, (byte) 19));
                        smbVar.u1.animate().alpha(1.0f).setDuration(150L).setListener(new lmb(this, b2)).start();
                    }
                    joa.F(true);
                }
                smbVar.U();
                smbVar.J0.e();
                break;
        }
    }
}
