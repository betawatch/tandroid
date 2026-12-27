// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dza extends q0b {
    public final /* synthetic */ t0b K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dza(t0b t0bVar, Context context) {
        super(t0bVar, context, 0, false);
        this.K = t0bVar;
    }

    @Override // q0b, un9
    public final void f() {
        super.f();
        t0b t0bVar = this.K;
        pza Q = t0bVar.Q(8);
        if (Q != null) {
            mya myaVar = Q.r;
            gob gobVar = this.s;
            myaVar.e(gobVar != null && (gobVar.k() || (t0bVar.f0() && this.s.g() > 0)), true);
        }
    }
}
