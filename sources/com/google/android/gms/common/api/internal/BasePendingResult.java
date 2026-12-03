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
import sj9;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends sj9> {
    public static final va4 n = new va4((byte) 3);
    public final qh0 b;
    public final WeakReference c;
    public sgf f;
    public sj9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(fdd fddVar) {
        this.b = new qh0(fddVar != null ? fddVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(fddVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(sj9 sj9Var) {
        if (sj9Var instanceof e2) {
            try {
                ((e2) sj9Var).h();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(sj9Var)), e);
            }
        }
    }

    public final void b(qb8 qb8Var) {
        synchronized (this.a) {
            if (g()) {
                qb8Var.a(this.i);
            } else {
                this.e.add(qb8Var);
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

    @Override // ih0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void a(sj9 sj9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(sj9Var);
                return;
            }
            g();
            u2f.j("Results have already been set", !g());
            u2f.j("Result has already been consumed", !this.j);
            k(sj9Var);
        }
    }

    public final void i(sgf sgfVar) {
        synchronized (this.a) {
            u2f.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                qh0 qh0Var = this.b;
                qh0Var.sendMessage(qh0Var.obtainMessage(1, new Pair(sgfVar, j())));
            } else {
                this.f = sgfVar;
            }
        }
    }

    public final sj9 j() {
        sj9 sj9Var;
        synchronized (this.a) {
            u2f.j("Result has already been consumed.", !this.j);
            u2f.j("Result is not ready.", g());
            sj9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        sdd sddVar = (sdd) this.g.getAndSet(null);
        if (sddVar != null) {
            ((Set) sddVar.a.b).remove(this);
        }
        u2f.h(sj9Var);
        return sj9Var;
    }

    public final void k(sj9 sj9Var) {
        this.h = sj9Var;
        this.i = sj9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            sgf sgfVar = this.f;
            if (sgfVar != null) {
                qh0 qh0Var = this.b;
                qh0Var.removeMessages(2);
                qh0Var.sendMessage(qh0Var.obtainMessage(1, new Pair(sgfVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((qb8) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ sj9 d(Status status) {
        return status;
    }
}
