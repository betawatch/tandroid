// default package

/* loaded from: classes.dex */
public abstract class dtf implements Cloneable {
    public final ftf a;
    public ftf b;
    public boolean c = false;

    public dtf(ftf ftfVar) {
        this.a = ftfVar;
        this.b = (ftf) ftfVar.a(4);
    }

    public final void a(ftf ftfVar) {
        b();
        ftf ftfVar2 = this.b;
        b4g b4gVar = b4g.c;
        b4gVar.getClass();
        b4gVar.a(ftfVar2.getClass()).d(ftfVar2, ftfVar);
    }

    public final void b() {
        if (this.c) {
            ftf ftfVar = (ftf) this.b.a(4);
            ftf ftfVar2 = this.b;
            b4g b4gVar = b4g.c;
            b4gVar.getClass();
            b4gVar.a(ftfVar.getClass()).d(ftfVar, ftfVar2);
            this.b = ftfVar;
            this.c = false;
        }
    }

    public final ftf c() {
        boolean z = this.c;
        ftf ftfVar = this.b;
        if (z) {
            return ftfVar;
        }
        b4g b4gVar = b4g.c;
        b4gVar.getClass();
        b4gVar.a(ftfVar.getClass()).b(ftfVar);
        this.c = true;
        return this.b;
    }

    public final /* synthetic */ Object clone() {
        dtf dtfVar = (dtf) this.a.a(5);
        dtfVar.a(c());
        return dtfVar;
    }
}
