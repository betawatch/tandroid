// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sed extends cfd {
    public final transient cfd r;

    public sed(cfd cfdVar) {
        super((byte) 3);
        this.r = cfdVar;
    }

    @Override // cfd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        cfd cfdVar = this.r;
        ecf.a(i, cfdVar.size());
        return cfdVar.get((cfdVar.size() - 1) - i);
    }

    @Override // cfd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // cfd, java.util.List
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

    @Override // cfd
    public final cfd y() {
        return this.r;
    }

    @Override // cfd, java.util.List
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final cfd subList(int i, int i2) {
        cfd cfdVar = this.r;
        ecf.b(i, i2, cfdVar.size());
        return cfdVar.subList(cfdVar.size() - i2, cfdVar.size() - i).y();
    }
}
