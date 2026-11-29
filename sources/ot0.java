// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ot0 implements v94, nna, pna, fe, pfc {
    public final /* synthetic */ au0 a;

    public /* synthetic */ ot0(au0 au0Var) {
        this.a = au0Var;
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        this.a.y0();
    }

    @Override // nna
    public final int b() {
        return this.a.n;
    }

    @Override // pna
    public final float g(RecyclerView recyclerView) {
        return rna.j(recyclerView);
    }

    @Override // pna
    public final RecyclerView k(View view) {
        au0 au0Var = this.a;
        if (au0Var.a) {
            return ((zt0) view).c;
        }
        au0Var.L.getClass();
        return ((e2b) view).a;
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.v0((ebc) obj);
    }

    @Override // pna
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        mk9.d(recyclerView);
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        au0 au0Var = this.a;
        au0Var.getClass();
        au0Var.presentFragment(new rac(6, null));
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
