// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class gw3 extends elc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ix3 c;

    public gw3(ix3 ix3Var, boolean z, Context context) {
        this.c = ix3Var;
        this.a = z;
        this.b = context;
    }

    @Override // elc
    public final void b(View view, int i, int i2) {
        rw3 rw3Var = (rw3) view;
        if (this.a) {
            i = 1;
        }
        rw3Var.a(i);
    }

    @Override // elc
    public final View d(int i) {
        Context context = this.b;
        ix3 ix3Var = this.c;
        return i == 1 ? new qw3(ix3Var, context) : new xw3(ix3Var, context);
    }

    @Override // elc
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // elc
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
