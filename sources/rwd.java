// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rwd extends exd {
    public final transient exd r;

    public rwd(exd exdVar) {
        super((byte) 4);
        this.r = exdVar;
    }

    @Override // exd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        exd exdVar = this.r;
        agf.a(i, exdVar.size());
        return exdVar.get((exdVar.size() - 1) - i);
    }

    @Override // exd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // exd, java.util.List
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

    @Override // exd
    public final exd y() {
        return this.r;
    }

    @Override // exd, java.util.List
    /* renamed from: z */
    public final exd subList(int i, int i2) {
        exd exdVar = this.r;
        agf.b(i, i2, exdVar.size());
        return exdVar.subList(exdVar.size() - i2, exdVar.size() - i).y();
    }
}
