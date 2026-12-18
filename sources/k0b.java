// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class k0b extends j0b {
    public final /* synthetic */ l0b K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0b(l0b l0bVar, Context context, int i) {
        super(l0bVar.d, context, i, false);
        this.K = l0bVar;
    }

    @Override // j0b, gn9
    public final void f() {
        super.f();
        l0b l0bVar = this.K;
        m0b m0bVar = l0bVar.d;
        int i = l0bVar.a;
        int[] iArr = m0b.h2;
        hza P = m0bVar.P(i);
        if (P != null) {
            dya dyaVar = P.r;
            onb onbVar = this.s;
            dyaVar.e(onbVar != null && (onbVar.k() || (m0bVar.e0() && this.s.g() > 0)), true);
        }
    }
}
