// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class nbe implements Cloneable {
    public final lde a;
    public lde b;

    public nbe(lde ldeVar) {
        this.a = ldeVar;
        if (ldeVar.m()) {
            of6.i("Default instance must be immutable.");
            throw null;
        }
        this.b = (lde) ldeVar.d(4);
    }

    public final lde a() {
        boolean m = this.b.m();
        lde ldeVar = this.b;
        if (m) {
            ldeVar.getClass();
            rle.c.a(ldeVar.getClass()).zzf(ldeVar);
            ldeVar.j();
            ldeVar = this.b;
        }
        ldeVar.getClass();
        if (lde.c(ldeVar, true)) {
            return ldeVar;
        }
        throw new dpe();
    }

    public final void b() {
        if (this.b.m()) {
            return;
        }
        lde ldeVar = (lde) this.a.d(4);
        rle.c.a(ldeVar.getClass()).zzg(ldeVar, this.b);
        this.b = ldeVar;
    }

    public final Object clone() {
        nbe nbeVar = (nbe) this.a.d(5);
        boolean m = this.b.m();
        lde ldeVar = this.b;
        if (m) {
            ldeVar.getClass();
            rle.c.a(ldeVar.getClass()).zzf(ldeVar);
            ldeVar.j();
            ldeVar = this.b;
        }
        nbeVar.b = ldeVar;
        return nbeVar;
    }
}
