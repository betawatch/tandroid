// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class v1e extends xpd implements g2e, RandomAccess {
    public final ArrayList b;

    static {
        new v1e(10).a = false;
    }

    public v1e(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // xpd, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof g2e) {
            collection = ((g2e) collection).c();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // g2e
    public final List c() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // xpd, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // e0e
    public final e0e f(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            id8.h();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new v1e(arrayList2);
    }

    @Override // g2e
    public final g2e g() {
        return this.a ? new vee(this) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (cge.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof wsd) {
            wsd wsdVar = (wsd) obj;
            str = wsdVar.size() == 0 ? "" : new String(wsdVar.b, wsdVar.h(), wsdVar.size(), wyd.a);
            int h = wsdVar.h();
            if (!cge.a.b(wsdVar.b, h, wsdVar.size() + h)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, wyd.a);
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
        if (!(remove instanceof wsd)) {
            return new String((byte[]) remove, wyd.a);
        }
        wsd wsdVar = (wsd) remove;
        return wsdVar.size() == 0 ? "" : new String(wsdVar.b, wsdVar.h(), wsdVar.size(), wyd.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof wsd)) {
            return new String((byte[]) obj2, wyd.a);
        }
        wsd wsdVar = (wsd) obj2;
        return wsdVar.size() == 0 ? "" : new String(wsdVar.b, wsdVar.h(), wsdVar.size(), wyd.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public v1e(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // xpd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
