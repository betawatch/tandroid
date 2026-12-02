// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt0 implements ta4, jqa, lqa, md, oic {
    public final /* synthetic */ yt0 a;

    public /* synthetic */ lt0(yt0 yt0Var) {
        this.a = yt0Var;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        this.a.y0();
    }

    @Override // lqa
    public final float b(RecyclerView recyclerView) {
        return nqa.j(recyclerView);
    }

    @Override // jqa
    public final int c() {
        return this.a.n;
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.v0((cec) obj);
    }

    @Override // lqa
    public final RecyclerView i(View view) {
        yt0 yt0Var = this.a;
        if (yt0Var.a) {
            return ((xt0) view).c;
        }
        yt0Var.L.getClass();
        return ((c5b) view).a;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        yt0 yt0Var = this.a;
        yt0Var.getClass();
        yt0Var.presentFragment(new pdc(6, null));
    }

    @Override // lqa
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        dn9.d(recyclerView);
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
