// default package

import java.io.Closeable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class m1a implements y86, Closeable {
    public final String a;
    public final l1a b;
    public boolean c;

    public m1a(String str, l1a l1aVar) {
        this.a = str;
        this.b = l1aVar;
    }

    public final void a(np npVar, t86 t86Var) {
        npVar.getClass();
        t86Var.getClass();
        if (this.c) {
            bqb.d("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        t86Var.a(this);
        npVar.f(this.a, this.b.e);
    }

    @Override // y86
    public final void b(b96 b96Var, r86 r86Var) {
        if (r86Var == r86.ON_DESTROY) {
            this.c = false;
            b96Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
