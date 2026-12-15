// default package

import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class v2e extends iyd {
    public final transient Object s;

    public v2e(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // iyd
    public final sxd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            yvd yvdVar = sxd.n;
            if (objArr[i] == null) {
                bbd.f(ss9.j(i, "at index "));
                return null;
            }
        }
        return sxd.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // iyd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new c0e(this.s);
    }

    @Override // efd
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
        return jo4.x("[", this.s.toString(), "]");
    }

    @Override // efd
    public final fkc u() {
        return new c0e(this.s);
    }
}
