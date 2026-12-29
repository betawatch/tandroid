// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mv5 extends s8f {
    public int b;
    public Object c;
    public final /* synthetic */ s8f d;

    public mv5(s8f s8fVar) {
        super((byte) 0);
        this.d = s8fVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b > 0 || this.d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            o08 o08Var = (o08) this.d.next();
            this.c = o08Var.a;
            i = o08Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
