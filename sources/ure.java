// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class ure extends AbstractList implements gfe, RandomAccess {
    public final vee a;

    public ure(vee veeVar) {
        this.a = veeVar;
    }

    @Override // gfe
    public final List d() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        w4e w4eVar = new w4e((byte) 2);
        w4eVar.b = this.a.iterator();
        return w4eVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        vre vreVar = new vre((byte) 0);
        vreVar.b = this.a.listIterator(i);
        return vreVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // gfe
    public final gfe j() {
        return this;
    }
}
