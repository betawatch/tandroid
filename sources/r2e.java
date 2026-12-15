// default package

import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class r2e extends eyd {
    public final transient Object s;

    public r2e(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // eyd
    public final oxd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            uvd uvdVar = oxd.n;
            if (objArr[i] == null) {
                xad.f(ps9.j(i, "at index "));
                return null;
            }
        }
        return oxd.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // eyd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new yzd(this.s);
    }

    @Override // afd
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
        return io4.x("[", this.s.toString(), "]");
    }

    @Override // afd
    public final bkc u() {
        return new yzd(this.s);
    }
}
