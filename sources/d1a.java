// default package

import java.io.Closeable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class d1a implements w86, Closeable {
    public final String a;
    public final c1a b;
    public boolean c;

    public d1a(String str, c1a c1aVar) {
        this.a = str;
        this.b = c1aVar;
    }

    public final void a(np npVar, r86 r86Var) {
        npVar.getClass();
        r86Var.getClass();
        if (this.c) {
            xpb.d("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        r86Var.a(this);
        npVar.f(this.a, this.b.e);
    }

    @Override // w86
    public final void b(z86 z86Var, p86 p86Var) {
        if (p86Var == p86.ON_DESTROY) {
            this.c = false;
            z86Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
