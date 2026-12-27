// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sif extends cjf {
    public final transient cjf r;

    public sif(cjf cjfVar) {
        super((byte) 3);
        this.r = cjfVar;
    }

    @Override // cjf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        cjf cjfVar = this.r;
        iih.a(i, cjfVar.size());
        return cjfVar.get((cjfVar.size() - 1) - i);
    }

    @Override // cjf, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // cjf, java.util.List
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

    @Override // cjf
    public final cjf y() {
        return this.r;
    }

    @Override // cjf, java.util.List
    /* renamed from: z */
    public final cjf subList(int i, int i2) {
        cjf cjfVar = this.r;
        iih.b(i, i2, cjfVar.size());
        return cjfVar.subList(cjfVar.size() - i2, cjfVar.size() - i).y();
    }
}
