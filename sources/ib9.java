// default package

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Semaphore;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ib9 implements Iterator {
    public int a;
    public Object b;
    public final /* synthetic */ jb9 c;

    public ib9(jb9 jb9Var) {
        this.c = jb9Var;
        this.a = jb9Var.b.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object obj;
        int i;
        synchronized (this.c.b) {
            this.b = null;
            while (true) {
                obj = this.b;
                if (obj != null || (i = this.a) <= 0) {
                    break;
                }
                ArrayList arrayList = this.c.b;
                int i2 = i - 1;
                this.a = i2;
                Reference reference = (Reference) arrayList.get(i2);
                Object obj2 = reference.get();
                if (obj2 != null && !this.c.c.contains(reference)) {
                    this.b = obj2;
                    obj = obj2;
                    break;
                }
            }
            if (obj == null) {
                jb9 jb9Var = this.c;
                if (jb9Var.a) {
                    ArrayList arrayList2 = jb9Var.b;
                    ArrayList arrayList3 = jb9Var.d;
                    ArrayList arrayList4 = jb9Var.c;
                    if (!jb9Var.e) {
                        throw new IllegalStateException();
                    }
                    jb9Var.e = false;
                    if (!arrayList4.isEmpty()) {
                        arrayList2.removeAll(arrayList4);
                        arrayList4.clear();
                    }
                    if (!arrayList3.isEmpty()) {
                        arrayList2.addAll(arrayList3);
                        arrayList3.clear();
                    }
                }
            }
        }
        if (this.b != null) {
            return true;
        }
        Semaphore semaphore = this.c.f;
        if (semaphore != null) {
            semaphore.release();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.b;
        if (obj != null) {
            return obj;
        }
        no5.n();
        return null;
    }
}
