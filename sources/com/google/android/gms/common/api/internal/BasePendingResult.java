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
import sg9;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends sg9> {
    public static final e94 n = new e94((byte) 3);
    public final sg0 b;
    public final WeakReference c;
    public ycf f;
    public sg9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(l9d l9dVar) {
        this.b = new sg0(l9dVar != null ? l9dVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(l9dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(sg9 sg9Var) {
        if (sg9Var instanceof e2) {
            try {
                ((e2) sg9Var).h();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(sg9Var)), e);
            }
        }
    }

    public final void b(p88 p88Var) {
        synchronized (this.a) {
            if (g()) {
                p88Var.a(this.i);
            } else {
                this.e.add(p88Var);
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
    public final void a(sg9 sg9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(sg9Var);
                return;
            }
            g();
            vye.j("Results have already been set", !g());
            vye.j("Result has already been consumed", !this.j);
            k(sg9Var);
        }
    }

    public final void i(ycf ycfVar) {
        synchronized (this.a) {
            vye.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                sg0 sg0Var = this.b;
                sg0Var.sendMessage(sg0Var.obtainMessage(1, new Pair(ycfVar, j())));
            } else {
                this.f = ycfVar;
            }
        }
    }

    public final sg9 j() {
        sg9 sg9Var;
        synchronized (this.a) {
            vye.j("Result has already been consumed.", !this.j);
            vye.j("Result is not ready.", g());
            sg9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        y9d y9dVar = (y9d) this.g.getAndSet(null);
        if (y9dVar != null) {
            ((Set) y9dVar.a.b).remove(this);
        }
        vye.h(sg9Var);
        return sg9Var;
    }

    public final void k(sg9 sg9Var) {
        this.h = sg9Var;
        this.i = sg9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            ycf ycfVar = this.f;
            if (ycfVar != null) {
                sg0 sg0Var = this.b;
                sg0Var.removeMessages(2);
                sg0Var.sendMessage(sg0Var.obtainMessage(1, new Pair(ycfVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((p88) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ sg9 d(Status status) {
        return status;
    }
}
