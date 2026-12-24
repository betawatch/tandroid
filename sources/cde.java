// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class cde extends jtd {
    public static final cde c;
    public final ArrayList b;

    static {
        cde cdeVar = new cde(new ArrayList(10));
        c = cdeVar;
        cdeVar.a = false;
    }

    public cde(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        c();
        this.b.add(i, obj);
        ((AbstractList) this).modCount++;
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
        return new cde(arrayList2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.b.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        return remove;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, obj);
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }
}
