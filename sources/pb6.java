// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pb6 {
    public final xjb a;
    public final Thread b;
    public final zjb c;
    public final nb6 d;
    public final CopyOnWriteArraySet e;
    public final ArrayDeque f;
    public final ArrayDeque g;
    public final Object h;
    public boolean i;
    public final boolean j;

    public pb6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, xjb xjbVar, nb6 nb6Var, boolean z) {
        this.a = xjbVar;
        this.b = thread;
        this.e = copyOnWriteArraySet;
        this.d = nb6Var;
        this.h = new Object();
        this.f = new ArrayDeque();
        this.g = new ArrayDeque();
        if (looper == null || xjbVar == null || nb6Var == null) {
            this.c = null;
        } else {
            this.c = xjbVar.a(looper, new qq3(this, (byte) 1));
        }
        this.j = z;
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.h) {
            if (this.i) {
                return;
            }
            this.e.add(new ob6(obj));
        }
    }

    public final void b() {
        if (this.j) {
            a7i.q(Thread.currentThread() == this.b);
        }
        ArrayDeque arrayDeque = this.g;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.d != null) {
            zjb zjbVar = this.c;
            zjbVar.getClass();
            Handler handler = zjbVar.a;
            if (!handler.hasMessages(1)) {
                yjb a = zjbVar.a(1);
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

    public final void c(int i, mb6 mb6Var) {
        if (this.j) {
            a7i.q(Thread.currentThread() == this.b);
        }
        this.g.add(new t85((Object) new CopyOnWriteArraySet(this.e), i, (Object) mb6Var, (byte) 6));
    }

    public final void d() {
        if (this.j) {
            a7i.q(Thread.currentThread() == this.b);
        }
        synchronized (this.h) {
            this.i = true;
        }
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ob6 ob6Var = (ob6) it.next();
            nb6 nb6Var = this.d;
            ob6Var.d = true;
            if (nb6Var != null && ob6Var.c) {
                ob6Var.c = false;
                nb6Var.h(ob6Var.a, ob6Var.b.g());
            }
        }
        this.e.clear();
    }

    public final void e(int i, mb6 mb6Var) {
        c(i, mb6Var);
        b();
    }

    public pb6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public pb6(Looper looper) {
        this(looper.getThread());
    }
}
