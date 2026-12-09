// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ob9 extends mf9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ iwb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ vb9 h;

    public ob9(vb9 vb9Var, int i, Context context, iwb iwbVar, boolean z) {
        this.h = vb9Var;
        this.c = i;
        this.d = context;
        this.e = iwbVar;
        this.f = z;
    }

    @Override // mf9
    public final int b() {
        vb9 vb9Var = this.h;
        return vb9Var.n.size() + ((vb9Var.I.isEmpty() || xi7.s1(this.c).N3()) ? 0 : 1);
    }

    @Override // mf9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        if (ig9Var.f == 0) {
            ((kb9) ig9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout kb9Var;
        if (i != 0) {
            vb9 vb9Var = this.h;
            j97 j97Var = vb9Var.K;
            if (j97Var == null) {
                vb9Var.e();
            } else if (j97Var.getParent() != null) {
                ((ViewGroup) vb9Var.K.getParent()).removeView(vb9Var.K);
            }
            Context context = this.d;
            kb9Var = new FrameLayout(context);
            View view = new View(context);
            lxb.i(view, lxb.K(0.06f, nwb.E8), this.e);
            kb9Var.addView(view, k1f.c(8.0f, -1));
            kb9Var.addView(vb9Var.K, k1f.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            kb9Var = new kb9(0, this.c, this.e, this.d, true, this.f);
        }
        return new re9(kb9Var);
    }
}
