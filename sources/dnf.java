// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dnf extends ykf implements RandomAccess, fnf {
    public final List b;

    static {
        new dnf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnf(int i) {
        super(true);
        ArrayList arrayList = new ArrayList(i);
        this.b = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // ykf, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof fnf) {
            collection = ((fnf) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // fnf
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // ykf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        String str;
        List list = this.b;
        Object obj = list.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof klf)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, rmf.a);
            bjd bjdVar = vof.a;
            int length = bArr.length;
            bjdVar.getClass();
            if (bjd.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        klf klfVar = (klf) obj;
        Charset charset = rmf.a;
        if (klfVar.j() == 0) {
            str = "";
        } else {
            str = new String(klfVar.b, 0, klfVar.j(), charset);
        }
        int j = klfVar.j();
        byte[] bArr2 = klfVar.b;
        vof.a.getClass();
        if (bjd.b(j, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // ykf, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof klf)) {
            return new String((byte[]) remove, rmf.a);
        }
        klf klfVar = (klf) remove;
        Charset charset = rmf.a;
        if (klfVar.j() == 0) {
            return "";
        }
        return new String(klfVar.b, 0, klfVar.j(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof klf)) {
            return new String((byte[]) obj2, rmf.a);
        }
        klf klfVar = (klf) obj2;
        Charset charset = rmf.a;
        if (klfVar.j() == 0) {
            return "";
        }
        return new String(klfVar.b, 0, klfVar.j(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // fnf
    public final fnf zzd() {
        return this.a ? new rof(this) : this;
    }

    @Override // qmf
    public final qmf zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            q09.c();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new dnf(arrayList);
    }

    @Override // fnf
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public dnf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public dnf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // ykf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
