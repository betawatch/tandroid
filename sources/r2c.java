// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r2c implements rz1, qe7, qu7, ia9 {
    public final /* synthetic */ r3c a;

    public /* synthetic */ r2c(r3c r3cVar) {
        this.a = r3cVar;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        int i = a7dVar.a.f(519).d;
        r3c r3cVar = this.a;
        r3cVar.h1 = i;
        m3c m3cVar = r3cVar.s0;
        if (m3cVar != null) {
            m3cVar.setPadding(0, 0, 0, i);
        }
        s1c s1cVar = r3cVar.n;
        if (s1cVar != null) {
            ((TextView) s1cVar.d).setTranslationY((-r3cVar.h1) - r3cVar.g1);
        }
        r3cVar.h.setTranslationY(((-r3cVar.Y0) - r3cVar.h1) - r3cVar.g1);
        r3cVar.B0();
        return a7d.b;
    }

    @Override // qe7
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.J0(tL_error);
    }

    @Override // rz1
    public final void e(boolean z, boolean z2) {
        r3c r3cVar = this.a;
        r3cVar.V0.j(r3cVar.S0.b(), z, z2);
    }

    @Override // ia9
    public final boolean h(float f, float f2, int i, View view) {
        return this.a.I0(view, f);
    }

    @Override // ia9
    public final void g() {
    }

    @Override // ia9
    public final void i(float f) {
    }
}
