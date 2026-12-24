// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class q0e extends d1e {
    public final transient d1e r;

    public q0e(d1e d1eVar) {
        super((byte) 4);
        this.r = d1eVar;
    }

    @Override // d1e, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        d1e d1eVar = this.r;
        vjf.a(i, d1eVar.size());
        return d1eVar.get((d1eVar.size() - 1) - i);
    }

    @Override // d1e, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // d1e, java.util.List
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

    @Override // d1e
    public final d1e y() {
        return this.r;
    }

    @Override // d1e, java.util.List
    /* renamed from: z */
    public final d1e subList(int i, int i2) {
        d1e d1eVar = this.r;
        vjf.b(i, i2, d1eVar.size());
        return d1eVar.subList(d1eVar.size() - i2, d1eVar.size() - i).y();
    }
}
