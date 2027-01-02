// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt0 implements s84, mia, pia, te, vjf {
    public final /* synthetic */ du0 a;

    public /* synthetic */ rt0(du0 du0Var) {
        this.a = du0Var;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        this.a.G0();
    }

    @Override // mia
    public final int b() {
        return this.a.n;
    }

    @Override // pia
    public final float e(RecyclerView recyclerView) {
        return ria.j(recyclerView);
    }

    @Override // pia
    public final RecyclerView i(View view) {
        du0 du0Var = this.a;
        if (du0Var.a) {
            return ((cu0) view).c;
        }
        du0Var.O.getClass();
        return ((lxa) view).a;
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.D0((zef) obj);
    }

    @Override // pia
    public final /* synthetic */ void o(RecyclerView recyclerView) {
        s98.a(recyclerView);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        du0 du0Var = this.a;
        du0Var.getClass();
        du0Var.presentFragment(new mef(6, null));
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
