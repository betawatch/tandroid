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
import ru9;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends ru9> {
    public static final cg4 n = new cg4((byte) 3);
    public final lj0 b;
    public final WeakReference c;
    public pfh f;
    public ru9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(icf icfVar) {
        this.b = new lj0(icfVar != null ? icfVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(icfVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(ru9 ru9Var) {
        if (ru9Var instanceof d2) {
            try {
                ((d2) ru9Var).l();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(ru9Var)), e);
            }
        }
    }

    public final void b(im8 im8Var) {
        synchronized (this.a) {
            if (g()) {
                im8Var.a(this.i);
            } else {
                this.e.add(im8Var);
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

    @Override // dj0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void a(ru9 ru9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(ru9Var);
                return;
            }
            g();
            t2h.j("Results have already been set", !g());
            t2h.j("Result has already been consumed", !this.j);
            k(ru9Var);
        }
    }

    public final void i(pfh pfhVar) {
        synchronized (this.a) {
            t2h.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                lj0 lj0Var = this.b;
                lj0Var.sendMessage(lj0Var.obtainMessage(1, new Pair(pfhVar, j())));
            } else {
                this.f = pfhVar;
            }
        }
    }

    public final ru9 j() {
        ru9 ru9Var;
        synchronized (this.a) {
            t2h.j("Result has already been consumed.", !this.j);
            t2h.j("Result is not ready.", g());
            ru9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        vcf vcfVar = (vcf) this.g.getAndSet(null);
        if (vcfVar != null) {
            ((Set) vcfVar.a.b).remove(this);
        }
        t2h.h(ru9Var);
        return ru9Var;
    }

    public final void k(ru9 ru9Var) {
        this.h = ru9Var;
        this.i = ru9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            pfh pfhVar = this.f;
            if (pfhVar != null) {
                lj0 lj0Var = this.b;
                lj0Var.removeMessages(2);
                lj0Var.sendMessage(lj0Var.obtainMessage(1, new Pair(pfhVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((im8) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ ru9 d(Status status) {
        return status;
    }
}
