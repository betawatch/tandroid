// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class e0a extends i89 {
    public final /* synthetic */ f0a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0a(f0a f0aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, trb trbVar) {
        super(null, i, view, tL_reactionCount, true, trbVar);
        this.g0 = f0aVar;
    }

    @Override // i89
    public final boolean e() {
        return this.v > 0 || this.t || this.E.l != 1.0f;
    }

    @Override // i89
    public final boolean h() {
        return !e();
    }

    @Override // i89
    public final int i() {
        return 18;
    }

    @Override // i89
    public final void r(float f) {
        int i = this.h;
        f0a f0aVar = this.g0;
        boolean z = f0aVar.e;
        g0a g0aVar = f0aVar.s;
        this.M = fn2.f(f, i, xrb.v0(z ? xrb.wk : xrb.mb, g0aVar.c));
        int f2 = fn2.f(f, this.f, f0aVar.e ? xrb.v0(xrb.tk, g0aVar.c) : 0);
        this.N = f2;
        this.M = xrb.v(f2, this.M);
        this.O = fn2.f(f, this.g, f0aVar.e ? 1526726655 : xrb.v0(xrb.nb, g0aVar.c));
    }
}
