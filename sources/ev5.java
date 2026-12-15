// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ev5 extends dkc {
    public final dkc b;
    public Object c;
    public dkc d;

    public ev5(av5 av5Var) {
        super((byte) 0);
        oi9 oi9Var = av5Var.e;
        lv5 lv5Var = oi9Var.a;
        if (lv5Var == null) {
            lv5Var = oi9Var.c();
            oi9Var.a = lv5Var;
        }
        this.b = lv5Var.iterator();
        this.c = null;
        this.d = c16.e;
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
            this.d = ((tu5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new uu5(obj, this.d.next());
    }
}
