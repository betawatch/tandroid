// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class gzd extends jnd implements rzd, RandomAccess {
    public final ArrayList b;

    static {
        new gzd(10).a = false;
    }

    public gzd(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // jnd, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof rzd) {
            collection = ((rzd) collection).c();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // rzd
    public final List c() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // jnd, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // qxd
    public final qxd f(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            hb8.i();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new gzd(arrayList2);
    }

    @Override // rzd
    public final rzd g() {
        return this.a ? new hce(this) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (ode.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof iqd) {
            iqd iqdVar = (iqd) obj;
            str = iqdVar.size() == 0 ? "" : new String(iqdVar.b, iqdVar.h(), iqdVar.size(), iwd.a);
            int h = iqdVar.h();
            if (!ode.a.b(iqdVar.b, h, iqdVar.size() + h)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, iwd.a);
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
        if (!(remove instanceof iqd)) {
            return new String((byte[]) remove, iwd.a);
        }
        iqd iqdVar = (iqd) remove;
        return iqdVar.size() == 0 ? "" : new String(iqdVar.b, iqdVar.h(), iqdVar.size(), iwd.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof iqd)) {
            return new String((byte[]) obj2, iwd.a);
        }
        iqd iqdVar = (iqd) obj2;
        return iqdVar.size() == 0 ? "" : new String(iqdVar.b, iqdVar.h(), iqdVar.size(), iwd.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public gzd(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // jnd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
