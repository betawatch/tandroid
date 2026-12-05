// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mt0 implements sa4, pra, rra, nd, dkc {
    public final /* synthetic */ zt0 a;

    public /* synthetic */ mt0(zt0 zt0Var) {
        this.a = zt0Var;
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        this.a.y0();
    }

    @Override // rra
    public final float b(RecyclerView recyclerView) {
        return tra.j(recyclerView);
    }

    @Override // pra
    public final int c() {
        return this.a.n;
    }

    @Override // rra
    public final RecyclerView h(View view) {
        zt0 zt0Var = this.a;
        if (zt0Var.a) {
            return ((yt0) view).c;
        }
        zt0Var.L.getClass();
        return ((q6b) view).a;
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.v0((rfc) obj);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        zt0 zt0Var = this.a;
        zt0Var.getClass();
        zt0Var.presentFragment(new efc(6, null));
    }

    @Override // rra
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        io9.d(recyclerView);
    }

    @Override // sa4
    public final void J(float f, int i) {
    }
}
