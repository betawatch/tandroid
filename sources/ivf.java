// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ivf extends dtf implements RandomAccess, kvf {
    public final List b;

    static {
        new ivf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ivf(int i) {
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

    @Override // dtf, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof kvf) {
            collection = ((kvf) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // kvf
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // dtf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (!(obj instanceof ptf)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, wuf.a);
            hrd hrdVar = axf.a;
            int length = bArr.length;
            hrdVar.getClass();
            if (hrd.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        ptf ptfVar = (ptf) obj;
        Charset charset = wuf.a;
        if (ptfVar.j() == 0) {
            str = "";
        } else {
            str = new String(ptfVar.b, 0, ptfVar.j(), charset);
        }
        int j = ptfVar.j();
        byte[] bArr2 = ptfVar.b;
        axf.a.getClass();
        if (hrd.b(j, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // dtf, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof ptf)) {
            return new String((byte[]) remove, wuf.a);
        }
        ptf ptfVar = (ptf) remove;
        Charset charset = wuf.a;
        if (ptfVar.j() == 0) {
            return "";
        }
        return new String(ptfVar.b, 0, ptfVar.j(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof ptf)) {
            return new String((byte[]) obj2, wuf.a);
        }
        ptf ptfVar = (ptf) obj2;
        Charset charset = wuf.a;
        if (ptfVar.j() == 0) {
            return "";
        }
        return new String(ptfVar.b, 0, ptfVar.j(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // kvf
    public final kvf zzd() {
        return this.a ? new wwf(this) : this;
    }

    @Override // vuf
    public final vuf zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            jd8.h();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new ivf(arrayList);
    }

    @Override // kvf
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public ivf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public ivf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // dtf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
