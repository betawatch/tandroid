// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class jdh implements Cloneable {
    public final hfh a;
    public hfh b;

    public jdh(hfh hfhVar) {
        this.a = hfhVar;
        if (hfhVar.m()) {
            ld6.l("Default instance must be immutable.");
            throw null;
        }
        this.b = (hfh) hfhVar.d(4);
    }

    public final hfh a() {
        boolean m = this.b.m();
        hfh hfhVar = this.b;
        if (m) {
            hfhVar.getClass();
            mnh.c.a(hfhVar.getClass()).zzf(hfhVar);
            hfhVar.j();
            hfhVar = this.b;
        }
        hfhVar.getClass();
        if (hfh.c(hfhVar, true)) {
            return hfhVar;
        }
        throw new xqh();
    }

    public final void b() {
        if (this.b.m()) {
            return;
        }
        hfh hfhVar = (hfh) this.a.d(4);
        mnh.c.a(hfhVar.getClass()).zzg(hfhVar, this.b);
        this.b = hfhVar;
    }

    public final Object clone() {
        jdh jdhVar = (jdh) this.a.d(5);
        boolean m = this.b.m();
        hfh hfhVar = this.b;
        if (m) {
            hfhVar.getClass();
            mnh.c.a(hfhVar.getClass()).zzf(hfhVar);
            hfhVar.j();
            hfhVar = this.b;
        }
        jdhVar.b = hfhVar;
        return jdhVar;
    }
}
