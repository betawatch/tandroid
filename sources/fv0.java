// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv0 implements zf4, h2b, j2b, ve, cge {
    public final /* synthetic */ rv0 a;

    public /* synthetic */ fv0(rv0 rv0Var) {
        this.a = rv0Var;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        this.a.G0();
    }

    @Override // h2b
    public final int b() {
        return this.a.n;
    }

    @Override // j2b
    public final float g(RecyclerView recyclerView) {
        return l2b.j(recyclerView);
    }

    @Override // j2b
    public final RecyclerView i(View view) {
        rv0 rv0Var = this.a;
        if (rv0Var.a) {
            return ((qv0) view).c;
        }
        rv0Var.O.getClass();
        return ((uhb) view).a;
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.D0((zae) obj);
    }

    @Override // j2b
    public final /* synthetic */ void n(RecyclerView recyclerView) {
        dd9.a(recyclerView);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        rv0 rv0Var = this.a;
        rv0Var.getClass();
        rv0Var.presentFragment(new mae(6, null));
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
