// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class qsa implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ osa d;

    public qsa(osa osaVar) {
        this.d = osaVar;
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
        osa osaVar = this.d;
        return i < osaVar.a.size() || (!osaVar.b.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        osa osaVar = this.d;
        return i < osaVar.a.size() ? (Map.Entry) osaVar.a.get(this.a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            rmb.g("remove() was called before next()");
            return;
        }
        this.b = false;
        int i = osa.f;
        osa osaVar = this.d;
        osaVar.c();
        if (this.a >= osaVar.a.size()) {
            a().remove();
            return;
        }
        int i2 = this.a;
        this.a = i2 - 1;
        osaVar.i(i2);
    }
}
