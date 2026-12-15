// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class j6f extends iue implements y6f, RandomAccess {
    public final ArrayList b;

    static {
        new j6f(10).a = false;
    }

    public j6f(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // iue, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof y6f) {
            collection = ((y6f) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // iue, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // y6f
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override // y6f
    public final void e(mye myeVar) {
        h();
        this.b.add(myeVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof mye)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, a4f.a);
            if (lgf.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        mye myeVar = (mye) obj;
        String str2 = myeVar.i() == 0 ? "" : new String(myeVar.b, myeVar.m(), myeVar.i(), a4f.a);
        int m = myeVar.m();
        if (lgf.a.c(m, myeVar.i() + m, myeVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // iue, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof mye)) {
            return new String((byte[]) remove, a4f.a);
        }
        mye myeVar = (mye) remove;
        return myeVar.i() == 0 ? "" : new String(myeVar.b, myeVar.m(), myeVar.i(), a4f.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof mye)) {
            return new String((byte[]) obj2, a4f.a);
        }
        mye myeVar = (mye) obj2;
        return myeVar.i() == 0 ? "" : new String(myeVar.b, myeVar.m(), myeVar.i(), a4f.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // e5f
    public final e5f zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            ld8.h();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new j6f(arrayList2);
    }

    @Override // y6f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // y6f
    public final y6f zze() {
        return this.a ? new off(this) : this;
    }

    public j6f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // iue, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
