// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class szg extends vng implements c0h, RandomAccess {
    public final ArrayList b;

    static {
        new szg(10).a = false;
    }

    public szg(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // vng, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof c0h) {
            collection = ((c0h) collection).d();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // vng, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // c0h
    public final List d() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (xdh.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof tqg) {
            tqg tqgVar = (tqg) obj;
            str = tqgVar.size() == 0 ? "" : new String(tqgVar.b, tqgVar.c(), tqgVar.size(), twg.a);
            int c = tqgVar.c();
            if (!xdh.a.b(tqgVar.b, c, tqgVar.size() + c)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, twg.a);
        }
        arrayList.set(i, str);
        return str;
    }

    @Override // ayg
    public final ayg i(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            h58.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new szg(arrayList2);
    }

    @Override // c0h
    public final c0h j() {
        return this.a ? new qch(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof tqg)) {
            return new String((byte[]) remove, twg.a);
        }
        tqg tqgVar = (tqg) remove;
        return tqgVar.size() == 0 ? "" : new String(tqgVar.b, tqgVar.c(), tqgVar.size(), twg.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof tqg)) {
            return new String((byte[]) obj2, twg.a);
        }
        tqg tqgVar = (tqg) obj2;
        return tqgVar.size() == 0 ? "" : new String(tqgVar.b, tqgVar.c(), tqgVar.size(), twg.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public szg(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // vng, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
