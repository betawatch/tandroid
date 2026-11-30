// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dye extends cme implements sye, RandomAccess {
    public final ArrayList b;

    static {
        new dye(10).a = false;
    }

    public dye(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // cme, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof sye) {
            collection = ((sye) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // cme, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // sye
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override // sye
    public final void e(gqe gqeVar) {
        h();
        this.b.add(gqeVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof gqe)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, uve.a);
            if (e8f.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        gqe gqeVar = (gqe) obj;
        String str2 = gqeVar.i() == 0 ? "" : new String(gqeVar.b, gqeVar.m(), gqeVar.i(), uve.a);
        int m = gqeVar.m();
        if (e8f.a.c(m, gqeVar.i() + m, gqeVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // cme, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof gqe)) {
            return new String((byte[]) remove, uve.a);
        }
        gqe gqeVar = (gqe) remove;
        return gqeVar.i() == 0 ? "" : new String(gqeVar.b, gqeVar.m(), gqeVar.i(), uve.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof gqe)) {
            return new String((byte[]) obj2, uve.a);
        }
        gqe gqeVar = (gqe) obj2;
        return gqeVar.i() == 0 ? "" : new String(gqeVar.b, gqeVar.m(), gqeVar.i(), uve.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // ywe
    public final ywe zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            q09.c();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new dye(arrayList2);
    }

    @Override // sye
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // sye
    public final sye zze() {
        return this.a ? new i7f(this) : this;
    }

    public dye(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // cme, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
