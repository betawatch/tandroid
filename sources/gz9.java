// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gz9 extends j79 {
    public final /* synthetic */ hz9 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz9(hz9 hz9Var, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, wqb wqbVar) {
        super(null, i, view, tL_reactionCount, true, wqbVar);
        this.g0 = hz9Var;
    }

    @Override // j79
    public final boolean e() {
        return this.v > 0 || this.t || this.E.l != 1.0f;
    }

    @Override // j79
    public final boolean h() {
        return !e();
    }

    @Override // j79
    public final int i() {
        return 18;
    }

    @Override // j79
    public final void r(float f) {
        int i = this.h;
        hz9 hz9Var = this.g0;
        boolean z = hz9Var.e;
        iz9 iz9Var = hz9Var.s;
        this.M = co2.f(f, i, brb.v0(z ? brb.wk : brb.mb, iz9Var.c));
        int f2 = co2.f(f, this.f, hz9Var.e ? brb.v0(brb.tk, iz9Var.c) : 0);
        this.N = f2;
        this.M = brb.v(f2, this.M);
        this.O = co2.f(f, this.g, hz9Var.e ? 1526726655 : brb.v0(brb.nb, iz9Var.c));
    }
}
