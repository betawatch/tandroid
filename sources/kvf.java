// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kvf extends ftf implements RandomAccess, mvf {
    public final List b;

    static {
        new kvf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kvf(int i) {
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

    @Override // ftf, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof mvf) {
            collection = ((mvf) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // mvf
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // ftf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (!(obj instanceof rtf)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, yuf.a);
            jrd jrdVar = cxf.a;
            int length = bArr.length;
            jrdVar.getClass();
            if (jrd.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        rtf rtfVar = (rtf) obj;
        Charset charset = yuf.a;
        if (rtfVar.j() == 0) {
            str = "";
        } else {
            str = new String(rtfVar.b, 0, rtfVar.j(), charset);
        }
        int j = rtfVar.j();
        byte[] bArr2 = rtfVar.b;
        cxf.a.getClass();
        if (jrd.b(j, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // ftf, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof rtf)) {
            return new String((byte[]) remove, yuf.a);
        }
        rtf rtfVar = (rtf) remove;
        Charset charset = yuf.a;
        if (rtfVar.j() == 0) {
            return "";
        }
        return new String(rtfVar.b, 0, rtfVar.j(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof rtf)) {
            return new String((byte[]) obj2, yuf.a);
        }
        rtf rtfVar = (rtf) obj2;
        Charset charset = yuf.a;
        if (rtfVar.j() == 0) {
            return "";
        }
        return new String(rtfVar.b, 0, rtfVar.j(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // mvf
    public final mvf zzd() {
        return this.a ? new ywf(this) : this;
    }

    @Override // xuf
    public final xuf zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            ld8.h();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new kvf(arrayList);
    }

    @Override // mvf
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public kvf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public kvf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // ftf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
