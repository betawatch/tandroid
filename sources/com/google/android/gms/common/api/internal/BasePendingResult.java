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
import kl9;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends kl9> {
    public static final za4 n = new za4((byte) 3);
    public final vh0 b;
    public final WeakReference c;
    public nif f;
    public kl9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(afd afdVar) {
        this.b = new vh0(afdVar != null ? afdVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(afdVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(kl9 kl9Var) {
        if (kl9Var instanceof e2) {
            try {
                ((e2) kl9Var).h();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(kl9Var)), e);
            }
        }
    }

    public final void b(gd8 gd8Var) {
        synchronized (this.a) {
            if (g()) {
                gd8Var.a(this.i);
            } else {
                this.e.add(gd8Var);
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

    @Override // nh0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void a(kl9 kl9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(kl9Var);
                return;
            }
            g();
            r4f.j("Results have already been set", !g());
            r4f.j("Result has already been consumed", !this.j);
            k(kl9Var);
        }
    }

    public final void i(nif nifVar) {
        synchronized (this.a) {
            r4f.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                vh0 vh0Var = this.b;
                vh0Var.sendMessage(vh0Var.obtainMessage(1, new Pair(nifVar, j())));
            } else {
                this.f = nifVar;
            }
        }
    }

    public final kl9 j() {
        kl9 kl9Var;
        synchronized (this.a) {
            r4f.j("Result has already been consumed.", !this.j);
            r4f.j("Result is not ready.", g());
            kl9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        nfd nfdVar = (nfd) this.g.getAndSet(null);
        if (nfdVar != null) {
            ((Set) nfdVar.a.b).remove(this);
        }
        r4f.h(kl9Var);
        return kl9Var;
    }

    public final void k(kl9 kl9Var) {
        this.h = kl9Var;
        this.i = kl9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            nif nifVar = this.f;
            if (nifVar != null) {
                vh0 vh0Var = this.b;
                vh0Var.removeMessages(2);
                vh0Var.sendMessage(vh0Var.obtainMessage(1, new Pair(nifVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((gd8) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ kl9 d(Status status) {
        return status;
    }
}
