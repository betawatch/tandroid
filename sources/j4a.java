// default package

import java.io.Closeable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class j4a implements ja6, Closeable {
    public final String a;
    public final i4a b;
    public boolean c;

    public j4a(String str, i4a i4aVar) {
        this.a = str;
        this.b = i4aVar;
    }

    public final void a(op opVar, ea6 ea6Var) {
        opVar.getClass();
        ea6Var.getClass();
        if (this.c) {
            cub.b("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        ea6Var.a(this);
        opVar.f(this.a, this.b.e);
    }

    @Override // ja6
    public final void b(ma6 ma6Var, ca6 ca6Var) {
        if (ca6Var == ca6.ON_DESTROY) {
            this.c = false;
            ma6Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
