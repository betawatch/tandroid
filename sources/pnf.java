// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pnf extends klf implements RandomAccess, rnf {
    public final List b;

    static {
        new pnf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pnf(int i) {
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

    @Override // klf, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof rnf) {
            collection = ((rnf) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // rnf
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // klf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (!(obj instanceof wlf)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, dnf.a);
            njd njdVar = hpf.a;
            int length = bArr.length;
            njdVar.getClass();
            if (njd.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        wlf wlfVar = (wlf) obj;
        Charset charset = dnf.a;
        if (wlfVar.j() == 0) {
            str = "";
        } else {
            str = new String(wlfVar.b, 0, wlfVar.j(), charset);
        }
        int j = wlfVar.j();
        byte[] bArr2 = wlfVar.b;
        hpf.a.getClass();
        if (njd.b(j, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // klf, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof wlf)) {
            return new String((byte[]) remove, dnf.a);
        }
        wlf wlfVar = (wlf) remove;
        Charset charset = dnf.a;
        if (wlfVar.j() == 0) {
            return "";
        }
        return new String(wlfVar.b, 0, wlfVar.j(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof wlf)) {
            return new String((byte[]) obj2, dnf.a);
        }
        wlf wlfVar = (wlf) obj2;
        Charset charset = dnf.a;
        if (wlfVar.j() == 0) {
            return "";
        }
        return new String(wlfVar.b, 0, wlfVar.j(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // rnf
    public final rnf zzd() {
        return this.a ? new dpf(this) : this;
    }

    @Override // cnf
    public final cnf zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            vr8.c();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new pnf(arrayList);
    }

    @Override // rnf
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public pnf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public pnf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // klf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
