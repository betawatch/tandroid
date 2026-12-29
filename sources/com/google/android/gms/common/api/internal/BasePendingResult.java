package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import do9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends do9> {
    public static final oc4 n = new oc4((byte) 3);
    public final si0 b;
    public final WeakReference c;
    public fbi f;
    public do9 h;
    public Status i;
    public volatile boolean j;
    public boolean k;
    public boolean l;
    public final Object a = new Object();
    public final CountDownLatch d = new CountDownLatch(1);
    public final ArrayList e = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public boolean m = false;

    public BasePendingResult(b8g b8gVar) {
        this.b = new si0(b8gVar != null ? b8gVar.b.g : Looper.getMainLooper(), (byte) 1);
        this.c = new WeakReference(b8gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(do9 do9Var) {
        if (do9Var instanceof d2) {
            try {
                ((d2) do9Var).l();
            } catch (RuntimeException e) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(do9Var)), e);
            }
        }
    }

    public final void b(wg8 wg8Var) {
        synchronized (this.a) {
            if (g()) {
                wg8Var.a(this.i);
            } else {
                this.e.add(wg8Var);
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

    @Override // ki0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void a(do9 do9Var) {
        synchronized (this.a) {
            if (this.l || this.k) {
                m(do9Var);
                return;
            }
            g();
            ryh.j("Results have already been set", !g());
            ryh.j("Result has already been consumed", !this.j);
            k(do9Var);
        }
    }

    public final void i(fbi fbiVar) {
        synchronized (this.a) {
            ryh.j("Result has already been consumed.", !this.j);
            if (f()) {
                return;
            }
            if (g()) {
                si0 si0Var = this.b;
                si0Var.sendMessage(si0Var.obtainMessage(1, new Pair(fbiVar, j())));
            } else {
                this.f = fbiVar;
            }
        }
    }

    public final do9 j() {
        do9 do9Var;
        synchronized (this.a) {
            ryh.j("Result has already been consumed.", !this.j);
            ryh.j("Result is not ready.", g());
            do9Var = this.h;
            this.h = null;
            this.f = null;
            this.j = true;
        }
        o8g o8gVar = (o8g) this.g.getAndSet(null);
        if (o8gVar != null) {
            ((Set) o8gVar.a.b).remove(this);
        }
        ryh.h(do9Var);
        return do9Var;
    }

    public final void k(do9 do9Var) {
        this.h = do9Var;
        this.i = do9Var.a();
        this.d.countDown();
        if (this.k) {
            this.f = null;
        } else {
            fbi fbiVar = this.f;
            if (fbiVar != null) {
                si0 si0Var = this.b;
                si0Var.removeMessages(2);
                si0Var.sendMessage(si0Var.obtainMessage(1, new Pair(fbiVar, j())));
            }
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((wg8) arrayList.get(i)).a(this.i);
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

    public /* synthetic */ do9 d(Status status) {
        return status;
    }
}
