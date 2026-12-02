// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class os5 extends vfc {
    public final vfc b;
    public Object c;
    public vfc d;

    public os5(ks5 ks5Var) {
        super((byte) 0);
        ye9 ye9Var = ks5Var.e;
        vs5 vs5Var = ye9Var.a;
        if (vs5Var == null) {
            vs5Var = ye9Var.c();
            ye9Var.a = vs5Var;
        }
        this.b = vs5Var.iterator();
        this.c = null;
        this.d = ly5.e;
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
            this.d = ((ds5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new es5(obj, this.d.next());
    }
}
