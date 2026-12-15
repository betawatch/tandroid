// default package

import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class h2e extends uxd {
    public final transient Object s;

    public h2e(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // uxd
    public final exd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            kvd kvdVar = exd.n;
            if (objArr[i] == null) {
                oad.f(ms9.j(i, "at index "));
                return null;
            }
        }
        return exd.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // uxd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new ozd(this.s);
    }

    @Override // red
    public final int p(Object[] objArr) {
        objArr[0] = this.s;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return go4.x("[", this.s.toString(), "]");
    }

    @Override // red
    public final ujc u() {
        return new ozd(this.s);
    }
}
