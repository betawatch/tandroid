// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class kog extends mcg implements uog, RandomAccess {
    public final ArrayList b;

    static {
        new kog(10).a = false;
    }

    public kog(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // mcg, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof uog) {
            collection = ((uog) collection).d();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // mcg, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // uog
    public final List d() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (p2h.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof ifg) {
            ifg ifgVar = (ifg) obj;
            str = ifgVar.size() == 0 ? "" : new String(ifgVar.b, ifgVar.c(), ifgVar.size(), klg.a);
            int c = ifgVar.c();
            if (!p2h.a.b(ifgVar.b, c, ifgVar.size() + c)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, klg.a);
        }
        arrayList.set(i, str);
        return str;
    }

    @Override // smg
    public final smg i(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            q78.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new kog(arrayList2);
    }

    @Override // uog
    public final uog j() {
        return this.a ? new i1h(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof ifg)) {
            return new String((byte[]) remove, klg.a);
        }
        ifg ifgVar = (ifg) remove;
        return ifgVar.size() == 0 ? "" : new String(ifgVar.b, ifgVar.c(), ifgVar.size(), klg.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof ifg)) {
            return new String((byte[]) obj2, klg.a);
        }
        ifg ifgVar = (ifg) obj2;
        return ifgVar.size() == 0 ? "" : new String(ifgVar.b, ifgVar.c(), ifgVar.size(), klg.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public kog(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // mcg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
