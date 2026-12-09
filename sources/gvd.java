// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gvd extends tvd {
    public final transient tvd r;

    public gvd(tvd tvdVar) {
        super((byte) 4);
        this.r = tvdVar;
    }

    @Override // tvd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        tvd tvdVar = this.r;
        pef.a(i, tvdVar.size());
        return tvdVar.get((tvdVar.size() - 1) - i);
    }

    @Override // tvd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // tvd, java.util.List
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

    @Override // tvd
    public final tvd y() {
        return this.r;
    }

    @Override // tvd, java.util.List
    /* renamed from: z */
    public final tvd subList(int i, int i2) {
        tvd tvdVar = this.r;
        pef.b(i, i2, tvdVar.size());
        return tvdVar.subList(tvdVar.size() - i2, tvdVar.size() - i).y();
    }
}
