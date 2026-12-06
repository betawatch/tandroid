// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ia9 extends ie9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ nvb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ pa9 h;

    public ia9(pa9 pa9Var, int i, Context context, nvb nvbVar, boolean z) {
        this.h = pa9Var;
        this.c = i;
        this.d = context;
        this.e = nvbVar;
        this.f = z;
    }

    @Override // ie9
    public final int b() {
        pa9 pa9Var = this.h;
        return pa9Var.n.size() + ((pa9Var.I.isEmpty() || qh7.s1(this.c).N3()) ? 0 : 1);
    }

    @Override // ie9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        if (ef9Var.f == 0) {
            ((fa9) ef9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        FrameLayout fa9Var;
        if (i != 0) {
            pa9 pa9Var = this.h;
            f87 f87Var = pa9Var.K;
            if (f87Var == null) {
                pa9Var.e();
            } else if (f87Var.getParent() != null) {
                ((ViewGroup) pa9Var.K.getParent()).removeView(pa9Var.K);
            }
            Context context = this.d;
            fa9Var = new FrameLayout(context);
            View view = new View(context);
            qwb.i(view, qwb.K(0.06f, svb.E8), this.e);
            fa9Var.addView(view, n0f.c(8.0f, -1));
            fa9Var.addView(pa9Var.K, n0f.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            fa9Var = new fa9(0, this.c, this.e, this.d, true, this.f);
        }
        return new md9(fa9Var);
    }
}
