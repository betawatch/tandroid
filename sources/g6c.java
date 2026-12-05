// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g6c implements p02, wg7, ux7, kd9 {
    public final /* synthetic */ f7c a;

    public /* synthetic */ g6c(f7c f7cVar) {
        this.a = f7cVar;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        int i = tadVar.a.f(519).d;
        f7c f7cVar = this.a;
        f7cVar.h1 = i;
        b7c b7cVar = f7cVar.s0;
        if (b7cVar != null) {
            b7cVar.setPadding(0, 0, 0, i);
        }
        i5c i5cVar = f7cVar.n;
        if (i5cVar != null) {
            ((TextView) i5cVar.d).setTranslationY((-f7cVar.h1) - f7cVar.g1);
        }
        f7cVar.h.setTranslationY(((-f7cVar.Y0) - f7cVar.h1) - f7cVar.g1);
        f7cVar.C0();
        return tad.b;
    }

    @Override // wg7
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.K0(tL_error);
    }

    @Override // p02
    public final void d(boolean z, boolean z2) {
        f7c f7cVar = this.a;
        f7cVar.V0.j(f7cVar.S0.b(), z, z2);
    }

    @Override // kd9
    public final boolean f(float f, float f2, int i, View view) {
        return this.a.J0(view, f);
    }

    @Override // kd9
    public final void k() {
    }

    @Override // kd9
    public final void l(float f) {
    }
}
