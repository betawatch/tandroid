package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import cp9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends cp9> {
    public static final qb4 n = new qb4((byte) 3);
    public final ci0 b;
    public final WeakReference c;
    public mof f;
    public cp9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(bld bldVar) {
        this.b = new ci0(bldVar != null ? bldVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(bldVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(cp9 cp9Var) {
        if (cp9Var instanceof e2) {
            try {
                ((e2) cp9Var).i();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(cp9Var)), e);
            }
        }
    }

    public final void b(yg8 yg8Var) {
        synchronized (this.a) {
            if (g()) {
                yg8Var.a(this.i);
            } else {
                this.e.add(yg8Var);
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
    public final void a(cp9 cp9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(cp9Var);
                return;
            }
            g();
            raf.j("Results have already been set", !g());
            raf.j("Result has already been consumed", !this.j);
            k(cp9Var);
        }
    }

    public final void i(mof mofVar) {
        synchronized (this.a) {
            raf.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                ci0 ci0Var = this.b;
                ci0Var.sendMessage(ci0Var.obtainMessage(1, new Pair(mofVar, j())));
            } else {
                this.f = mofVar;
            }
        }
    }

    public final cp9 j() {
        cp9 cp9Var;
        synchronized (this.a) {
            raf.j("Result has already been consumed.", !this.j);
            raf.j("Result is not ready.", g());
            cp9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        old oldVar = (old) this.g.getAndSet(null);
        if (oldVar != null) {
            ((Set) oldVar.a.b).remove(this);
        }
        raf.h(cp9Var);
        return cp9Var;
    }

    public final void k(cp9 cp9Var) {
        this.h = cp9Var;
        this.i = cp9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            mof mofVar = this.f;
            if (mofVar != null) {
                ci0 ci0Var = this.b;
                ci0Var.removeMessages(2);
                ci0Var.sendMessage(ci0Var.obtainMessage(1, new Pair(mofVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((yg8) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ cp9 d(Status status) {
        return status;
    }
}
