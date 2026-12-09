// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hu5 extends lic {
    public final lic b;
    public Object c;
    public lic d;

    public hu5(du5 du5Var) {
        super((byte) 0);
        rh9 rh9Var = du5Var.e;
        ou5 ou5Var = rh9Var.a;
        if (ou5Var == null) {
            ou5Var = rh9Var.c();
            rh9Var.a = ou5Var;
        }
        this.b = ou5Var.iterator();
        this.c = null;
        this.d = f06.e;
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
            this.d = ((wt5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new xt5(obj, this.d.next());
    }
}
