// default package

import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class eaa extends faa implements Iterator {
    public daa a;
    public boolean b = true;
    public final /* synthetic */ gaa c;

    public eaa(gaa gaaVar) {
        this.c = gaaVar;
    }

    @Override // faa
    public final void a(daa daaVar) {
        daa daaVar2 = this.a;
        if (daaVar == daaVar2) {
            daa daaVar3 = daaVar2.d;
            this.a = daaVar3;
            this.b = daaVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        daa daaVar = this.a;
        return (daaVar == null || daaVar.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            daa daaVar = this.c.a;
            this.a = daaVar;
            return daaVar;
        }
        daa daaVar2 = this.a;
        daa daaVar3 = daaVar2 != null ? daaVar2.c : null;
        this.a = daaVar3;
        return daaVar3;
    }
}
