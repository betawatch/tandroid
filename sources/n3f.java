// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class n3f extends lre implements c4f, RandomAccess {
    public final ArrayList b;

    static {
        new n3f(10).a = false;
    }

    public n3f(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // lre, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof c4f) {
            collection = ((c4f) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // lre, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // c4f
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override // c4f
    public final void e(pve pveVar) {
        h();
        this.b.add(pveVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof pve)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, e1f.a);
            if (odf.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        pve pveVar = (pve) obj;
        String str2 = pveVar.i() == 0 ? "" : new String(pveVar.b, pveVar.m(), pveVar.i(), e1f.a);
        int m = pveVar.m();
        if (odf.a.c(m, pveVar.i() + m, pveVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // lre, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof pve)) {
            return new String((byte[]) remove, e1f.a);
        }
        pve pveVar = (pve) remove;
        return pveVar.i() == 0 ? "" : new String(pveVar.b, pveVar.m(), pveVar.i(), e1f.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof pve)) {
            return new String((byte[]) obj2, e1f.a);
        }
        pve pveVar = (pve) obj2;
        return pveVar.i() == 0 ? "" : new String(pveVar.b, pveVar.m(), pveVar.i(), e1f.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // i2f
    public final i2f zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            ab8.i();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new n3f(arrayList2);
    }

    @Override // c4f
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // c4f
    public final c4f zze() {
        return this.a ? new rcf(this) : this;
    }

    public n3f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // lre, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
