// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class l9e implements Cloneable {
    public final jbe a;
    public jbe b;

    public l9e(jbe jbeVar) {
        this.a = jbeVar;
        if (jbeVar.m()) {
            wd6.i("Default instance must be immutable.");
            throw null;
        }
        this.b = (jbe) jbeVar.d(4);
    }

    public final jbe a() {
        boolean m = this.b.m();
        jbe jbeVar = this.b;
        if (m) {
            jbeVar.getClass();
            pje.c.a(jbeVar.getClass()).zzf(jbeVar);
            jbeVar.j();
            jbeVar = this.b;
        }
        jbeVar.getClass();
        if (jbe.c(jbeVar, true)) {
            return jbeVar;
        }
        throw new bne();
    }

    public final void b() {
        if (this.b.m()) {
            return;
        }
        jbe jbeVar = (jbe) this.a.d(4);
        pje.c.a(jbeVar.getClass()).zzg(jbeVar, this.b);
        this.b = jbeVar;
    }

    public final Object clone() {
        l9e l9eVar = (l9e) this.a.d(5);
        boolean m = this.b.m();
        jbe jbeVar = this.b;
        if (m) {
            jbeVar.getClass();
            pje.c.a(jbeVar.getClass()).zzf(jbeVar);
            jbeVar.j();
            jbeVar = this.b;
        }
        l9eVar.b = jbeVar;
        return l9eVar;
    }
}
