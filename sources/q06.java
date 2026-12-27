// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q06 extends r06 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ r06 e;

    public q06(r06 r06Var, int i, int i2) {
        this.e = r06Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        v2h.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // m06
    public final Object[] h() {
        return this.e.h();
    }

    @Override // r06, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // m06
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // m06
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // r06, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // m06
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // r06, java.util.List
    /* renamed from: y */
    public final r06 subList(int i, int i2) {
        v2h.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // r06, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
