// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class urd extends hsd {
    public final transient hsd r;

    public urd(hsd hsdVar) {
        super((byte) 4);
        this.r = hsdVar;
    }

    @Override // hsd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        hsd hsdVar = this.r;
        yaf.a(i, hsdVar.size());
        return hsdVar.get((hsdVar.size() - 1) - i);
    }

    @Override // hsd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // hsd, java.util.List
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

    @Override // hsd
    public final hsd y() {
        return this.r;
    }

    @Override // hsd, java.util.List
    /* renamed from: z */
    public final hsd subList(int i, int i2) {
        hsd hsdVar = this.r;
        yaf.b(i, i2, hsdVar.size());
        return hsdVar.subList(hsdVar.size() - i2, hsdVar.size() - i).y();
    }
}
