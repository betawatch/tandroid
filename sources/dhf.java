// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dhf extends nhf {
    public final transient nhf r;

    public dhf(nhf nhfVar) {
        super((byte) 3);
        this.r = nhfVar;
    }

    @Override // nhf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        nhf nhfVar = this.r;
        ugh.a(i, nhfVar.size());
        return nhfVar.get((nhfVar.size() - 1) - i);
    }

    @Override // nhf, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // nhf, java.util.List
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

    @Override // nhf
    public final nhf y() {
        return this.r;
    }

    @Override // nhf, java.util.List
    /* renamed from: z */
    public final nhf subList(int i, int i2) {
        nhf nhfVar = this.r;
        ugh.b(i, i2, nhfVar.size());
        return nhfVar.subList(nhfVar.size() - i2, nhfVar.size() - i).y();
    }
}
