// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hs5 extends is5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ is5 e;

    public hs5(is5 is5Var, int i, int i2) {
        this.e = is5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        v2f.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // is5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // cs5
    public final Object[] j() {
        return this.e.j();
    }

    @Override // cs5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // cs5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // is5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // cs5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // is5, java.util.List
    /* renamed from: x */
    public final is5 subList(int i, int i2) {
        v2f.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // is5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
