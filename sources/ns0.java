// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ns0 implements b94, ena, gna, ed, efc {
    public final /* synthetic */ at0 a;

    public /* synthetic */ ns0(at0 at0Var) {
        this.a = at0Var;
    }

    @Override // ena
    public final int b() {
        return this.a.n;
    }

    @Override // gna
    public final float g(RecyclerView recyclerView) {
        return ina.j(recyclerView);
    }

    @Override // efc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.t0((tac) obj);
    }

    @Override // gna
    public final RecyclerView j(View view) {
        at0 at0Var = this.a;
        if (at0Var.a) {
            return ((zs0) view).c;
        }
        at0Var.L.getClass();
        return ((y1b) view).a;
    }

    @Override // gna
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        ck9.d(recyclerView);
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        this.a.x0();
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        at0 at0Var = this.a;
        at0Var.getClass();
        at0Var.presentFragment(new gac(6, null));
    }

    @Override // b94
    public final void v0(float f, int i) {
    }
}
