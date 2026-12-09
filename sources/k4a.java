// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class k4a extends zc9 {
    public final /* synthetic */ l4a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4a(l4a l4aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, iwb iwbVar) {
        super(null, i, view, tL_reactionCount, true, iwbVar);
        this.g0 = l4aVar;
    }

    @Override // zc9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.l != 1.0f;
    }

    @Override // zc9
    public final boolean h() {
        return !e();
    }

    @Override // zc9
    public final int i() {
        return 18;
    }

    @Override // zc9
    public final void r(float f) {
        int i = this.h;
        l4a l4aVar = this.g0;
        boolean z = l4aVar.e;
        m4a m4aVar = l4aVar.s;
        this.M = vo2.f(f, i, nwb.w0(z ? nwb.uk : nwb.mb, m4aVar.c));
        int f2 = vo2.f(f, this.f, l4aVar.e ? nwb.w0(nwb.rk, m4aVar.c) : 0);
        this.N = f2;
        this.M = nwb.v(f2, this.M);
        this.O = vo2.f(f, this.g, l4aVar.e ? 1526726655 : nwb.w0(nwb.nb, m4aVar.c));
    }
}
