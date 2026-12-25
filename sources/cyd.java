// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cyd extends myd {
    public final transient myd r;

    public cyd(myd mydVar) {
        super((byte) 3);
        this.r = mydVar;
    }

    @Override // myd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        myd mydVar = this.r;
        oxf.a(i, mydVar.size());
        return mydVar.get((mydVar.size() - 1) - i);
    }

    @Override // myd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // myd, java.util.List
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

    @Override // myd
    public final myd y() {
        return this.r;
    }

    @Override // myd, java.util.List
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public final myd subList(int i, int i2) {
        myd mydVar = this.r;
        oxf.b(i, i2, mydVar.size());
        return mydVar.subList(mydVar.size() - i2, mydVar.size() - i).y();
    }
}
