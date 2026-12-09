// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class ade extends AbstractList implements k0e, RandomAccess {
    public final zzd a;

    public ade(zzd zzdVar) {
        this.a = zzdVar;
    }

    @Override // k0e
    public final List c() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        cqd cqdVar = new cqd((byte) 2);
        cqdVar.b = this.a.iterator();
        return cqdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        bde bdeVar = new bde((byte) 0);
        bdeVar.b = this.a.listIterator(i);
        return bdeVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // k0e
    public final k0e g() {
        return this;
    }
}
