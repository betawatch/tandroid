// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class c8g extends x5g implements RandomAccess, e8g {
    public final List b;

    static {
        new c8g();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8g(int i) {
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

    @Override // x5g, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof e8g) {
            collection = ((e8g) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // e8g
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // x5g, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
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
        if (!(obj instanceof j6g)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, q7g.a);
            awd awdVar = u9g.a;
            int length = bArr.length;
            awdVar.getClass();
            if (awd.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        j6g j6gVar = (j6g) obj;
        Charset charset = q7g.a;
        if (j6gVar.h() == 0) {
            str = "";
        } else {
            str = new String(j6gVar.b, 0, j6gVar.h(), charset);
        }
        int h = j6gVar.h();
        byte[] bArr2 = j6gVar.b;
        u9g.a.getClass();
        if (awd.b(h, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // x5g, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof j6g)) {
            return new String((byte[]) remove, q7g.a);
        }
        j6g j6gVar = (j6g) remove;
        Charset charset = q7g.a;
        if (j6gVar.h() == 0) {
            return "";
        }
        return new String(j6gVar.b, 0, j6gVar.h(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof j6g)) {
            return new String((byte[]) obj2, q7g.a);
        }
        j6g j6gVar = (j6g) obj2;
        Charset charset = q7g.a;
        if (j6gVar.h() == 0) {
            return "";
        }
        return new String(j6gVar.b, 0, j6gVar.h(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // e8g
    public final e8g zzd() {
        return this.a ? new q9g(this) : this;
    }

    @Override // p7g
    public final p7g zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            qf8.d();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new c8g(arrayList);
    }

    @Override // e8g
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public c8g(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public c8g() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // x5g, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
