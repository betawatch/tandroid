// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class chd extends mhd {
    public final transient mhd r;

    public chd(mhd mhdVar) {
        super((byte) 3);
        this.r = mhdVar;
    }

    @Override // mhd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        mhd mhdVar = this.r;
        ref.a(i, mhdVar.size());
        return mhdVar.get((mhdVar.size() - 1) - i);
    }

    @Override // mhd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // mhd, java.util.List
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

    @Override // mhd
    public final mhd y() {
        return this.r;
    }

    @Override // mhd, java.util.List
    /* renamed from: z */
    public final mhd subList(int i, int i2) {
        mhd mhdVar = this.r;
        ref.b(i, i2, mhdVar.size());
        return mhdVar.subList(mhdVar.size() - i2, mhdVar.size() - i).y();
    }
}
