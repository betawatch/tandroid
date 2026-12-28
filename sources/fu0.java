// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fu0 implements kc4, isa, ksa, re, b8f {
    public final /* synthetic */ ru0 a;

    public /* synthetic */ fu0(ru0 ru0Var) {
        this.a = ru0Var;
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        this.a.G0();
    }

    @Override // isa
    public final int b() {
        return this.a.n;
    }

    @Override // ksa
    public final float g(RecyclerView recyclerView) {
        return msa.j(recyclerView);
    }

    @Override // ksa
    public final RecyclerView i(View view) {
        ru0 ru0Var = this.a;
        if (ru0Var.a) {
            return ((qu0) view).c;
        }
        ru0Var.O.getClass();
        return ((p7b) view).a;
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.D0((d3f) obj);
    }

    @Override // ksa
    public final /* synthetic */ void n(RecyclerView recyclerView) {
        g59.a(recyclerView);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        ru0 ru0Var = this.a;
        ru0Var.getClass();
        ru0Var.presentFragment(new q2f(6, null));
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }
}
