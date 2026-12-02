// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class bid extends lid {
    public final transient lid r;

    public bid(lid lidVar) {
        super((byte) 3);
        this.r = lidVar;
    }

    @Override // lid, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        lid lidVar = this.r;
        rff.a(i, lidVar.size());
        return lidVar.get((lidVar.size() - 1) - i);
    }

    @Override // lid, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // lid, java.util.List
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

    @Override // lid
    public final lid y() {
        return this.r;
    }

    @Override // lid, java.util.List
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final lid subList(int i, int i2) {
        lid lidVar = this.r;
        rff.b(i, i2, lidVar.size());
        return lidVar.subList(lidVar.size() - i2, lidVar.size() - i).y();
    }
}
