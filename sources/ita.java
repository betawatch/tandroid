// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ita implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ gta d;

    public ita(gta gtaVar) {
        this.d = gtaVar;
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
        gta gtaVar = this.d;
        return i < gtaVar.a.size() || (!gtaVar.b.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        gta gtaVar = this.d;
        return i < gtaVar.a.size() ? (Map.Entry) gtaVar.a.get(this.a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            jnb.g("remove() was called before next()");
            return;
        }
        this.b = false;
        int i = gta.f;
        gta gtaVar = this.d;
        gtaVar.c();
        if (this.a >= gtaVar.a.size()) {
            a().remove();
            return;
        }
        int i2 = this.a;
        this.a = i2 - 1;
        gtaVar.i(i2);
    }
}
