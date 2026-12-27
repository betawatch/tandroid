// default package

import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class caa extends faa implements Iterator {
    public daa a;
    public daa b;
    public final /* synthetic */ byte c;

    public caa(daa daaVar, daa daaVar2, byte b) {
        this.c = b;
        this.a = daaVar2;
        this.b = daaVar;
    }

    @Override // faa
    public final void a(daa daaVar) {
        daa daaVar2;
        daa daaVar3 = this.a;
        daa daaVar4 = null;
        if (daaVar3 == daaVar && daaVar == this.b) {
            this.b = null;
            this.a = null;
            daaVar3 = null;
        }
        daa daaVar5 = daaVar3;
        if (daaVar3 == daaVar) {
            switch (this.c) {
                case 0:
                    daaVar2 = daaVar3.d;
                    break;
                default:
                    daaVar2 = daaVar3.c;
                    break;
            }
            daaVar5 = daaVar2;
            this.a = daaVar5;
        }
        daa daaVar6 = this.b;
        if (daaVar6 == daaVar) {
            if (daaVar6 != daaVar5 && daaVar5 != null) {
                daaVar4 = b(daaVar6);
            }
            this.b = daaVar4;
        }
    }

    public final daa b(daa daaVar) {
        switch (this.c) {
            case 0:
                return daaVar.c;
            default:
                return daaVar.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        daa daaVar = this.b;
        daa daaVar2 = this.a;
        this.b = (daaVar == daaVar2 || daaVar2 == null) ? null : b(daaVar);
        return daaVar;
    }
}
