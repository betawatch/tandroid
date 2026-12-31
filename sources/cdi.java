// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cdi extends AbstractList implements n4i, RandomAccess {
    public final y3i a;

    public cdi(y3i y3iVar) {
        this.a = y3iVar;
    }

    @Override // n4i
    public final Object e(int i) {
        return this.a.b.get(i);
    }

    @Override // n4i
    public final void f(bwh bwhVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        vpg vpgVar = new vpg((byte) 3);
        vpgVar.b = this.a.iterator();
        return vpgVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        rch rchVar = new rch((byte) 1);
        rchVar.b = this.a.listIterator(i);
        return rchVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // n4i
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // n4i
    public final n4i zze() {
        return this;
    }
}
