// default package

import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class iee extends v9e {
    public final transient Object s;

    public iee(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override // v9e
    public final f9e A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            l7e l7eVar = f9e.n;
            if (objArr[i] == null) {
                pod.j(bxb.i(i, "at index "));
                return null;
            }
        }
        return f9e.A(1, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override // v9e, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new pbe(this.s);
    }

    @Override // vqd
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
        return jz6.n("[", this.s.toString(), "]");
    }

    @Override // vqd
    public final wtc u() {
        return new pbe(this.s);
    }
}
