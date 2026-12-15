// default package

import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class k1a extends l1a implements Iterator {
    public j1a a;
    public boolean b = true;
    public final /* synthetic */ m1a c;

    public k1a(m1a m1aVar) {
        this.c = m1aVar;
    }

    @Override // l1a
    public final void a(j1a j1aVar) {
        j1a j1aVar2 = this.a;
        if (j1aVar == j1aVar2) {
            j1a j1aVar3 = j1aVar2.d;
            this.a = j1aVar3;
            this.b = j1aVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        j1a j1aVar = this.a;
        return (j1aVar == null || j1aVar.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            j1a j1aVar = this.c.a;
            this.a = j1aVar;
            return j1aVar;
        }
        j1a j1aVar2 = this.a;
        j1a j1aVar3 = j1aVar2 != null ? j1aVar2.c : null;
        this.a = j1aVar3;
        return j1aVar3;
    }
}
