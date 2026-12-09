// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class okd extends ykd {
    public final transient ykd r;

    public okd(ykd ykdVar) {
        super((byte) 3);
        this.r = ykdVar;
    }

    @Override // ykd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        ykd ykdVar = this.r;
        kif.a(i, ykdVar.size());
        return ykdVar.get((ykdVar.size() - 1) - i);
    }

    @Override // ykd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // ykd, java.util.List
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

    @Override // ykd
    public final ykd y() {
        return this.r;
    }

    @Override // ykd, java.util.List
    /* renamed from: z */
    public final ykd subList(int i, int i2) {
        ykd ykdVar = this.r;
        kif.b(i, i2, ykdVar.size());
        return ykdVar.subList(ykdVar.size() - i2, ykdVar.size() - i).y();
    }
}
