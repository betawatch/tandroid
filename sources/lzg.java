// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class lzg extends qng implements vzg, RandomAccess {
    public final ArrayList b;

    static {
        new lzg(10).a = false;
    }

    public lzg(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // qng, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof vzg) {
            collection = ((vzg) collection).d();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // qng, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // vzg
    public final List d() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (qdh.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof mqg) {
            mqg mqgVar = (mqg) obj;
            str = mqgVar.size() == 0 ? "" : new String(mqgVar.b, mqgVar.c(), mqgVar.size(), mwg.a);
            int c = mqgVar.c();
            if (!qdh.a.b(mqgVar.b, c, mqgVar.size() + c)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, mwg.a);
        }
        arrayList.set(i, str);
        return str;
    }

    @Override // txg
    public final txg i(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            r28.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new lzg(arrayList2);
    }

    @Override // vzg
    public final vzg j() {
        return this.a ? new jch(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof mqg)) {
            return new String((byte[]) remove, mwg.a);
        }
        mqg mqgVar = (mqg) remove;
        return mqgVar.size() == 0 ? "" : new String(mqgVar.b, mqgVar.c(), mqgVar.size(), mwg.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof mqg)) {
            return new String((byte[]) obj2, mwg.a);
        }
        mqg mqgVar = (mqg) obj2;
        return mqgVar.size() == 0 ? "" : new String(mqgVar.b, mqgVar.c(), mqgVar.size(), mwg.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public lzg(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // qng, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
