// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jy3 extends uqc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ kz3 c;

    public jy3(kz3 kz3Var, boolean z, Context context) {
        this.c = kz3Var;
        this.a = z;
        this.b = context;
    }

    @Override // uqc
    public final void b(View view, int i, int i2) {
        uy3 uy3Var = (uy3) view;
        if (this.a) {
            i = 1;
        }
        uy3Var.a(i);
    }

    @Override // uqc
    public final View d(int i) {
        Context context = this.b;
        kz3 kz3Var = this.c;
        return i == 1 ? new ty3(kz3Var, context) : new zy3(kz3Var, context);
    }

    @Override // uqc
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // uqc
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
