// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class c16 extends wtc {
    public final wtc b;
    public Object c;
    public wtc d;

    public c16(y06 y06Var) {
        super((byte) 0);
        this.b = y06Var.e.entrySet().iterator();
        this.c = null;
        this.d = n76.e;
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
            this.d = ((s06) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new t06(obj, this.d.next());
    }
}
