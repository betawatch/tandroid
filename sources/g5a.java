// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class g5a extends sd9 {
    public final /* synthetic */ h5a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5a(h5a h5aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, rxb rxbVar) {
        super(null, i, view, tL_reactionCount, true, rxbVar);
        this.g0 = h5aVar;
    }

    @Override // sd9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.k != 1.0f;
    }

    @Override // sd9
    public final boolean h() {
        return !e();
    }

    @Override // sd9
    public final int i() {
        return 18;
    }

    @Override // sd9
    public final void s(float f) {
        int i = this.h;
        h5a h5aVar = this.g0;
        boolean z = h5aVar.e;
        i5a i5aVar = h5aVar.s;
        this.M = hp2.f(f, i, vxb.u0(z ? vxb.ok : vxb.gb, i5aVar.c));
        int f2 = hp2.f(f, this.f, h5aVar.e ? vxb.u0(vxb.lk, i5aVar.c) : 0);
        this.N = f2;
        this.M = vxb.s(f2, this.M);
        this.O = hp2.f(f, this.g, h5aVar.e ? 1526726655 : vxb.u0(vxb.hb, i5aVar.c));
    }
}
