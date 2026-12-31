// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut0 implements ka4, jna, mna, te, wjf {
    public final /* synthetic */ gu0 a;

    public /* synthetic */ ut0(gu0 gu0Var) {
        this.a = gu0Var;
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        this.a.F0();
    }

    @Override // jna
    public final int b() {
        return this.a.n;
    }

    @Override // mna
    public final float g(RecyclerView recyclerView) {
        return ona.j(recyclerView);
    }

    @Override // mna
    public final RecyclerView i(View view) {
        gu0 gu0Var = this.a;
        if (gu0Var.a) {
            return ((fu0) view).c;
        }
        gu0Var.O.getClass();
        return ((k2b) view).a;
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.C0((aff) obj);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        gu0 gu0Var = this.a;
        gu0Var.getClass();
        gu0Var.presentFragment(new nef(6, null));
    }

    @Override // mna
    public final /* synthetic */ void t(RecyclerView recyclerView) {
        dd8.a(recyclerView);
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }
}
