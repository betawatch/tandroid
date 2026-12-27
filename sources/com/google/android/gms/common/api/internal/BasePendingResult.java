package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import qv9;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends qv9> {
    public static final dg4 n = new dg4((byte) 3);
    public final lj0 b;
    public final WeakReference c;
    public ehh f;
    public qv9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(xdf xdfVar) {
        this.b = new lj0(xdfVar != null ? xdfVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(xdfVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(qv9 qv9Var) {
        if (qv9Var instanceof d2) {
            try {
                ((d2) qv9Var).l();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(qv9Var)), e);
            }
        }
    }

    public final void b(in8 in8Var) {
        synchronized (this.a) {
            if (g()) {
                in8Var.a(this.i);
            } else {
                this.e.add(in8Var);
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

    @Override // dj0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void a(qv9 qv9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(qv9Var);
                return;
            }
            g();
            g4h.j("Results have already been set", !g());
            g4h.j("Result has already been consumed", !this.j);
            k(qv9Var);
        }
    }

    public final void i(ehh ehhVar) {
        synchronized (this.a) {
            g4h.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                lj0 lj0Var = this.b;
                lj0Var.sendMessage(lj0Var.obtainMessage(1, new Pair(ehhVar, j())));
            } else {
                this.f = ehhVar;
            }
        }
    }

    public final qv9 j() {
        qv9 qv9Var;
        synchronized (this.a) {
            g4h.j("Result has already been consumed.", !this.j);
            g4h.j("Result is not ready.", g());
            qv9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        kef kefVar = (kef) this.g.getAndSet(null);
        if (kefVar != null) {
            ((Set) kefVar.a.b).remove(this);
        }
        g4h.h(qv9Var);
        return qv9Var;
    }

    public final void k(qv9 qv9Var) {
        this.h = qv9Var;
        this.i = qv9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            ehh ehhVar = this.f;
            if (ehhVar != null) {
                lj0 lj0Var = this.b;
                lj0Var.removeMessages(2);
                lj0Var.sendMessage(lj0Var.obtainMessage(1, new Pair(ehhVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((in8) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ qv9 d(Status status) {
        return status;
    }
}
