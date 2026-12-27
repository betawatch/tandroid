// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lda extends il9 {
    public final /* synthetic */ mda g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lda(mda mdaVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, bqd bqdVar) {
        super(null, i, view, tL_reactionCount, true, bqdVar);
        this.g0 = mdaVar;
    }

    @Override // il9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.k != 1.0f;
    }

    @Override // il9
    public final boolean h() {
        return !e();
    }

    @Override // il9
    public final int i() {
        return 18;
    }

    @Override // il9
    public final void s(float f) {
        int i = this.h;
        mda mdaVar = this.g0;
        boolean z = mdaVar.e;
        nda ndaVar = mdaVar.s;
        this.M = fr2.f(f, i, fqd.u0(z ? fqd.ok : fqd.gb, ndaVar.c));
        int f2 = fr2.f(f, this.f, mdaVar.e ? fqd.u0(fqd.lk, ndaVar.c) : 0);
        this.N = f2;
        this.M = fqd.s(f2, this.M);
        this.O = fr2.f(f, this.g, mdaVar.e ? 1526726655 : fqd.u0(fqd.hb, ndaVar.c));
    }
}
