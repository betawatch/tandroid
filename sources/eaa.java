// default package

import java.io.Closeable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class eaa implements bf6, Closeable {
    public final String a;
    public final daa b;
    public boolean c;

    public eaa(String str, daa daaVar) {
        this.a = str;
        this.b = daaVar;
    }

    public final void a(pp ppVar, we6 we6Var) {
        ppVar.getClass();
        we6Var.getClass();
        if (this.c) {
            wzb.b("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        we6Var.a(this);
        ppVar.f(this.a, this.b.e);
    }

    @Override // bf6
    public final void b(ef6 ef6Var, ue6 ue6Var) {
        if (ue6Var == ue6.ON_DESTROY) {
            this.c = false;
            ef6Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
