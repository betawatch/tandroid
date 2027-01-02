// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m96 {
    public final peb a;
    public final Thread b;
    public final reb c;
    public final k96 d;
    public final CopyOnWriteArraySet e;
    public final ArrayDeque f;
    public final ArrayDeque g;
    public final Object h;
    public boolean i;
    public final boolean j;

    public m96(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, peb pebVar, k96 k96Var, boolean z) {
        this.a = pebVar;
        this.b = thread;
        this.e = copyOnWriteArraySet;
        this.d = k96Var;
        this.h = new Object();
        this.f = new ArrayDeque();
        this.g = new ArrayDeque();
        if (looper == null || pebVar == null || k96Var == null) {
            this.c = null;
        } else {
            this.c = pebVar.a(looper, new hp3(this, (byte) 1));
        }
        this.j = z;
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.h) {
            if (this.i) {
                return;
            }
            this.e.add(new l96(obj));
        }
    }

    public final void b() {
        if (this.j) {
            d7i.q(Thread.currentThread() == this.b);
        }
        ArrayDeque arrayDeque = this.g;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.d != null) {
            reb rebVar = this.c;
            rebVar.getClass();
            Handler handler = rebVar.a;
            if (!handler.hasMessages(1)) {
                qeb a = rebVar.a(1);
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

    public final void c(int i, j96 j96Var) {
        if (this.j) {
            d7i.q(Thread.currentThread() == this.b);
        }
        this.g.add(new x65((Object) new CopyOnWriteArraySet(this.e), i, (Object) j96Var, (byte) 6));
    }

    public final void d() {
        if (this.j) {
            d7i.q(Thread.currentThread() == this.b);
        }
        synchronized (this.h) {
            this.i = true;
        }
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            l96 l96Var = (l96) it.next();
            k96 k96Var = this.d;
            l96Var.d = true;
            if (k96Var != null && l96Var.c) {
                l96Var.c = false;
                k96Var.h(l96Var.a, l96Var.b.p());
            }
        }
        this.e.clear();
    }

    public final void e(int i, j96 j96Var) {
        c(i, j96Var);
        b();
    }

    public m96(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public m96(Looper looper) {
        this(looper.getThread());
    }
}
