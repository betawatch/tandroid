// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jc9 extends ig9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ yxb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ qc9 h;

    public jc9(qc9 qc9Var, int i, Context context, yxb yxbVar, boolean z) {
        this.h = qc9Var;
        this.c = i;
        this.d = context;
        this.e = yxbVar;
        this.f = z;
    }

    @Override // ig9
    public final int b() {
        qc9 qc9Var = this.h;
        return qc9Var.n.size() + ((qc9Var.I.isEmpty() || lj7.s1(this.c).N3()) ? 0 : 1);
    }

    @Override // ig9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        if (eh9Var.f == 0) {
            ((fc9) eh9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        FrameLayout fc9Var;
        if (i != 0) {
            qc9 qc9Var = this.h;
            v97 v97Var = qc9Var.K;
            if (v97Var == null) {
                qc9Var.e();
            } else if (v97Var.getParent() != null) {
                ((ViewGroup) qc9Var.K.getParent()).removeView(qc9Var.K);
            }
            Context context = this.d;
            fc9Var = new FrameLayout(context);
            View view = new View(context);
            ezb.i(view, ezb.K(0.06f, cyb.y8), this.e);
            fc9Var.addView(view, h3f.c(8.0f, -1));
            fc9Var.addView(qc9Var.K, h3f.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            fc9Var = new fc9(0, this.c, this.e, this.d, true, this.f);
        }
        return new nf9(fc9Var);
    }
}
