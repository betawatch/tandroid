// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class nwf extends pkf implements ywf, RandomAccess {
    public final ArrayList b;

    static {
        new nwf(10).a = false;
    }

    public nwf(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // pkf, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof ywf) {
            collection = ((ywf) collection).d();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // pkf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // ywf
    public final List d() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (sag.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof nnf) {
            nnf nnfVar = (nnf) obj;
            str = nnfVar.size() == 0 ? "" : new String(nnfVar.b, nnfVar.c(), nnfVar.size(), otf.a);
            int c = nnfVar.c();
            if (!sag.a.b(nnfVar.b, c, nnfVar.size() + c)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, otf.a);
        }
        arrayList.set(i, str);
        return str;
    }

    @Override // wuf
    public final wuf i(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            le8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new nwf(arrayList2);
    }

    @Override // ywf
    public final ywf j() {
        return this.a ? new m9g(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof nnf)) {
            return new String((byte[]) remove, otf.a);
        }
        nnf nnfVar = (nnf) remove;
        return nnfVar.size() == 0 ? "" : new String(nnfVar.b, nnfVar.c(), nnfVar.size(), otf.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof nnf)) {
            return new String((byte[]) obj2, otf.a);
        }
        nnf nnfVar = (nnf) obj2;
        return nnfVar.size() == 0 ? "" : new String(nnfVar.b, nnfVar.c(), nnfVar.size(), otf.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public nwf(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // pkf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
