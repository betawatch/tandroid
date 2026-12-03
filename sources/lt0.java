// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt0 implements sa4, iqa, kqa, md, nic {
    public final /* synthetic */ yt0 a;

    public /* synthetic */ lt0(yt0 yt0Var) {
        this.a = yt0Var;
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        this.a.y0();
    }

    @Override // kqa
    public final float b(RecyclerView recyclerView) {
        return mqa.j(recyclerView);
    }

    @Override // iqa
    public final int c() {
        return this.a.n;
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.v0((bec) obj);
    }

    @Override // kqa
    public final RecyclerView i(View view) {
        yt0 yt0Var = this.a;
        if (yt0Var.a) {
            return ((xt0) view).c;
        }
        yt0Var.L.getClass();
        return ((b5b) view).a;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        yt0 yt0Var = this.a;
        yt0Var.getClass();
        yt0Var.presentFragment(new odc(6, null));
    }

    @Override // kqa
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        cn9.d(recyclerView);
    }

    @Override // sa4
    public final void G(float f, int i) {
    }
}
