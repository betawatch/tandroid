package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import ch9;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends ch9> {
    public static final y94 n = new y94((byte) 3);
    public final th0 b;
    public final WeakReference c;
    public kdf f;
    public ch9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(x9d x9dVar) {
        this.b = new th0(x9dVar != null ? x9dVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(x9dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(ch9 ch9Var) {
        if (ch9Var instanceof e2) {
            try {
                ((e2) ch9Var).h();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(ch9Var)), e);
            }
        }
    }

    public final void b(a98 a98Var) {
        synchronized (this.a) {
            if (g()) {
                a98Var.a(this.i);
            } else {
                this.e.add(a98Var);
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

    @Override // lh0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void a(ch9 ch9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(ch9Var);
                return;
            }
            g();
            hze.j("Results have already been set", !g());
            hze.j("Result has already been consumed", !this.j);
            k(ch9Var);
        }
    }

    public final void i(kdf kdfVar) {
        synchronized (this.a) {
            hze.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                th0 th0Var = this.b;
                th0Var.sendMessage(th0Var.obtainMessage(1, new Pair(kdfVar, j())));
            } else {
                this.f = kdfVar;
            }
        }
    }

    public final ch9 j() {
        ch9 ch9Var;
        synchronized (this.a) {
            hze.j("Result has already been consumed.", !this.j);
            hze.j("Result is not ready.", g());
            ch9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        kad kadVar = (kad) this.g.getAndSet(null);
        if (kadVar != null) {
            ((Set) kadVar.a.b).remove(this);
        }
        hze.h(ch9Var);
        return ch9Var;
    }

    public final void k(ch9 ch9Var) {
        this.h = ch9Var;
        this.i = ch9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            kdf kdfVar = this.f;
            if (kdfVar != null) {
                th0 th0Var = this.b;
                th0Var.removeMessages(2);
                th0Var.sendMessage(th0Var.obtainMessage(1, new Pair(kdfVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((a98) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ ch9 d(Status status) {
        return status;
    }
}
