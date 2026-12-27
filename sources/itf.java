// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class itf extends vtf {
    public final transient vtf r;

    public itf(vtf vtfVar) {
        super((byte) 4);
        this.r = vtfVar;
    }

    @Override // vtf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        vtf vtfVar = this.r;
        gdh.a(i, vtfVar.size());
        return vtfVar.get((vtfVar.size() - 1) - i);
    }

    @Override // vtf, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.r.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // vtf, java.util.List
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

    @Override // vtf
    public final vtf y() {
        return this.r;
    }

    @Override // vtf, java.util.List
    /* renamed from: z */
    public final vtf subList(int i, int i2) {
        vtf vtfVar = this.r;
        gdh.b(i, i2, vtfVar.size());
        return vtfVar.subList(vtfVar.size() - i2, vtfVar.size() - i).y();
    }
}
