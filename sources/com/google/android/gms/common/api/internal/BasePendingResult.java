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
import vu9;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends vu9> {
    public static final ig4 n = new ig4((byte) 3);
    public final oj0 b;
    public final WeakReference c;
    public pwf f;
    public vu9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(itd itdVar) {
        this.b = new oj0(itdVar != null ? itdVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(itdVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(vu9 vu9Var) {
        if (vu9Var instanceof d2) {
            try {
                ((d2) vu9Var).l();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(vu9Var)), e);
            }
        }
    }

    public final void b(mm8 mm8Var) {
        synchronized (this.a) {
            if (g()) {
                mm8Var.a(this.i);
            } else {
                this.e.add(mm8Var);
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
    public final void a(vu9 vu9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(vu9Var);
                return;
            }
            g();
            rjf.j("Results have already been set", !g());
            rjf.j("Result has already been consumed", !this.j);
            k(vu9Var);
        }
    }

    public final void i(pwf pwfVar) {
        synchronized (this.a) {
            rjf.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                oj0 oj0Var = this.b;
                oj0Var.sendMessage(oj0Var.obtainMessage(1, new Pair(pwfVar, j())));
            } else {
                this.f = pwfVar;
            }
        }
    }

    public final vu9 j() {
        vu9 vu9Var;
        synchronized (this.a) {
            rjf.j("Result has already been consumed.", !this.j);
            rjf.j("Result is not ready.", g());
            vu9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        vtd vtdVar = (vtd) this.g.getAndSet(null);
        if (vtdVar != null) {
            ((Set) vtdVar.a.b).remove(this);
        }
        rjf.h(vu9Var);
        return vu9Var;
    }

    public final void k(vu9 vu9Var) {
        this.h = vu9Var;
        this.i = vu9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            pwf pwfVar = this.f;
            if (pwfVar != null) {
                oj0 oj0Var = this.b;
                oj0Var.removeMessages(2);
                oj0Var.sendMessage(oj0Var.obtainMessage(1, new Pair(pwfVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((mm8) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ vu9 d(Status status) {
        return status;
    }
}
