// default package

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class byf extends emf implements myf, RandomAccess {
    public final ArrayList b;

    static {
        new byf(10).a = false;
    }

    public byf(int i) {
        this(new ArrayList(i));
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // emf, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof myf) {
            collection = ((myf) collection).d();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // emf, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // myf
    public final List d() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (hcg.a.b(r0, 0, r0.length) != false) goto L17;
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
        if (obj instanceof cpf) {
            cpf cpfVar = (cpf) obj;
            str = cpfVar.size() == 0 ? "" : new String(cpfVar.b, cpfVar.c(), cpfVar.size(), dvf.a);
            int c = cpfVar.c();
            if (!hcg.a.b(cpfVar.b, c, cpfVar.size() + c)) {
                return str;
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, dvf.a);
        }
        arrayList.set(i, str);
        return str;
    }

    @Override // lwf
    public final lwf i(int i) {
        ArrayList arrayList = this.b;
        if (i < arrayList.size()) {
            lf8.d();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i);
        arrayList2.addAll(arrayList);
        return new byf(arrayList2);
    }

    @Override // myf
    public final myf j() {
        return this.a ? new abg(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (!(remove instanceof cpf)) {
            return new String((byte[]) remove, dvf.a);
        }
        cpf cpfVar = (cpf) remove;
        return cpfVar.size() == 0 ? "" : new String(cpfVar.b, cpfVar.c(), cpfVar.size(), dvf.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (!(obj2 instanceof cpf)) {
            return new String((byte[]) obj2, dvf.a);
        }
        cpf cpfVar = (cpf) obj2;
        return cpfVar.size() == 0 ? "" : new String(cpfVar.b, cpfVar.c(), cpfVar.size(), dvf.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public byf(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // emf, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
