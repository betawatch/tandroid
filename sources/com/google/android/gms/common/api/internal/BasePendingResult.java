package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import dn9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends dn9> {
    public static final sb4 n = new sb4((byte) 3);
    public final ci0 b;
    public final WeakReference c;
    public alf f;
    public dn9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(nhd nhdVar) {
        this.b = new ci0(nhdVar != null ? nhdVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(nhdVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(dn9 dn9Var) {
        if (dn9Var instanceof e2) {
            try {
                ((e2) dn9Var).h();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(dn9Var)), e);
            }
        }
    }

    public final void b(hf8 hf8Var) {
        synchronized (this.a) {
            if (g()) {
                hf8Var.a(this.i);
            } else {
                this.e.add(hf8Var);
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
    public final void a(dn9 dn9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(dn9Var);
                return;
            }
            g();
            j7f.j("Results have already been set", !g());
            j7f.j("Result has already been consumed", !this.j);
            k(dn9Var);
        }
    }

    public final void i(alf alfVar) {
        synchronized (this.a) {
            j7f.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                ci0 ci0Var = this.b;
                ci0Var.sendMessage(ci0Var.obtainMessage(1, new Pair(alfVar, j())));
            } else {
                this.f = alfVar;
            }
        }
    }

    public final dn9 j() {
        dn9 dn9Var;
        synchronized (this.a) {
            j7f.j("Result has already been consumed.", !this.j);
            j7f.j("Result is not ready.", g());
            dn9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        aid aidVar = (aid) this.g.getAndSet(null);
        if (aidVar != null) {
            ((Set) aidVar.a.b).remove(this);
        }
        j7f.h(dn9Var);
        return dn9Var;
    }

    public final void k(dn9 dn9Var) {
        this.h = dn9Var;
        this.i = dn9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            alf alfVar = this.f;
            if (alfVar != null) {
                ci0 ci0Var = this.b;
                ci0Var.removeMessages(2);
                ci0Var.sendMessage(ci0Var.obtainMessage(1, new Pair(alfVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((hf8) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ dn9 d(Status status) {
        return status;
    }
}
