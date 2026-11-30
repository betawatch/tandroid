// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class jvd extends ljd implements uvd, RandomAccess {
    public final ArrayList b;

    static {
        new jvd(10).a = false;
    }

    public jvd(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // ljd, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof uvd) {
            collection = ((uvd) collection).c();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // uvd
    public final List c() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // ljd, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // std
    public final std f(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            vd8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new jvd(arrayList2);
    }

    @Override // uvd
    public final uvd g() {
        return this.a ? new l8e(this) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (s9e.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof kmd) {
            kmd kmdVar = (kmd) obj;
            str = kmdVar.size() == 0 ? "" : new String(kmdVar.b, kmdVar.h(), kmdVar.size(), ksd.a);
            int h = kmdVar.h();
            if (!s9e.a.b(kmdVar.b, h, kmdVar.size() + h)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, ksd.a);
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
        if (!(remove instanceof kmd)) {
            return new String((byte[]) remove, ksd.a);
        }
        kmd kmdVar = (kmd) remove;
        return kmdVar.size() == 0 ? "" : new String(kmdVar.b, kmdVar.h(), kmdVar.size(), ksd.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof kmd)) {
            return new String((byte[]) obj2, ksd.a);
        }
        kmd kmdVar = (kmd) obj2;
        return kmdVar.size() == 0 ? "" : new String(kmdVar.b, kmdVar.h(), kmdVar.size(), ksd.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public jvd(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // ljd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
