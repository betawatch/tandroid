// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class lre implements Cloneable {
    public final jte a;
    public jte b;

    public lre(jte jteVar) {
        this.a = jteVar;
        if (jteVar.m()) {
            to6.k("Default instance must be immutable.");
            throw null;
        }
        this.b = (jte) jteVar.d(4);
    }

    public final jte a() {
        boolean m = this.b.m();
        jte jteVar = this.b;
        if (m) {
            jteVar.getClass();
            o1f.c.a(jteVar.getClass()).zzf(jteVar);
            jteVar.j();
            jteVar = this.b;
        }
        jteVar.getClass();
        if (jte.c(jteVar, true)) {
            return jteVar;
        }
        throw new a5f();
    }

    public final void b() {
        if (this.b.m()) {
            return;
        }
        jte jteVar = (jte) this.a.d(4);
        o1f.c.a(jteVar.getClass()).zzg(jteVar, this.b);
        this.b = jteVar;
    }

    public final Object clone() {
        lre lreVar = (lre) this.a.d(5);
        boolean m = this.b.m();
        jte jteVar = this.b;
        if (m) {
            jteVar.getClass();
            o1f.c.a(jteVar.getClass()).zzf(jteVar);
            jteVar.j();
            jteVar = this.b;
        }
        lreVar.b = jteVar;
        return lreVar;
    }
}
