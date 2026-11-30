// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ns0 implements d94, loa, noa, fd, lgc {
    public final /* synthetic */ at0 a;

    public /* synthetic */ ns0(at0 at0Var) {
        this.a = at0Var;
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        this.a.x0();
    }

    @Override // noa
    public final float b(RecyclerView recyclerView) {
        return poa.j(recyclerView);
    }

    @Override // loa
    public final int c() {
        return this.a.n;
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.u0((acc) obj);
    }

    @Override // noa
    public final RecyclerView i(View view) {
        at0 at0Var = this.a;
        if (at0Var.a) {
            return ((zs0) view).c;
        }
        at0Var.L.getClass();
        return ((e3b) view).a;
    }

    @Override // noa
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        jl9.d(recyclerView);
    }

    @Override // fd
    public final void u(id idVar, int i) {
        at0 at0Var = this.a;
        at0Var.getClass();
        at0Var.presentFragment(new nbc(6, null));
    }

    @Override // d94
    public final void X(float f, int i) {
    }
}
