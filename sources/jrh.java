// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jrh extends dph implements RandomAccess, lrh {
    public final List b;

    static {
        new jrh();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jrh(int i) {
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

    @Override // dph, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof lrh) {
            collection = ((lrh) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // lrh
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // dph, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (!(obj instanceof pph)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, xqh.a);
            gff gffVar = bth.a;
            int length = bArr.length;
            gffVar.getClass();
            if (gff.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        pph pphVar = (pph) obj;
        Charset charset = xqh.a;
        if (pphVar.h() == 0) {
            str = "";
        } else {
            str = new String(pphVar.b, 0, pphVar.h(), charset);
        }
        int h = pphVar.h();
        byte[] bArr2 = pphVar.b;
        bth.a.getClass();
        if (gff.b(h, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // dph, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof pph)) {
            return new String((byte[]) remove, xqh.a);
        }
        pph pphVar = (pph) remove;
        Charset charset = xqh.a;
        if (pphVar.h() == 0) {
            return "";
        }
        return new String(pphVar.b, 0, pphVar.h(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof pph)) {
            return new String((byte[]) obj2, xqh.a);
        }
        pph pphVar = (pph) obj2;
        Charset charset = xqh.a;
        if (pphVar.h() == 0) {
            return "";
        }
        return new String(pphVar.b, 0, pphVar.h(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // lrh
    public final lrh zzd() {
        return this.a ? new xsh(this) : this;
    }

    @Override // wqh
    public final wqh zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            lf8.d();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new jrh(arrayList);
    }

    @Override // lrh
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public jrh(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public jrh() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // dph, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
