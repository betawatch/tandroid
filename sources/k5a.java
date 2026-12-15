// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class k5a extends wd9 {
    public final /* synthetic */ l5a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5a(l5a l5aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, ayb aybVar) {
        super(null, i, view, tL_reactionCount, true, aybVar);
        this.g0 = l5aVar;
    }

    @Override // wd9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.k != 1.0f;
    }

    @Override // wd9
    public final boolean h() {
        return !e();
    }

    @Override // wd9
    public final int i() {
        return 18;
    }

    @Override // wd9
    public final void s(float f) {
        int i = this.h;
        l5a l5aVar = this.g0;
        boolean z = l5aVar.e;
        m5a m5aVar = l5aVar.s;
        this.M = hp2.f(f, i, eyb.u0(z ? eyb.ok : eyb.gb, m5aVar.c));
        int f2 = hp2.f(f, this.f, l5aVar.e ? eyb.u0(eyb.lk, m5aVar.c) : 0);
        this.N = f2;
        this.M = eyb.s(f2, this.M);
        this.O = hp2.f(f, this.g, l5aVar.e ? 1526726655 : eyb.u0(eyb.hb, m5aVar.c));
    }
}
