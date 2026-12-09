// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ltf extends grf implements RandomAccess, ntf {
    public final List b;

    static {
        new ltf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ltf(int i) {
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

    @Override // grf, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof ntf) {
            collection = ((ntf) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // ntf
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // grf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (!(obj instanceof srf)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, zsf.a);
            kpd kpdVar = evf.a;
            int length = bArr.length;
            kpdVar.getClass();
            if (kpd.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        srf srfVar = (srf) obj;
        Charset charset = zsf.a;
        if (srfVar.j() == 0) {
            str = "";
        } else {
            str = new String(srfVar.b, 0, srfVar.j(), charset);
        }
        int j = srfVar.j();
        byte[] bArr2 = srfVar.b;
        evf.a.getClass();
        if (kpd.b(j, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // grf, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof srf)) {
            return new String((byte[]) remove, zsf.a);
        }
        srf srfVar = (srf) remove;
        Charset charset = zsf.a;
        if (srfVar.j() == 0) {
            return "";
        }
        return new String(srfVar.b, 0, srfVar.j(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof srf)) {
            return new String((byte[]) obj2, zsf.a);
        }
        srf srfVar = (srf) obj2;
        Charset charset = zsf.a;
        if (srfVar.j() == 0) {
            return "";
        }
        return new String(srfVar.b, 0, srfVar.j(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // ntf
    public final ntf zzd() {
        return this.a ? new zuf(this) : this;
    }

    @Override // ysf
    public final ysf zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            mc8.i();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new ltf(arrayList);
    }

    @Override // ntf
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public ltf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public ltf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // grf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
