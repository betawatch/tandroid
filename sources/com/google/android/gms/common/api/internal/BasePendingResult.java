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
import vv9;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends vv9> {
    public static final kg4 n = new kg4((byte) 3);
    public final oj0 b;
    public final WeakReference c;
    public yxf f;
    public vv9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(rud rudVar) {
        this.b = new oj0(rudVar != null ? rudVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(rudVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(vv9 vv9Var) {
        if (vv9Var instanceof d2) {
            try {
                ((d2) vv9Var).l();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(vv9Var)), e);
            }
        }
    }

    public final void b(mn8 mn8Var) {
        synchronized (this.a) {
            if (g()) {
                mn8Var.a(this.i);
            } else {
                this.e.add(mn8Var);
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

    @Override // gj0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void a(vv9 vv9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(vv9Var);
                return;
            }
            g();
            zkf.j("Results have already been set", !g());
            zkf.j("Result has already been consumed", !this.j);
            k(vv9Var);
        }
    }

    public final void i(yxf yxfVar) {
        synchronized (this.a) {
            zkf.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                oj0 oj0Var = this.b;
                oj0Var.sendMessage(oj0Var.obtainMessage(1, new Pair(yxfVar, j())));
            } else {
                this.f = yxfVar;
            }
        }
    }

    public final vv9 j() {
        vv9 vv9Var;
        synchronized (this.a) {
            zkf.j("Result has already been consumed.", !this.j);
            zkf.j("Result is not ready.", g());
            vv9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        evd evdVar = (evd) this.g.getAndSet(null);
        if (evdVar != null) {
            ((Set) evdVar.a.b).remove(this);
        }
        zkf.h(vv9Var);
        return vv9Var;
    }

    public final void k(vv9 vv9Var) {
        this.h = vv9Var;
        this.i = vv9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            yxf yxfVar = this.f;
            if (yxfVar != null) {
                oj0 oj0Var = this.b;
                oj0Var.removeMessages(2);
                oj0Var.sendMessage(oj0Var.obtainMessage(1, new Pair(yxfVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((mn8) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ vv9 d(Status status) {
        return status;
    }
}
