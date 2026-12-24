// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class c34 extends r5d {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ d44 c;

    public c34(d44 d44Var, boolean z, Context context) {
        this.c = d44Var;
        this.a = z;
        this.b = context;
    }

    @Override // r5d
    public final void b(View view, int i, int i2) {
        n34 n34Var = (n34) view;
        if (this.a) {
            i = 1;
        }
        n34Var.a(i);
    }

    @Override // r5d
    public final View d(int i) {
        Context context = this.b;
        d44 d44Var = this.c;
        return i == 1 ? new m34(d44Var, context) : new s34(d44Var, context);
    }

    @Override // r5d
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // r5d
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
