// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class psa implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ nsa d;

    public psa(nsa nsaVar) {
        this.d = nsaVar;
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
        nsa nsaVar = this.d;
        return i < nsaVar.a.size() || (!nsaVar.b.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        nsa nsaVar = this.d;
        return i < nsaVar.a.size() ? (Map.Entry) nsaVar.a.get(this.a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            qmb.g("remove() was called before next()");
            return;
        }
        this.b = false;
        int i = nsa.f;
        nsa nsaVar = this.d;
        nsaVar.c();
        if (this.a >= nsaVar.a.size()) {
            a().remove();
            return;
        }
        int i2 = this.a;
        this.a = i2 - 1;
        nsaVar.i(i2);
    }
}
