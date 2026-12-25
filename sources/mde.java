// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class mde extends o1e implements xde, RandomAccess {
    public final ArrayList b;

    static {
        new mde(10).a = false;
    }

    public mde(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // o1e, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof xde) {
            collection = ((xde) collection).d();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // o1e, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // xde
    public final List d() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (sre.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof m4e) {
            m4e m4eVar = (m4e) obj;
            str = m4eVar.size() == 0 ? "" : new String(m4eVar.b, m4eVar.c(), m4eVar.size(), nae.a);
            int c = m4eVar.c();
            if (!sre.a.b(m4eVar.b, c, m4eVar.size() + c)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, nae.a);
        }
        arrayList.set(i, str);
        return str;
    }

    @Override // vbe
    public final vbe i(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            qe8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new mde(arrayList2);
    }

    @Override // xde
    public final xde j() {
        return this.a ? new lqe(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof m4e)) {
            return new String((byte[]) remove, nae.a);
        }
        m4e m4eVar = (m4e) remove;
        return m4eVar.size() == 0 ? "" : new String(m4eVar.b, m4eVar.c(), m4eVar.size(), nae.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof m4e)) {
            return new String((byte[]) obj2, nae.a);
        }
        m4e m4eVar = (m4e) obj2;
        return m4eVar.size() == 0 ? "" : new String(m4eVar.b, m4eVar.c(), m4eVar.size(), nae.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public mde(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // o1e, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
