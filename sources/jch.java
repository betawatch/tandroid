// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class jch extends AbstractList implements vzg, RandomAccess {
    public final lzg a;

    public jch(lzg lzgVar) {
        this.a = lzgVar;
    }

    @Override // vzg
    public final List d() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        ppg ppgVar = new ppg((byte) 2);
        ppgVar.b = this.a.iterator();
        return ppgVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        kch kchVar = new kch((byte) 0);
        kchVar.b = this.a.listIterator(i);
        return kchVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // vzg
    public final vzg j() {
        return this;
    }
}
