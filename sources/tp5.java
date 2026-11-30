// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tp5 extends mcc {
    public final mcc b;
    public Object c;
    public mcc d;

    public tp5(pp5 pp5Var) {
        super((byte) 0);
        wb9 wb9Var = pp5Var.e;
        aq5 aq5Var = wb9Var.a;
        if (aq5Var == null) {
            aq5Var = wb9Var.c();
            wb9Var.a = aq5Var;
        }
        this.b = aq5Var.iterator();
        this.c = null;
        this.d = pv5.e;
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
            this.d = ((ip5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new jp5(obj, this.d.next());
    }
}
