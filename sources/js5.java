// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class js5 extends ks5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ ks5 e;

    public js5(ks5 ks5Var, int i, int i2) {
        this.e = ks5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        v2f.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // ks5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // es5
    public final Object[] j() {
        return this.e.j();
    }

    @Override // es5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // es5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // ks5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // es5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // ks5, java.util.List
    /* renamed from: x */
    public final ks5 subList(int i, int i2) {
        v2f.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // ks5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
