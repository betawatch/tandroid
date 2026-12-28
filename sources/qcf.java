// default package

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qcf implements dbf {
    public final ebf a;
    public final Object b = new Object();
    public final uce c;
    public final boolean d;
    public final long e;
    public int f;
    public int g;
    public final /* synthetic */ rcf h;

    public qcf(rcf rcfVar, Context context, cbf cbfVar, wn2 wn2Var, k4i k4iVar, List list, uce uceVar, long j, boolean z) {
        this.h = rcfVar;
        this.c = uceVar;
        this.d = z;
        this.e = j;
        ebf a = cbfVar.a(context, wn2Var, this, bs3.a, j, z);
        this.a = a;
        a.h(list);
        a.m(k4iVar);
    }

    @Override // dbf
    public final void a(long j) {
        this.h.h = j;
        try {
            this.h.f.b();
        } catch (bb4 e) {
            this.c.accept(e);
        }
    }

    public final void b() {
        boolean z;
        int i;
        synchronized (this.b) {
            int i2 = this.g;
            if (i2 <= 0 || (i = this.f) >= -1) {
                z = false;
            } else {
                z = true;
                this.f = i + 1;
                this.g = i2 - 1;
            }
        }
        if (z) {
            this.a.k(-3L);
        }
    }

    @Override // dbf
    public final void d(laf lafVar) {
        this.c.accept(bb4.e(lafVar));
    }

    @Override // dbf
    public final void f(int i, int i2) {
        aob aobVar;
        try {
            aobVar = this.h.f.a(i, i2);
        } catch (bb4 e) {
            this.c.accept(e);
            aobVar = null;
        }
        this.a.p(aobVar);
    }

    @Override // dbf
    public final void h(long j, boolean z) {
        if (this.d) {
            return;
        }
        synchronized (this.b) {
            this.g++;
        }
        b();
    }

    @Override // dbf
    public final void k(float f) {
    }
}
