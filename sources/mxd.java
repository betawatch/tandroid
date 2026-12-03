// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class mxd extends old implements xxd, RandomAccess {
    public final ArrayList b;

    static {
        new mxd(10).a = false;
    }

    public mxd(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // old, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof xxd) {
            collection = ((xxd) collection).c();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // xxd
    public final List c() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // old, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // vvd
    public final vvd f(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            yf8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new mxd(arrayList2);
    }

    @Override // xxd
    public final xxd g() {
        return this.a ? new mae(this) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (tbe.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof ood) {
            ood oodVar = (ood) obj;
            str = oodVar.size() == 0 ? "" : new String(oodVar.b, oodVar.h(), oodVar.size(), nud.a);
            int h = oodVar.h();
            if (!tbe.a.b(oodVar.b, h, oodVar.size() + h)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, nud.a);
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
        if (!(remove instanceof ood)) {
            return new String((byte[]) remove, nud.a);
        }
        ood oodVar = (ood) remove;
        return oodVar.size() == 0 ? "" : new String(oodVar.b, oodVar.h(), oodVar.size(), nud.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof ood)) {
            return new String((byte[]) obj2, nud.a);
        }
        ood oodVar = (ood) obj2;
        return oodVar.size() == 0 ? "" : new String(oodVar.b, oodVar.h(), oodVar.size(), nud.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public mxd(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // old, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
