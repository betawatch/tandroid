// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class p8f implements n8f, m8f, e7f {
    public f7f H;
    public View I;
    public int J;
    public int K;
    public boolean L;
    public final ag4 a;
    public final pge b = new pge(0.0f);
    public final qge c = new qge();
    public final qge d = new qge();
    public final pp e = new pp(new int[]{q28.C});
    public final es4 f;
    public final Runnable h;
    public boolean n;
    public h8f r;
    public byte s;
    public int w;
    public int x;
    public final o8f y;

    /* JADX WARN: Multi-variable type inference failed */
    public p8f(Runnable runnable) {
        sse sseVar = new sse(this, (byte) 4);
        es4 es4Var = new es4();
        es4Var.c = ja6.a;
        es4Var.d = new k46(es4Var, (byte) 3);
        es4Var.b = sseVar;
        es4Var.a = (long) (an.x0() * 250.0f * 1.1f);
        this.f = es4Var;
        this.s = (byte) 1;
        this.y = new o8f(this, (byte) 0);
        this.h = runnable;
        this.a = new ag4(0, new m7b(this, runnable, 0 == true ? 1 : 0, (byte) 10), kb.w, 250L);
    }

    @Override // e7f
    public final void V() {
        View view = this.I;
        if (view != null) {
            view.postOnAnimation(new o8f(this, (byte) 1));
        }
    }

    @Override // e7f
    public final View X() {
        return this.I;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        pp ppVar = this.e;
        if (!z2 && z) {
            this.n = true;
            ppVar.d();
        }
        if (!this.n || z) {
            return;
        }
        this.n = false;
        ppVar.e();
    }

    public final float c() {
        f7f f7fVar = this.H;
        qge qgeVar = this.d;
        return (f7fVar == null || this.K <= 0) ? qgeVar.d.a : Math.max(this.J, qgeVar.d.a);
    }

    public final float d() {
        f7f f7fVar = this.H;
        qge qgeVar = this.c;
        return (f7fVar == null || this.K <= 0) ? qgeVar.d.a : Math.max(this.J, qgeVar.d.a);
    }

    public final int e() {
        return (this.H == null || this.K <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.J, Math.max(f(527).d, this.w));
    }

    public final r26 f(int i) {
        h8f h8fVar = this.r;
        return h8fVar != null ? h8fVar.a.f(i) : r26.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        an.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + an.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        if (this.w != 0) {
            o8f o8fVar = this.y;
            an.r(o8fVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                an.i3(o8fVar, 1000L);
            }
        }
    }

    public final void j(h8f h8fVar) {
        k(h8fVar, this.r != null);
    }

    public final void k(h8f h8fVar, boolean z) {
        r26 r26Var;
        r26 r26Var2;
        int i;
        ag4 ag4Var;
        h8f b = b(h8fVar);
        this.r = b;
        if (b != null) {
            e8f e8fVar = b.a;
            r26Var = r26.a(e8fVar.f(647), e8fVar.g(647));
            r26Var2 = e8fVar.f(8);
        } else {
            r26Var = r26.e;
            r26Var2 = r26Var;
        }
        es4 es4Var = this.f;
        ja6 ja6Var = (ja6) es4Var.c;
        boolean z2 = r26Var2.d > 0;
        ja6 ja6Var2 = !z ? z2 ? ja6.d : ja6.a : z2 ? ja6.c : ja6.b;
        if (ja6Var != ja6Var2) {
            es4Var.a(ja6Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && r26Var2.d > 0) {
            this.w = 0;
        }
        r26 a = r26.a(r26Var2, r26.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        r26 a2 = r26.a(r26Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        ag4 ag4Var2 = this.a;
        qge qgeVar = this.d;
        qge qgeVar2 = this.c;
        pge pgeVar = this.b;
        if (z) {
            if (pgeVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                ag4Var = ag4Var2;
            } else {
                ag4Var = ag4Var2;
                i = i7;
                if (!qgeVar2.b(i9, i8, i7, i6) && !qgeVar.b(i4, i3, i2, i5)) {
                    if (ja6Var != ja6Var2) {
                        runnable.run();
                    }
                }
            }
            ag4Var.b();
            pgeVar.c(false);
            qgeVar2.c(false);
            qgeVar.c(false);
            pgeVar.c = i5 > 0 ? 1.0f : 0.0f;
            qgeVar2.e(i9, i8, i, i6);
            qgeVar.e(i4, i3, i2, i5);
            ag4 ag4Var3 = ag4Var;
            ag4Var3.c(0.0f);
            ag4Var3.a(1.0f);
        } else {
            ag4Var2.b();
            pgeVar.d(i5 > 0 ? 1.0f : 0.0f);
            qgeVar2.d(i9, i8, i7, i6);
            qgeVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // e7f
    public final void q(h8f h8fVar) {
        h8f b = b(h8fVar);
        this.J = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // e7f
    public final void y() {
        this.K++;
    }

    public h8f b(h8f h8fVar) {
        return h8fVar;
    }
}
