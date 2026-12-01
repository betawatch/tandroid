// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class hx3 extends pnc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ jy3 c;

    public hx3(jy3 jy3Var, boolean z, Context context) {
        this.c = jy3Var;
        this.a = z;
        this.b = context;
    }

    @Override // pnc
    public final void b(View view, int i, int i2) {
        tx3 tx3Var = (tx3) view;
        if (this.a) {
            i = 1;
        }
        tx3Var.a(i);
    }

    @Override // pnc
    public final View d(int i) {
        Context context = this.b;
        jy3 jy3Var = this.c;
        return i == 1 ? new sx3(jy3Var, context) : new yx3(jy3Var, context);
    }

    @Override // pnc
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // pnc
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
