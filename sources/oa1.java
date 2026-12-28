// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oa1 implements b8f, c8f, c08 {
    public final /* synthetic */ za1 a;

    public /* synthetic */ oa1(za1 za1Var) {
        this.a = za1Var;
    }

    @Override // c8f
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = d3fVar.H;
        if (obj instanceof wa1) {
            this.a.i0(((wa1) obj).c, (va1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.r0((d3f) obj, (View) obj2);
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        return this.a.onInsetsInternal(view, g0gVar);
    }
}
