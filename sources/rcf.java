// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rcf extends AbstractList implements c4f, RandomAccess {
    public final n3f a;

    public rcf(n3f n3fVar) {
        this.a = n3fVar;
    }

    @Override // c4f
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override // c4f
    public final void e(pve pveVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        epd epdVar = new epd((byte) 3);
        epdVar.b = this.a.iterator();
        return epdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        dce dceVar = new dce((byte) 1);
        dceVar.b = this.a.listIterator(i);
        return dceVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // c4f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override // c4f
    public final c4f zze() {
        return this;
    }
}
