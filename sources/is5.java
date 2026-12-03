// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class is5 extends js5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ js5 e;

    public is5(js5 js5Var, int i, int i2) {
        this.e = js5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        w2f.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // js5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // ds5
    public final Object[] j() {
        return this.e.j();
    }

    @Override // ds5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // ds5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // js5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // ds5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // js5, java.util.List
    /* renamed from: x */
    public final js5 subList(int i, int i2) {
        w2f.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // js5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
