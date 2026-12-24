// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class syf extends nwf implements RandomAccess, uyf {
    public final List b;

    static {
        new syf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public syf(int i) {
        super(true);
        ArrayList arrayList = new ArrayList(i);
        this.b = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // nwf, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof uyf) {
            collection = ((uyf) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // uyf
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // nwf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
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
        if (!(obj instanceof zwf)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, gyf.a);
            rud rudVar = k0g.a;
            int length = bArr.length;
            rudVar.getClass();
            if (rud.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        zwf zwfVar = (zwf) obj;
        Charset charset = gyf.a;
        if (zwfVar.j() == 0) {
            str = "";
        } else {
            str = new String(zwfVar.b, 0, zwfVar.j(), charset);
        }
        int j = zwfVar.j();
        byte[] bArr2 = zwfVar.b;
        k0g.a.getClass();
        if (rud.b(j, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // nwf, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof zwf)) {
            return new String((byte[]) remove, gyf.a);
        }
        zwf zwfVar = (zwf) remove;
        Charset charset = gyf.a;
        if (zwfVar.j() == 0) {
            return "";
        }
        return new String(zwfVar.b, 0, zwfVar.j(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof zwf)) {
            return new String((byte[]) obj2, gyf.a);
        }
        zwf zwfVar = (zwf) obj2;
        Charset charset = gyf.a;
        if (zwfVar.j() == 0) {
            return "";
        }
        return new String(zwfVar.b, 0, zwfVar.j(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // uyf
    public final uyf zzd() {
        return this.a ? new g0g(this) : this;
    }

    @Override // fyf
    public final fyf zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            ze8.h();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new syf(arrayList);
    }

    @Override // uyf
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public syf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public syf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // nwf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
