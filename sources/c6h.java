// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class c6h implements Cloneable {
    public final a8h a;
    public a8h b;

    public c6h(a8h a8hVar) {
        this.a = a8hVar;
        if (a8hVar.m()) {
            ej6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (a8h) a8hVar.d(4);
    }

    public final a8h a() {
        boolean m = this.b.m();
        a8h a8hVar = this.b;
        if (m) {
            a8hVar.getClass();
            egh.c.a(a8hVar.getClass()).zzf(a8hVar);
            a8hVar.j();
            a8hVar = this.b;
        }
        a8hVar.getClass();
        if (a8h.c(a8hVar, true)) {
            return a8hVar;
        }
        throw new qjh();
    }

    public final void b() {
        if (this.b.m()) {
            return;
        }
        a8h a8hVar = (a8h) this.a.d(4);
        egh.c.a(a8hVar.getClass()).zzg(a8hVar, this.b);
        this.b = a8hVar;
    }

    public final Object clone() {
        c6h c6hVar = (c6h) this.a.d(5);
        boolean m = this.b.m();
        a8h a8hVar = this.b;
        if (m) {
            a8hVar.getClass();
            egh.c.a(a8hVar.getClass()).zzf(a8hVar);
            a8hVar.j();
            a8hVar = this.b;
        }
        c6hVar.b = a8hVar;
        return c6hVar;
    }
}
