// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qgf extends p4f implements fhf, RandomAccess {
    public final ArrayList b;

    static {
        new qgf(10).a = false;
    }

    public qgf(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        f();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // p4f, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        f();
        if (collection instanceof fhf) {
            collection = ((fhf) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // p4f, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        f();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // fhf
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override // fhf
    public final void e(t8f t8fVar) {
        f();
        this.b.add(t8fVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof t8f)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, hef.a);
            if (rqf.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        t8f t8fVar = (t8f) obj;
        String str2 = t8fVar.g() == 0 ? "" : new String(t8fVar.b, t8fVar.m(), t8fVar.g(), hef.a);
        int m = t8fVar.m();
        if (rqf.a.c(m, t8fVar.g() + m, t8fVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // p4f, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        f();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof t8f)) {
            return new String((byte[]) remove, hef.a);
        }
        t8f t8fVar = (t8f) remove;
        return t8fVar.g() == 0 ? "" : new String(t8fVar.b, t8fVar.m(), t8fVar.g(), hef.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        f();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof t8f)) {
            return new String((byte[]) obj2, hef.a);
        }
        t8f t8fVar = (t8f) obj2;
        return t8fVar.g() == 0 ? "" : new String(t8fVar.b, t8fVar.m(), t8fVar.g(), hef.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // lff
    public final lff zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            ce8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new qgf(arrayList2);
    }

    @Override // fhf
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // fhf
    public final fhf zze() {
        return this.a ? new upf(this) : this;
    }

    public qgf(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // p4f, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
