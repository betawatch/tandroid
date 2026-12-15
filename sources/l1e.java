// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class l1e extends npd implements w1e, RandomAccess {
    public final ArrayList b;

    static {
        new l1e(10).a = false;
    }

    public l1e(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // npd, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof w1e) {
            collection = ((w1e) collection).c();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // w1e
    public final List c() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // npd, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // uzd
    public final uzd f(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            fd8.h();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new l1e(arrayList2);
    }

    @Override // w1e
    public final w1e g() {
        return this.a ? new lee(this) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (sfe.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof msd) {
            msd msdVar = (msd) obj;
            str = msdVar.size() == 0 ? "" : new String(msdVar.b, msdVar.h(), msdVar.size(), myd.a);
            int h = msdVar.h();
            if (!sfe.a.b(msdVar.b, h, msdVar.size() + h)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, myd.a);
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
        if (!(remove instanceof msd)) {
            return new String((byte[]) remove, myd.a);
        }
        msd msdVar = (msd) remove;
        return msdVar.size() == 0 ? "" : new String(msdVar.b, msdVar.h(), msdVar.size(), myd.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof msd)) {
            return new String((byte[]) obj2, myd.a);
        }
        msd msdVar = (msd) obj2;
        return msdVar.size() == 0 ? "" : new String(msdVar.b, msdVar.h(), msdVar.size(), myd.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public l1e(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // npd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
