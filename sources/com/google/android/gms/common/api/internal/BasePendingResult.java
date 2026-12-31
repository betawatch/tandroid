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
import qi9;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends qi9> {
    public static final na4 n = new na4((byte) 3);
    public final mi0 b;
    public final WeakReference c;
    public sii f;
    public qi9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(rfg rfgVar) {
        this.b = new mi0(rfgVar != null ? rfgVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(rfgVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(qi9 qi9Var) {
        if (qi9Var instanceof d2) {
            try {
                ((d2) qi9Var).l();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(qi9Var)), e);
            }
        }
    }

    public final void b(ac8 ac8Var) {
        synchronized (this.a) {
            if (g()) {
                ac8Var.a(this.i);
            } else {
                this.e.add(ac8Var);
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

    @Override // ei0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void a(qi9 qi9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(qi9Var);
                return;
            }
            g();
            z6i.j("Results have already been set", !g());
            z6i.j("Result has already been consumed", !this.j);
            k(qi9Var);
        }
    }

    public final void i(sii siiVar) {
        synchronized (this.a) {
            z6i.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                mi0 mi0Var = this.b;
                mi0Var.sendMessage(mi0Var.obtainMessage(1, new Pair(siiVar, j())));
            } else {
                this.f = siiVar;
            }
        }
    }

    public final qi9 j() {
        qi9 qi9Var;
        synchronized (this.a) {
            z6i.j("Result has already been consumed.", !this.j);
            z6i.j("Result is not ready.", g());
            qi9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        fgg fggVar = (fgg) this.g.getAndSet(null);
        if (fggVar != null) {
            ((Set) fggVar.a.b).remove(this);
        }
        z6i.h(qi9Var);
        return qi9Var;
    }

    public final void k(qi9 qi9Var) {
        this.h = qi9Var;
        this.i = qi9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            sii siiVar = this.f;
            if (siiVar != null) {
                mi0 mi0Var = this.b;
                mi0Var.removeMessages(2);
                mi0Var.sendMessage(mi0Var.obtainMessage(1, new Pair(siiVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ac8) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ qi9 d(Status status) {
        return status;
    }
}
