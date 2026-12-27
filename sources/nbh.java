// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nbh extends AbstractList implements y2h, RandomAccess {
    public final j2h a;

    public nbh(j2h j2hVar) {
        this.a = j2hVar;
    }

    @Override // y2h
    public final Object e(int i) {
        return this.a.b.get(i);
    }

    @Override // y2h
    public final void f(mug mugVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        dof dofVar = new dof((byte) 3);
        dofVar.b = this.a.iterator();
        return dofVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        bbg bbgVar = new bbg((byte) 1);
        bbgVar.b = this.a.listIterator(i);
        return bbgVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // y2h
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // y2h
    public final y2h zze() {
        return this;
    }
}
