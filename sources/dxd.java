// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class dxd extends qxd {
    public final transient qxd r;

    public dxd(qxd qxdVar) {
        super((byte) 4);
        this.r = qxdVar;
    }

    @Override // qxd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        qxd qxdVar = this.r;
        mgf.a(i, qxdVar.size());
        return qxdVar.get((qxdVar.size() - 1) - i);
    }

    @Override // qxd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // qxd, java.util.List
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

    @Override // qxd
    public final qxd y() {
        return this.r;
    }

    @Override // qxd, java.util.List
    /* renamed from: z */
    public final qxd subList(int i, int i2) {
        qxd qxdVar = this.r;
        mgf.b(i, i2, qxdVar.size());
        return qxdVar.subList(qxdVar.size() - i2, qxdVar.size() - i).y();
    }
}
