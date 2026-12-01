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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends dj9> {
    public static final ba4 n = new ba4((byte) 3);
    public final dh0 b;
    public final WeakReference c;
    public tff f;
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

    public BasePendingResult(hcd hcdVar) {
        this.b = new dh0(hcdVar != null ? hcdVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(hcdVar);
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

    public final void b(bb8 bb8Var) {
        synchronized (this.a) {
            if (g()) {
                bb8Var.a(this.i);
            } else {
                this.e.add(bb8Var);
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
            x1f.j("Results have already been set", !g());
            x1f.j("Result has already been consumed", !this.j);
            k(dj9Var);
        }
    }

    public final void i(tff tffVar) {
        synchronized (this.a) {
            x1f.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                dh0 dh0Var = this.b;
                dh0Var.sendMessage(dh0Var.obtainMessage(1, new Pair(tffVar, j())));
            } else {
                this.f = tffVar;
            }
        }
    }

    public final dj9 j() {
        dj9 dj9Var;
        synchronized (this.a) {
            x1f.j("Result has already been consumed.", !this.j);
            x1f.j("Result is not ready.", g());
            dj9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        ucd ucdVar = (ucd) this.g.getAndSet(null);
        if (ucdVar != null) {
            ((Set) ucdVar.a.b).remove(this);
        }
        x1f.h(dj9Var);
        return dj9Var;
    }

    public final void k(dj9 dj9Var) {
        this.h = dj9Var;
        this.i = dj9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            tff tffVar = this.f;
            if (tffVar != null) {
                dh0 dh0Var = this.b;
                dh0Var.removeMessages(2);
                dh0Var.sendMessage(dh0Var.obtainMessage(1, new Pair(tffVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((bb8) arrayList.get(i)).a(this.i);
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
