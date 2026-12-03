// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mt0 implements ta4, jqa, lqa, nd, oic {
    public final /* synthetic */ zt0 a;

    public /* synthetic */ mt0(zt0 zt0Var) {
        this.a = zt0Var;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        this.a.y0();
    }

    @Override // lqa
    public final float b(RecyclerView recyclerView) {
        return nqa.j(recyclerView);
    }

    @Override // jqa
    public final int c() {
        return this.a.n;
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.v0((cec) obj);
    }

    @Override // lqa
    public final RecyclerView i(View view) {
        zt0 zt0Var = this.a;
        if (zt0Var.a) {
            return ((yt0) view).c;
        }
        zt0Var.L.getClass();
        return ((c5b) view).a;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        zt0 zt0Var = this.a;
        zt0Var.getClass();
        zt0Var.presentFragment(new pdc(6, null));
    }

    @Override // lqa
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        ep9.d(recyclerView);
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
