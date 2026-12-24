// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class g16 extends fvc {
    public final fvc b;
    public Object c;
    public fvc d;

    public g16(c16 c16Var) {
        super((byte) 0);
        this.b = c16Var.e.entrySet().iterator();
        this.c = null;
        this.d = q76.e;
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
            this.d = ((w06) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new x06(obj, this.d.next());
    }
}
