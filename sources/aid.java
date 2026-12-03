// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class aid extends kid {
    public final transient kid r;

    public aid(kid kidVar) {
        super((byte) 3);
        this.r = kidVar;
    }

    @Override // kid, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        kid kidVar = this.r;
        qff.a(i, kidVar.size());
        return kidVar.get((kidVar.size() - 1) - i);
    }

    @Override // kid, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // kid, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.r.indexOf(obj);
        if (indexOf >= 0) {
            return (r1.size() - 1) - indexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.size();
    }

    @Override // kid
    public final kid y() {
        return this.r;
    }

    @Override // kid, java.util.List
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final kid subList(int i, int i2) {
        kid kidVar = this.r;
        qff.b(i, i2, kidVar.size());
        return kidVar.subList(kidVar.size() - i2, kidVar.size() - i).y();
    }
}
