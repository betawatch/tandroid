// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ged extends qed {
    public final transient qed r;

    public ged(qed qedVar) {
        super((byte) 3);
        this.r = qedVar;
    }

    @Override // qed, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        qed qedVar = this.r;
        sbf.a(i, qedVar.size());
        return qedVar.get((qedVar.size() - 1) - i);
    }

    @Override // qed, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // qed, java.util.List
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

    @Override // qed
    public final qed y() {
        return this.r;
    }

    @Override // qed, java.util.List
    /* renamed from: z */
    public final qed subList(int i, int i2) {
        qed qedVar = this.r;
        sbf.b(i, i2, qedVar.size());
        return qedVar.subList(qedVar.size() - i2, qedVar.size() - i).y();
    }
}
