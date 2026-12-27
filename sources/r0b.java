// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r0b extends q0b {
    public final /* synthetic */ s0b K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0b(s0b s0bVar, Context context, int i) {
        super(s0bVar.d, context, i, false);
        this.K = s0bVar;
    }

    @Override // q0b, un9
    public final void f() {
        super.f();
        s0b s0bVar = this.K;
        t0b t0bVar = s0bVar.d;
        int i = s0bVar.a;
        int[] iArr = t0b.i2;
        pza Q = t0bVar.Q(i);
        if (Q != null) {
            mya myaVar = Q.r;
            gob gobVar = this.s;
            myaVar.e(gobVar != null && (gobVar.k() || (t0bVar.f0() && this.s.g() > 0)), true);
        }
    }
}
