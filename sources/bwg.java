// default package

/* loaded from: classes.dex */
public abstract class bwg implements Cloneable {
    public final dwg a;
    public dwg b;
    public boolean c = false;

    public bwg(dwg dwgVar) {
        this.a = dwgVar;
        this.b = (dwg) dwgVar.a(4);
    }

    public final void a(dwg dwgVar) {
        b();
        dwg dwgVar2 = this.b;
        y6h y6hVar = y6h.c;
        y6hVar.getClass();
        y6hVar.a(dwgVar2.getClass()).d(dwgVar2, dwgVar);
    }

    public final void b() {
        if (this.c) {
            dwg dwgVar = (dwg) this.b.a(4);
            dwg dwgVar2 = this.b;
            y6h y6hVar = y6h.c;
            y6hVar.getClass();
            y6hVar.a(dwgVar.getClass()).d(dwgVar, dwgVar2);
            this.b = dwgVar;
            this.c = false;
        }
    }

    public final dwg c() {
        boolean z = this.c;
        dwg dwgVar = this.b;
        if (z) {
            return dwgVar;
        }
        y6h y6hVar = y6h.c;
        y6hVar.getClass();
        y6hVar.a(dwgVar.getClass()).b(dwgVar);
        this.c = true;
        return this.b;
    }

    public final /* synthetic */ Object clone() {
        bwg bwgVar = (bwg) this.a.a(5);
        bwgVar.a(c());
        return bwgVar;
    }
}
