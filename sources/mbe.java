// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class mbe implements Cloneable {
    public final kde a;
    public kde b;

    public mbe(kde kdeVar) {
        this.a = kdeVar;
        if (kdeVar.m()) {
            pf6.i("Default instance must be immutable.");
            throw null;
        }
        this.b = (kde) kdeVar.d(4);
    }

    public final kde a() {
        boolean m = this.b.m();
        kde kdeVar = this.b;
        if (m) {
            kdeVar.getClass();
            qle.c.a(kdeVar.getClass()).zzf(kdeVar);
            kdeVar.j();
            kdeVar = this.b;
        }
        kdeVar.getClass();
        if (kde.c(kdeVar, true)) {
            return kdeVar;
        }
        throw new cpe();
    }

    public final void b() {
        if (this.b.m()) {
            return;
        }
        kde kdeVar = (kde) this.a.d(4);
        qle.c.a(kdeVar.getClass()).zzg(kdeVar, this.b);
        this.b = kdeVar;
    }

    public final Object clone() {
        mbe mbeVar = (mbe) this.a.d(5);
        boolean m = this.b.m();
        kde kdeVar = this.b;
        if (m) {
            kdeVar.getClass();
            qle.c.a(kdeVar.getClass()).zzf(kdeVar);
            kdeVar.j();
            kdeVar = this.b;
        }
        mbeVar.b = kdeVar;
        return mbeVar;
    }
}
