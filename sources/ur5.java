// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ur5 extends vr5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ vr5 e;

    public ur5(vr5 vr5Var, int i, int i2) {
        this.e = vr5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        a7i.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // rr5
    public final Object[] h() {
        return this.e.h();
    }

    @Override // vr5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // rr5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // rr5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // vr5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // rr5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // vr5, java.util.List
    /* renamed from: y */
    public final vr5 subList(int i, int i2) {
        a7i.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // vr5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
