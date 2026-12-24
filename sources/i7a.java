// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class i7a extends tf9 {
    public final /* synthetic */ j7a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7a(j7a j7aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, k0c k0cVar) {
        super(null, i, view, tL_reactionCount, true, k0cVar);
        this.g0 = j7aVar;
    }

    @Override // tf9
    public final boolean e() {
        return this.v > 0 || this.t || this.E.k != 1.0f;
    }

    @Override // tf9
    public final boolean h() {
        return !e();
    }

    @Override // tf9
    public final int i() {
        return 18;
    }

    @Override // tf9
    public final void s(float f) {
        int i = this.h;
        j7a j7aVar = this.g0;
        boolean z = j7aVar.e;
        k7a k7aVar = j7aVar.s;
        this.M = fp2.f(f, i, p0c.u0(z ? p0c.ok : p0c.gb, k7aVar.c));
        int f2 = fp2.f(f, this.f, j7aVar.e ? p0c.u0(p0c.lk, k7aVar.c) : 0);
        this.N = f2;
        this.M = p0c.s(f2, this.M);
        this.O = fp2.f(f, this.g, j7aVar.e ? 1526726655 : p0c.u0(p0c.hb, k7aVar.c));
    }
}
