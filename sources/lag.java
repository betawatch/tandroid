// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class lag implements Cloneable {
    public final jcg a;
    public jcg b;

    public lag(jcg jcgVar) {
        this.a = jcgVar;
        if (jcgVar.m()) {
            no6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (jcg) jcgVar.d(4);
    }

    public final jcg a() {
        boolean m = this.b.m();
        jcg jcgVar = this.b;
        if (m) {
            jcgVar.getClass();
            okg.c.a(jcgVar.getClass()).zzf(jcgVar);
            jcgVar.j();
            jcgVar = this.b;
        }
        jcgVar.getClass();
        if (jcg.c(jcgVar, true)) {
            return jcgVar;
        }
        throw new aog();
    }

    public final void b() {
        if (this.b.m()) {
            return;
        }
        jcg jcgVar = (jcg) this.a.d(4);
        okg.c.a(jcgVar.getClass()).zzg(jcgVar, this.b);
        this.b = jcgVar;
    }

    public final Object clone() {
        lag lagVar = (lag) this.a.d(5);
        boolean m = this.b.m();
        jcg jcgVar = this.b;
        if (m) {
            jcgVar.getClass();
            okg.c.a(jcgVar.getClass()).zzf(jcgVar);
            jcgVar.j();
            jcgVar = this.b;
        }
        lagVar.b = jcgVar;
        return lagVar;
    }
}
