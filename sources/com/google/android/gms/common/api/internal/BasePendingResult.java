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
import wl9;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends wl9> {
    public static final cb4 n = new cb4((byte) 3);
    public final ci0 b;
    public final WeakReference c;
    public yif f;
    public wl9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(mfd mfdVar) {
        this.b = new ci0(mfdVar != null ? mfdVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(mfdVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(wl9 wl9Var) {
        if (wl9Var instanceof e2) {
            try {
                ((e2) wl9Var).h();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(wl9Var)), e);
            }
        }
    }

    public final void b(ce8 ce8Var) {
        synchronized (this.a) {
            if (g()) {
                ce8Var.a(this.i);
            } else {
                this.e.add(ce8Var);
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
    public final void a(wl9 wl9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(wl9Var);
                return;
            }
            g();
            f5f.j("Results have already been set", !g());
            f5f.j("Result has already been consumed", !this.j);
            k(wl9Var);
        }
    }

    public final void i(yif yifVar) {
        synchronized (this.a) {
            f5f.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                ci0 ci0Var = this.b;
                ci0Var.sendMessage(ci0Var.obtainMessage(1, new Pair(yifVar, j())));
            } else {
                this.f = yifVar;
            }
        }
    }

    public final wl9 j() {
        wl9 wl9Var;
        synchronized (this.a) {
            f5f.j("Result has already been consumed.", !this.j);
            f5f.j("Result is not ready.", g());
            wl9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        zfd zfdVar = (zfd) this.g.getAndSet(null);
        if (zfdVar != null) {
            ((Set) zfdVar.a.b).remove(this);
        }
        f5f.h(wl9Var);
        return wl9Var;
    }

    public final void k(wl9 wl9Var) {
        this.h = wl9Var;
        this.i = wl9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            yif yifVar = this.f;
            if (yifVar != null) {
                ci0 ci0Var = this.b;
                ci0Var.removeMessages(2);
                ci0Var.sendMessage(ci0Var.obtainMessage(1, new Pair(yifVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ce8) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ wl9 d(Status status) {
        return status;
    }
}
