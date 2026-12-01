// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class h1a extends k99 {
    public final /* synthetic */ i1a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1a(i1a i1aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, ysb ysbVar) {
        super(null, i, view, tL_reactionCount, true, ysbVar);
        this.g0 = i1aVar;
    }

    @Override // k99
    public final boolean e() {
        return this.v > 0 || this.t || this.E.l != 1.0f;
    }

    @Override // k99
    public final boolean h() {
        return !e();
    }

    @Override // k99
    public final int i() {
        return 18;
    }

    @Override // k99
    public final void r(float f) {
        int i = this.h;
        i1a i1aVar = this.g0;
        boolean z = i1aVar.e;
        j1a j1aVar = i1aVar.s;
        this.M = yn2.f(f, i, ctb.v0(z ? ctb.wk : ctb.mb, j1aVar.c));
        int f2 = yn2.f(f, this.f, i1aVar.e ? ctb.v0(ctb.tk, j1aVar.c) : 0);
        this.N = f2;
        this.M = ctb.v(f2, this.M);
        this.O = yn2.f(f, this.g, i1aVar.e ? 1526726655 : ctb.v0(ctb.nb, j1aVar.c));
    }
}
