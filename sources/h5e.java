// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class h5e extends jtd implements t5e, RandomAccess {
    public final ArrayList b;

    static {
        new h5e(10).a = false;
    }

    public h5e(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // jtd, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof t5e) {
            collection = ((t5e) collection).d();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // jtd, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // t5e
    public final List d() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // s3e
    public final s3e g(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            ze8.h();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new h5e(arrayList2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (pje.a.b(r0, 0, r0.length) != false) goto L17;
     */
    @Override // java.util.AbstractList, java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(int i) {
        String str;
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof jwd) {
            jwd jwdVar = (jwd) obj;
            str = jwdVar.size() == 0 ? "" : new String(jwdVar.b, jwdVar.c(), jwdVar.size(), k2e.a);
            int c = jwdVar.c();
            if (!pje.a.b(jwdVar.b, c, jwdVar.size() + c)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, k2e.a);
        }
        arrayList.set(i, str);
        return str;
    }

    @Override // t5e
    public final t5e h() {
        return this.a ? new iie(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof jwd)) {
            return new String((byte[]) remove, k2e.a);
        }
        jwd jwdVar = (jwd) remove;
        return jwdVar.size() == 0 ? "" : new String(jwdVar.b, jwdVar.c(), jwdVar.size(), k2e.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof jwd)) {
            return new String((byte[]) obj2, k2e.a);
        }
        jwd jwdVar = (jwd) obj2;
        return jwdVar.size() == 0 ? "" : new String(jwdVar.b, jwdVar.c(), jwdVar.size(), k2e.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public h5e(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // jtd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
