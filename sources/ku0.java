// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ku0 implements df4, a2b, c2b, wd, wvc {
    public final /* synthetic */ xu0 a;

    public /* synthetic */ ku0(xu0 xu0Var) {
        this.a = xu0Var;
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        this.a.G0();
    }

    @Override // a2b
    public final int b() {
        return this.a.n;
    }

    @Override // c2b
    public final float g(RecyclerView recyclerView) {
        return e2b.j(recyclerView);
    }

    @Override // c2b
    public final RecyclerView j(View view) {
        xu0 xu0Var = this.a;
        if (xu0Var.a) {
            return ((wu0) view).c;
        }
        xu0Var.O.getClass();
        return ((chb) view).a;
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.D0((zqc) obj);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        xu0 xu0Var = this.a;
        xu0Var.getClass();
        xu0Var.presentFragment(new mqc(6, null));
    }

    @Override // c2b
    public final /* synthetic */ void s(RecyclerView recyclerView) {
        le9.b(recyclerView);
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
