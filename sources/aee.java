// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class aee implements Cloneable {
    public final yfe a;
    public yfe b;

    public aee(yfe yfeVar) {
        this.a = yfeVar;
        if (yfeVar.m()) {
            jh6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (yfe) yfeVar.d(4);
    }

    public final yfe a() {
        boolean m = this.b.m();
        yfe yfeVar = this.b;
        if (m) {
            yfeVar.getClass();
            eoe.c.a(yfeVar.getClass()).zzf(yfeVar);
            yfeVar.j();
            yfeVar = this.b;
        }
        yfeVar.getClass();
        if (yfe.c(yfeVar, true)) {
            return yfeVar;
        }
        throw new qre();
    }

    public final void b() {
        if (this.b.m()) {
            return;
        }
        yfe yfeVar = (yfe) this.a.d(4);
        eoe.c.a(yfeVar.getClass()).zzg(yfeVar, this.b);
        this.b = yfeVar;
    }

    public final Object clone() {
        aee aeeVar = (aee) this.a.d(5);
        boolean m = this.b.m();
        yfe yfeVar = this.b;
        if (m) {
            yfeVar.getClass();
            eoe.c.a(yfeVar.getClass()).zzf(yfeVar);
            yfeVar.j();
            yfeVar = this.b;
        }
        aeeVar.b = yfeVar;
        return aeeVar;
    }
}
