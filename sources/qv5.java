// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class qv5 extends xmc {
    public final xmc b;
    public Object c;
    public xmc d;

    public qv5(mv5 mv5Var) {
        super((byte) 0);
        lk9 lk9Var = mv5Var.e;
        xv5 xv5Var = lk9Var.a;
        if (xv5Var == null) {
            xv5Var = lk9Var.c();
            lk9Var.a = xv5Var;
        }
        this.b = xv5Var.iterator();
        this.c = null;
        this.d = p16.e;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d.hasNext() || this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.b.next();
            this.c = entry.getKey();
            this.d = ((fv5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new gv5(obj, this.d.next());
    }
}
