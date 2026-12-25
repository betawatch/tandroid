// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sda extends nl9 {
    public final /* synthetic */ tda g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sda(tda tdaVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, z6c z6cVar) {
        super(null, i, view, tL_reactionCount, true, z6cVar);
        this.g0 = tdaVar;
    }

    @Override // nl9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.k != 1.0f;
    }

    @Override // nl9
    public final boolean h() {
        return !e();
    }

    @Override // nl9
    public final int i() {
        return 18;
    }

    @Override // nl9
    public final void s(float f) {
        int i = this.h;
        tda tdaVar = this.g0;
        boolean z = tdaVar.e;
        uda udaVar = tdaVar.s;
        this.M = mr2.f(f, i, d7c.u0(z ? d7c.ok : d7c.gb, udaVar.c));
        int f2 = mr2.f(f, this.f, tdaVar.e ? d7c.u0(d7c.lk, udaVar.c) : 0);
        this.N = f2;
        this.M = d7c.s(f2, this.M);
        this.O = mr2.f(f, this.g, tdaVar.e ? 1526726655 : d7c.u0(d7c.hb, udaVar.c));
    }
}
