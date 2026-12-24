// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class lzd extends vzd {
    public final transient vzd r;

    public lzd(vzd vzdVar) {
        super((byte) 3);
        this.r = vzdVar;
    }

    @Override // vzd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        vzd vzdVar = this.r;
        wyf.a(i, vzdVar.size());
        return vzdVar.get((vzdVar.size() - 1) - i);
    }

    @Override // vzd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // vzd, java.util.List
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

    @Override // vzd
    public final vzd y() {
        return this.r;
    }

    @Override // vzd, java.util.List
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final vzd subList(int i, int i2) {
        vzd vzdVar = this.r;
        wyf.b(i, i2, vzdVar.size());
        return vzdVar.subList(vzdVar.size() - i2, vzdVar.size() - i).y();
    }
}
