package com.google.android.gms.common.api.internal;

import an9;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends an9> {
    public static final qb4 n = new qb4((byte) 3);
    public final ci0 b;
    public final WeakReference c;
    public qkf f;
    public an9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(ehd ehdVar) {
        this.b = new ci0(ehdVar != null ? ehdVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(ehdVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(an9 an9Var) {
        if (an9Var instanceof e2) {
            try {
                ((e2) an9Var).h();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(an9Var)), e);
            }
        }
    }

    public final void b(ef8 ef8Var) {
        synchronized (this.a) {
            if (g()) {
                ef8Var.a(this.i);
            } else {
                this.e.add(ef8Var);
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

    @Override // uh0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void a(an9 an9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(an9Var);
                return;
            }
            g();
            z6f.j("Results have already been set", !g());
            z6f.j("Result has already been consumed", !this.j);
            k(an9Var);
        }
    }

    public final void i(qkf qkfVar) {
        synchronized (this.a) {
            z6f.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                ci0 ci0Var = this.b;
                ci0Var.sendMessage(ci0Var.obtainMessage(1, new Pair(qkfVar, j())));
            } else {
                this.f = qkfVar;
            }
        }
    }

    public final an9 j() {
        an9 an9Var;
        synchronized (this.a) {
            z6f.j("Result has already been consumed.", !this.j);
            z6f.j("Result is not ready.", g());
            an9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        rhd rhdVar = (rhd) this.g.getAndSet(null);
        if (rhdVar != null) {
            ((Set) rhdVar.a.b).remove(this);
        }
        z6f.h(an9Var);
        return an9Var;
    }

    public final void k(an9 an9Var) {
        this.h = an9Var;
        this.i = an9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            qkf qkfVar = this.f;
            if (qkfVar != null) {
                ci0 ci0Var = this.b;
                ci0Var.removeMessages(2);
                ci0Var.sendMessage(ci0Var.obtainMessage(1, new Pair(qkfVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ef8) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ an9 d(Status status) {
        return status;
    }
}
