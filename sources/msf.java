// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class msf extends hqf implements RandomAccess, osf {
    public final List b;

    static {
        new msf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public msf(int i) {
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

    @Override // hqf, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof osf) {
            collection = ((osf) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // osf
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // hqf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (!(obj instanceof tqf)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, asf.a);
            mod modVar = fuf.a;
            int length = bArr.length;
            modVar.getClass();
            if (mod.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        tqf tqfVar = (tqf) obj;
        Charset charset = asf.a;
        if (tqfVar.j() == 0) {
            str = "";
        } else {
            str = new String(tqfVar.b, 0, tqfVar.j(), charset);
        }
        int j = tqfVar.j();
        byte[] bArr2 = tqfVar.b;
        fuf.a.getClass();
        if (mod.b(j, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // hqf, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof tqf)) {
            return new String((byte[]) remove, asf.a);
        }
        tqf tqfVar = (tqf) remove;
        Charset charset = asf.a;
        if (tqfVar.j() == 0) {
            return "";
        }
        return new String(tqfVar.b, 0, tqfVar.j(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof tqf)) {
            return new String((byte[]) obj2, asf.a);
        }
        tqf tqfVar = (tqf) obj2;
        Charset charset = asf.a;
        if (tqfVar.j() == 0) {
            return "";
        }
        return new String(tqfVar.b, 0, tqfVar.j(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // osf
    public final osf zzd() {
        return this.a ? new auf(this) : this;
    }

    @Override // zrf
    public final zrf zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            ab8.i();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new msf(arrayList);
    }

    @Override // osf
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public msf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public msf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // hqf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
