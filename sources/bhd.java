// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bhd extends lhd {
    public final transient lhd r;

    public bhd(lhd lhdVar) {
        super((byte) 3);
        this.r = lhdVar;
    }

    @Override // lhd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        lhd lhdVar = this.r;
        qef.a(i, lhdVar.size());
        return lhdVar.get((lhdVar.size() - 1) - i);
    }

    @Override // lhd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // lhd, java.util.List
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

    @Override // lhd
    public final lhd y() {
        return this.r;
    }

    @Override // lhd, java.util.List
    /* renamed from: z */
    public final lhd subList(int i, int i2) {
        lhd lhdVar = this.r;
        qef.b(i, i2, lhdVar.size());
        return lhdVar.subList(lhdVar.size() - i2, lhdVar.size() - i).y();
    }
}
