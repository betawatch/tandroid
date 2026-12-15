// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class off extends AbstractList implements y6f, RandomAccess {
    public final j6f a;

    public off(j6f j6fVar) {
        this.a = j6fVar;
    }

    @Override // y6f
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override // y6f
    public final void e(mye myeVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        bsd bsdVar = new bsd((byte) 3);
        bsdVar.b = this.a.iterator();
        return bsdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        afe afeVar = new afe((byte) 1);
        afeVar.b = this.a.listIterator(i);
        return afeVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // y6f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // y6f
    public final y6f zze() {
        return this;
    }
}
