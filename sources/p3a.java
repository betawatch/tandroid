// default package

import java.io.Closeable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class p3a implements ea6, Closeable {
    public final String a;
    public final o3a b;
    public boolean c;

    public p3a(String str, o3a o3aVar) {
        this.a = str;
        this.b = o3aVar;
    }

    public final void a(aq aqVar, z96 z96Var) {
        aqVar.getClass();
        z96Var.getClass();
        if (this.c) {
            rfe.b("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        z96Var.a(this);
        aqVar.f(this.a, this.b.e);
    }

    @Override // ea6
    public final void b(ha6 ha6Var, x96 x96Var) {
        if (x96Var == x96.ON_DESTROY) {
            this.c = false;
            ha6Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
