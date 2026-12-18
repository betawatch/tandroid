// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class ece extends j0e implements pce, RandomAccess {
    public final ArrayList b;

    static {
        new ece(10).a = false;
    }

    public ece(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        f();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // j0e, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        f();
        if (collection instanceof pce) {
            collection = ((pce) collection).c();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // pce
    public final List c() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override // j0e, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        f();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (mqe.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof g3e) {
            g3e g3eVar = (g3e) obj;
            str = g3eVar.size() == 0 ? "" : new String(g3eVar.b, g3eVar.f(), g3eVar.size(), g9e.a);
            int f = g3eVar.f();
            if (!mqe.a.b(g3eVar.b, f, g3eVar.size() + f)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, g9e.a);
        }
        arrayList.set(i, str);
        return str;
    }

    @Override // oae
    public final oae h(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            ce8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new ece(arrayList2);
    }

    @Override // pce
    public final pce i() {
        return this.a ? new fpe(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        f();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof g3e)) {
            return new String((byte[]) remove, g9e.a);
        }
        g3e g3eVar = (g3e) remove;
        return g3eVar.size() == 0 ? "" : new String(g3eVar.b, g3eVar.f(), g3eVar.size(), g9e.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        f();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof g3e)) {
            return new String((byte[]) obj2, g9e.a);
        }
        g3e g3eVar = (g3e) obj2;
        return g3eVar.size() == 0 ? "" : new String(g3eVar.b, g3eVar.f(), g3eVar.size(), g9e.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public ece(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // j0e, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
