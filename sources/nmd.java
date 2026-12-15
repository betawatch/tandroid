// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nmd extends xmd {
    public final transient xmd r;

    public nmd(xmd xmdVar) {
        super((byte) 3);
        this.r = xmdVar;
    }

    @Override // xmd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        xmd xmdVar = this.r;
        lkf.a(i, xmdVar.size());
        return xmdVar.get((xmdVar.size() - 1) - i);
    }

    @Override // xmd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // xmd, java.util.List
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

    @Override // xmd
    public final xmd y() {
        return this.r;
    }

    @Override // xmd, java.util.List
    /* renamed from: z */
    public final xmd subList(int i, int i2) {
        xmd xmdVar = this.r;
        lkf.b(i, i2, xmdVar.size());
        return xmdVar.subList(xmdVar.size() - i2, xmdVar.size() - i).y();
    }
}
