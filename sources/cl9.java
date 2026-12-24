// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cl9 extends zo9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ h8c e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ jl9 h;

    public cl9(jl9 jl9Var, int i, Context context, h8c h8cVar, boolean z) {
        this.h = jl9Var;
        this.c = i;
        this.d = context;
        this.e = h8cVar;
        this.f = z;
    }

    @Override // zo9
    public final int b() {
        jl9 jl9Var = this.h;
        return jl9Var.n.size() + ((jl9Var.L.isEmpty() || pq7.v1(this.c).R3()) ? 0 : 1);
    }

    @Override // zo9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        if (vp9Var.f == 0) {
            ((zk9) vp9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        FrameLayout zk9Var;
        if (i != 0) {
            jl9 jl9Var = this.h;
            bh7 bh7Var = jl9Var.N;
            if (bh7Var == null) {
                jl9Var.e();
            } else if (bh7Var.getParent() != null) {
                ((ViewGroup) jl9Var.N.getParent()).removeView(jl9Var.N);
            }
            Context context = this.d;
            zk9Var = new FrameLayout(context);
            View view = new View(context);
            n9c.i(view, n9c.K(0.06f, l8c.y8), this.e);
            zk9Var.addView(view, mgf.c(8.0f, -1));
            zk9Var.addView(jl9Var.N, mgf.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            zk9Var = new zk9(0, this.c, this.e, this.d, true, this.f);
        }
        return new eo9(zk9Var);
    }
}
