// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ck9 extends zn9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ z6c e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ jk9 h;

    public ck9(jk9 jk9Var, int i, Context context, z6c z6cVar, boolean z) {
        this.h = jk9Var;
        this.c = i;
        this.d = context;
        this.e = z6cVar;
        this.f = z;
    }

    @Override // zn9
    public final int b() {
        jk9 jk9Var = this.h;
        return jk9Var.n.size() + ((jk9Var.L.isEmpty() || cq7.w1(this.c).S3()) ? 0 : 1);
    }

    @Override // zn9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        if (vo9Var.f == 0) {
            ((yj9) vo9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        FrameLayout yj9Var;
        if (i != 0) {
            jk9 jk9Var = this.h;
            mg7 mg7Var = jk9Var.N;
            if (mg7Var == null) {
                jk9Var.e();
            } else if (mg7Var.getParent() != null) {
                ((ViewGroup) jk9Var.N.getParent()).removeView(jk9Var.N);
            }
            Context context = this.d;
            yj9Var = new FrameLayout(context);
            View view = new View(context);
            f8c.i(view, f8c.K(0.06f, d7c.y8), this.e);
            yj9Var.addView(view, eff.c(8.0f, -1));
            yj9Var.addView(jk9Var.N, eff.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            yj9Var = new yj9(0, this.c, this.e, this.d, true, this.f);
        }
        return new en9(yj9Var);
    }
}
