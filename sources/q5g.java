// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class q5g extends l3g implements RandomAccess, s5g {
    public final List b;

    static {
        new q5g();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5g(int i) {
        super(true);
        ArrayList arrayList = new ArrayList(i);
        this.b = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        f();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // l3g, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        f();
        if (collection instanceof s5g) {
            collection = ((s5g) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // s5g
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // l3g, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        f();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        String str;
        List list = this.b;
        Object obj = list.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof x3g)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, e5g.a);
            ntd ntdVar = i7g.a;
            int length = bArr.length;
            ntdVar.getClass();
            if (ntd.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        x3g x3gVar = (x3g) obj;
        Charset charset = e5g.a;
        if (x3gVar.j() == 0) {
            str = "";
        } else {
            str = new String(x3gVar.b, 0, x3gVar.j(), charset);
        }
        int j = x3gVar.j();
        byte[] bArr2 = x3gVar.b;
        i7g.a.getClass();
        if (ntd.b(j, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // l3g, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        f();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof x3g)) {
            return new String((byte[]) remove, e5g.a);
        }
        x3g x3gVar = (x3g) remove;
        Charset charset = e5g.a;
        if (x3gVar.j() == 0) {
            return "";
        }
        return new String(x3gVar.b, 0, x3gVar.j(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        f();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof x3g)) {
            return new String((byte[]) obj2, e5g.a);
        }
        x3g x3gVar = (x3g) obj2;
        Charset charset = e5g.a;
        if (x3gVar.j() == 0) {
            return "";
        }
        return new String(x3gVar.b, 0, x3gVar.j(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // s5g
    public final s5g zzd() {
        return this.a ? new e7g(this) : this;
    }

    @Override // d5g
    public final d5g zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            ce8.d();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new q5g(arrayList);
    }

    @Override // s5g
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public q5g(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public q5g() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // l3g, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
