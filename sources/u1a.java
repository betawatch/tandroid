// default package

import java.io.Closeable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class u1a implements aa6, Closeable {
    public final String a;
    public final t1a b;
    public boolean c;

    public u1a(String str, t1a t1aVar) {
        this.a = str;
        this.b = t1aVar;
    }

    public final void a(aq aqVar, v96 v96Var) {
        aqVar.getClass();
        v96Var.getClass();
        if (this.c) {
            vce.b("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        v96Var.a(this);
        aqVar.f(this.a, this.b.e);
    }

    @Override // aa6
    public final void b(da6 da6Var, t96 t96Var) {
        if (t96Var == t96.ON_DESTROY) {
            this.c = false;
            da6Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
