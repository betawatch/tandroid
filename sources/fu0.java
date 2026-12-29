// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fu0 implements lc4, bua, dua, re, sbf {
    public final /* synthetic */ ru0 a;

    public /* synthetic */ fu0(ru0 ru0Var) {
        this.a = ru0Var;
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        this.a.G0();
    }

    @Override // bua
    public final int b() {
        return this.a.n;
    }

    @Override // dua
    public final float g(RecyclerView recyclerView) {
        return fua.j(recyclerView);
    }

    @Override // dua
    public final RecyclerView i(View view) {
        ru0 ru0Var = this.a;
        if (ru0Var.a) {
            return ((qu0) view).c;
        }
        ru0Var.O.getClass();
        return ((i9b) view).a;
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.D0((v6f) obj);
    }

    @Override // dua
    public final /* synthetic */ void t(RecyclerView recyclerView) {
        y69.a(recyclerView);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        ru0 ru0Var = this.a;
        ru0Var.getClass();
        ru0Var.presentFragment(new i6f(6, null));
    }

    @Override // lc4
    public final void V(float f, int i) {
    }
}
