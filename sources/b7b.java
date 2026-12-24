// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class b7b implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ z6b d;

    public b7b(z6b z6bVar) {
        this.d = z6bVar;
    }

    public final Iterator a() {
        Iterator it = this.c;
        if (it != null) {
            return it;
        }
        Iterator it2 = this.d.b.entrySet().iterator();
        this.c = it2;
        return it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.a + 1;
        z6b z6bVar = this.d;
        return i < z6bVar.a.size() || (!z6bVar.b.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        z6b z6bVar = this.d;
        return i < z6bVar.a.size() ? (Map.Entry) z6bVar.a.get(this.a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            w5c.h("remove() was called before next()");
            return;
        }
        this.b = false;
        int i = z6b.f;
        z6b z6bVar = this.d;
        z6bVar.c();
        if (this.a >= z6bVar.a.size()) {
            a().remove();
            return;
        }
        int i2 = this.a;
        this.a = i2 - 1;
        z6bVar.i(i2);
    }
}
