// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qjg extends dkg {
    public final transient dkg r;

    public qjg(dkg dkgVar) {
        super((byte) 4);
        this.r = dkgVar;
    }

    @Override // dkg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        dkg dkgVar = this.r;
        y3i.a(i, dkgVar.size());
        return dkgVar.get((dkgVar.size() - 1) - i);
    }

    @Override // dkg, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // dkg, java.util.List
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

    @Override // dkg
    public final dkg y() {
        return this.r;
    }

    @Override // dkg, java.util.List
    /* renamed from: z */
    public final dkg subList(int i, int i2) {
        dkg dkgVar = this.r;
        y3i.b(i, i2, dkgVar.size());
        return dkgVar.subList(dkgVar.size() - i2, dkgVar.size() - i).y();
    }
}
