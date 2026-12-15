// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gvf extends btf implements RandomAccess, ivf {
    public final List b;

    static {
        new gvf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gvf(int i) {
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

    @Override // btf, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof ivf) {
            collection = ((ivf) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // ivf
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // btf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (!(obj instanceof ntf)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, uuf.a);
            frd frdVar = ywf.a;
            int length = bArr.length;
            frdVar.getClass();
            if (frd.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        ntf ntfVar = (ntf) obj;
        Charset charset = uuf.a;
        if (ntfVar.j() == 0) {
            str = "";
        } else {
            str = new String(ntfVar.b, 0, ntfVar.j(), charset);
        }
        int j = ntfVar.j();
        byte[] bArr2 = ntfVar.b;
        ywf.a.getClass();
        if (frd.b(j, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // btf, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof ntf)) {
            return new String((byte[]) remove, uuf.a);
        }
        ntf ntfVar = (ntf) remove;
        Charset charset = uuf.a;
        if (ntfVar.j() == 0) {
            return "";
        }
        return new String(ntfVar.b, 0, ntfVar.j(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof ntf)) {
            return new String((byte[]) obj2, uuf.a);
        }
        ntf ntfVar = (ntf) obj2;
        Charset charset = uuf.a;
        if (ntfVar.j() == 0) {
            return "";
        }
        return new String(ntfVar.b, 0, ntfVar.j(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // ivf
    public final ivf zzd() {
        return this.a ? new uwf(this) : this;
    }

    @Override // tuf
    public final tuf zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            id8.h();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new gvf(arrayList);
    }

    @Override // ivf
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public gvf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public gvf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // btf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
