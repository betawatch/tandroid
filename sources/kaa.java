// default package

import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class kaa extends naa implements Iterator {
    public laa a;
    public laa b;
    public final /* synthetic */ byte c;

    public kaa(laa laaVar, laa laaVar2, byte b) {
        this.c = b;
        this.a = laaVar2;
        this.b = laaVar;
    }

    @Override // naa
    public final void a(laa laaVar) {
        laa laaVar2;
        laa laaVar3 = this.a;
        laa laaVar4 = null;
        if (laaVar3 == laaVar && laaVar == this.b) {
            this.b = null;
            this.a = null;
            laaVar3 = null;
        }
        laa laaVar5 = laaVar3;
        if (laaVar3 == laaVar) {
            switch (this.c) {
                case 0:
                    laaVar2 = laaVar3.d;
                    break;
                default:
                    laaVar2 = laaVar3.c;
                    break;
            }
            laaVar5 = laaVar2;
            this.a = laaVar5;
        }
        laa laaVar6 = this.b;
        if (laaVar6 == laaVar) {
            if (laaVar6 != laaVar5 && laaVar5 != null) {
                laaVar4 = b(laaVar6);
            }
            this.b = laaVar4;
        }
    }

    public final laa b(laa laaVar) {
        switch (this.c) {
            case 0:
                return laaVar.c;
            default:
                return laaVar.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        laa laaVar = this.b;
        laa laaVar2 = this.a;
        this.b = (laaVar == laaVar2 || laaVar2 == null) ? null : b(laaVar);
        return laaVar;
    }
}
