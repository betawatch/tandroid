// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class st0 implements nb4, xva, zva, vd, aqc {
    public final /* synthetic */ fu0 a;

    public /* synthetic */ st0(fu0 fu0Var) {
        this.a = fu0Var;
    }

    @Override // xva
    public final int b() {
        return this.a.n;
    }

    @Override // zva
    public final float g(RecyclerView recyclerView) {
        return bwa.j(recyclerView);
    }

    @Override // zva
    public final RecyclerView h(View view) {
        fu0 fu0Var = this.a;
        if (fu0Var.a) {
            return ((eu0) view).c;
        }
        fu0Var.L.getClass();
        return ((cbb) view).a;
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.w0((ykc) obj);
    }

    @Override // zva
    public final /* synthetic */ void r(RecyclerView recyclerView) {
        nu9.d(recyclerView);
    }

    @Override // vd
    public final void u(de deVar, int i) {
        fu0 fu0Var = this.a;
        fu0Var.getClass();
        fu0Var.presentFragment(new lkc(6, null));
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        this.a.z0();
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
