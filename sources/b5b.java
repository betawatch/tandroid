// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class b5b extends j16 {
    public final transient Object d;

    public b5b(Object obj) {
        obj.getClass();
        this.d = obj;
    }

    @Override // j16, s06
    public final x06 c() {
        return x06.u(this.d);
    }

    @Override // s06, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.d.equals(obj);
    }

    @Override // s06
    public final int g(int i, Object[] objArr) {
        objArr[i] = this.d;
        return i + 1;
    }

    @Override // j16, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.d.hashCode();
    }

    @Override // s06
    public final boolean m() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final wtc iterator() {
        return new q76(this.d);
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
