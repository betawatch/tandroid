// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cv5 extends dv5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ dv5 e;

    public cv5(dv5 dv5Var, int i, int i2) {
        this.e = dv5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        evh.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // yu5
    public final Object[] h() {
        return this.e.h();
    }

    @Override // dv5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // yu5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // yu5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // dv5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // yu5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // dv5, java.util.List
    /* renamed from: y */
    public final dv5 subList(int i, int i2) {
        evh.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // dv5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
