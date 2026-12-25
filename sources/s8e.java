// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class s8e extends f9e {
    public final transient f9e r;

    public s8e(f9e f9eVar) {
        super((byte) 4);
        this.r = f9eVar;
    }

    @Override // f9e, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        f9e f9eVar = this.r;
        nsf.a(i, f9eVar.size());
        return f9eVar.get((f9eVar.size() - 1) - i);
    }

    @Override // f9e, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // f9e, java.util.List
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

    @Override // f9e
    public final f9e y() {
        return this.r;
    }

    @Override // f9e, java.util.List
    /* renamed from: z */
    public final f9e subList(int i, int i2) {
        f9e f9eVar = this.r;
        nsf.b(i, i2, f9eVar.size());
        return f9eVar.subList(f9eVar.size() - i2, f9eVar.size() - i).y();
    }
}
