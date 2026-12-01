// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ib6 {
    public final Thread a;
    public final amb b;
    public final gb6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public ib6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, ylb ylbVar, gb6 gb6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = gb6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper == null || ylbVar == null || gb6Var == null) {
            this.b = null;
        } else {
            this.b = ylbVar.a(looper, new wp3(this, (byte) 1));
        }
        this.i = z;
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            this.d.add(new hb6(obj));
        }
    }

    public final void b() {
        if (this.i) {
            y1f.p(Thread.currentThread() == this.a);
        }
        ArrayDeque arrayDeque = this.f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.c != null) {
            amb ambVar = this.b;
            ambVar.getClass();
            Handler handler = ambVar.a;
            if (!handler.hasMessages(1)) {
                zlb a = ambVar.a(1);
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

    public final void c(int i, fb6 fb6Var) {
        if (this.i) {
            y1f.p(Thread.currentThread() == this.a);
        }
        this.f.add(new j95((Object) new CopyOnWriteArraySet(this.d), i, (Object) fb6Var, (byte) 5));
    }

    public final void d() {
        if (this.i) {
            y1f.p(Thread.currentThread() == this.a);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            hb6 hb6Var = (hb6) it.next();
            gb6 gb6Var = this.c;
            hb6Var.d = true;
            if (gb6Var != null && hb6Var.c) {
                hb6Var.c = false;
                gb6Var.b(hb6Var.a, hb6Var.b.f());
            }
        }
        this.d.clear();
    }

    public final void e(int i, fb6 fb6Var) {
        c(i, fb6Var);
        b();
    }

    public ib6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
