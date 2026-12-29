// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class dsg extends ggg implements osg, RandomAccess {
    public final ArrayList b;

    static {
        new dsg(10).a = false;
    }

    public dsg(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // ggg, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof osg) {
            collection = ((osg) collection).d();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // ggg, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // osg
    public final List d() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (j6h.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof cjg) {
            cjg cjgVar = (cjg) obj;
            str = cjgVar.size() == 0 ? "" : new String(cjgVar.b, cjgVar.c(), cjgVar.size(), epg.a);
            int c = cjgVar.c();
            if (!j6h.a.b(cjgVar.b, c, cjgVar.size() + c)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, epg.a);
        }
        arrayList.set(i, str);
        return str;
    }

    @Override // mqg
    public final mqg i(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            s98.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new dsg(arrayList2);
    }

    @Override // osg
    public final osg j() {
        return this.a ? new c5h(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof cjg)) {
            return new String((byte[]) remove, epg.a);
        }
        cjg cjgVar = (cjg) remove;
        return cjgVar.size() == 0 ? "" : new String(cjgVar.b, cjgVar.c(), cjgVar.size(), epg.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof cjg)) {
            return new String((byte[]) obj2, epg.a);
        }
        cjg cjgVar = (cjg) obj2;
        return cjgVar.size() == 0 ? "" : new String(cjgVar.b, cjgVar.c(), cjgVar.size(), epg.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public dsg(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // ggg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
