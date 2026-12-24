// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bae extends oae {
    public final transient oae r;

    public bae(oae oaeVar) {
        super((byte) 4);
        this.r = oaeVar;
    }

    @Override // oae, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        oae oaeVar = this.r;
        vtf.a(i, oaeVar.size());
        return oaeVar.get((oaeVar.size() - 1) - i);
    }

    @Override // oae, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // oae, java.util.List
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

    @Override // oae
    public final oae y() {
        return this.r;
    }

    @Override // oae, java.util.List
    /* renamed from: z */
    public final oae subList(int i, int i2) {
        oae oaeVar = this.r;
        vtf.b(i, i2, oaeVar.size());
        return oaeVar.subList(oaeVar.size() - i2, oaeVar.size() - i).y();
    }
}
