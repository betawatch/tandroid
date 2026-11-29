// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class f8e implements Cloneable {
    public final dae a;
    public dae b;

    public f8e(dae daeVar) {
        this.a = daeVar;
        if (daeVar.m()) {
            no5.i("Default instance must be immutable.");
            throw null;
        }
        this.b = (dae) daeVar.d(4);
    }

    public final dae a() {
        boolean m = this.b.m();
        dae daeVar = this.b;
        if (m) {
            daeVar.getClass();
            jie.c.a(daeVar.getClass()).zzf(daeVar);
            daeVar.j();
            daeVar = this.b;
        }
        daeVar.getClass();
        if (dae.c(daeVar, true)) {
            return daeVar;
        }
        throw new vle();
    }

    public final void b() {
        if (this.b.m()) {
            return;
        }
        dae daeVar = (dae) this.a.d(4);
        jie.c.a(daeVar.getClass()).zzg(daeVar, this.b);
        this.b = daeVar;
    }

    public final Object clone() {
        f8e f8eVar = (f8e) this.a.d(5);
        boolean m = this.b.m();
        dae daeVar = this.b;
        if (m) {
            daeVar.getClass();
            jie.c.a(daeVar.getClass()).zzf(daeVar);
            daeVar.j();
            daeVar = this.b;
        }
        f8eVar.b = daeVar;
        return f8eVar;
    }
}
