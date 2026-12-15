// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class av5 extends bv5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ bv5 e;

    public av5(bv5 bv5Var, int i, int i2) {
        this.e = bv5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        o7f.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // bv5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // vu5
    public final Object[] j() {
        return this.e.j();
    }

    @Override // vu5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // vu5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // bv5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // vu5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // bv5, java.util.List
    /* renamed from: x */
    public final bv5 subList(int i, int i2) {
        o7f.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // bv5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
