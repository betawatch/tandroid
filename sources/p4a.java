// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class p4a extends gd9 {
    public final /* synthetic */ q4a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4a(q4a q4aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, wie wieVar) {
        super(null, i, view, tL_reactionCount, true, wieVar);
        this.g0 = q4aVar;
    }

    @Override // gd9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.k != 1.0f;
    }

    @Override // gd9
    public final boolean h() {
        return !e();
    }

    @Override // gd9
    public final int i() {
        return 18;
    }

    @Override // gd9
    public final void s(float f) {
        int i = this.h;
        q4a q4aVar = this.g0;
        boolean z = q4aVar.e;
        r4a r4aVar = q4aVar.s;
        this.M = ro2.f(f, i, aje.u0(z ? aje.ok : aje.gb, r4aVar.c));
        int f2 = ro2.f(f, this.f, q4aVar.e ? aje.u0(aje.lk, r4aVar.c) : 0);
        this.N = f2;
        this.M = aje.s(f2, this.M);
        this.O = ro2.f(f, this.g, q4aVar.e ? 1526726655 : aje.u0(aje.hb, r4aVar.c));
    }
}
