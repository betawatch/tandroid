package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import em9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends em9> {
    public static final db4 n = new db4((byte) 3);
    public final bi0 b;
    public final WeakReference c;
    public gjf f;
    public em9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(tfd tfdVar) {
        this.b = new bi0(tfdVar != null ? tfdVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(tfdVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(em9 em9Var) {
        if (em9Var instanceof e2) {
            try {
                ((e2) em9Var).h();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(em9Var)), e);
            }
        }
    }

    public final void b(le8 le8Var) {
        synchronized (this.a) {
            if (g()) {
                le8Var.a(this.i);
            } else {
                this.e.add(le8Var);
            }
        }
    }

    public final void c() {
        synchronized (this.a) {
            if (this.k || this.j) {
                return;
            }
            m(this.h);
            this.k = true;
            k(d(Status.r));
        }
    }

    public final void e(Status status) {
        synchronized (this.a) {
            if (!g()) {
                a(d(status));
                this.l = true;
            }
        }
    }

    public final boolean f() {
        boolean z;
        synchronized (this.a) {
            z = this.k;
        }
        return z;
    }

    public final boolean g() {
        return this.d.getCount() == 0;
    }

    @Override // th0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void a(em9 em9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(em9Var);
                return;
            }
            g();
            o5f.j("Results have already been set", !g());
            o5f.j("Result has already been consumed", !this.j);
            k(em9Var);
        }
    }

    public final void i(gjf gjfVar) {
        synchronized (this.a) {
            o5f.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                bi0 bi0Var = this.b;
                bi0Var.sendMessage(bi0Var.obtainMessage(1, new Pair(gjfVar, j())));
            } else {
                this.f = gjfVar;
            }
        }
    }

    public final em9 j() {
        em9 em9Var;
        synchronized (this.a) {
            o5f.j("Result has already been consumed.", !this.j);
            o5f.j("Result is not ready.", g());
            em9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        ggd ggdVar = (ggd) this.g.getAndSet(null);
        if (ggdVar != null) {
            ((Set) ggdVar.a.b).remove(this);
        }
        o5f.h(em9Var);
        return em9Var;
    }

    public final void k(em9 em9Var) {
        this.h = em9Var;
        this.i = em9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            gjf gjfVar = this.f;
            if (gjfVar != null) {
                bi0 bi0Var = this.b;
                bi0Var.removeMessages(2);
                bi0Var.sendMessage(bi0Var.obtainMessage(1, new Pair(gjfVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((le8) arrayList.get(i)).a(this.i);
        }
        arrayList.clear();
    }

    public final void l() {
        boolean z = true;
        if (!this.m && !((Boolean) n.get()).booleanValue()) {
            z = false;
        }
        this.m = z;
    }

    public /* synthetic */ em9 d(Status status) {
        return status;
    }
}
