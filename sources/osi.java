// default package

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class osi extends jqi implements RandomAccess, qsi {
    public final List b;

    static {
        new osi();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public osi(int i) {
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

    @Override // jqi, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof qsi) {
            collection = ((qsi) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // qsi
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override // jqi, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (!(obj instanceof vqi)) {
            byte[] bArr = (byte[]) obj;
            String str2 = new String(bArr, csi.a);
            njf njfVar = gui.a;
            int length = bArr.length;
            njfVar.getClass();
            if (njf.a(length, bArr)) {
                list.set(i, str2);
            }
            return str2;
        }
        vqi vqiVar = (vqi) obj;
        Charset charset = csi.a;
        if (vqiVar.h() == 0) {
            str = "";
        } else {
            str = new String(vqiVar.b, 0, vqiVar.h(), charset);
        }
        int h = vqiVar.h();
        byte[] bArr2 = vqiVar.b;
        gui.a.getClass();
        if (njf.a(h, bArr2)) {
            list.set(i, str);
        }
        return str;
    }

    @Override // jqi, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof vqi)) {
            return new String((byte[]) remove, csi.a);
        }
        vqi vqiVar = (vqi) remove;
        Charset charset = csi.a;
        if (vqiVar.h() == 0) {
            return "";
        }
        return new String(vqiVar.b, 0, vqiVar.h(), charset);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof vqi)) {
            return new String((byte[]) obj2, csi.a);
        }
        vqi vqiVar = (vqi) obj2;
        Charset charset = csi.a;
        if (vqiVar.h() == 0) {
            return "";
        }
        return new String(vqiVar.b, 0, vqiVar.h(), charset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    @Override // qsi
    public final qsi zzd() {
        return this.a ? new cui(this) : this;
    }

    @Override // bsi
    public final bsi zzg(int i) {
        List list = this.b;
        if (i < list.size()) {
            r28.d();
            return null;
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(list);
        return new osi(arrayList);
    }

    @Override // qsi
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public osi(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public osi() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override // jqi, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
