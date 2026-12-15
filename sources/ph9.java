// default package

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Semaphore;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ph9 implements Iterator {
    public int a;
    public Object b;
    public final /* synthetic */ qh9 c;

    public ph9(qh9 qh9Var) {
        this.c = qh9Var;
        this.a = qh9Var.b.size();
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
                qh9 qh9Var = this.c;
                if (qh9Var.a) {
                    ArrayList arrayList2 = qh9Var.b;
                    ArrayList arrayList3 = qh9Var.d;
                    ArrayList arrayList4 = qh9Var.c;
                    if (!qh9Var.e) {
                        throw new IllegalStateException();
                    }
                    qh9Var.e = false;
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
        g95.p();
        return null;
    }
}
