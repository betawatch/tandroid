// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fq9 extends bo9 implements aag {
    public static final AtomicInteger y0 = new AtomicInteger();
    public final pkc c0;
    public w9g d0;
    public final boolean e0;
    public int f0;
    private final Path g0;
    public final float[] h0;
    public final int i0;
    public bag j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final jj9 n0;
    public int o0;
    public int p0;
    public String q0;
    public mag r0;
    public kte[] s0;
    public boolean t0;
    public long u0;
    public boolean v0;
    public boolean w0;
    public float x0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fq9(fp9 fp9Var, Rect rect, int i, pkc pkcVar, boolean z) {
        super(fp9Var, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        fac facVar;
        this.g0 = new Path();
        this.h0 = new float[8];
        this.i0 = y0.incrementAndGet();
        this.n0 = new jj9(this, (byte) 9);
        this.c0 = pkcVar;
        this.e0 = z;
        this.d0 = q9g.h(pkcVar.url);
        this.o0 = l0();
        String j = q9g.j(pkcVar.url, this.d0, v0());
        this.q0 = j;
        if (j.equals("placeholder") || this.q0.startsWith("cache of width")) {
            pm.h3(new cq5(pkcVar.url, v0(), fp9Var.D()));
        }
        String str = pkcVar.url;
        ConcurrentHashMap concurrentHashMap = q9g.a;
        n9g n9gVar = (n9g) concurrentHashMap.get(str);
        fq9 fq9Var = n9gVar == null ? null : n9gVar.w;
        if (fq9Var != null && fq9Var != this && fq9Var.o0 != this.o0) {
            p0(fq9Var.o0, "new layout, width " + Math.round(fq9Var.v0() / pm.p) + " -> " + Math.round(v0() / pm.p), fq9Var.q0, false);
        }
        n9g n9gVar2 = (n9g) concurrentHashMap.get(pkcVar.url);
        if (n9gVar2 != null) {
            n9gVar2.w = this;
        }
        z77 z77Var = this.a.b;
        if (this.d0 == null || z77Var == null || z77Var.k == null) {
            return;
        }
        if ((oia.B0 && !z77Var.c4()) || (!TextUtils.isEmpty(z77Var.k.message) && !z77Var.k.invert_media)) {
            this.d0.j(0.0f, 0.0f, false);
            return;
        }
        if (!z77Var.r1) {
            fac facVar2 = z77Var.k;
            if (!facVar2.edit_hide && ((facVar2.flags & 32768) != 0 || z77Var.m3())) {
                z2 = true;
                String i4 = hc2.i4(z77Var, z77Var, z2, z77Var.k.edit_date);
                paint = ave.N2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(pm.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(i4));
                facVar = z77Var.k;
                if ((facVar.flags & 1024) != 0 && ave.G3 != null) {
                    String S = rf6.S(null, Math.max(1, facVar.views));
                    Drawable drawable = ave.G3;
                    ceil = (int) ((((paint.getTextSize() - pm.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + pm.M(10.0f) + ceil);
                }
                this.d0.j(m0(pm.M(23.0f)), m0(u0(ceil, z77Var.c4())), false);
            }
        }
        z2 = false;
        String i42 = hc2.i4(z77Var, z77Var, z2, z77Var.k.edit_date);
        paint = ave.N2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(i42));
        facVar = z77Var.k;
        if ((facVar.flags & 1024) != 0) {
            String S2 = rf6.S(null, Math.max(1, facVar.views));
            Drawable drawable2 = ave.G3;
            ceil = (int) ((((paint.getTextSize() - pm.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + pm.M(10.0f) + ceil);
        }
        this.d0.j(m0(pm.M(23.0f)), m0(u0(ceil, z77Var.c4())), false);
    }

    public static int k0() {
        int i = oia.U0;
        return (pm.M(9.0f) + (i >= 15 ? pm.M(2.0f) : i >= 11 ? pm.M(1.0f) : 0)) - pm.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / pm.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return pm.M(4.0f) + pm.M(6.0f) + i + (pm.M(oia.U0 < 10 ? 4.0f : 6.0f) << 1) + (z ? pm.M(20.0f) : 0);
    }

    @Override // bo9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.o0 + rect.bottom;
    }

    @Override // bo9
    public final kte[] M() {
        return this.s0;
    }

    @Override // bo9
    public final boolean Q() {
        bag bagVar = this.j0;
        if (bagVar == null || !this.k0 || !bagVar.w || (bagVar.L & 3) == 2) {
            return false;
        }
        return bagVar.z || bagVar.o();
    }

    @Override // bo9
    public final void U() {
        w9g w9gVar = this.d0;
        pkc pkcVar = this.c0;
        if (w9gVar == null) {
            w9gVar = q9g.h(pkcVar.url);
            this.d0 = w9gVar;
        }
        if (w9gVar == null) {
            return;
        }
        if (this.j0 == null) {
            this.j0 = new bag(this, pm.p);
        }
        n9g n9gVar = (n9g) q9g.a.get(pkcVar.url);
        if (n9gVar != null) {
            ArrayList arrayList = n9gVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (q9g.p(arrayList) != this) {
                bag bagVar = this.j0;
                w9g w9gVar2 = this.d0;
                bagVar.r();
                bagVar.p = w9gVar2;
                bagVar.r = w9gVar2 != null;
                return;
            }
            fq9 fq9Var = n9gVar.y;
            n9gVar.y = this;
            if (fq9Var != null && fq9Var != this && fq9Var.k0 && fq9Var.j0 != null) {
                fq9Var.t0();
                bag bagVar2 = fq9Var.j0;
                w9g w9gVar3 = fq9Var.d0;
                bagVar2.r();
                bagVar2.p = w9gVar3;
                bagVar2.r = w9gVar3 != null;
                View view = fq9Var.b0;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // bo9
    public final void W() {
        bag bagVar;
        if (this.j0 != null) {
            t0();
            this.j0.r();
            n9g n9gVar = (n9g) q9g.a.get(this.c0.url);
            if (n9gVar != null) {
                ArrayList arrayList = n9gVar.x;
                arrayList.remove(this);
                if (n9gVar.y == this) {
                    fq9 p = q9g.p(arrayList);
                    n9gVar.y = p;
                    if (p == null || p.k0 || p.b0 == null || (bagVar = p.j0) == null || p.d0 == null) {
                        return;
                    }
                    bagVar.r();
                    p.s0();
                    p.b0.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // bo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        hc2 hc2Var;
        if (this.j0 == null) {
            return;
        }
        int i2 = this.f0;
        fp9 fp9Var = this.a;
        hc2 hc2Var2 = fp9Var.E;
        nc2 nc2Var = null;
        if (i2 != hag.e(hc2Var2 != null ? hc2Var2.getResourcesProvider() : null, fp9Var.D())) {
            hc2 hc2Var3 = fp9Var.E;
            wue resourcesProvider = hc2Var3 != null ? hc2Var3.getResourcesProvider() : null;
            this.f0 = hag.e(resourcesProvider, fp9Var.D());
            this.d0.k(hag.a(resourcesProvider, fp9Var.D()));
        }
        this.p0 = R() ? 0 : Math.max(0, Math.min(k0(), fp9Var.S - pm.M(2.0f)));
        int v0 = v0();
        float f3 = this.o0;
        if (this.u0 != 0 && (hc2Var = fp9Var.E) != null) {
            nc2Var = hc2Var.getTransitionParams();
        }
        if (nc2Var != null) {
            if (nc2Var.x0) {
                this.v0 = true;
                f2 = nc2Var.k0 + 0.0f;
                f3 += nc2Var.j0;
                f = j0() ? nc2Var.j0 : nc2Var.k0;
                if (j0()) {
                    f += this.o0 - l0();
                }
                this.x0 = f3;
                canvas.save();
                canvas.translate(-this.p0, 0.0f);
                this.g0.rewind();
                i = oia.U0;
                if (i > 2) {
                    i -= 2;
                }
                int M = pm.M(i);
                int min = Math.min(pm.M(3.0f), M);
                boolean z = this.e0;
                float f4 = (z || fp9Var.A() || (!fp9Var.D() && fp9Var.F())) ? min : M;
                float f5 = (z || (fp9Var.D() && fp9Var.F())) ? min : M;
                float[] fArr = this.h0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.w0 || !fp9Var.D()) ? min : M;
                float f7 = (this.w0 || fp9Var.D()) ? min : M;
                fArr[5] = f7;
                fArr[4] = f7;
                fArr[7] = f6;
                fArr[6] = f6;
                RectF rectF = pm.P;
                rectF.set(0.0f, f2, v0, f3);
                this.g0.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.clipPath(this.g0);
                canvas.translate(0.0f, f);
                if (this.j0.c(canvas, v0) && (view = this.b0) != null) {
                    view.postInvalidateOnAnimation();
                }
                canvas.restore();
            }
            if (this.v0 || SystemClock.uptimeMillis() - this.u0 > 250) {
                this.u0 = 0L;
                this.v0 = false;
            }
        }
        f = 0.0f;
        f2 = 0.0f;
        if (j0()) {
        }
        this.x0 = f3;
        canvas.save();
        canvas.translate(-this.p0, 0.0f);
        this.g0.rewind();
        i = oia.U0;
        if (i > 2) {
        }
        int M2 = pm.M(i);
        int min2 = Math.min(pm.M(3.0f), M2);
        boolean z2 = this.e0;
        if (z2) {
        }
        if (z2) {
        }
        float[] fArr2 = this.h0;
        fArr2[1] = f4;
        fArr2[0] = f4;
        fArr2[3] = f5;
        fArr2[2] = f5;
        if (this.w0) {
        }
        if (this.w0) {
        }
        fArr2[5] = f7;
        fArr2[4] = f7;
        fArr2[7] = f6;
        fArr2[6] = f6;
        RectF rectF2 = pm.P;
        rectF2.set(0.0f, f2, v0, f3);
        this.g0.addRoundRect(rectF2, fArr2, Path.Direction.CW);
        canvas.clipPath(this.g0);
        canvas.translate(0.0f, f);
        if (this.j0.c(canvas, v0)) {
            view.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    @Override // bo9
    public final boolean Z(MotionEvent motionEvent) {
        if (this.j0 == null || !this.k0) {
            return false;
        }
        String str = this.c0.url;
        n9g n9gVar = q9g.m(str) ? (n9g) q9g.a.get(str) : null;
        if (n9gVar != null && n9gVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.p0, 0.0f);
        try {
            return this.j0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.p0, 0.0f);
        }
    }

    @Override // aag
    public final void c() {
        hc2 hc2Var = this.a.E;
        if (hc2Var == null || hc2Var.Eb == null) {
            return;
        }
        try {
            hc2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        hc2Var.Eb.w(hc2Var, hc2Var.k1, hc2Var.l1);
    }

    @Override // aag
    public final void d() {
        w9g w9gVar = this.d0;
        fag d = w9gVar == null ? null : w9gVar.d();
        mag magVar = d == null ? null : d.g;
        if (magVar != this.r0) {
            this.r0 = magVar;
            if (magVar != null) {
                ArrayList arrayList = magVar.a;
                this.s0 = new kte[arrayList.size()];
                int i = 0;
                while (true) {
                    kte[] kteVarArr = this.s0;
                    if (i >= kteVarArr.length) {
                        break;
                    }
                    kteVarArr[i] = new hj9(this, (kag) arrayList.get(i));
                    i++;
                }
            } else {
                this.s0 = null;
            }
            this.a.P();
        }
        View view = this.b0;
        if (view != null) {
            view.invalidate();
        }
    }

    public final boolean j0() {
        boolean z;
        String str = this.c0.url;
        w9g w9gVar = this.d0;
        ConcurrentHashMap concurrentHashMap = q9g.a;
        if (w9gVar != null && w9gVar.h > 0) {
            return w9gVar.k;
        }
        n9g n9gVar = q9g.m(str) ? (n9g) q9g.a.get(str) : null;
        o9g o9gVar = n9gVar != null ? (o9g) q9g.b.get(n9gVar.a()) : null;
        if (o9gVar != null) {
            synchronized (o9gVar) {
                if (!o9gVar.a.isEmpty() && ((int[]) o9gVar.a.get(0)).length > 2) {
                    if (((int[]) o9gVar.a.get(0))[2] != 0) {
                        z = true;
                    }
                }
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // aag
    public final void k() {
        jj9 jj9Var = this.n0;
        pm.r(jj9Var);
        if (this.m0) {
            if (SystemClock.uptimeMillis() - this.l0 < 1500) {
                pm.i3(jj9Var, 200L);
                return;
            } else {
                if (l0() != this.o0) {
                    r0("on screen", true);
                    return;
                }
                return;
            }
        }
        if (!this.d0.e()) {
            pm.i3(jj9Var, 1500L);
            return;
        }
        this.m0 = true;
        this.l0 = SystemClock.uptimeMillis();
        if (l0() != this.o0) {
            r0("on screen, loaded", true);
        }
    }

    public final int l0() {
        return q9g.c(this.c0.url, this.d0, v0());
    }

    public final float n0() {
        return this.b.top + this.x0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.p0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        String str3;
        if (n21.a) {
            long j = -1;
            long uptimeMillis = this.k0 ? SystemClock.uptimeMillis() - this.l0 : -1L;
            bag bagVar = this.j0;
            if (bagVar != null && bagVar.s != 0) {
                j = SystemClock.uptimeMillis() - bagVar.s;
            }
            StringBuilder sb = new StringBuilder("widget height ");
            sb.append(this.c0.url.substring(10));
            sb.append(": ");
            sb.append(str);
            sb.append(", ");
            sb.append(Math.round(i / pm.p));
            sb.append(" (");
            sb.append(str2);
            sb.append(") -> ");
            sb.append(Math.round(this.o0 / pm.p));
            sb.append(" (");
            sb.append(this.q0);
            sb.append("), width ");
            sb.append(Math.round(v0() / pm.p));
            String str4 = "";
            sb.append(z ? ", animated" : "");
            sb.append(this.b0 != null ? ", on screen" : ", off screen");
            sb.append(uptimeMillis >= 0 ? qp8.n(uptimeMillis, ", running ", " ms") : ", not running");
            if (this.d0 != null) {
                StringBuilder sb2 = new StringBuilder(", session ");
                sb2.append(this.d0.p);
                sb2.append(this.d0.f != null ? " (snapshot)" : "");
                z zVar = this.d0.e;
                sb2.append((zVar == null || !zVar.I) ? ", scripts held" : "");
                str3 = sb2.toString();
            } else {
                str3 = ", no widget yet";
            }
            sb.append(str3);
            if (j >= 0 && j < 5000) {
                str4 = qp8.n(j, ", touched ", " ms ago");
            }
            dd8.q(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.b0 != null) {
            w9g w9gVar = this.d0;
            if ((w9gVar == null || w9gVar.h <= 0) && l0() != this.o0) {
                r0("on screen: ".concat(str), false);
                return;
            }
            return;
        }
        int l0 = l0();
        int i = this.o0;
        if (l0 == i) {
            return;
        }
        String str2 = this.q0;
        this.o0 = l0;
        this.q0 = q9g.j(this.c0.url, this.d0, v0());
        p0(i, "away: ".concat(str), str2, false);
        fp9 fp9Var = this.a;
        fp9Var.P();
        z77 z77Var = fp9Var.b;
        if (z77Var != null) {
            z77Var.M1 = true;
        }
        this.t0 = true;
    }

    public final void r0(String str, boolean z) {
        int l0 = l0();
        int i = this.o0;
        boolean z2 = false;
        boolean z3 = l0 != i;
        String str2 = this.q0;
        this.o0 = l0;
        this.q0 = q9g.j(this.c0.url, this.d0, v0());
        fp9 fp9Var = this.a;
        if (z3) {
            p0(i, str, str2, z);
            fp9Var.P();
            if (z) {
                this.u0 = SystemClock.uptimeMillis();
                this.v0 = false;
            }
        }
        z77 z77Var = fp9Var.b;
        if (z77Var != null) {
            z77Var.M1 = true;
        }
        hc2 hc2Var = fp9Var.E;
        ac2 ac2Var = fp9Var.F;
        View view = this.b0;
        if (view == null || hc2Var == null || ac2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !j0() && (hc2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) hc2Var.getParent();
            if (hc2Var.getBottom() > view2.getPaddingTop() && hc2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            ac2Var.r1(hc2Var, z2, z2);
        } else {
            ac2Var.c2(hc2Var, z2, z2);
        }
    }

    public final void s0() {
        z77 z77Var;
        this.k0 = true;
        this.l0 = SystemClock.uptimeMillis();
        this.m0 = this.d0.e();
        this.d0.m(v0());
        fp9 fp9Var = this.a;
        hc2 hc2Var = fp9Var.E;
        wue resourcesProvider = hc2Var != null ? hc2Var.getResourcesProvider() : null;
        this.f0 = hag.e(resourcesProvider, fp9Var.D());
        this.d0.k(hag.a(resourcesProvider, fp9Var.D()));
        this.j0.b(this.d0);
        this.j0.q(true);
        n9g n9gVar = (n9g) q9g.a.get(this.c0.url);
        if (n9gVar != null) {
            n9gVar.w = this;
        }
        q9g.u(this.d0);
        boolean z = this.t0 && (z77Var = fp9Var.b) != null && z77Var.M1;
        this.t0 = false;
        if (z || l0() != this.o0) {
            pm.h3(new xw7((Object) this, z, (byte) 8));
        }
    }

    @Override // aag
    public final void setCursor(String str) {
        View view = this.b0;
        if (view == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        ej0.n(view, str);
    }

    public final void t0() {
        if (this.k0) {
            this.k0 = false;
            pm.r(this.n0);
            this.j0.q(false);
            this.j0.r();
            w9g w9gVar = this.d0;
            if (w9gVar != null) {
                q9g.r(w9gVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
