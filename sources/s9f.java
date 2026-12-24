// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class s9f extends qxe implements haf, RandomAccess {
    public final ArrayList b;

    static {
        new s9f(10).a = false;
    }

    public s9f(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // qxe, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof haf) {
            collection = ((haf) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // qxe, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // haf
    public final Object e(int i) {
        return this.b.get(i);
    }

    @Override // haf
    public final void f(u1f u1fVar) {
        c();
        this.b.add(u1fVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof u1f)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, j7f.a);
            if (ujf.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        u1f u1fVar = (u1f) obj;
        String str2 = u1fVar.i() == 0 ? "" : new String(u1fVar.b, u1fVar.m(), u1fVar.i(), j7f.a);
        int m = u1fVar.m();
        if (ujf.a.c(m, u1fVar.i() + m, u1fVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // qxe, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof u1f)) {
            return new String((byte[]) remove, j7f.a);
        }
        u1f u1fVar = (u1f) remove;
        return u1fVar.i() == 0 ? "" : new String(u1fVar.b, u1fVar.m(), u1fVar.i(), j7f.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof u1f)) {
            return new String((byte[]) obj2, j7f.a);
        }
        u1f u1fVar = (u1f) obj2;
        return u1fVar.i() == 0 ? "" : new String(u1fVar.b, u1fVar.m(), u1fVar.i(), j7f.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // n8f
    public final n8f zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            ze8.h();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new s9f(arrayList2);
    }

    @Override // haf
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // haf
    public final haf zze() {
        return this.a ? new xif(this) : this;
    }

    public s9f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // qxe, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
