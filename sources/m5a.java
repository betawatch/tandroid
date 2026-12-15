// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class m5a extends yd9 {
    public final /* synthetic */ n5a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5a(n5a n5aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, cyb cybVar) {
        super(null, i, view, tL_reactionCount, true, cybVar);
        this.g0 = n5aVar;
    }

    @Override // yd9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.k != 1.0f;
    }

    @Override // yd9
    public final boolean h() {
        return !e();
    }

    @Override // yd9
    public final int i() {
        return 18;
    }

    @Override // yd9
    public final void s(float f) {
        int i = this.h;
        n5a n5aVar = this.g0;
        boolean z = n5aVar.e;
        o5a o5aVar = n5aVar.s;
        this.M = hp2.f(f, i, gyb.u0(z ? gyb.ok : gyb.gb, o5aVar.c));
        int f2 = hp2.f(f, this.f, n5aVar.e ? gyb.u0(gyb.lk, o5aVar.c) : 0);
        this.N = f2;
        this.M = gyb.s(f2, this.M);
        this.O = hp2.f(f, this.g, n5aVar.e ? 1526726655 : gyb.u0(gyb.hb, o5aVar.c));
    }
}
