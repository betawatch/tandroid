// default package

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ql0 extends kq2 {
    public final LinkedBlockingQueue d;
    public final q05 e;
    public final boolean f;
    public sc3 h;
    public x05 n;
    public int r;
    public boolean s;
    public boolean w;

    public ql0(q05 q05Var, pmf pmfVar, boolean z) {
        super(pmfVar);
        this.e = q05Var;
        this.d = new LinkedBlockingQueue();
        this.f = z;
    }

    @Override // kq2
    public final void e() {
        this.d.clear();
        this.w = false;
        this.s = false;
        this.r = 0;
        x05 x05Var = this.n;
        if (x05Var != null) {
            try {
                x05Var.a();
                this.n = null;
            } catch (z05 e) {
                throw kmf.a(e, -9223372036854775807L);
            }
        }
        super.e();
    }

    @Override // kq2
    public final void i(final Bitmap bitmap, final as4 as4Var, final ys2 ys2Var) {
        ((pmf) this.a).f(new omf() { // from class: nl0
            @Override // omf
            public final void run() {
                ys2 ys2Var2 = ys2Var;
                d7i.e("Bitmap queued but no timestamps provided.", ys2Var2.b());
                ql0 ql0Var = ql0.this;
                ql0Var.d.add(new pl0(bitmap, as4Var, ys2Var2));
                ql0Var.v();
                ql0Var.s = false;
            }
        }, true);
    }

    @Override // u05
    public final void j() {
        ((pmf) this.a).f(new ol0(this, (byte) 1), true);
    }

    @Override // kq2
    public final void m() {
        ((pmf) this.a).f(new ol0(this, (byte) 2), true);
    }

    @Override // kq2
    public final void r(sc3 sc3Var) {
        this.r = 0;
        this.h = sc3Var;
    }

    @Override // kq2
    public final void t() {
        ((pmf) this.a).f(new ol0(this, (byte) 0), true);
    }

    public final void v() {
        if (this.d.isEmpty() || this.r == 0) {
            return;
        }
        pl0 pl0Var = (pl0) this.d.element();
        as4 as4Var = pl0Var.b;
        ys2 ys2Var = pl0Var.c;
        d7i.q(ys2Var.b());
        long j = pl0Var.b.b;
        d7i.q(ys2Var.b());
        int i = ys2Var.e;
        ys2Var.e = i + 1;
        long round = Math.round(ys2Var.b * i);
        d7i.q(round >= 0);
        long j2 = round + j;
        if (!this.w) {
            this.w = true;
            Bitmap bitmap = pl0Var.a;
            try {
                x05 x05Var = this.n;
                if (x05Var != null) {
                    x05Var.a();
                }
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                kng.d();
                int i2 = iArr[0];
                kng.a(bitmap.getWidth(), bitmap.getHeight());
                kng.b(3553, i2, 9729);
                GLUtils.texImage2D(3553, 0, bitmap, 0);
                kng.d();
                wo4 wo4Var = as4Var.a;
                this.n = new x05(i2, -1, wo4Var.A, wo4Var.B);
                if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                    sc3 sc3Var = this.h;
                    sc3Var.getClass();
                    Gainmap gainmap = bitmap.getGainmap();
                    gainmap.getClass();
                    sc3Var.m(gainmap);
                }
                if (this.f) {
                    sc3 sc3Var2 = this.h;
                    sc3Var2.getClass();
                    d7i.q(sc3Var2.a.c == 1);
                    sc3Var2.u = true;
                    sc3Var2.v = false;
                }
            } catch (z05 e) {
                throw kmf.a(e, -9223372036854775807L);
            }
        }
        this.r--;
        sc3 sc3Var3 = this.h;
        sc3Var3.getClass();
        q05 q05Var = this.e;
        x05 x05Var2 = this.n;
        x05Var2.getClass();
        sc3Var3.c(q05Var, x05Var2, j2);
        wo4 wo4Var2 = as4Var.a;
        int i3 = wo4Var2.A;
        int i4 = wo4Var2.B;
        LinkedHashMap linkedHashMap = t83.a;
        synchronized (t83.class) {
        }
        if (pl0Var.c.b()) {
            return;
        }
        this.w = false;
        ((pl0) this.d.remove()).a.recycle();
        if (this.d.isEmpty() && this.s) {
            sc3 sc3Var4 = this.h;
            sc3Var4.getClass();
            sc3Var4.b();
            t83.c();
            this.s = false;
        }
    }
}
