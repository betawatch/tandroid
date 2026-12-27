// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uph extends onh implements RandomAccess, wph {
    public final List b;

    static {
        new uph();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uph(int i) {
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

    @Override // onh, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof wph) {
            collection = ((wph) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // wph
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // onh, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (!(obj instanceof aoh)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, iph.a);
            rdf rdfVar = mrh.a;
            int length = bArr.length;
            rdfVar.getClass();
            if (rdf.b(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        aoh aohVar = (aoh) obj;
        Charset charset = iph.a;
        if (aohVar.h() == 0) {
            str = "";
        } else {
            str = new String(aohVar.b, 0, aohVar.h(), charset);
        }
        int h = aohVar.h();
        byte[] bArr2 = aohVar.b;
        mrh.a.getClass();
        if (rdf.b(h, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // onh, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof aoh)) {
            return new String((byte[]) remove, iph.a);
        }
        aoh aohVar = (aoh) remove;
        Charset charset = iph.a;
        if (aohVar.h() == 0) {
            return "";
        }
        return new String(aohVar.b, 0, aohVar.h(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof aoh)) {
            return new String((byte[]) obj2, iph.a);
        }
        aoh aohVar = (aoh) obj2;
        Charset charset = iph.a;
        if (aohVar.h() == 0) {
            return "";
        }
        return new String(aohVar.b, 0, aohVar.h(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // wph
    public final wph zzd() {
        return this.a ? new irh(this) : this;
    }

    @Override // hph
    public final hph zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            le8.d();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new uph(arrayList);
    }

    @Override // wph
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public uph(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public uph() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // onh, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
