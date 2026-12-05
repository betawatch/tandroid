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
import zk9;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends zk9> {
    public static final va4 n = new va4((byte) 3);
    public final rh0 b;
    public final WeakReference c;
    public hif f;
    public zk9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(ued uedVar) {
        this.b = new rh0(uedVar != null ? uedVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(uedVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(zk9 zk9Var) {
        if (zk9Var instanceof e2) {
            try {
                ((e2) zk9Var).h();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(zk9Var)), e);
            }
        }
    }

    public final void b(zc8 zc8Var) {
        synchronized (this.a) {
            if (g()) {
                zc8Var.a(this.i);
            } else {
                this.e.add(zc8Var);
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
    public final void a(zk9 zk9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(zk9Var);
                return;
            }
            g();
            n4f.j("Results have already been set", !g());
            n4f.j("Result has already been consumed", !this.j);
            k(zk9Var);
        }
    }

    public final void i(hif hifVar) {
        synchronized (this.a) {
            n4f.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                rh0 rh0Var = this.b;
                rh0Var.sendMessage(rh0Var.obtainMessage(1, new Pair(hifVar, j())));
            } else {
                this.f = hifVar;
            }
        }
    }

    public final zk9 j() {
        zk9 zk9Var;
        synchronized (this.a) {
            n4f.j("Result has already been consumed.", !this.j);
            n4f.j("Result is not ready.", g());
            zk9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        hfd hfdVar = (hfd) this.g.getAndSet(null);
        if (hfdVar != null) {
            ((Set) hfdVar.a.b).remove(this);
        }
        n4f.h(zk9Var);
        return zk9Var;
    }

    public final void k(zk9 zk9Var) {
        this.h = zk9Var;
        this.i = zk9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            hif hifVar = this.f;
            if (hifVar != null) {
                rh0 rh0Var = this.b;
                rh0Var.removeMessages(2);
                rh0Var.sendMessage(rh0Var.obtainMessage(1, new Pair(hifVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((zc8) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ zk9 d(Status status) {
        return status;
    }
}
