// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class h6f extends gue implements w6f, RandomAccess {
    public final ArrayList b;

    static {
        new h6f(10).a = false;
    }

    public h6f(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // gue, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof w6f) {
            collection = ((w6f) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // gue, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // w6f
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override // w6f
    public final void e(kye kyeVar) {
        h();
        this.b.add(kyeVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof kye)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, y3f.a);
            if (jgf.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        kye kyeVar = (kye) obj;
        String str2 = kyeVar.i() == 0 ? "" : new String(kyeVar.b, kyeVar.m(), kyeVar.i(), y3f.a);
        int m = kyeVar.m();
        if (jgf.a.c(m, kyeVar.i() + m, kyeVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // gue, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof kye)) {
            return new String((byte[]) remove, y3f.a);
        }
        kye kyeVar = (kye) remove;
        return kyeVar.i() == 0 ? "" : new String(kyeVar.b, kyeVar.m(), kyeVar.i(), y3f.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof kye)) {
            return new String((byte[]) obj2, y3f.a);
        }
        kye kyeVar = (kye) obj2;
        return kyeVar.i() == 0 ? "" : new String(kyeVar.b, kyeVar.m(), kyeVar.i(), y3f.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // c5f
    public final c5f zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            jd8.h();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new h6f(arrayList2);
    }

    @Override // w6f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // w6f
    public final w6f zze() {
        return this.a ? new mff(this) : this;
    }

    public h6f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // gue, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
