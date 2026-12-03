// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class bc6 {
    public final Thread a;
    public final smb b;
    public final zb6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public bc6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, qmb qmbVar, zb6 zb6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = zb6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper == null || qmbVar == null || zb6Var == null) {
            this.b = null;
        } else {
            this.b = qmbVar.a(looper, new rq3(this, (byte) 1));
        }
        this.i = z;
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            this.d.add(new ac6(obj));
        }
    }

    public final void b() {
        if (this.i) {
            v2f.p(Thread.currentThread() == this.a);
        }
        ArrayDeque arrayDeque = this.f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.c != null) {
            smb smbVar = this.b;
            smbVar.getClass();
            Handler handler = smbVar.a;
            if (!handler.hasMessages(1)) {
                rmb a = smbVar.a(1);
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

    public final void c(int i, yb6 yb6Var) {
        if (this.i) {
            v2f.p(Thread.currentThread() == this.a);
        }
        this.f.add(new da5((Object) new CopyOnWriteArraySet(this.d), i, (Object) yb6Var, (byte) 5));
    }

    public final void d() {
        if (this.i) {
            v2f.p(Thread.currentThread() == this.a);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ac6 ac6Var = (ac6) it.next();
            zb6 zb6Var = this.c;
            ac6Var.d = true;
            if (zb6Var != null && ac6Var.c) {
                ac6Var.c = false;
                zb6Var.b(ac6Var.a, ac6Var.b.f());
            }
        }
        this.d.clear();
    }

    public final void e(int i, yb6 yb6Var) {
        c(i, yb6Var);
        b();
    }

    public bc6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
