// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class m7e extends z7e {
    public final transient z7e r;

    public m7e(z7e z7eVar) {
        super((byte) 4);
        this.r = z7eVar;
    }

    @Override // z7e, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        z7e z7eVar = this.r;
        irf.a(i, z7eVar.size());
        return z7eVar.get((z7eVar.size() - 1) - i);
    }

    @Override // z7e, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // z7e, java.util.List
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

    @Override // z7e
    public final z7e y() {
        return this.r;
    }

    @Override // z7e, java.util.List
    /* renamed from: z */
    public final z7e subList(int i, int i2) {
        z7e z7eVar = this.r;
        irf.b(i, i2, z7eVar.size());
        return z7eVar.subList(z7eVar.size() - i2, z7eVar.size() - i).y();
    }
}
