// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class szd extends vnd implements d0e, RandomAccess {
    public final ArrayList b;

    static {
        new szd(10).a = false;
    }

    public szd(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // vnd, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof d0e) {
            collection = ((d0e) collection).c();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // d0e
    public final List c() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // vnd, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // cyd
    public final cyd f(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            dc8.i();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new szd(arrayList2);
    }

    @Override // d0e
    public final d0e g() {
        return this.a ? new tce(this) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (aee.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof uqd) {
            uqd uqdVar = (uqd) obj;
            str = uqdVar.size() == 0 ? "" : new String(uqdVar.b, uqdVar.h(), uqdVar.size(), uwd.a);
            int h = uqdVar.h();
            if (!aee.a.b(uqdVar.b, h, uqdVar.size() + h)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, uwd.a);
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
        if (!(remove instanceof uqd)) {
            return new String((byte[]) remove, uwd.a);
        }
        uqd uqdVar = (uqd) remove;
        return uqdVar.size() == 0 ? "" : new String(uqdVar.b, uqdVar.h(), uqdVar.size(), uwd.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof uqd)) {
            return new String((byte[]) obj2, uwd.a);
        }
        uqd uqdVar = (uqd) obj2;
        return uqdVar.size() == 0 ? "" : new String(uqdVar.b, uqdVar.h(), uqdVar.size(), uwd.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public szd(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // vnd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
