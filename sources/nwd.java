// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class nwd extends pkd implements ywd, RandomAccess {
    public final ArrayList b;

    static {
        new nwd(10).a = false;
    }

    public nwd(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // pkd, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof ywd) {
            collection = ((ywd) collection).c();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // ywd
    public final List c() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // pkd, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // xud
    public final xud f(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            af8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new nwd(arrayList2);
    }

    @Override // ywd
    public final ywd g() {
        return this.a ? new o9e(this) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (vae.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof pnd) {
            pnd pndVar = (pnd) obj;
            str = pndVar.size() == 0 ? "" : new String(pndVar.b, pndVar.h(), pndVar.size(), ptd.a);
            int h = pndVar.h();
            if (!vae.a.b(pndVar.b, h, pndVar.size() + h)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, ptd.a);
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
        if (!(remove instanceof pnd)) {
            return new String((byte[]) remove, ptd.a);
        }
        pnd pndVar = (pnd) remove;
        return pndVar.size() == 0 ? "" : new String(pndVar.b, pndVar.h(), pndVar.size(), ptd.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof pnd)) {
            return new String((byte[]) obj2, ptd.a);
        }
        pnd pndVar = (pnd) obj2;
        return pndVar.size() == 0 ? "" : new String(pndVar.b, pndVar.h(), pndVar.size(), ptd.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public nwd(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // pkd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
