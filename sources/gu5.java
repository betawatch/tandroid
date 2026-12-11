// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gu5 extends bic {
    public final bic b;
    public Object c;
    public bic d;

    public gu5(cu5 cu5Var) {
        super((byte) 0);
        ih9 ih9Var = cu5Var.e;
        nu5 nu5Var = ih9Var.a;
        if (nu5Var == null) {
            nu5Var = ih9Var.c();
            ih9Var.a = nu5Var;
        }
        this.b = nu5Var.iterator();
        this.c = null;
        this.d = d06.e;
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
            this.d = ((vt5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new wt5(obj, this.d.next());
    }
}
