// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class kpd extends xpd {
    public final transient xpd r;

    public kpd(xpd xpdVar) {
        super((byte) 4);
        this.r = xpdVar;
    }

    @Override // xpd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        xpd xpdVar = this.r;
        m8f.a(i, xpdVar.size());
        return xpdVar.get((xpdVar.size() - 1) - i);
    }

    @Override // xpd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // xpd, java.util.List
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

    @Override // xpd
    public final xpd y() {
        return this.r;
    }

    @Override // xpd, java.util.List
    /* renamed from: z */
    public final xpd subList(int i, int i2) {
        xpd xpdVar = this.r;
        m8f.b(i, i2, xpdVar.size());
        return xpdVar.subList(xpdVar.size() - i2, xpdVar.size() - i).y();
    }
}
