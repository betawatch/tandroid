// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ka6 {
    public final Thread a;
    public final ukb b;
    public final ia6 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public ka6(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, skb skbVar, ia6 ia6Var, boolean z) {
        this.a = thread;
        this.d = copyOnWriteArraySet;
        this.c = ia6Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        if (looper == null || skbVar == null || ia6Var == null) {
            this.b = null;
        } else {
            this.b = skbVar.a(looper, new dp3(this, (byte) 1));
        }
        this.i = z;
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            this.d.add(new ja6(obj));
        }
    }

    public final void b() {
        if (this.i) {
            u0f.p(Thread.currentThread() == this.a);
        }
        ArrayDeque arrayDeque = this.f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.c != null) {
            ukb ukbVar = this.b;
            ukbVar.getClass();
            Handler handler = ukbVar.a;
            if (!handler.hasMessages(1)) {
                tkb a = ukbVar.a(1);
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

    public final void c(int i, ha6 ha6Var) {
        if (this.i) {
            u0f.p(Thread.currentThread() == this.a);
        }
        this.f.add(new m85((Object) new CopyOnWriteArraySet(this.d), i, (Object) ha6Var, (byte) 5));
    }

    public final void d() {
        if (this.i) {
            u0f.p(Thread.currentThread() == this.a);
        }
        synchronized (this.g) {
            this.h = true;
        }
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ja6 ja6Var = (ja6) it.next();
            ia6 ia6Var = this.c;
            ja6Var.d = true;
            if (ia6Var != null && ja6Var.c) {
                ja6Var.c = false;
                ia6Var.a(ja6Var.a, ja6Var.b.g());
            }
        }
        this.d.clear();
    }

    public final void e(int i, ha6 ha6Var) {
        c(i, ha6Var);
        b();
    }

    public ka6(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }
}
