// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class lmd extends vmd {
    public final transient vmd r;

    public lmd(vmd vmdVar) {
        super((byte) 3);
        this.r = vmdVar;
    }

    @Override // vmd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        vmd vmdVar = this.r;
        jkf.a(i, vmdVar.size());
        return vmdVar.get((vmdVar.size() - 1) - i);
    }

    @Override // vmd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // vmd, java.util.List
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

    @Override // vmd
    public final vmd y() {
        return this.r;
    }

    @Override // vmd, java.util.List
    /* renamed from: z */
    public final vmd subList(int i, int i2) {
        vmd vmdVar = this.r;
        jkf.b(i, i2, vmdVar.size());
        return vmdVar.subList(vmdVar.size() - i2, vmdVar.size() - i).y();
    }
}
