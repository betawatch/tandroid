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
import km9;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends km9> {
    public static final nc4 n = new nc4((byte) 3);
    public final si0 b;
    public final WeakReference c;
    public m7i f;
    public km9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(h4g h4gVar) {
        this.b = new si0(h4gVar != null ? h4gVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(h4gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(km9 km9Var) {
        if (km9Var instanceof d2) {
            try {
                ((d2) km9Var).l();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(km9Var)), e);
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

    @Override // ki0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void a(km9 km9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(km9Var);
                return;
            }
            g();
            dvh.j("Results have already been set", !g());
            dvh.j("Result has already been consumed", !this.j);
            k(km9Var);
        }
    }

    public final void i(m7i m7iVar) {
        synchronized (this.a) {
            dvh.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                si0 si0Var = this.b;
                si0Var.sendMessage(si0Var.obtainMessage(1, new Pair(m7iVar, j())));
            } else {
                this.f = m7iVar;
            }
        }
    }

    public final km9 j() {
        km9 km9Var;
        synchronized (this.a) {
            dvh.j("Result has already been consumed.", !this.j);
            dvh.j("Result is not ready.", g());
            km9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        u4g u4gVar = (u4g) this.g.getAndSet(null);
        if (u4gVar != null) {
            ((Set) u4gVar.a.b).remove(this);
        }
        dvh.h(km9Var);
        return km9Var;
    }

    public final void k(km9 km9Var) {
        this.h = km9Var;
        this.i = km9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            m7i m7iVar = this.f;
            if (m7iVar != null) {
                si0 si0Var = this.b;
                si0Var.removeMessages(2);
                si0Var.sendMessage(si0Var.obtainMessage(1, new Pair(m7iVar, j())));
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

    public /* synthetic */ km9 d(Status status) {
        return status;
    }
}
