// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class cde implements Cloneable {
    public final afe a;
    public afe b;

    public cde(afe afeVar) {
        this.a = afeVar;
        if (afeVar.m()) {
            zf6.i("Default instance must be immutable.");
            throw null;
        }
        this.b = (afe) afeVar.d(4);
    }

    public final afe a() {
        boolean m = this.b.m();
        afe afeVar = this.b;
        if (m) {
            afeVar.getClass();
            fne.c.a(afeVar.getClass()).zzf(afeVar);
            afeVar.j();
            afeVar = this.b;
        }
        afeVar.getClass();
        if (afe.c(afeVar, true)) {
            return afeVar;
        }
        throw new sqe();
    }

    public final void b() {
        if (this.b.m()) {
            return;
        }
        afe afeVar = (afe) this.a.d(4);
        fne.c.a(afeVar.getClass()).zzg(afeVar, this.b);
        this.b = afeVar;
    }

    public final Object clone() {
        cde cdeVar = (cde) this.a.d(5);
        boolean m = this.b.m();
        afe afeVar = this.b;
        if (m) {
            afeVar.getClass();
            fne.c.a(afeVar.getClass()).zzf(afeVar);
            afeVar.j();
            afeVar = this.b;
        }
        cdeVar.b = afeVar;
        return cdeVar;
    }
}
