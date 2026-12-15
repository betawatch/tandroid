// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kff extends AbstractList implements u6f, RandomAccess {
    public final f6f a;

    public kff(f6f f6fVar) {
        this.a = f6fVar;
    }

    @Override // u6f
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override // u6f
    public final void e(iye iyeVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        xrd xrdVar = new xrd((byte) 3);
        xrdVar.b = this.a.iterator();
        return xrdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        wee weeVar = new wee((byte) 1);
        weeVar.b = this.a.listIterator(i);
        return weeVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // u6f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // u6f
    public final u6f zze() {
        return this;
    }
}
