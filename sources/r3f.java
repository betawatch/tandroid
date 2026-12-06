// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class r3f extends qre implements g4f, RandomAccess {
    public final ArrayList b;

    static {
        new r3f(10).a = false;
    }

    public r3f(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // qre, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof g4f) {
            collection = ((g4f) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // qre, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // g4f
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override // g4f
    public final void e(uve uveVar) {
        h();
        this.b.add(uveVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof uve)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, i1f.a);
            if (udf.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        uve uveVar = (uve) obj;
        String str2 = uveVar.i() == 0 ? "" : new String(uveVar.b, uveVar.m(), uveVar.i(), i1f.a);
        int m = uveVar.m();
        if (udf.a.c(m, uveVar.i() + m, uveVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // qre, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof uve)) {
            return new String((byte[]) remove, i1f.a);
        }
        uve uveVar = (uve) remove;
        return uveVar.i() == 0 ? "" : new String(uveVar.b, uveVar.m(), uveVar.i(), i1f.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof uve)) {
            return new String((byte[]) obj2, i1f.a);
        }
        uve uveVar = (uve) obj2;
        return uveVar.i() == 0 ? "" : new String(uveVar.b, uveVar.m(), uveVar.i(), i1f.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // m2f
    public final m2f zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            hb8.i();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new r3f(arrayList2);
    }

    @Override // g4f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // g4f
    public final g4f zze() {
        return this.a ? new xcf(this) : this;
    }

    public r3f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // qre, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
