// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o5i extends AbstractList implements zwh, RandomAccess {
    public final kwh a;

    public o5i(kwh kwhVar) {
        this.a = kwhVar;
    }

    @Override // zwh
    public final Object e(int i) {
        return this.a.b.get(i);
    }

    @Override // zwh
    public final void f(noh nohVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        fig figVar = new fig((byte) 3);
        figVar.b = this.a.iterator();
        return figVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        d5h d5hVar = new d5h((byte) 1);
        d5hVar.b = this.a.listIterator(i);
        return d5hVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // zwh
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // zwh
    public final zwh zze() {
        return this;
    }
}
