// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b4a extends qc9 {
    public final /* synthetic */ c4a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4a(c4a c4aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, ewb ewbVar) {
        super(null, i, view, tL_reactionCount, true, ewbVar);
        this.g0 = c4aVar;
    }

    @Override // qc9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.l != 1.0f;
    }

    @Override // qc9
    public final boolean h() {
        return !e();
    }

    @Override // qc9
    public final int i() {
        return 18;
    }

    @Override // qc9
    public final void r(float f) {
        int i = this.h;
        c4a c4aVar = this.g0;
        boolean z = c4aVar.e;
        d4a d4aVar = c4aVar.s;
        this.M = vo2.f(f, i, jwb.w0(z ? jwb.uk : jwb.mb, d4aVar.c));
        int f2 = vo2.f(f, this.f, c4aVar.e ? jwb.w0(jwb.rk, d4aVar.c) : 0);
        this.N = f2;
        this.M = jwb.v(f2, this.M);
        this.O = vo2.f(f, this.g, c4aVar.e ? 1526726655 : jwb.w0(jwb.nb, d4aVar.c));
    }
}
