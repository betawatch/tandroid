// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dda extends tk9 {
    public final /* synthetic */ eda g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dda(eda edaVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, f6c f6cVar) {
        super(null, i, view, tL_reactionCount, true, f6cVar);
        this.g0 = edaVar;
    }

    @Override // tk9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.k != 1.0f;
    }

    @Override // tk9
    public final boolean h() {
        return !e();
    }

    @Override // tk9
    public final int i() {
        return 18;
    }

    @Override // tk9
    public final void s(float f) {
        int i = this.h;
        eda edaVar = this.g0;
        boolean z = edaVar.e;
        fda fdaVar = edaVar.s;
        this.M = lq2.f(f, i, j6c.u0(z ? j6c.ok : j6c.gb, fdaVar.c));
        int f2 = lq2.f(f, this.f, edaVar.e ? j6c.u0(j6c.lk, fdaVar.c) : 0);
        this.N = f2;
        this.M = j6c.s(f2, this.M);
        this.O = lq2.f(f, this.g, edaVar.e ? 1526726655 : j6c.u0(j6c.hb, fdaVar.c));
    }
}
