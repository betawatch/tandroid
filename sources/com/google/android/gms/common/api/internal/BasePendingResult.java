package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import dj9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends dj9> {
    public static final ca4 n = new ca4((byte) 3);
    public final dh0 b;
    public final WeakReference c;
    public sff f;
    public dj9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(gcd gcdVar) {
        this.b = new dh0(gcdVar != null ? gcdVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(gcdVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(dj9 dj9Var) {
        if (dj9Var instanceof e2) {
            try {
                ((e2) dj9Var).h();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(dj9Var)), e);
            }
        }
    }

    public final void b(ab8 ab8Var) {
        synchronized (this.a) {
            if (g()) {
                ab8Var.a(this.i);
            } else {
                this.e.add(ab8Var);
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

    @Override // vg0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void a(dj9 dj9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(dj9Var);
                return;
            }
            g();
            w1f.j("Results have already been set", !g());
            w1f.j("Result has already been consumed", !this.j);
            k(dj9Var);
        }
    }

    public final void i(sff sffVar) {
        synchronized (this.a) {
            w1f.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                dh0 dh0Var = this.b;
                dh0Var.sendMessage(dh0Var.obtainMessage(1, new Pair(sffVar, j())));
            } else {
                this.f = sffVar;
            }
        }
    }

    public final dj9 j() {
        dj9 dj9Var;
        synchronized (this.a) {
            w1f.j("Result has already been consumed.", !this.j);
            w1f.j("Result is not ready.", g());
            dj9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        tcd tcdVar = (tcd) this.g.getAndSet(null);
        if (tcdVar != null) {
            ((Set) tcdVar.a.b).remove(this);
        }
        w1f.h(dj9Var);
        return dj9Var;
    }

    public final void k(dj9 dj9Var) {
        this.h = dj9Var;
        this.i = dj9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            sff sffVar = this.f;
            if (sffVar != null) {
                dh0 dh0Var = this.b;
                dh0Var.removeMessages(2);
                dh0Var.sendMessage(dh0Var.obtainMessage(1, new Pair(sffVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ab8) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ dj9 d(Status status) {
        return status;
    }
}
