// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class e3a extends lb9 {
    public final /* synthetic */ f3a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3a(f3a f3aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, hvb hvbVar) {
        super(null, i, view, tL_reactionCount, true, hvbVar);
        this.g0 = f3aVar;
    }

    @Override // lb9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.l != 1.0f;
    }

    @Override // lb9
    public final boolean h() {
        return !e();
    }

    @Override // lb9
    public final int i() {
        return 18;
    }

    @Override // lb9
    public final void r(float f) {
        int i = this.h;
        f3a f3aVar = this.g0;
        boolean z = f3aVar.e;
        g3a g3aVar = f3aVar.s;
        this.M = mo2.f(f, i, lvb.v0(z ? lvb.wk : lvb.mb, g3aVar.c));
        int f2 = mo2.f(f, this.f, f3aVar.e ? lvb.v0(lvb.tk, g3aVar.c) : 0);
        this.N = f2;
        this.M = lvb.v(f2, this.M);
        this.O = mo2.f(f, this.g, f3aVar.e ? 1526726655 : lvb.v0(lvb.nb, g3aVar.c));
    }
}
