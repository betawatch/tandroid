// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class cud extends fid implements oud, RandomAccess {
    public final ArrayList b;

    static {
        new cud(10).a = false;
    }

    public cud(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // fid, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof oud) {
            collection = ((oud) collection).c();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // oud
    public final List c() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // fid, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // msd
    public final msd f(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            vr8.c();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new cud(arrayList2);
    }

    @Override // oud
    public final oud g() {
        return this.a ? new f7e(this) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (m8e.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof eld) {
            eld eldVar = (eld) obj;
            str = eldVar.size() == 0 ? "" : new String(eldVar.b, eldVar.h(), eldVar.size(), erd.a);
            int h = eldVar.h();
            if (!m8e.a.b(eldVar.b, h, eldVar.size() + h)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, erd.a);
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
        if (!(remove instanceof eld)) {
            return new String((byte[]) remove, erd.a);
        }
        eld eldVar = (eld) remove;
        return eldVar.size() == 0 ? "" : new String(eldVar.b, eldVar.h(), eldVar.size(), erd.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof eld)) {
            return new String((byte[]) obj2, erd.a);
        }
        eld eldVar = (eld) obj2;
        return eldVar.size() == 0 ? "" : new String(eldVar.b, eldVar.h(), eldVar.size(), erd.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public cud(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // fid, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
