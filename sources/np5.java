// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class np5 extends op5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ op5 e;

    public np5(op5 op5Var, int i, int i2) {
        this.e = op5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        yye.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // op5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // ip5
    public final Object[] j() {
        return this.e.j();
    }

    @Override // ip5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // ip5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // op5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // ip5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // op5, java.util.List
    /* renamed from: x */
    public final op5 subList(int i, int i2) {
        yye.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // op5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
