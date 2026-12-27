// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class s06 extends t06 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ t06 e;

    public s06(t06 t06Var, int i, int i2) {
        this.e = t06Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        i4h.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // o06
    public final Object[] h() {
        return this.e.h();
    }

    @Override // t06, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // o06
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // o06
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // t06, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // o06
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // t06, java.util.List
    /* renamed from: y */
    public final t06 subList(int i, int i2) {
        i4h.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // t06, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
