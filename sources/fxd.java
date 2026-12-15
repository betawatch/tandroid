// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fxd extends sxd {
    public final transient sxd r;

    public fxd(sxd sxdVar) {
        super((byte) 4);
        this.r = sxdVar;
    }

    @Override // sxd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        sxd sxdVar = this.r;
        ogf.a(i, sxdVar.size());
        return sxdVar.get((sxdVar.size() - 1) - i);
    }

    @Override // sxd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // sxd, java.util.List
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

    @Override // sxd
    public final sxd y() {
        return this.r;
    }

    @Override // sxd, java.util.List
    /* renamed from: z */
    public final sxd subList(int i, int i2) {
        sxd sxdVar = this.r;
        ogf.b(i, i2, sxdVar.size());
        return sxdVar.subList(sxdVar.size() - i2, sxdVar.size() - i).y();
    }
}
