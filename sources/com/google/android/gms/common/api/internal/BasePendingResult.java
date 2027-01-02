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
import ve9;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends ve9> {
    public static final v84 n = new v84((byte) 3);
    public final li0 b;
    public final WeakReference c;
    public mii f;
    public ve9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(nfg nfgVar) {
        this.b = new li0(nfgVar != null ? nfgVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(nfgVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(ve9 ve9Var) {
        if (ve9Var instanceof d2) {
            try {
                ((d2) ve9Var).l();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(ve9Var)), e);
            }
        }
    }

    public final void b(i98 i98Var) {
        synchronized (this.a) {
            if (g()) {
                i98Var.a(this.i);
            } else {
                this.e.add(i98Var);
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

    @Override // di0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void a(ve9 ve9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(ve9Var);
                return;
            }
            g();
            c7i.j("Results have already been set", !g());
            c7i.j("Result has already been consumed", !this.j);
            k(ve9Var);
        }
    }

    public final void i(mii miiVar) {
        synchronized (this.a) {
            c7i.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                li0 li0Var = this.b;
                li0Var.sendMessage(li0Var.obtainMessage(1, new Pair(miiVar, j())));
            } else {
                this.f = miiVar;
            }
        }
    }

    public final ve9 j() {
        ve9 ve9Var;
        synchronized (this.a) {
            c7i.j("Result has already been consumed.", !this.j);
            c7i.j("Result is not ready.", g());
            ve9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        agg aggVar = (agg) this.g.getAndSet(null);
        if (aggVar != null) {
            ((Set) aggVar.a.b).remove(this);
        }
        c7i.h(ve9Var);
        return ve9Var;
    }

    public final void k(ve9 ve9Var) {
        this.h = ve9Var;
        this.i = ve9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            mii miiVar = this.f;
            if (miiVar != null) {
                li0 li0Var = this.b;
                li0Var.removeMessages(2);
                li0Var.sendMessage(li0Var.obtainMessage(1, new Pair(miiVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((i98) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ ve9 d(Status status) {
        return status;
    }
}
