// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cl6 {
    public final rzb a;
    public final Thread b;
    public final tzb c;
    public final al6 d;
    public final CopyOnWriteArraySet e;
    public final ArrayDeque f;
    public final ArrayDeque g;
    public final Object h;
    public boolean i;
    public final boolean j;

    public cl6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, rzb rzbVar, al6 al6Var, boolean z) {
        this.a = rzbVar;
        this.b = thread;
        this.e = copyOnWriteArraySet;
        this.d = al6Var;
        this.h = new Object();
        this.f = new ArrayDeque();
        this.g = new ArrayDeque();
        if (looper == null || rzbVar == null || al6Var == null) {
            this.c = null;
        } else {
            this.c = rzbVar.a(looper, new fv3(this, (byte) 1));
        }
        this.j = z;
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.h) {
            if (this.i) {
                return;
            }
            this.e.add(new bl6(obj));
        }
    }

    public final void b() {
        if (this.j) {
            v2h.q(Thread.currentThread() == this.b);
        }
        ArrayDeque arrayDeque = this.g;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.d != null) {
            tzb tzbVar = this.c;
            tzbVar.getClass();
            Handler handler = tzbVar.a;
            if (!handler.hasMessages(1)) {
                szb a = tzbVar.a(1);
                Message message = a.a;
                message.getClass();
                handler.sendMessageAtFrontOfQueue(message);
                a.a();
            }
        }
        ArrayDeque arrayDeque2 = this.f;
        boolean isEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (isEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    public final void c(int i, zk6 zk6Var) {
        if (this.j) {
            v2h.q(Thread.currentThread() == this.b);
        }
        this.g.add(new nf5((Object) new CopyOnWriteArraySet(this.e), i, (Object) zk6Var, (byte) 6));
    }

    public final void d() {
        if (this.j) {
            v2h.q(Thread.currentThread() == this.b);
        }
        synchronized (this.h) {
            this.i = true;
        }
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            bl6 bl6Var = (bl6) it.next();
            al6 al6Var = this.d;
            bl6Var.d = true;
            if (al6Var != null && bl6Var.c) {
                bl6Var.c = false;
                al6Var.g(bl6Var.a, bl6Var.b.f());
            }
        }
        this.e.clear();
    }

    public final void e(int i, zk6 zk6Var) {
        c(i, zk6Var);
        b();
    }

    public cl6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public cl6(Looper looper) {
        this(looper.getThread());
    }
}
