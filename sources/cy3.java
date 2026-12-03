// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class cy3 extends ooc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ dz3 c;

    public cy3(dz3 dz3Var, boolean z, Context context) {
        this.c = dz3Var;
        this.a = z;
        this.b = context;
    }

    @Override // ooc
    public final void b(View view, int i, int i2) {
        ny3 ny3Var = (ny3) view;
        if (this.a) {
            i = 1;
        }
        ny3Var.a(i);
    }

    @Override // ooc
    public final View d(int i) {
        Context context = this.b;
        dz3 dz3Var = this.c;
        return i == 1 ? new my3(dz3Var, context) : new sy3(dz3Var, context);
    }

    @Override // ooc
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // ooc
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
