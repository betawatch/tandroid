// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class acg implements Cloneable {
    public final ydg a;
    public ydg b;

    public acg(ydg ydgVar) {
        this.a = ydgVar;
        if (ydgVar.m()) {
            po6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (ydg) ydgVar.d(4);
    }

    public final ydg a() {
        boolean m = this.b.m();
        ydg ydgVar = this.b;
        if (m) {
            ydgVar.getClass();
            dmg.c.a(ydgVar.getClass()).zzf(ydgVar);
            ydgVar.j();
            ydgVar = this.b;
        }
        ydgVar.getClass();
        if (ydg.c(ydgVar, true)) {
            return ydgVar;
        }
        throw new ppg();
    }

    public final void b() {
        if (this.b.m()) {
            return;
        }
        ydg ydgVar = (ydg) this.a.d(4);
        dmg.c.a(ydgVar.getClass()).zzg(ydgVar, this.b);
        this.b = ydgVar;
    }

    public final Object clone() {
        acg acgVar = (acg) this.a.d(5);
        boolean m = this.b.m();
        ydg ydgVar = this.b;
        if (m) {
            ydgVar.getClass();
            dmg.c.a(ydgVar.getClass()).zzf(ydgVar);
            ydgVar.j();
            ydgVar = this.b;
        }
        acgVar.b = ydgVar;
        return acgVar;
    }
}
