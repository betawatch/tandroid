// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class df6 {
    public final irb a;
    public final Thread b;
    public final krb c;
    public final bf6 d;
    public final CopyOnWriteArraySet e;
    public final ArrayDeque f;
    public final ArrayDeque g;
    public final Object h;
    public boolean i;
    public final boolean j;

    public df6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, irb irbVar, bf6 bf6Var, boolean z) {
        this.a = irbVar;
        this.b = thread;
        this.e = copyOnWriteArraySet;
        this.d = bf6Var;
        this.h = new Object();
        this.f = new ArrayDeque();
        this.g = new ArrayDeque();
        if (looper == null || irbVar == null || bf6Var == null) {
            this.c = null;
        } else {
            this.c = irbVar.a(looper, new gs3(this, (byte) 1));
        }
        this.j = z;
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.h) {
            if (this.i) {
                return;
            }
            this.e.add(new cf6(obj));
        }
    }

    public final void b() {
        if (this.j) {
            wyh.q(Thread.currentThread() == this.b);
        }
        ArrayDeque arrayDeque = this.g;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.d != null) {
            krb krbVar = this.c;
            krbVar.getClass();
            Handler handler = krbVar.a;
            if (!handler.hasMessages(1)) {
                jrb a = krbVar.a(1);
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

    public final void c(int i, af6 af6Var) {
        if (this.j) {
            wyh.q(Thread.currentThread() == this.b);
        }
        this.g.add(new nb5((Object) new CopyOnWriteArraySet(this.e), i, (Object) af6Var, (byte) 6));
    }

    public final void d() {
        if (this.j) {
            wyh.q(Thread.currentThread() == this.b);
        }
        synchronized (this.h) {
            this.i = true;
        }
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            cf6 cf6Var = (cf6) it.next();
            bf6 bf6Var = this.d;
            cf6Var.d = true;
            if (bf6Var != null && cf6Var.c) {
                cf6Var.c = false;
                bf6Var.h(cf6Var.a, cf6Var.b.h());
            }
        }
        this.e.clear();
    }

    public final void e(int i, af6 af6Var) {
        c(i, af6Var);
        b();
    }

    public df6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public df6(Looper looper) {
        this(looper.getThread());
    }
}
