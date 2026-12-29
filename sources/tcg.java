// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tcg extends ddg {
    public final transient ddg r;

    public tcg(ddg ddgVar) {
        super((byte) 3);
        this.r = ddgVar;
    }

    @Override // ddg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        ddg ddgVar = this.r;
        uci.a(i, ddgVar.size());
        return ddgVar.get((ddgVar.size() - 1) - i);
    }

    @Override // ddg, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // ddg, java.util.List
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

    @Override // ddg
    public final ddg y() {
        return this.r;
    }

    @Override // ddg, java.util.List
    /* renamed from: z */
    public final ddg subList(int i, int i2) {
        ddg ddgVar = this.r;
        uci.b(i, i2, ddgVar.size());
        return ddgVar.subList(ddgVar.size() - i2, ddgVar.size() - i).y();
    }
}
