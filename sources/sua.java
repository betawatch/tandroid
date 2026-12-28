// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class sua extends pv5 {
    public final transient Object d;

    public sua(Object obj) {
        obj.getClass();
        this.d = obj;
    }

    @Override // pv5, yu5
    public final dv5 c() {
        return dv5.u(this.d);
    }

    @Override // yu5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.d.equals(obj);
    }

    @Override // yu5
    public final int g(int i, Object[] objArr) {
        objArr[i] = this.d;
        return i + 1;
    }

    @Override // pv5, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.d.hashCode();
    }

    @Override // yu5
    public final boolean m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final b5f iterator() {
        return new t16(this.d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.d.toString() + ']';
    }
}
