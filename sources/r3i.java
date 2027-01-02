// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class r3i extends qrh implements g4i, RandomAccess {
    public final ArrayList b;

    static {
        new r3i(10).a = false;
    }

    public r3i(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // qrh, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof g4i) {
            collection = ((g4i) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // qrh, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // g4i
    public final Object e(int i) {
        return this.b.get(i);
    }

    @Override // g4i
    public final void f(uvh uvhVar) {
        c();
        this.b.add(uvhVar);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof uvh)) {
            byte[] bArr = (byte[]) obj;
            String str = new String(bArr, i1i.a);
            if (sdi.a.c(0, bArr.length, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        uvh uvhVar = (uvh) obj;
        String str2 = uvhVar.g() == 0 ? "" : new String(uvhVar.b, uvhVar.m(), uvhVar.g(), i1i.a);
        int m = uvhVar.m();
        if (sdi.a.c(m, uvhVar.g() + m, uvhVar.b)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override // qrh, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof uvh)) {
            return new String((byte[]) remove, i1i.a);
        }
        uvh uvhVar = (uvh) remove;
        return uvhVar.g() == 0 ? "" : new String(uvhVar.b, uvhVar.m(), uvhVar.g(), i1i.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof uvh)) {
            return new String((byte[]) obj2, i1i.a);
        }
        uvh uvhVar = (uvh) obj2;
        return uvhVar.g() == 0 ? "" : new String(uvhVar.b, uvhVar.m(), uvhVar.g(), i1i.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // n2i
    public final n2i zza(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            r28.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new r3i(arrayList2);
    }

    @Override // g4i
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // g4i
    public final g4i zze() {
        return this.a ? new wci(this) : this;
    }

    public r3i(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // qrh, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
