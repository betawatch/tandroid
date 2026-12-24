// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kv0 implements hg4, o3b, q3b, we, iyc {
    public final /* synthetic */ wv0 a;

    public /* synthetic */ kv0(wv0 wv0Var) {
        this.a = wv0Var;
    }

    @Override // o3b
    public final int b() {
        return this.a.n;
    }

    @Override // q3b
    public final float g(RecyclerView recyclerView) {
        return s3b.j(recyclerView);
    }

    @Override // q3b
    public final RecyclerView h(View view) {
        wv0 wv0Var = this.a;
        if (wv0Var.a) {
            return ((vv0) view).c;
        }
        wv0Var.O.getClass();
        return ((ajb) view).a;
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.D0((htc) obj);
    }

    @Override // q3b
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        dg9.a(recyclerView);
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        this.a.G0();
    }

    @Override // we
    public final void y(ef efVar, int i) {
        wv0 wv0Var = this.a;
        wv0Var.getClass();
        wv0Var.presentFragment(new usc(6, null));
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
