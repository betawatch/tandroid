// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ps5 extends vfc {
    public final vfc b;
    public Object c;
    public vfc d;

    public ps5(ls5 ls5Var) {
        super((byte) 0);
        ye9 ye9Var = ls5Var.e;
        ws5 ws5Var = ye9Var.a;
        if (ws5Var == null) {
            ws5Var = ye9Var.c();
            ye9Var.a = ws5Var;
        }
        this.b = ws5Var.iterator();
        this.c = null;
        this.d = my5.e;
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
            this.d = ((es5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new fs5(obj, this.d.next());
    }
}
