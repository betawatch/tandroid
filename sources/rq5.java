// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rq5 extends sq5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ sq5 e;

    public rq5(sq5 sq5Var, int i, int i2) {
        this.e = sq5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        u0f.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // sq5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // mq5
    public final Object[] j() {
        return this.e.j();
    }

    @Override // mq5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // mq5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // sq5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // mq5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // sq5, java.util.List
    /* renamed from: x */
    public final sq5 subList(int i, int i2) {
        u0f.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // sq5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
