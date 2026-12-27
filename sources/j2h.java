// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class j2h extends iqg implements y2h, RandomAccess {
    public final ArrayList b;

    static {
        new j2h(10).a = false;
    }

    public j2h(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // iqg, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof y2h) {
            collection = ((y2h) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // iqg, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // y2h
    public final Object e(int i) {
        return this.b.get(i);
    }

    @Override // y2h
    public final void f(mug mugVar) {
        c();
        this.b.add(mugVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof mug)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, a0h.a);
            if (kch.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        mug mugVar = (mug) obj;
        String str2 = mugVar.g() == 0 ? "" : new String(mugVar.b, mugVar.m(), mugVar.g(), a0h.a);
        int m = mugVar.m();
        if (kch.a.c(m, mugVar.g() + m, mugVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // iqg, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof mug)) {
            return new String((byte[]) remove, a0h.a);
        }
        mug mugVar = (mug) remove;
        return mugVar.g() == 0 ? "" : new String(mugVar.b, mugVar.m(), mugVar.g(), a0h.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof mug)) {
            return new String((byte[]) obj2, a0h.a);
        }
        mug mugVar = (mug) obj2;
        return mugVar.g() == 0 ? "" : new String(mugVar.b, mugVar.m(), mugVar.g(), a0h.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // e1h
    public final e1h zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            lf8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new j2h(arrayList2);
    }

    @Override // y2h
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // y2h
    public final y2h zze() {
        return this.a ? new nbh(this) : this;
    }

    public j2h(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // iqg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
