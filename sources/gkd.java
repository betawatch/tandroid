// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gkd extends qkd {
    public final transient qkd r;

    public gkd(qkd qkdVar) {
        super((byte) 3);
        this.r = qkdVar;
    }

    @Override // qkd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        qkd qkdVar = this.r;
        cif.a(i, qkdVar.size());
        return qkdVar.get((qkdVar.size() - 1) - i);
    }

    @Override // qkd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // qkd, java.util.List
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

    @Override // qkd
    public final qkd y() {
        return this.r;
    }

    @Override // qkd, java.util.List
    /* renamed from: z */
    public final qkd subList(int i, int i2) {
        qkd qkdVar = this.r;
        cif.b(i, i2, qkdVar.size());
        return qkdVar.subList(qkdVar.size() - i2, qkdVar.size() - i).y();
    }
}
