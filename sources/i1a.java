// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class i1a extends m99 {
    public final /* synthetic */ j1a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1a(j1a j1aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, atb atbVar) {
        super(null, i, view, tL_reactionCount, true, atbVar);
        this.g0 = j1aVar;
    }

    @Override // m99
    public final boolean e() {
        return this.v > 0 || this.t || this.E.l != 1.0f;
    }

    @Override // m99
    public final boolean h() {
        return !e();
    }

    @Override // m99
    public final int i() {
        return 18;
    }

    @Override // m99
    public final void r(float f) {
        int i = this.h;
        j1a j1aVar = this.g0;
        boolean z = j1aVar.e;
        k1a k1aVar = j1aVar.s;
        this.M = yn2.f(f, i, etb.v0(z ? etb.wk : etb.mb, k1aVar.c));
        int f2 = yn2.f(f, this.f, j1aVar.e ? etb.v0(etb.tk, k1aVar.c) : 0);
        this.N = f2;
        this.M = etb.v(f2, this.M);
        this.O = yn2.f(f, this.g, j1aVar.e ? 1526726655 : etb.v0(etb.nb, k1aVar.c));
    }
}
