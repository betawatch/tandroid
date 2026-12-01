// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class mwd extends okd implements xwd, RandomAccess {
    public final ArrayList b;

    static {
        new mwd(10).a = false;
    }

    public mwd(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // okd, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof xwd) {
            collection = ((xwd) collection).c();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // xwd
    public final List c() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // okd, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // wud
    public final wud f(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            ze8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new mwd(arrayList2);
    }

    @Override // xwd
    public final xwd g() {
        return this.a ? new n9e(this) : this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (uae.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof ond) {
            ond ondVar = (ond) obj;
            str = ondVar.size() == 0 ? "" : new String(ondVar.b, ondVar.h(), ondVar.size(), otd.a);
            int h = ondVar.h();
            if (!uae.a.b(ondVar.b, h, ondVar.size() + h)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, otd.a);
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
        if (!(remove instanceof ond)) {
            return new String((byte[]) remove, otd.a);
        }
        ond ondVar = (ond) remove;
        return ondVar.size() == 0 ? "" : new String(ondVar.b, ondVar.h(), ondVar.size(), otd.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof ond)) {
            return new String((byte[]) obj2, otd.a);
        }
        ond ondVar = (ond) obj2;
        return ondVar.size() == 0 ? "" : new String(ondVar.b, ondVar.h(), ondVar.size(), otd.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public mwd(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // okd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
