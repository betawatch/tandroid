// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class amd extends kmd {
    public final transient kmd r;

    public amd(kmd kmdVar) {
        super((byte) 3);
        this.r = kmdVar;
    }

    @Override // kmd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        kmd kmdVar = this.r;
        xjf.a(i, kmdVar.size());
        return kmdVar.get((kmdVar.size() - 1) - i);
    }

    @Override // kmd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // kmd, java.util.List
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

    @Override // kmd
    public final kmd y() {
        return this.r;
    }

    @Override // kmd, java.util.List
    /* renamed from: z */
    public final kmd subList(int i, int i2) {
        kmd kmdVar = this.r;
        xjf.b(i, i2, kmdVar.size());
        return kmdVar.subList(kmdVar.size() - i2, kmdVar.size() - i).y();
    }
}
