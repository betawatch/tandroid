// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kwh extends jkh implements zwh, RandomAccess {
    public final ArrayList b;

    static {
        new kwh(10).a = false;
    }

    public kwh(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // jkh, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof zwh) {
            collection = ((zwh) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // jkh, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // zwh
    public final Object e(int i) {
        return this.b.get(i);
    }

    @Override // zwh
    public final void f(noh nohVar) {
        c();
        this.b.add(nohVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof noh)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, buh.a);
            if (l6i.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        noh nohVar = (noh) obj;
        String str2 = nohVar.g() == 0 ? "" : new String(nohVar.b, nohVar.m(), nohVar.g(), buh.a);
        int m = nohVar.m();
        if (l6i.a.c(m, nohVar.g() + m, nohVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // jkh, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof noh)) {
            return new String((byte[]) remove, buh.a);
        }
        noh nohVar = (noh) remove;
        return nohVar.g() == 0 ? "" : new String(nohVar.b, nohVar.m(), nohVar.g(), buh.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof noh)) {
            return new String((byte[]) obj2, buh.a);
        }
        noh nohVar = (noh) obj2;
        return nohVar.g() == 0 ? "" : new String(nohVar.b, nohVar.m(), nohVar.g(), buh.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // fvh
    public final fvh zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            s98.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new kwh(arrayList2);
    }

    @Override // zwh
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // zwh
    public final zwh zze() {
        return this.a ? new o5i(this) : this;
    }

    public kwh(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // jkh, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
