// default package

import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kv5 extends s8f {
    public final s8f b;
    public Object c;
    public s8f d;

    public kv5(gv5 gv5Var) {
        super((byte) 0);
        this.b = gv5Var.e.entrySet().iterator();
        this.c = null;
        this.d = r16.e;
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
            this.d = ((av5) entry.getValue()).iterator();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new bv5(obj, this.d.next());
    }
}
