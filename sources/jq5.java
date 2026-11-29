// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jq5 extends kq5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ kq5 e;

    public jq5(kq5 kq5Var, int i, int i2) {
        this.e = kq5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        kze.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // kq5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // eq5
    public final Object[] j() {
        return this.e.j();
    }

    @Override // eq5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // eq5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // kq5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // eq5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // kq5, java.util.List
    /* renamed from: x */
    public final kq5 subList(int i, int i2) {
        kze.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // kq5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
