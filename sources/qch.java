// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class qch extends AbstractList implements c0h, RandomAccess {
    public final szg a;

    public qch(szg szgVar) {
        this.a = szgVar;
    }

    @Override // c0h
    public final List d() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        vpg vpgVar = new vpg((byte) 2);
        vpgVar.b = this.a.iterator();
        return vpgVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        rch rchVar = new rch((byte) 0);
        rchVar.b = this.a.listIterator(i);
        return rchVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // c0h
    public final c0h j() {
        return this;
    }
}
