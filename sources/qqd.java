// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qqd extends drd {
    public final transient drd r;

    public qqd(drd drdVar) {
        super((byte) 4);
        this.r = drdVar;
    }

    @Override // drd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        drd drdVar = this.r;
        t9f.a(i, drdVar.size());
        return drdVar.get((drdVar.size() - 1) - i);
    }

    @Override // drd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // drd, java.util.List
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

    @Override // drd
    public final drd y() {
        return this.r;
    }

    @Override // drd, java.util.List
    /* renamed from: z */
    public final drd subList(int i, int i2) {
        drd drdVar = this.r;
        t9f.b(i, i2, drdVar.size());
        return drdVar.subList(drdVar.size() - i2, drdVar.size() - i).y();
    }
}
