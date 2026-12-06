// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ssf extends nqf implements RandomAccess, usf {
    public final List b;

    static {
        new ssf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ssf(int i) {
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

    @Override // nqf, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof usf) {
            collection = ((usf) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // usf
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // nqf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (!(obj instanceof zqf)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, gsf.a);
            rod rodVar = luf.a;
            int length = bArr.length;
            rodVar.getClass();
            if (rod.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        zqf zqfVar = (zqf) obj;
        Charset charset = gsf.a;
        if (zqfVar.j() == 0) {
            str = "";
        } else {
            str = new String(zqfVar.b, 0, zqfVar.j(), charset);
        }
        int j = zqfVar.j();
        byte[] bArr2 = zqfVar.b;
        luf.a.getClass();
        if (rod.b(j, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // nqf, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof zqf)) {
            return new String((byte[]) remove, gsf.a);
        }
        zqf zqfVar = (zqf) remove;
        Charset charset = gsf.a;
        if (zqfVar.j() == 0) {
            return "";
        }
        return new String(zqfVar.b, 0, zqfVar.j(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof zqf)) {
            return new String((byte[]) obj2, gsf.a);
        }
        zqf zqfVar = (zqf) obj2;
        Charset charset = gsf.a;
        if (zqfVar.j() == 0) {
            return "";
        }
        return new String(zqfVar.b, 0, zqfVar.j(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // usf
    public final usf zzd() {
        return this.a ? new guf(this) : this;
    }

    @Override // fsf
    public final fsf zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            hb8.i();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new ssf(arrayList);
    }

    @Override // usf
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public ssf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public ssf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // nqf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
