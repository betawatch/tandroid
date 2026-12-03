// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class by3 extends noc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ cz3 c;

    public by3(cz3 cz3Var, boolean z, Context context) {
        this.c = cz3Var;
        this.a = z;
        this.b = context;
    }

    @Override // noc
    public final void b(View view, int i, int i2) {
        my3 my3Var = (my3) view;
        if (this.a) {
            i = 1;
        }
        my3Var.a(i);
    }

    @Override // noc
    public final View d(int i) {
        Context context = this.b;
        cz3 cz3Var = this.c;
        return i == 1 ? new ly3(cz3Var, context) : new ry3(cz3Var, context);
    }

    @Override // noc
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // noc
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
