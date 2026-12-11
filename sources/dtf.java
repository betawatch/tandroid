// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dtf extends yqf implements RandomAccess, ftf {
    public final List b;

    static {
        new dtf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dtf(int i) {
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

    @Override // yqf, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof ftf) {
            collection = ((ftf) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // ftf
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // yqf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (!(obj instanceof krf)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, rsf.a);
            dpd dpdVar = wuf.a;
            int length = bArr.length;
            dpdVar.getClass();
            if (dpd.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        krf krfVar = (krf) obj;
        Charset charset = rsf.a;
        if (krfVar.j() == 0) {
            str = "";
        } else {
            str = new String(krfVar.b, 0, krfVar.j(), charset);
        }
        int j = krfVar.j();
        byte[] bArr2 = krfVar.b;
        wuf.a.getClass();
        if (dpd.b(j, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // yqf, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof krf)) {
            return new String((byte[]) remove, rsf.a);
        }
        krf krfVar = (krf) remove;
        Charset charset = rsf.a;
        if (krfVar.j() == 0) {
            return "";
        }
        return new String(krfVar.b, 0, krfVar.j(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof krf)) {
            return new String((byte[]) obj2, rsf.a);
        }
        krf krfVar = (krf) obj2;
        Charset charset = rsf.a;
        if (krfVar.j() == 0) {
            return "";
        }
        return new String(krfVar.b, 0, krfVar.j(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // ftf
    public final ftf zzd() {
        return this.a ? new ruf(this) : this;
    }

    @Override // qsf
    public final qsf zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            dc8.i();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new dtf(arrayList);
    }

    @Override // ftf
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public dtf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public dtf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // yqf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
