// default package

import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class m1a extends n1a implements Iterator {
    public l1a a;
    public boolean b = true;
    public final /* synthetic */ o1a c;

    public m1a(o1a o1aVar) {
        this.c = o1aVar;
    }

    @Override // n1a
    public final void a(l1a l1aVar) {
        l1a l1aVar2 = this.a;
        if (l1aVar == l1aVar2) {
            l1a l1aVar3 = l1aVar2.d;
            this.a = l1aVar3;
            this.b = l1aVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        l1a l1aVar = this.a;
        return (l1aVar == null || l1aVar.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            l1a l1aVar = this.c.a;
            this.a = l1aVar;
            return l1aVar;
        }
        l1a l1aVar2 = this.a;
        l1a l1aVar3 = l1aVar2 != null ? l1aVar2.c : null;
        this.a = l1aVar3;
        return l1aVar3;
    }
}
