// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dt5 extends rhc {
    public final rhc b;
    public Object c;
    public rhc d;

    public dt5(zs5 zs5Var) {
        super((byte) 0);
        ng9 ng9Var = zs5Var.e;
        kt5 kt5Var = ng9Var.a;
        if (kt5Var == null) {
            kt5Var = ng9Var.c();
            ng9Var.a = kt5Var;
        }
        this.b = kt5Var.iterator();
        this.c = null;
        this.d = bz5.e;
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
            this.d = ((ss5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new ts5(obj, this.d.next());
    }
}
