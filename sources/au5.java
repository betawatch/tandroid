// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class au5 extends bu5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ bu5 e;

    public au5(bu5 bu5Var, int i, int i2) {
        this.e = bu5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        g5f.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // bu5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // vt5
    public final Object[] j() {
        return this.e.j();
    }

    @Override // vt5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // vt5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // bu5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // vt5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // bu5, java.util.List
    /* renamed from: x */
    public final bu5 subList(int i, int i2) {
        g5f.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // bu5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
