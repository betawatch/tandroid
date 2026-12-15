// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class se6 {
    public final Thread a;
    public final rqb b;
    public final qe6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public se6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, pqb pqbVar, qe6 qe6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = qe6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper == null || pqbVar == null || qe6Var == null) {
            this.b = null;
        } else {
            this.b = pqbVar.a(looper, new nr3(this, (byte) 1));
        }
        this.i = z;
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            this.d.add(new re6(obj));
        }
    }

    public final void b() {
        if (this.i) {
            a7f.p(Thread.currentThread() == this.a);
        }
        ArrayDeque arrayDeque = this.f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.c != null) {
            rqb rqbVar = this.b;
            rqbVar.getClass();
            Handler handler = rqbVar.a;
            if (!handler.hasMessages(1)) {
                qqb a = rqbVar.a(1);
                Message message = a.a;
                message.getClass();
                handler.sendMessageAtFrontOfQueue(message);
                a.a();
            }
        }
        ArrayDeque arrayDeque2 = this.e;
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

    public final void c(int i, pe6 pe6Var) {
        if (this.i) {
            a7f.p(Thread.currentThread() == this.a);
        }
        this.f.add(new tc5((Object) new CopyOnWriteArraySet(this.d), i, (Object) pe6Var, (byte) 5));
    }

    public final void d() {
        if (this.i) {
            a7f.p(Thread.currentThread() == this.a);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            re6 re6Var = (re6) it.next();
            qe6 qe6Var = this.c;
            re6Var.d = true;
            if (qe6Var != null && re6Var.c) {
                re6Var.c = false;
                qe6Var.e(re6Var.a, re6Var.b.f());
            }
        }
        this.d.clear();
    }

    public final void e(int i, pe6 pe6Var) {
        c(i, pe6Var);
        b();
    }

    public se6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
