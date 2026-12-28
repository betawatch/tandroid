// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qhi extends lfi implements RandomAccess, shi {
    public final List b;

    static {
        new qhi();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qhi(int i) {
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

    @Override // lfi, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof shi) {
            collection = ((shi) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // shi
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // lfi, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (!(obj instanceof xfi)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, ehi.a);
            q5g q5gVar = iji.a;
            int length = bArr.length;
            q5gVar.getClass();
            if (q5g.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        xfi xfiVar = (xfi) obj;
        Charset charset = ehi.a;
        if (xfiVar.h() == 0) {
            str = "";
        } else {
            str = new String(xfiVar.b, 0, xfiVar.h(), charset);
        }
        int h = xfiVar.h();
        byte[] bArr2 = xfiVar.b;
        iji.a.getClass();
        if (q5g.b(h, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // lfi, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof xfi)) {
            return new String((byte[]) remove, ehi.a);
        }
        xfi xfiVar = (xfi) remove;
        Charset charset = ehi.a;
        if (xfiVar.h() == 0) {
            return "";
        }
        return new String(xfiVar.b, 0, xfiVar.h(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof xfi)) {
            return new String((byte[]) obj2, ehi.a);
        }
        xfi xfiVar = (xfi) obj2;
        Charset charset = ehi.a;
        if (xfiVar.h() == 0) {
            return "";
        }
        return new String(xfiVar.b, 0, xfiVar.h(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // shi
    public final shi zzd() {
        return this.a ? new eji(this) : this;
    }

    @Override // dhi
    public final dhi zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            q78.d();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new qhi(arrayList);
    }

    @Override // shi
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public qhi(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public qhi() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // lfi, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
