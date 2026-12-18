// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class u14 extends h3d {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ v24 c;

    public u14(v24 v24Var, boolean z, Context context) {
        this.c = v24Var;
        this.a = z;
        this.b = context;
    }

    @Override // h3d
    public final void b(View view, int i, int i2) {
        f24 f24Var = (f24) view;
        if (this.a) {
            i = 1;
        }
        f24Var.a(i);
    }

    @Override // h3d
    public final View d(int i) {
        Context context = this.b;
        v24 v24Var = this.c;
        return i == 1 ? new e24(v24Var, context) : new k24(v24Var, context);
    }

    @Override // h3d
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // h3d
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
