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
import zh9;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends zh9> {
    public static final g94 n = new g94((byte) 3);
    public final sg0 b;
    public final WeakReference c;
    public qef f;
    public zh9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(dbd dbdVar) {
        this.b = new sg0(dbdVar != null ? dbdVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(dbdVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(zh9 zh9Var) {
        if (zh9Var instanceof e2) {
            try {
                ((e2) zh9Var).h();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(zh9Var)), e);
            }
        }
    }

    public final void b(w98 w98Var) {
        synchronized (this.a) {
            if (g()) {
                w98Var.a(this.i);
            } else {
                this.e.add(w98Var);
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

    @Override // kg0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void a(zh9 zh9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(zh9Var);
                return;
            }
            g();
            r0f.j("Results have already been set", !g());
            r0f.j("Result has already been consumed", !this.j);
            k(zh9Var);
        }
    }

    public final void i(qef qefVar) {
        synchronized (this.a) {
            r0f.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                sg0 sg0Var = this.b;
                sg0Var.sendMessage(sg0Var.obtainMessage(1, new Pair(qefVar, j())));
            } else {
                this.f = qefVar;
            }
        }
    }

    public final zh9 j() {
        zh9 zh9Var;
        synchronized (this.a) {
            r0f.j("Result has already been consumed.", !this.j);
            r0f.j("Result is not ready.", g());
            zh9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        qbd qbdVar = (qbd) this.g.getAndSet(null);
        if (qbdVar != null) {
            ((Set) qbdVar.a.b).remove(this);
        }
        r0f.h(zh9Var);
        return zh9Var;
    }

    public final void k(zh9 zh9Var) {
        this.h = zh9Var;
        this.i = zh9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            qef qefVar = this.f;
            if (qefVar != null) {
                sg0 sg0Var = this.b;
                sg0Var.removeMessages(2);
                sg0Var.sendMessage(sg0Var.obtainMessage(1, new Pair(qefVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((w98) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ zh9 d(Status status) {
        return status;
    }
}
