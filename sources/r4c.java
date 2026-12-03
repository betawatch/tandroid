// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r4c implements p02, kg7, kw7, cc9 {
    public final /* synthetic */ q5c a;

    public /* synthetic */ r4c(q5c q5cVar) {
        this.a = q5cVar;
    }

    @Override // kg7
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.K0(tL_error);
    }

    @Override // p02
    public final void e(boolean z, boolean z2) {
        q5c q5cVar = this.a;
        q5cVar.V0.j(q5cVar.S0.b(), z, z2);
    }

    @Override // cc9
    public final boolean h(float f, float f2, int i, View view) {
        return this.a.J0(view, f);
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        int i = d9dVar.a.f(519).d;
        q5c q5cVar = this.a;
        q5cVar.h1 = i;
        m5c m5cVar = q5cVar.s0;
        if (m5cVar != null) {
            m5cVar.setPadding(0, 0, 0, i);
        }
        t3c t3cVar = q5cVar.n;
        if (t3cVar != null) {
            ((TextView) t3cVar.d).setTranslationY((-q5cVar.h1) - q5cVar.g1);
        }
        q5cVar.h.setTranslationY(((-q5cVar.Y0) - q5cVar.h1) - q5cVar.g1);
        q5cVar.C0();
        return d9d.b;
    }

    @Override // cc9
    public final void g() {
    }

    @Override // cc9
    public final void l(float f) {
    }
}
