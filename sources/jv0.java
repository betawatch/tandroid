// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv0 implements fg4, o2b, q2b, we, axc {
    public final /* synthetic */ vv0 a;

    public /* synthetic */ jv0(vv0 vv0Var) {
        this.a = vv0Var;
    }

    @Override // o2b
    public final int b() {
        return this.a.n;
    }

    @Override // q2b
    public final float g(RecyclerView recyclerView) {
        return s2b.j(recyclerView);
    }

    @Override // q2b
    public final RecyclerView h(View view) {
        vv0 vv0Var = this.a;
        if (vv0Var.a) {
            return ((uv0) view).c;
        }
        vv0Var.O.getClass();
        return ((bib) view).a;
    }

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.D0((yrc) obj);
    }

    @Override // q2b
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        hd9.a(recyclerView);
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        this.a.G0();
    }

    @Override // we
    public final void y(ef efVar, int i) {
        vv0 vv0Var = this.a;
        vv0Var.getClass();
        vv0Var.presentFragment(new lrc(6, null));
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }
}
