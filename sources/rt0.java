// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt0 implements wa4, csa, esa, td, kkc {
    public final /* synthetic */ eu0 a;

    public /* synthetic */ rt0(eu0 eu0Var) {
        this.a = eu0Var;
    }

    @Override // esa
    public final float b(RecyclerView recyclerView) {
        return gsa.j(recyclerView);
    }

    @Override // csa
    public final int d() {
        return this.a.n;
    }

    @Override // esa
    public final RecyclerView g(View view) {
        eu0 eu0Var = this.a;
        if (eu0Var.a) {
            return ((du0) view).c;
        }
        eu0Var.L.getClass();
        return ((z6b) view).a;
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.v0((yfc) obj);
    }

    @Override // esa
    public final /* synthetic */ void o(RecyclerView recyclerView) {
        to9.d(recyclerView);
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        this.a.y0();
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        eu0 eu0Var = this.a;
        eu0Var.getClass();
        eu0Var.presentFragment(new lfc(6, null));
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
