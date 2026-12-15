// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bxd extends oxd {
    public final transient oxd r;

    public bxd(oxd oxdVar) {
        super((byte) 4);
        this.r = oxdVar;
    }

    @Override // oxd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        oxd oxdVar = this.r;
        kgf.a(i, oxdVar.size());
        return oxdVar.get((oxdVar.size() - 1) - i);
    }

    @Override // oxd, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // oxd, java.util.List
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

    @Override // oxd
    public final oxd y() {
        return this.r;
    }

    @Override // oxd, java.util.List
    /* renamed from: z */
    public final oxd subList(int i, int i2) {
        oxd oxdVar = this.r;
        kgf.b(i, i2, oxdVar.size());
        return oxdVar.subList(oxdVar.size() - i2, oxdVar.size() - i).y();
    }
}
