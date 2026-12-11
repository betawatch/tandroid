// default package

import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class o0e extends cwd {
    public final transient Object s;

    public o0e(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // cwd
    public final nvd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            ttd ttdVar = nvd.n;
            if (objArr[i] == null) {
                t8d.i(gp9.k(i, "at index "));
                return null;
            }
        }
        return nvd.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // cwd, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new wxd(this.s);
    }

    @Override // zcd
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
        return ah4.y("[", this.s.toString(), "]");
    }

    @Override // zcd
    public final bic u() {
        return new wxd(this.s);
    }
}
