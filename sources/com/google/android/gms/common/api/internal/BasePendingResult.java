package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import gn9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends gn9> {
    public static final tb4 n = new tb4((byte) 3);
    public final ci0 b;
    public final WeakReference c;
    public elf f;
    public gn9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(rhd rhdVar) {
        this.b = new ci0(rhdVar != null ? rhdVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(rhdVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(gn9 gn9Var) {
        if (gn9Var instanceof e2) {
            try {
                ((e2) gn9Var).h();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(gn9Var)), e);
            }
        }
    }

    public final void b(kf8 kf8Var) {
        synchronized (this.a) {
            if (g()) {
                kf8Var.a(this.i);
            } else {
                this.e.add(kf8Var);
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
    public final void a(gn9 gn9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(gn9Var);
                return;
            }
            g();
            n7f.j("Results have already been set", !g());
            n7f.j("Result has already been consumed", !this.j);
            k(gn9Var);
        }
    }

    public final void i(elf elfVar) {
        synchronized (this.a) {
            n7f.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                ci0 ci0Var = this.b;
                ci0Var.sendMessage(ci0Var.obtainMessage(1, new Pair(elfVar, j())));
            } else {
                this.f = elfVar;
            }
        }
    }

    public final gn9 j() {
        gn9 gn9Var;
        synchronized (this.a) {
            n7f.j("Result has already been consumed.", !this.j);
            n7f.j("Result is not ready.", g());
            gn9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        eid eidVar = (eid) this.g.getAndSet(null);
        if (eidVar != null) {
            ((Set) eidVar.a.b).remove(this);
        }
        n7f.h(gn9Var);
        return gn9Var;
    }

    public final void k(gn9 gn9Var) {
        this.h = gn9Var;
        this.i = gn9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            elf elfVar = this.f;
            if (elfVar != null) {
                ci0 ci0Var = this.b;
                ci0Var.removeMessages(2);
                ci0Var.sendMessage(ci0Var.obtainMessage(1, new Pair(elfVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((kf8) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ gn9 d(Status status) {
        return status;
    }
}
