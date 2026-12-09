// default package

import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class v0e extends jwd {
    public final transient Object s;

    public v0e(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // jwd
    public final tvd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            ztd ztdVar = tvd.n;
            if (objArr[i] == null) {
                c9d.i(op9.k(i, "at index "));
                return null;
            }
        }
        return tvd.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // jwd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new dyd(this.s);
    }

    @Override // gdd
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
        return bh4.y("[", this.s.toString(), "]");
    }

    @Override // gdd
    public final lic u() {
        return new dyd(this.s);
    }
}
