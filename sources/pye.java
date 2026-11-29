// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pye extends ome implements eze, RandomAccess {
    public final ArrayList b;

    static {
        new pye(10).a = false;
    }

    public pye(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // ome, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof eze) {
            collection = ((eze) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // ome, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // eze
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override // eze
    public final void e(sqe sqeVar) {
        h();
        this.b.add(sqeVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof sqe)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, gwe.a);
            if (q8f.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        sqe sqeVar = (sqe) obj;
        String str2 = sqeVar.i() == 0 ? "" : new String(sqeVar.b, sqeVar.m(), sqeVar.i(), gwe.a);
        int m = sqeVar.m();
        if (q8f.a.c(m, sqeVar.i() + m, sqeVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // ome, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof sqe)) {
            return new String((byte[]) remove, gwe.a);
        }
        sqe sqeVar = (sqe) remove;
        return sqeVar.i() == 0 ? "" : new String(sqeVar.b, sqeVar.m(), sqeVar.i(), gwe.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof sqe)) {
            return new String((byte[]) obj2, gwe.a);
        }
        sqe sqeVar = (sqe) obj2;
        return sqeVar.i() == 0 ? "" : new String(sqeVar.b, sqeVar.m(), sqeVar.i(), gwe.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // kxe
    public final kxe zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            vr8.c();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new pye(arrayList2);
    }

    @Override // eze
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // eze
    public final eze zze() {
        return this.a ? new u7f(this) : this;
    }

    public pye(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // ome, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
