// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tya extends j0b {
    public final /* synthetic */ m0b K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tya(m0b m0bVar, Context context) {
        super(m0bVar, context, 0, false);
        this.K = m0bVar;
    }

    @Override // j0b, gn9
    public final void f() {
        super.f();
        m0b m0bVar = this.K;
        hza P = m0bVar.P(8);
        if (P != null) {
            dya dyaVar = P.r;
            onb onbVar = this.s;
            dyaVar.e(onbVar != null && (onbVar.k() || (m0bVar.e0() && this.s.g() > 0)), true);
        }
    }
}
