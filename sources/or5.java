// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class or5 extends pr5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ pr5 e;

    public or5(pr5 pr5Var, int i, int i2) {
        this.e = pr5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        x1f.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // pr5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // jr5
    public final Object[] j() {
        return this.e.j();
    }

    @Override // jr5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // jr5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // pr5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // jr5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // pr5, java.util.List
    /* renamed from: x */
    public final pr5 subList(int i, int i2) {
        x1f.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // pr5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
