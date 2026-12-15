// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class dv5 extends bkc {
    public final bkc b;
    public Object c;
    public bkc d;

    public dv5(zu5 zu5Var) {
        super((byte) 0);
        ni9 ni9Var = zu5Var.e;
        kv5 kv5Var = ni9Var.a;
        if (kv5Var == null) {
            kv5Var = ni9Var.c();
            ni9Var.a = kv5Var;
        }
        this.b = kv5Var.iterator();
        this.c = null;
        this.d = b16.e;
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
            this.d = ((su5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new tu5(obj, this.d.next());
    }
}
