// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kea extends hm9 {
    public final /* synthetic */ lea g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kea(lea leaVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, krd krdVar) {
        super(null, i, view, tL_reactionCount, true, krdVar);
        this.g0 = leaVar;
    }

    @Override // hm9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.k != 1.0f;
    }

    @Override // hm9
    public final boolean h() {
        return !e();
    }

    @Override // hm9
    public final int i() {
        return 18;
    }

    @Override // hm9
    public final void s(float f) {
        int i = this.h;
        lea leaVar = this.g0;
        boolean z = leaVar.e;
        mea meaVar = leaVar.s;
        this.M = gr2.f(f, i, ord.u0(z ? ord.ok : ord.gb, meaVar.c));
        int f2 = gr2.f(f, this.f, leaVar.e ? ord.u0(ord.lk, meaVar.c) : 0);
        this.N = f2;
        this.M = ord.s(f2, this.M);
        this.O = gr2.f(f, this.g, leaVar.e ? 1526726655 : ord.u0(ord.hb, meaVar.c));
    }
}
