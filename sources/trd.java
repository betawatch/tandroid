// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class trd extends gsd {
    public final transient gsd r;

    public trd(gsd gsdVar) {
        super((byte) 4);
        this.r = gsdVar;
    }

    @Override // gsd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        gsd gsdVar = this.r;
        xaf.a(i, gsdVar.size());
        return gsdVar.get((gsdVar.size() - 1) - i);
    }

    @Override // gsd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // gsd, java.util.List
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

    @Override // gsd
    public final gsd y() {
        return this.r;
    }

    @Override // gsd, java.util.List
    /* renamed from: z */
    public final gsd subList(int i, int i2) {
        gsd gsdVar = this.r;
        xaf.b(i, i2, gsdVar.size());
        return gsdVar.subList(gsdVar.size() - i2, gsdVar.size() - i).y();
    }
}
