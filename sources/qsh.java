// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qsh extends pgh implements fth, RandomAccess {
    public final ArrayList b;

    static {
        new qsh(10).a = false;
    }

    public qsh(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // pgh, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof fth) {
            collection = ((fth) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // pgh, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // fth
    public final Object e(int i) {
        return this.b.get(i);
    }

    @Override // fth
    public final void f(tkh tkhVar) {
        c();
        this.b.add(tkhVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof tkh)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, hqh.a);
            if (s2i.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        tkh tkhVar = (tkh) obj;
        String str2 = tkhVar.g() == 0 ? "" : new String(tkhVar.b, tkhVar.m(), tkhVar.g(), hqh.a);
        int m = tkhVar.m();
        if (s2i.a.c(m, tkhVar.g() + m, tkhVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // pgh, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof tkh)) {
            return new String((byte[]) remove, hqh.a);
        }
        tkh tkhVar = (tkh) remove;
        return tkhVar.g() == 0 ? "" : new String(tkhVar.b, tkhVar.m(), tkhVar.g(), hqh.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof tkh)) {
            return new String((byte[]) obj2, hqh.a);
        }
        tkh tkhVar = (tkh) obj2;
        return tkhVar.g() == 0 ? "" : new String(tkhVar.b, tkhVar.m(), tkhVar.g(), hqh.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // mrh
    public final mrh zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            q78.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new qsh(arrayList2);
    }

    @Override // fth
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // fth
    public final fth zze() {
        return this.a ? new v1i(this) : this;
    }

    public qsh(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // pgh, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
