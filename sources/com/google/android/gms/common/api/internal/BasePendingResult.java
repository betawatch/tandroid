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
import tj9;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends tj9> {
    public static final wa4 n = new wa4((byte) 3);
    public final rh0 b;
    public final WeakReference c;
    public sgf f;
    public tj9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(fdd fddVar) {
        this.b = new rh0(fddVar != null ? fddVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(fddVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(tj9 tj9Var) {
        if (tj9Var instanceof e2) {
            try {
                ((e2) tj9Var).h();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(tj9Var)), e);
            }
        }
    }

    public final void b(rb8 rb8Var) {
        synchronized (this.a) {
            if (g()) {
                rb8Var.a(this.i);
            } else {
                this.e.add(rb8Var);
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

    @Override // jh0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void a(tj9 tj9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(tj9Var);
                return;
            }
            g();
            u2f.j("Results have already been set", !g());
            u2f.j("Result has already been consumed", !this.j);
            k(tj9Var);
        }
    }

    public final void i(sgf sgfVar) {
        synchronized (this.a) {
            u2f.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                rh0 rh0Var = this.b;
                rh0Var.sendMessage(rh0Var.obtainMessage(1, new Pair(sgfVar, j())));
            } else {
                this.f = sgfVar;
            }
        }
    }

    public final tj9 j() {
        tj9 tj9Var;
        synchronized (this.a) {
            u2f.j("Result has already been consumed.", !this.j);
            u2f.j("Result is not ready.", g());
            tj9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        sdd sddVar = (sdd) this.g.getAndSet(null);
        if (sddVar != null) {
            ((Set) sddVar.a.b).remove(this);
        }
        u2f.h(tj9Var);
        return tj9Var;
    }

    public final void k(tj9 tj9Var) {
        this.h = tj9Var;
        this.i = tj9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            sgf sgfVar = this.f;
            if (sgfVar != null) {
                rh0 rh0Var = this.b;
                rh0Var.removeMessages(2);
                rh0Var.sendMessage(rh0Var.obtainMessage(1, new Pair(sgfVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((rb8) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ tj9 d(Status status) {
        return status;
    }
}
