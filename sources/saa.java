// default package

import java.io.Closeable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class saa implements hg6, Closeable {
    public final String a;
    public final raa b;
    public boolean c;

    public saa(String str, raa raaVar) {
        this.a = str;
        this.b = raaVar;
    }

    public final void a(pq pqVar, cg6 cg6Var) {
        pqVar.getClass();
        cg6Var.getClass();
        if (this.c) {
            qac.g("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        cg6Var.a(this);
        pqVar.f(this.a, this.b.e);
    }

    @Override // hg6
    public final void b(kg6 kg6Var, ag6 ag6Var) {
        if (ag6Var == ag6.ON_DESTROY) {
            this.c = false;
            kg6Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
