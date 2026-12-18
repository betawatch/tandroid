package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import eu9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends eu9> {
    public static final gf4 n = new gf4((byte) 3);
    public final oi0 b;
    public final WeakReference c;
    public lvf f;
    public eu9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(esd esdVar) {
        this.b = new oi0(esdVar != null ? esdVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(esdVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(eu9 eu9Var) {
        if (eu9Var instanceof d2) {
            try {
                ((d2) eu9Var).k();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(eu9Var)), e);
            }
        }
    }

    public final void b(am8 am8Var) {
        synchronized (this.a) {
            if (g()) {
                am8Var.a(this.i);
            } else {
                this.e.add(am8Var);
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

    @Override // gi0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void a(eu9 eu9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(eu9Var);
                return;
            }
            g();
            mif.j("Results have already been set", !g());
            mif.j("Result has already been consumed", !this.j);
            k(eu9Var);
        }
    }

    public final void i(lvf lvfVar) {
        synchronized (this.a) {
            mif.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                oi0 oi0Var = this.b;
                oi0Var.sendMessage(oi0Var.obtainMessage(1, new Pair(lvfVar, j())));
            } else {
                this.f = lvfVar;
            }
        }
    }

    public final eu9 j() {
        eu9 eu9Var;
        synchronized (this.a) {
            mif.j("Result has already been consumed.", !this.j);
            mif.j("Result is not ready.", g());
            eu9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        rsd rsdVar = (rsd) this.g.getAndSet(null);
        if (rsdVar != null) {
            ((Set) rsdVar.a.a).remove(this);
        }
        mif.h(eu9Var);
        return eu9Var;
    }

    public final void k(eu9 eu9Var) {
        this.h = eu9Var;
        this.i = eu9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            lvf lvfVar = this.f;
            if (lvfVar != null) {
                oi0 oi0Var = this.b;
                oi0Var.removeMessages(2);
                oi0Var.sendMessage(oi0Var.obtainMessage(1, new Pair(lvfVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((am8) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ eu9 d(Status status) {
        return status;
    }
}
