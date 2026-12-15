// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class f6f extends eue implements u6f, RandomAccess {
    public final ArrayList b;

    static {
        new f6f(10).a = false;
    }

    public f6f(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // eue, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof u6f) {
            collection = ((u6f) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // eue, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // u6f
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override // u6f
    public final void e(iye iyeVar) {
        h();
        this.b.add(iyeVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof iye)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, w3f.a);
            if (hgf.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        iye iyeVar = (iye) obj;
        String str2 = iyeVar.i() == 0 ? "" : new String(iyeVar.b, iyeVar.m(), iyeVar.i(), w3f.a);
        int m = iyeVar.m();
        if (hgf.a.c(m, iyeVar.i() + m, iyeVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // eue, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof iye)) {
            return new String((byte[]) remove, w3f.a);
        }
        iye iyeVar = (iye) remove;
        return iyeVar.i() == 0 ? "" : new String(iyeVar.b, iyeVar.m(), iyeVar.i(), w3f.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof iye)) {
            return new String((byte[]) obj2, w3f.a);
        }
        iye iyeVar = (iye) obj2;
        return iyeVar.i() == 0 ? "" : new String(iyeVar.b, iyeVar.m(), iyeVar.i(), w3f.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // a5f
    public final a5f zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            id8.h();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new f6f(arrayList2);
    }

    @Override // u6f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // u6f
    public final u6f zze() {
        return this.a ? new kff(this) : this;
    }

    public f6f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // eue, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
