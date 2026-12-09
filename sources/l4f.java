// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class l4f extends jse implements a5f, RandomAccess {
    public final ArrayList b;

    static {
        new l4f(10).a = false;
    }

    public l4f(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // jse, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof a5f) {
            collection = ((a5f) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // jse, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // a5f
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override // a5f
    public final void e(nwe nweVar) {
        h();
        this.b.add(nweVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof nwe)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, c2f.a);
            if (nef.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        nwe nweVar = (nwe) obj;
        String str2 = nweVar.i() == 0 ? "" : new String(nweVar.b, nweVar.m(), nweVar.i(), c2f.a);
        int m = nweVar.m();
        if (nef.a.c(m, nweVar.i() + m, nweVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // jse, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof nwe)) {
            return new String((byte[]) remove, c2f.a);
        }
        nwe nweVar = (nwe) remove;
        return nweVar.i() == 0 ? "" : new String(nweVar.b, nweVar.m(), nweVar.i(), c2f.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof nwe)) {
            return new String((byte[]) obj2, c2f.a);
        }
        nwe nweVar = (nwe) obj2;
        return nweVar.i() == 0 ? "" : new String(nweVar.b, nweVar.m(), nweVar.i(), c2f.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // g3f
    public final g3f zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            mc8.i();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new l4f(arrayList2);
    }

    @Override // a5f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // a5f
    public final a5f zze() {
        return this.a ? new qdf(this) : this;
    }

    public l4f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // jse, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
