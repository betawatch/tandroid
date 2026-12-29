// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kng extends xng {
    public final transient xng r;

    public kng(xng xngVar) {
        super((byte) 4);
        this.r = xngVar;
    }

    @Override // xng, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        xng xngVar = this.r;
        q7i.a(i, xngVar.size());
        return xngVar.get((xngVar.size() - 1) - i);
    }

    @Override // xng, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // xng, java.util.List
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

    @Override // xng
    public final xng y() {
        return this.r;
    }

    @Override // xng, java.util.List
    /* renamed from: z */
    public final xng subList(int i, int i2) {
        xng xngVar = this.r;
        q7i.b(i, i2, xngVar.size());
        return xngVar.subList(xngVar.size() - i2, xngVar.size() - i).y();
    }
}
