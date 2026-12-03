// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class tsd extends gtd {
    public final transient gtd r;

    public tsd(gtd gtdVar) {
        super((byte) 4);
        this.r = gtdVar;
    }

    @Override // gtd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        gtd gtdVar = this.r;
        xbf.a(i, gtdVar.size());
        return gtdVar.get((gtdVar.size() - 1) - i);
    }

    @Override // gtd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // gtd, java.util.List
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

    @Override // gtd
    public final gtd y() {
        return this.r;
    }

    @Override // gtd, java.util.List
    /* renamed from: z */
    public final gtd subList(int i, int i2) {
        gtd gtdVar = this.r;
        xbf.b(i, i2, gtdVar.size());
        return gtdVar.subList(gtdVar.size() - i2, gtdVar.size() - i).y();
    }
}
