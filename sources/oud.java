// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class oud extends bvd {
    public final transient bvd r;

    public oud(bvd bvdVar) {
        super((byte) 4);
        this.r = bvdVar;
    }

    @Override // bvd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        bvd bvdVar = this.r;
        vdf.a(i, bvdVar.size());
        return bvdVar.get((bvdVar.size() - 1) - i);
    }

    @Override // bvd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // bvd, java.util.List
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

    @Override // bvd
    public final bvd y() {
        return this.r;
    }

    @Override // bvd, java.util.List
    /* renamed from: z */
    public final bvd subList(int i, int i2) {
        bvd bvdVar = this.r;
        vdf.b(i, i2, bvdVar.size());
        return bvdVar.subList(bvdVar.size() - i2, bvdVar.size() - i).y();
    }
}
