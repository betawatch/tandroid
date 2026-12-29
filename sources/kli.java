// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kli extends fji implements RandomAccess, mli {
    public final List b;

    static {
        new kli();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kli(int i) {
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

    @Override // fji, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof mli) {
            collection = ((mli) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // mli
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // fji, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (!(obj instanceof rji)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, yki.a);
            k9g k9gVar = cni.a;
            int length = bArr.length;
            k9gVar.getClass();
            if (k9g.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        rji rjiVar = (rji) obj;
        Charset charset = yki.a;
        if (rjiVar.h() == 0) {
            str = "";
        } else {
            str = new String(rjiVar.b, 0, rjiVar.h(), charset);
        }
        int h = rjiVar.h();
        byte[] bArr2 = rjiVar.b;
        cni.a.getClass();
        if (k9g.b(h, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // fji, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof rji)) {
            return new String((byte[]) remove, yki.a);
        }
        rji rjiVar = (rji) remove;
        Charset charset = yki.a;
        if (rjiVar.h() == 0) {
            return "";
        }
        return new String(rjiVar.b, 0, rjiVar.h(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof rji)) {
            return new String((byte[]) obj2, yki.a);
        }
        rji rjiVar = (rji) obj2;
        Charset charset = yki.a;
        if (rjiVar.h() == 0) {
            return "";
        }
        return new String(rjiVar.b, 0, rjiVar.h(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // mli
    public final mli zzd() {
        return this.a ? new ymi(this) : this;
    }

    @Override // xki
    public final xki zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            s98.d();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new kli(arrayList);
    }

    @Override // mli
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public kli(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public kli() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // fji, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
