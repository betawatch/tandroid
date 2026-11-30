// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class h96 {
    public final Thread a;
    public final njb b;
    public final f96 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public h96(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, ljb ljbVar, f96 f96Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = f96Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper == null || ljbVar == null || f96Var == null) {
            this.b = null;
        } else {
            this.b = ljbVar.a(looper, new ap3(this, (byte) 1));
        }
        this.i = z;
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            this.d.add(new g96(obj));
        }
    }

    public final void b() {
        if (this.i) {
            yye.p(Thread.currentThread() == this.a);
        }
        ArrayDeque arrayDeque = this.f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.c != null) {
            njb njbVar = this.b;
            njbVar.getClass();
            Handler handler = njbVar.a;
            if (!handler.hasMessages(1)) {
                mjb a = njbVar.a(1);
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

    public final void c(int i, e96 e96Var) {
        if (this.i) {
            yye.p(Thread.currentThread() == this.a);
        }
        this.f.add(new i75((Object) new CopyOnWriteArraySet(this.d), i, (Object) e96Var, (byte) 5));
    }

    public final void d() {
        if (this.i) {
            yye.p(Thread.currentThread() == this.a);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            g96 g96Var = (g96) it.next();
            f96 f96Var = this.c;
            g96Var.d = true;
            if (f96Var != null && g96Var.c) {
                g96Var.c = false;
                f96Var.b(g96Var.a, g96Var.b.f());
            }
        }
        this.d.clear();
    }

    public final void e(int i, e96 e96Var) {
        c(i, e96Var);
        b();
    }

    public h96(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
