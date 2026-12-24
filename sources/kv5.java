// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class kv5 extends lv5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ lv5 e;

    public kv5(lv5 lv5Var, int i, int i2) {
        this.e = lv5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        uaf.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // lv5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // fv5
    public final Object[] j() {
        return this.e.j();
    }

    @Override // fv5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // fv5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // lv5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // fv5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // lv5, java.util.List
    /* renamed from: x */
    public final lv5 subList(int i, int i2) {
        uaf.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // lv5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
