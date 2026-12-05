// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class czd extends end implements nzd, RandomAccess {
    public final ArrayList b;

    static {
        new czd(10).a = false;
    }

    public czd(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // end, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof nzd) {
            collection = ((nzd) collection).c();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // nzd
    public final List c() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // end, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // lxd
    public final lxd f(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            ab8.i();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new czd(arrayList2);
    }

    @Override // nzd
    public final nzd g() {
        return this.a ? new cce(this) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (jde.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof eqd) {
            eqd eqdVar = (eqd) obj;
            str = eqdVar.size() == 0 ? "" : new String(eqdVar.b, eqdVar.h(), eqdVar.size(), dwd.a);
            int h = eqdVar.h();
            if (!jde.a.b(eqdVar.b, h, eqdVar.size() + h)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, dwd.a);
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
        if (!(remove instanceof eqd)) {
            return new String((byte[]) remove, dwd.a);
        }
        eqd eqdVar = (eqd) remove;
        return eqdVar.size() == 0 ? "" : new String(eqdVar.b, eqdVar.h(), eqdVar.size(), dwd.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof eqd)) {
            return new String((byte[]) obj2, dwd.a);
        }
        eqd eqdVar = (eqd) obj2;
        return eqdVar.size() == 0 ? "" : new String(eqdVar.b, eqdVar.h(), eqdVar.size(), dwd.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public czd(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // end, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
