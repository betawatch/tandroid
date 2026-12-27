// default package

import java.io.Closeable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class laa implements ag6, Closeable {
    public final String a;
    public final kaa b;
    public boolean c;

    public laa(String str, kaa kaaVar) {
        this.a = str;
        this.b = kaaVar;
    }

    public final void a(nq nqVar, vf6 vf6Var) {
        nqVar.getClass();
        vf6Var.getClass();
        if (this.c) {
            ujd.b("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        vf6Var.a(this);
        nqVar.f(this.a, this.b.e);
    }

    @Override // ag6
    public final void b(dg6 dg6Var, tf6 tf6Var) {
        if (tf6Var == tf6.ON_DESTROY) {
            this.c = false;
            dg6Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
