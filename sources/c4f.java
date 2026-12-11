// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class c4f extends bse implements r4f, RandomAccess {
    public final ArrayList b;

    static {
        new c4f(10).a = false;
    }

    public c4f(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // bse, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof r4f) {
            collection = ((r4f) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // bse, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // r4f
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override // r4f
    public final void e(fwe fweVar) {
        h();
        this.b.add(fweVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof fwe)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, t1f.a);
            if (fef.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        fwe fweVar = (fwe) obj;
        String str2 = fweVar.i() == 0 ? "" : new String(fweVar.b, fweVar.m(), fweVar.i(), t1f.a);
        int m = fweVar.m();
        if (fef.a.c(m, fweVar.i() + m, fweVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // bse, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof fwe)) {
            return new String((byte[]) remove, t1f.a);
        }
        fwe fweVar = (fwe) remove;
        return fweVar.i() == 0 ? "" : new String(fweVar.b, fweVar.m(), fweVar.i(), t1f.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof fwe)) {
            return new String((byte[]) obj2, t1f.a);
        }
        fwe fweVar = (fwe) obj2;
        return fweVar.i() == 0 ? "" : new String(fweVar.b, fweVar.m(), fweVar.i(), t1f.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // x2f
    public final x2f zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            dc8.i();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new c4f(arrayList2);
    }

    @Override // r4f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // r4f
    public final r4f zze() {
        return this.a ? new idf(this) : this;
    }

    public c4f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // bse, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
