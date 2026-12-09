// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bu5 extends cu5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ cu5 e;

    public bu5(cu5 cu5Var, int i, int i2) {
        this.e = cu5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        p5f.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // cu5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // wt5
    public final Object[] j() {
        return this.e.j();
    }

    @Override // wt5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // wt5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // cu5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // wt5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // cu5, java.util.List
    /* renamed from: x */
    public final cu5 subList(int i, int i2) {
        p5f.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // cu5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
