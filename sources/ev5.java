// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ev5 extends fv5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ fv5 e;

    public ev5(fv5 fv5Var, int i, int i2) {
        this.e = fv5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        wyh.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // av5
    public final Object[] h() {
        return this.e.h();
    }

    @Override // fv5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // av5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // av5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // fv5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // av5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // fv5, java.util.List
    /* renamed from: y */
    public final fv5 subList(int i, int i2) {
        wyh.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // fv5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
