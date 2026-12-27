// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class abg extends AbstractList implements myf, RandomAccess {
    public final byf a;

    public abg(byf byfVar) {
        this.a = byfVar;
    }

    @Override // myf
    public final List d() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        dof dofVar = new dof((byte) 2);
        dofVar.b = this.a.iterator();
        return dofVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        bbg bbgVar = new bbg((byte) 0);
        bbgVar.b = this.a.listIterator(i);
        return bbgVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // myf
    public final myf j() {
        return this;
    }
}
