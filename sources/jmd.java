// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jmd extends tmd {
    public final transient tmd r;

    public jmd(tmd tmdVar) {
        super((byte) 3);
        this.r = tmdVar;
    }

    @Override // tmd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        tmd tmdVar = this.r;
        hkf.a(i, tmdVar.size());
        return tmdVar.get((tmdVar.size() - 1) - i);
    }

    @Override // tmd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // tmd, java.util.List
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

    @Override // tmd
    public final tmd y() {
        return this.r;
    }

    @Override // tmd, java.util.List
    /* renamed from: z */
    public final tmd subList(int i, int i2) {
        tmd tmdVar = this.r;
        hkf.b(i, i2, tmdVar.size());
        return tmdVar.subList(tmdVar.size() - i2, tmdVar.size() - i).y();
    }
}
