// default package

import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class maa extends naa implements Iterator {
    public laa a;
    public boolean b = true;
    public final /* synthetic */ oaa c;

    public maa(oaa oaaVar) {
        this.c = oaaVar;
    }

    @Override // naa
    public final void a(laa laaVar) {
        laa laaVar2 = this.a;
        if (laaVar == laaVar2) {
            laa laaVar3 = laaVar2.d;
            this.a = laaVar3;
            this.b = laaVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        laa laaVar = this.a;
        return (laaVar == null || laaVar.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            laa laaVar = this.c.a;
            this.a = laaVar;
            return laaVar;
        }
        laa laaVar2 = this.a;
        laa laaVar3 = laaVar2 != null ? laaVar2.c : null;
        this.a = laaVar3;
        return laaVar3;
    }
}
