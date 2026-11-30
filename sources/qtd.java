// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class qtd extends thd implements cud, RandomAccess {
    public final ArrayList b;

    static {
        new qtd(10).a = false;
    }

    public qtd(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // thd, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof cud) {
            collection = ((cud) collection).c();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // cud
    public final List c() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // thd, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // asd
    public final asd f(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            q09.c();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new qtd(arrayList2);
    }

    @Override // cud
    public final cud g() {
        return this.a ? new r6e(this) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (y7e.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof skd) {
            skd skdVar = (skd) obj;
            str = skdVar.size() == 0 ? "" : new String(skdVar.b, skdVar.h(), skdVar.size(), sqd.a);
            int h = skdVar.h();
            if (!y7e.a.b(skdVar.b, h, skdVar.size() + h)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, sqd.a);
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
        if (!(remove instanceof skd)) {
            return new String((byte[]) remove, sqd.a);
        }
        skd skdVar = (skd) remove;
        return skdVar.size() == 0 ? "" : new String(skdVar.b, skdVar.h(), skdVar.size(), sqd.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof skd)) {
            return new String((byte[]) obj2, sqd.a);
        }
        skd skdVar = (skd) obj2;
        return skdVar.size() == 0 ? "" : new String(skdVar.b, skdVar.h(), skdVar.size(), sqd.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public qtd(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // thd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
