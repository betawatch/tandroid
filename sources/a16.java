// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class a16 extends b16 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ b16 e;

    public a16(b16 b16Var, int i, int i2) {
        this.e = b16Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        alf.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // w06
    public final Object[] h() {
        return this.e.h();
    }

    @Override // b16, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // w06
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // w06
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // b16, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // w06
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // b16, java.util.List
    /* renamed from: y */
    public final b16 subList(int i, int i2) {
        alf.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // b16, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
