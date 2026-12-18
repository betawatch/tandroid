// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class upf extends AbstractList implements fhf, RandomAccess {
    public final qgf a;

    public upf(qgf qgfVar) {
        this.a = qgfVar;
    }

    @Override // fhf
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override // fhf
    public final void e(t8f t8fVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        i2e i2eVar = new i2e((byte) 3);
        i2eVar.b = this.a.iterator();
        return i2eVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        gpe gpeVar = new gpe((byte) 1);
        gpeVar.b = this.a.listIterator(i);
        return gpeVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // fhf
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // fhf
    public final fhf zze() {
        return this;
    }
}
