// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class az3 extends xsc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ b04 c;

    public az3(b04 b04Var, boolean z, Context context) {
        this.c = b04Var;
        this.a = z;
        this.b = context;
    }

    @Override // xsc
    public final void b(View view, int i, int i2) {
        lz3 lz3Var = (lz3) view;
        if (this.a) {
            i = 1;
        }
        lz3Var.a(i);
    }

    @Override // xsc
    public final View d(int i) {
        Context context = this.b;
        b04 b04Var = this.c;
        return i == 1 ? new kz3(b04Var, context) : new qz3(b04Var, context);
    }

    @Override // xsc
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // xsc
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
