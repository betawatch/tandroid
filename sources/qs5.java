// default package

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qs5 extends rs5 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ rs5 e;

    public qs5(rs5 rs5Var, int i, int i2) {
        this.e = rs5Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        q4f.j(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // rs5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // ls5
    public final Object[] j() {
        return this.e.j();
    }

    @Override // ls5
    public final int k() {
        return this.e.l() + this.c + this.d;
    }

    @Override // ls5
    public final int l() {
        return this.e.l() + this.c;
    }

    @Override // rs5, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // ls5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // rs5, java.util.List
    /* renamed from: x */
    public final rs5 subList(int i, int i2) {
        q4f.n(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // rs5, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
