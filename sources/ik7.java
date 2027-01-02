// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ik7 implements dnf {
    public final Context a;
    public final nl2 b;
    public final nf3 c;
    public final cnf d;
    public final Executor e;
    public final SparseArray f;
    public final ScheduledExecutorService g;
    public final ae3 h;
    public final ArrayDeque i;
    public final SparseArray j;
    public final boolean k;
    public List l;
    public kfi m;
    public ce3 n;
    public td3 o;
    public bla p;
    public boolean q;
    public boolean r;
    public long s;
    public volatile boolean t;

    public ik7(Context context, ae3 ae3Var, nl2 nl2Var, cnf cnfVar, Executor executor, boolean z) {
        d7i.f(qm8.B(ae3Var));
        this.a = context;
        this.b = nl2Var;
        this.d = cnfVar;
        this.e = executor;
        this.k = z;
        this.s = -9223372036854775807L;
        this.f = new SparseArray();
        String str = ojf.a;
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new cr2("Effect:MultipleInputVideoGraph:Thread", (byte) 2));
        this.g = newSingleThreadScheduledExecutor;
        nf3 nf3Var = new nf3((byte) 26);
        this.c = nf3Var;
        DefaultVideoFrameProcessor$Factory$Builder b = ae3Var.b();
        b.b = nf3Var;
        b.a = newSingleThreadScheduledExecutor;
        this.h = b.build();
        this.i = new ArrayDeque();
        this.j = new SparseArray();
        this.p = bla.c;
        sn4 sn4Var = xp5.b;
        this.l = da9.e;
        this.m = kfi.d;
    }

    public final tmf a(int i) {
        String str = ojf.a;
        SparseArray sparseArray = this.f;
        d7i.q(sparseArray.indexOfKey(i) >= 0);
        return (tmf) sparseArray.get(i);
    }

    public final void b() {
        boolean z;
        yye yyeVar = (yye) this.i.peek();
        if (yyeVar != null) {
            ce3 ce3Var = this.n;
            ce3Var.getClass();
            x05 x05Var = yyeVar.a;
            int i = x05Var.c;
            int i2 = x05Var.d;
            bla blaVar = this.p;
            if (i != blaVar.a || i2 != blaVar.b) {
                vo4 vo4Var = new vo4();
                vo4Var.K = this.b;
                vo4Var.z = i;
                vo4Var.A = i2;
                ce3Var.h(3, 0L, new wo4(vo4Var), this.l);
                this.p = new bla(i, i2);
            }
            int i3 = yyeVar.a.a;
            long j = yyeVar.b;
            d7i.q(!ce3Var.x);
            fr2 fr2Var = ce3Var.m;
            synchronized (fr2Var) {
                z = fr2Var.b;
            }
            if (!z || ce3Var.y) {
                return;
            }
            kq2 kq2Var = (kq2) ce3Var.f.j;
            kq2Var.getClass();
            kq2Var.k(i3, j);
            this.i.remove();
            if (this.q && this.i.isEmpty()) {
                ce3Var.k();
            }
        }
    }

    @Override // dnf
    public final void e() {
        throw new UnsupportedOperationException();
    }

    @Override // dnf
    public final void f() {
        d7i.q(this.f.size() == 0 && this.o == null && this.n == null && !this.r);
        ce3 c = this.h.c(this.a, this.b, this.k, dp3.a, new ya3((Object) this, (byte) 29));
        this.n = c;
        fk7 fk7Var = new fk7(this);
        SparseArray sparseArray = (SparseArray) c.f.h;
        d7i.q(sparseArray.indexOfKey(3) >= 0);
        ((vr5) sparseArray.get(3)).a.q(fk7Var);
        td3 td3Var = new td3(this.a, this.c, this.g, new mq6((Object) this, (byte) 4), new fk7(this));
        this.o = td3Var;
        td3Var.k = this.m;
    }

    @Override // dnf
    public final void flush() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.f;
            if (i >= sparseArray.size()) {
                return;
            }
            ((ce3) ((tmf) sparseArray.get(sparseArray.keyAt(i)))).e();
            i++;
        }
    }

    @Override // dnf
    public final boolean g(int i) {
        return ((ce3) a(i)).g();
    }

    @Override // dnf
    public final int h(int i) {
        kq2 kq2Var = (kq2) ((ce3) a(i)).f.j;
        if (kq2Var != null) {
            return kq2Var.g();
        }
        return 0;
    }

    @Override // dnf
    public final void i(List list) {
        this.l = list;
    }

    @Override // dnf
    public final void j(int i) {
        SparseArray sparseArray = this.f;
        String str = ojf.a;
        d7i.q(!(sparseArray.indexOfKey(i) >= 0));
        td3 td3Var = this.o;
        td3Var.getClass();
        synchronized (td3Var) {
            d7i.q(!ojf.l(td3Var.f, i));
            td3Var.f.put(i, new sd3());
            if (td3Var.o == -1) {
                td3Var.o = i;
            }
        }
        DefaultVideoFrameProcessor$Factory$Builder b = this.h.b();
        b.c = new ri((Object) this, i, (byte) 16);
        b.d = (byte) 2;
        this.f.put(i, b.build().c(this.a, this.b, true, this.e, new pe((Object) this, i, (byte) 13)));
    }

    @Override // dnf
    public final Surface k(int i) {
        SparseArray sparseArray = (SparseArray) ((ce3) a(i)).f.h;
        String str = ojf.a;
        d7i.q(sparseArray.indexOfKey(1) >= 0);
        return ((vr5) sparseArray.get(1)).a.f();
    }

    @Override // dnf
    public final void l(long j) {
        ce3 ce3Var = this.n;
        ce3Var.getClass();
        d7i.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !ce3Var.j);
        ce3Var.g.g(new od3(ce3Var, j, (byte) 1));
    }

    @Override // dnf
    public final void m(int i, int i2, wo4 wo4Var, List list, long j) {
        ((ce3) a(i)).h(i2, j, wo4Var, list);
    }

    @Override // dnf
    public final void n(kfi kfiVar) {
        this.m = kfiVar;
        td3 td3Var = this.o;
        if (td3Var != null) {
            td3Var.k = kfiVar;
        }
    }

    @Override // dnf
    public final boolean o(int i, Bitmap bitmap, ys2 ys2Var) {
        return ((ce3) a(i)).f(bitmap, ys2Var);
    }

    @Override // dnf
    public final boolean p() {
        return this.t;
    }

    @Override // dnf
    public final void q(pdb pdbVar) {
        ce3 ce3Var = this.n;
        ce3Var.getClass();
        ce3Var.j(pdbVar);
    }

    @Override // dnf
    public final void r(int i) {
        ((ce3) a(i)).k();
    }

    @Override // dnf
    public final void release() {
        if (this.r) {
            return;
        }
        byte b = 0;
        for (int i = 0; i < this.f.size(); i++) {
            SparseArray sparseArray = this.f;
            ((ce3) ((tmf) sparseArray.get(sparseArray.keyAt(i)))).i();
        }
        td3 td3Var = this.o;
        if (td3Var != null) {
            synchronized (td3Var) {
                try {
                    td3Var.e.e(new pd3(td3Var, b));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(e);
                }
            }
            this.o = null;
        }
        ce3 ce3Var = this.n;
        if (ce3Var != null) {
            ce3Var.i();
            this.n = null;
        }
        this.g.submit(new ht6(this, (byte) 14));
        this.g.shutdown();
        try {
            this.g.awaitTermination(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            dog.d("MultiInputVG", "Thread interrupted while waiting for executor service termination");
        }
        this.r = true;
    }
}
