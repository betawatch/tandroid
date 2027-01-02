// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bf5 implements ar3 {
    public final boolean H;
    public boolean I;
    public zdc J;
    public String K;
    public final RadialProgress2 L;
    public int M;
    public final int N;
    public final int O;
    public int P;
    public tre Q;
    public boolean R;
    public int a;
    public int b;
    public int c;
    public int d;
    public final nb2 e;
    public final ImageReceiver f;
    public boolean h;
    public final int n;
    public final int r;
    public final float[] s = new float[8];
    public final Path w = new Path();
    public String x;
    public final boolean y;

    public bf5(nb2 nb2Var, n57 n57Var, zdc zdcVar, boolean z, int i, int i2) {
        int i3;
        boolean z2;
        this.M = 4;
        this.O = 0;
        this.P = 0;
        this.e = nb2Var;
        this.y = z;
        this.H = false;
        if (zdcVar instanceof aec) {
            fec fecVar = ((aec) zdcVar).media;
            z2 = (fecVar instanceof kec) && n57.Y4(fecVar.document);
            this.H = z2;
            i3 = (int) Math.max(1L, Math.round(n57.K0(fecVar.document)));
            this.O = i3;
        } else if (zdcVar instanceof bec) {
            bec becVar = (bec) zdcVar;
            z2 = (becVar.flags & 4) != 0;
            this.H = z2;
            i3 = becVar.video_duration;
            this.O = i3;
        } else {
            i3 = 0;
            z2 = false;
        }
        if (z2) {
            this.P = i3;
            this.Q = new tre(pm.h0(i3, true, false), 12.0f, null);
        }
        ImageReceiver imageReceiver = new ImageReceiver(nb2Var);
        this.f = imageReceiver;
        imageReceiver.r1 = null;
        this.n = i;
        this.r = i2;
        this.N = cr3.q(nb2Var.g6).k();
        c(zdcVar, n57Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(nb2Var, nb2Var.getResourcesProvider());
        this.L = radialProgress2;
        int a = a();
        this.M = a;
        radialProgress2.setIcon(a, false, false);
    }

    public final int a() {
        return (!this.H || this.I) ? 4 : 0;
    }

    public final void b(int i) {
        if (i != this.M) {
            this.M = i;
            this.L.setIcon(i, true, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(zdc zdcVar, n57 n57Var) {
        boolean z;
        dsb dsbVar;
        dsb dsbVar2;
        if (this.J == zdcVar) {
            return;
        }
        this.J = zdcVar;
        this.I = false;
        int i = this.n;
        int i2 = this.r;
        String p = vd4.p(i, i2, "_");
        boolean z2 = zdcVar instanceof bec;
        ImageReceiver imageReceiver = this.f;
        if (z2) {
            this.h = true;
            this.x = null;
            imageReceiver.b0(vo5.f(((bec) zdcVar).thumb, n57Var.k), p.concat("_b2"), null, null, n57Var, 0);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.4f);
            pm.h(colorMatrix, -0.1f);
            imageReceiver.r1 = new ColorMatrixColorFilter(colorMatrix);
            return;
        }
        if (!(zdcVar instanceof aec)) {
            return;
        }
        boolean z3 = n57Var.k2;
        this.h = z3;
        if (z3) {
            p = p.concat("_b3");
        }
        imageReceiver.r1 = null;
        fec fecVar = ((aec) zdcVar).media;
        this.x = n57.Y0(fecVar);
        if (fecVar instanceof zec) {
            zec zecVar = (zec) fecVar;
            qnc y = sc4.y(zecVar.photo.sizes, pm.b1(false), true, null, true);
            qnc y2 = sc4.y(zecVar.photo.sizes, Math.min(i, i2) / 100, false, y, false);
            vo5 h = vo5.h(y, zecVar.photo);
            vo5 h2 = vo5.h(y2, zecVar.photo);
            String str = p;
            imageReceiver.X(h, str, h2, str, null, 0L, null, n57Var, 0);
            return;
        }
        if (!(fecVar instanceof kec)) {
            return;
        }
        kec kecVar = (kec) fecVar;
        boolean z4 = this.h;
        boolean z5 = this.H;
        boolean z6 = this.y;
        if (!z4 && !z6 && z5) {
            boolean z7 = yda.a;
            if (a3i.e(1024)) {
                z = true;
                this.I = z;
                if (z6 && z5 && (dsbVar2 = kecVar.document) != null) {
                    qnc y3 = sc4.y(dsbVar2.thumbs, pm.b1(false), true, null, true);
                    qnc y4 = sc4.y(kecVar.document.thumbs, Math.min(i, i2), false, y3, false);
                    vo5 b = vo5.b(kecVar.document);
                    vo5 c = vo5.c(y3, kecVar.document);
                    vo5 c2 = vo5.c(y4, kecVar.document);
                    boolean z8 = this.I;
                    vo5 vo5Var = z8 ? b : null;
                    String str2 = p;
                    imageReceiver.W(vo5Var, p.concat(z8 ? "_g" : ""), c, str2, c2, str2, null, 0L, null, n57Var, 0);
                    return;
                }
                dsbVar = kecVar.document;
                if (dsbVar == null) {
                    qnc y5 = sc4.y(dsbVar.thumbs, pm.b1(false), true, null, true);
                    qnc y6 = sc4.y(kecVar.document.thumbs, Math.min(i, i2), false, y5, false);
                    vo5 c3 = vo5.c(y5, kecVar.document);
                    vo5 c4 = vo5.c(y6, kecVar.document);
                    String str3 = p;
                    imageReceiver.X(c3, str3, c4, str3, null, 0L, null, n57Var, 0);
                    return;
                }
                return;
            }
        }
        z = false;
        this.I = z;
        if (z6) {
        }
        dsbVar = kecVar.document;
        if (dsbVar == null) {
        }
    }

    @Override // ar3
    public final void f(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.J.downloadProgress = min;
        this.L.n(true, min);
        b(min < 1.0f ? 3 : a());
        this.e.invalidate();
    }

    @Override // ar3
    public final int getObserverTag() {
        return this.N;
    }

    @Override // ar3
    public final void o(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.J.uploadProgress = min;
        this.L.n(true, min);
        b(min < 1.0f ? 3 : this.y ? 6 : a());
        this.e.invalidate();
    }

    @Override // ar3
    public final void F(boolean z) {
    }

    @Override // ar3
    public final void T(String str) {
    }
}
