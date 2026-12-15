// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class j5a extends vd9 {
    public final /* synthetic */ k5a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5a(k5a k5aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, yxb yxbVar) {
        super(null, i, view, tL_reactionCount, true, yxbVar);
        this.g0 = k5aVar;
    }

    @Override // vd9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.k != 1.0f;
    }

    @Override // vd9
    public final boolean h() {
        return !e();
    }

    @Override // vd9
    public final int i() {
        return 18;
    }

    @Override // vd9
    public final void s(float f) {
        int i = this.h;
        k5a k5aVar = this.g0;
        boolean z = k5aVar.e;
        l5a l5aVar = k5aVar.s;
        this.M = hp2.f(f, i, cyb.u0(z ? cyb.ok : cyb.gb, l5aVar.c));
        int f2 = hp2.f(f, this.f, k5aVar.e ? cyb.u0(cyb.lk, l5aVar.c) : 0);
        this.N = f2;
        this.M = cyb.s(f2, this.M);
        this.O = hp2.f(f, this.g, k5aVar.e ? 1526726655 : cyb.u0(cyb.hb, l5aVar.c));
    }
}
