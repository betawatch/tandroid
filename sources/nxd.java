// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class nxd extends pld implements yxd, RandomAccess {
    public final ArrayList b;

    static {
        new nxd(10).a = false;
    }

    public nxd(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // pld, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof yxd) {
            collection = ((yxd) collection).c();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // yxd
    public final List c() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // pld, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // wvd
    public final wvd f(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            zf8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new nxd(arrayList2);
    }

    @Override // yxd
    public final yxd g() {
        return this.a ? new nae(this) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (ube.a.b(r0, 0, r0.length) != false) goto L17;
     */
    @Override // java.util.AbstractList, java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(int i) {
        String str;
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof pod) {
            pod podVar = (pod) obj;
            str = podVar.size() == 0 ? "" : new String(podVar.b, podVar.h(), podVar.size(), oud.a);
            int h = podVar.h();
            if (!ube.a.b(podVar.b, h, podVar.size() + h)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, oud.a);
        }
        arrayList.set(i, str);
        return str;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof pod)) {
            return new String((byte[]) remove, oud.a);
        }
        pod podVar = (pod) remove;
        return podVar.size() == 0 ? "" : new String(podVar.b, podVar.h(), podVar.size(), oud.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof pod)) {
            return new String((byte[]) obj2, oud.a);
        }
        pod podVar = (pod) obj2;
        return podVar.size() == 0 ? "" : new String(podVar.b, podVar.h(), podVar.size(), oud.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public nxd(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // pld, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
