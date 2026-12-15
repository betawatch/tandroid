package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import en9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends en9> {
    public static final tb4 n = new tb4((byte) 3);
    public final ci0 b;
    public final WeakReference c;
    public clf f;
    public en9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(phd phdVar) {
        this.b = new ci0(phdVar != null ? phdVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(phdVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(en9 en9Var) {
        if (en9Var instanceof e2) {
            try {
                ((e2) en9Var).h();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(en9Var)), e);
            }
        }
    }

    public final void b(if8 if8Var) {
        synchronized (this.a) {
            if (g()) {
                if8Var.a(this.i);
            } else {
                this.e.add(if8Var);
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
    public final void a(en9 en9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(en9Var);
                return;
            }
            g();
            l7f.j("Results have already been set", !g());
            l7f.j("Result has already been consumed", !this.j);
            k(en9Var);
        }
    }

    public final void i(clf clfVar) {
        synchronized (this.a) {
            l7f.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                ci0 ci0Var = this.b;
                ci0Var.sendMessage(ci0Var.obtainMessage(1, new Pair(clfVar, j())));
            } else {
                this.f = clfVar;
            }
        }
    }

    public final en9 j() {
        en9 en9Var;
        synchronized (this.a) {
            l7f.j("Result has already been consumed.", !this.j);
            l7f.j("Result is not ready.", g());
            en9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        cid cidVar = (cid) this.g.getAndSet(null);
        if (cidVar != null) {
            ((Set) cidVar.a.b).remove(this);
        }
        l7f.h(en9Var);
        return en9Var;
    }

    public final void k(en9 en9Var) {
        this.h = en9Var;
        this.i = en9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            clf clfVar = this.f;
            if (clfVar != null) {
                ci0 ci0Var = this.b;
                ci0Var.removeMessages(2);
                ci0Var.sendMessage(ci0Var.obtainMessage(1, new Pair(clfVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((if8) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ en9 d(Status status) {
        return status;
    }
}
