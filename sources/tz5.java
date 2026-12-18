// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tz5 extends uz5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ uz5 e;

    public tz5(uz5 uz5Var, int i, int i2) {
        this.e = uz5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        nif.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // uz5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // pz5
    public final Object[] j() {
        return this.e.j();
    }

    @Override // pz5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // pz5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // uz5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // pz5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // uz5, java.util.List
    /* renamed from: y */
    public final uz5 subList(int i, int i2) {
        nif.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // uz5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
