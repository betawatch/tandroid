// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h99 implements b8f, c8f {
    public final /* synthetic */ m99 a;

    public /* synthetic */ h99(m99 m99Var) {
        this.a = m99Var;
    }

    @Override // c8f
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (d3fVar.a == 16) {
            Object obj = d3fVar.H;
            if (!(obj instanceof p99) || !((p99) obj).g) {
                this.a.q0(d3fVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.o0((d3f) obj, (View) obj2);
    }
}
