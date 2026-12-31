// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fy3 extends mrf {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ fz3 c;

    public fy3(fz3 fz3Var, boolean z, Context context) {
        this.c = fz3Var;
        this.a = z;
        this.b = context;
    }

    @Override // mrf
    public final void b(View view, int i, int i2) {
        py3 py3Var = (py3) view;
        if (this.a) {
            i = 1;
        }
        py3Var.a(i);
    }

    @Override // mrf
    public final View d(int i) {
        Context context = this.b;
        fz3 fz3Var = this.c;
        return i == 1 ? new oy3(fz3Var, context) : new uy3(fz3Var, context);
    }

    @Override // mrf
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // mrf
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
