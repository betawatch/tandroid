// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class nr5 extends or5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ or5 e;

    public nr5(or5 or5Var, int i, int i2) {
        this.e = or5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        y1f.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // or5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // ir5
    public final Object[] j() {
        return this.e.j();
    }

    @Override // ir5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // ir5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // or5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // ir5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // or5, java.util.List
    /* renamed from: x */
    public final or5 subList(int i, int i2) {
        y1f.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // or5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
