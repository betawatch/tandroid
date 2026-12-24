// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class use implements Cloneable {
    public final sue a;
    public sue b;

    public use(sue sueVar) {
        this.a = sueVar;
        if (sueVar.m()) {
            wo6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (sue) sueVar.d(4);
    }

    public final sue a() {
        boolean m = this.b.m();
        sue sueVar = this.b;
        if (m) {
            sueVar.getClass();
            x2f.c.a(sueVar.getClass()).zzf(sueVar);
            sueVar.j();
            sueVar = this.b;
        }
        sueVar.getClass();
        if (sue.c(sueVar, true)) {
            return sueVar;
        }
        throw new j6f();
    }

    public final void b() {
        if (this.b.m()) {
            return;
        }
        sue sueVar = (sue) this.a.d(4);
        x2f.c.a(sueVar.getClass()).zzg(sueVar, this.b);
        this.b = sueVar;
    }

    public final Object clone() {
        use useVar = (use) this.a.d(5);
        boolean m = this.b.m();
        sue sueVar = this.b;
        if (m) {
            sueVar.getClass();
            x2f.c.a(sueVar.getClass()).zzf(sueVar);
            sueVar.j();
            sueVar = this.b;
        }
        useVar.b = sueVar;
        return useVar;
    }
}
