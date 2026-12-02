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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class hr9 extends xo9 implements o6d {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public k6d a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public p6d g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final v89 k0;
    public int l0;
    public int m0;
    public String n0;
    public b7d o0;
    public qrb[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hr9(bq9 bq9Var, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(bq9Var, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.d0 = new Path();
        this.e0 = new float[8];
        this.f0 = v0.incrementAndGet();
        this.k0 = new v89(this, (byte) 19);
        this.Z = pageblockembed;
        this.b0 = z;
        this.a0 = e6d.h(pageblockembed.url);
        this.l0 = l0();
        String j = e6d.j(pageblockembed.url, this.a0, v0());
        this.n0 = j;
        if (j.equals("placeholder") || this.n0.startsWith("cache of width")) {
            gl.d3(new qp5(pageblockembed.url, v0(), bq9Var.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = e6d.a;
        b6d b6dVar = (b6d) concurrentHashMap.get(str);
        hr9 hr9Var = b6dVar == null ? null : b6dVar.w;
        if (hr9Var != null && hr9Var != this && hr9Var.l0 != this.l0) {
            p0(hr9Var.l0, "new layout, width " + Math.round(hr9Var.v0() / gl.p) + " -> " + Math.round(v0() / gl.p), hr9Var.n0, false);
        }
        b6d b6dVar2 = (b6d) concurrentHashMap.get(pageblockembed.url);
        if (b6dVar2 != null) {
            b6dVar2.w = this;
        }
        z77 z77Var = this.a.b;
        if (this.a0 == null || z77Var == null || z77Var.k == null) {
            return;
        }
        if ((z77Var.P2() && !z77Var.O3()) || (!TextUtils.isEmpty(z77Var.k.message) && !z77Var.k.invert_media)) {
            this.a0.j(0.0f, 0.0f, false);
            return;
        }
        if (!z77Var.r1) {
            TLRPC.Message message2 = z77Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || z77Var.Y2())) {
                z2 = true;
                String N3 = yc2.N3(z77Var, z77Var, z2, z77Var.k.edit_date);
                paint = etb.T2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(gl.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(N3));
                message = z77Var.k;
                if ((message.flags & 1024) != 0 && etb.M3 != null) {
                    String S = ue6.S(null, Math.max(1, message.views));
                    Drawable drawable = etb.M3;
                    ceil = (int) ((((paint.getTextSize() - gl.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + gl.M(10.0f) + ceil);
                }
                this.a0.j(m0(gl.M(23.0f)), m0(u0(ceil, z77Var.O3())), false);
            }
        }
        z2 = false;
        String N32 = yc2.N3(z77Var, z77Var, z2, z77Var.k.edit_date);
        paint = etb.T2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(N32));
        message = z77Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = ue6.S(null, Math.max(1, message.views));
            Drawable drawable2 = etb.M3;
            ceil = (int) ((((paint.getTextSize() - gl.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + gl.M(10.0f) + ceil);
        }
        this.a0.j(m0(gl.M(23.0f)), m0(u0(ceil, z77Var.O3())), false);
    }

    public static int k0() {
        int i = wja.U0;
        return (gl.M(9.0f) + (i >= 15 ? gl.M(2.0f) : i >= 11 ? gl.M(1.0f) : 0)) - gl.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / gl.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return gl.M(4.0f) + gl.M(6.0f) + i + (gl.M(wja.U0 < 10 ? 4.0f : 6.0f) << 1) + (z ? gl.M(20.0f) : 0);
    }

    @Override // xo9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override // xo9
    public final qrb[] M() {
        return this.p0;
    }

    @Override // xo9
    public final boolean R() {
        p6d p6dVar = this.g0;
        if (p6dVar == null || !this.h0 || !p6dVar.w || (p6dVar.L & 3) == 2) {
            return false;
        }
        return p6dVar.z || p6dVar.o();
    }

    @Override // xo9
    public final void U() {
        k6d k6dVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (k6dVar == null) {
            k6dVar = e6d.h(pageblockembed.url);
            this.a0 = k6dVar;
        }
        if (k6dVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new p6d(this, gl.p);
        }
        b6d b6dVar = (b6d) e6d.a.get(pageblockembed.url);
        if (b6dVar != null) {
            ArrayList arrayList = b6dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (e6d.p(arrayList) != this) {
                p6d p6dVar = this.g0;
                k6d k6dVar2 = this.a0;
                p6dVar.r();
                p6dVar.p = k6dVar2;
                p6dVar.r = k6dVar2 != null;
                return;
            }
            hr9 hr9Var = b6dVar.y;
            b6dVar.y = this;
            if (hr9Var != null && hr9Var != this && hr9Var.h0 && hr9Var.g0 != null) {
                hr9Var.t0();
                p6d p6dVar2 = hr9Var.g0;
                k6d k6dVar3 = hr9Var.a0;
                p6dVar2.r();
                p6dVar2.p = k6dVar3;
                p6dVar2.r = k6dVar3 != null;
                View view = hr9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // xo9
    public final void W() {
        p6d p6dVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            b6d b6dVar = (b6d) e6d.a.get(this.Z.url);
            if (b6dVar != null) {
                ArrayList arrayList = b6dVar.x;
                arrayList.remove(this);
                if (b6dVar.y == this) {
                    hr9 p = e6d.p(arrayList);
                    b6dVar.y = p;
                    if (p == null || p.h0 || p.Y == null || (p6dVar = p.g0) == null || p.a0 == null) {
                        return;
                    }
                    p6dVar.r();
                    p.s0();
                    p.Y.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // xo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        yc2 yc2Var;
        if (this.g0 == null) {
            return;
        }
        int i2 = this.c0;
        bq9 bq9Var = this.a;
        yc2 yc2Var2 = bq9Var.E;
        fd2 fd2Var = null;
        if (i2 != w6d.e(yc2Var2 != null ? yc2Var2.getResourcesProvider() : null, bq9Var.D())) {
            yc2 yc2Var3 = bq9Var.E;
            atb resourcesProvider = yc2Var3 != null ? yc2Var3.getResourcesProvider() : null;
            this.c0 = w6d.e(resourcesProvider, bq9Var.D());
            this.a0.k(w6d.a(resourcesProvider, bq9Var.D()));
        }
        this.m0 = S() ? 0 : Math.max(0, Math.min(k0(), bq9Var.S - gl.M(2.0f)));
        int v02 = v0();
        float f3 = this.l0;
        if (this.r0 != 0 && (yc2Var = bq9Var.E) != null) {
            fd2Var = yc2Var.getTransitionParams();
        }
        if (fd2Var != null) {
            if (fd2Var.x0) {
                this.s0 = true;
                f2 = fd2Var.k0 + 0.0f;
                f3 += fd2Var.j0;
                f = j0() ? fd2Var.j0 : fd2Var.k0;
                if (j0()) {
                    f += this.l0 - l0();
                }
                this.u0 = f3;
                canvas.save();
                canvas.translate(-this.m0, 0.0f);
                this.d0.rewind();
                i = wja.U0;
                if (i > 2) {
                    i -= 2;
                }
                int M = gl.M(i);
                int min = Math.min(gl.M(3.0f), M);
                boolean z = this.b0;
                float f4 = (z || bq9Var.A() || (!bq9Var.D() && bq9Var.F())) ? min : M;
                float f5 = (z || (bq9Var.D() && bq9Var.F())) ? min : M;
                float[] fArr = this.e0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.t0 || !bq9Var.D()) ? min : M;
                float f7 = (this.t0 || bq9Var.D()) ? min : M;
                fArr[5] = f7;
                fArr[4] = f7;
                fArr[7] = f6;
                fArr[6] = f6;
                RectF rectF = gl.P;
                rectF.set(0.0f, f2, v02, f3);
                this.d0.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.clipPath(this.d0);
                canvas.translate(0.0f, f);
                if (this.g0.c(canvas, v02) && (view = this.Y) != null) {
                    view.postInvalidateOnAnimation();
                }
                canvas.restore();
            }
            if (this.s0 || SystemClock.uptimeMillis() - this.r0 > 250) {
                this.r0 = 0L;
                this.s0 = false;
            }
        }
        f = 0.0f;
        f2 = 0.0f;
        if (j0()) {
        }
        this.u0 = f3;
        canvas.save();
        canvas.translate(-this.m0, 0.0f);
        this.d0.rewind();
        i = wja.U0;
        if (i > 2) {
        }
        int M2 = gl.M(i);
        int min2 = Math.min(gl.M(3.0f), M2);
        boolean z2 = this.b0;
        if (z2) {
        }
        if (z2) {
        }
        float[] fArr2 = this.e0;
        fArr2[1] = f4;
        fArr2[0] = f4;
        fArr2[3] = f5;
        fArr2[2] = f5;
        if (this.t0) {
        }
        if (this.t0) {
        }
        fArr2[5] = f7;
        fArr2[4] = f7;
        fArr2[7] = f6;
        fArr2[6] = f6;
        RectF rectF2 = gl.P;
        rectF2.set(0.0f, f2, v02, f3);
        this.d0.addRoundRect(rectF2, fArr2, Path.Direction.CW);
        canvas.clipPath(this.d0);
        canvas.translate(0.0f, f);
        if (this.g0.c(canvas, v02)) {
            view.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    @Override // xo9
    public final boolean Z(MotionEvent motionEvent) {
        if (this.g0 == null || !this.h0) {
            return false;
        }
        String str = this.Z.url;
        b6d b6dVar = e6d.m(str) ? (b6d) e6d.a.get(str) : null;
        if (b6dVar != null && b6dVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.m0, 0.0f);
        try {
            return this.g0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.m0, 0.0f);
        }
    }

    @Override // o6d
    public final void d() {
        yc2 yc2Var = this.a.E;
        if (yc2Var == null || yc2Var.fb == null) {
            return;
        }
        try {
            yc2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        yc2Var.fb.u(yc2Var, yc2Var.h1, yc2Var.i1);
    }

    @Override // o6d
    public final void i() {
        k6d k6dVar = this.a0;
        u6d d = k6dVar == null ? null : k6dVar.d();
        b7d b7dVar = d == null ? null : d.g;
        if (b7dVar != this.o0) {
            this.o0 = b7dVar;
            if (b7dVar != null) {
                ArrayList arrayList = b7dVar.a;
                this.p0 = new qrb[arrayList.size()];
                int i = 0;
                while (true) {
                    qrb[] qrbVarArr = this.p0;
                    if (i >= qrbVarArr.length) {
                        break;
                    }
                    qrbVarArr[i] = new vj9(this, (z6d) arrayList.get(i));
                    i++;
                }
            } else {
                this.p0 = null;
            }
            this.a.P();
        }
        View view = this.Y;
        if (view != null) {
            view.invalidate();
        }
    }

    public final boolean j0() {
        boolean z;
        String str = this.Z.url;
        k6d k6dVar = this.a0;
        ConcurrentHashMap concurrentHashMap = e6d.a;
        if (k6dVar != null && k6dVar.h > 0) {
            return k6dVar.k;
        }
        b6d b6dVar = e6d.m(str) ? (b6d) e6d.a.get(str) : null;
        c6d c6dVar = b6dVar != null ? (c6d) e6d.b.get(b6dVar.a()) : null;
        if (c6dVar != null) {
            synchronized (c6dVar) {
                if (!c6dVar.a.isEmpty() && ((int[]) c6dVar.a.get(0)).length > 2) {
                    if (((int[]) c6dVar.a.get(0))[2] != 0) {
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

    @Override // o6d
    public final void k() {
        v89 v89Var = this.k0;
        gl.r(v89Var);
        if (this.j0) {
            if (SystemClock.uptimeMillis() - this.i0 < 1500) {
                gl.e3(v89Var, 200L);
                return;
            } else {
                if (l0() != this.l0) {
                    r0("on screen", true);
                    return;
                }
                return;
            }
        }
        if (!this.a0.e()) {
            gl.e3(v89Var, 1500L);
            return;
        }
        this.j0 = true;
        this.i0 = SystemClock.uptimeMillis();
        if (l0() != this.l0) {
            r0("on screen, loaded", true);
        }
    }

    public final int l0() {
        return e6d.c(this.Z.url, this.a0, v0());
    }

    public final float n0() {
        return this.b.top + this.u0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.m0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        String str3;
        if (r11.a) {
            long j = -1;
            long uptimeMillis = this.h0 ? SystemClock.uptimeMillis() - this.i0 : -1L;
            p6d p6dVar = this.g0;
            if (p6dVar != null && p6dVar.s != 0) {
                j = SystemClock.uptimeMillis() - p6dVar.s;
            }
            StringBuilder sb = new StringBuilder("widget height ");
            sb.append(this.Z.url.substring(10));
            sb.append(": ");
            sb.append(str);
            sb.append(", ");
            sb.append(Math.round(i / gl.p));
            sb.append(" (");
            sb.append(str2);
            sb.append(") -> ");
            sb.append(Math.round(this.l0 / gl.p));
            sb.append(" (");
            sb.append(this.n0);
            sb.append("), width ");
            sb.append(Math.round(v0() / gl.p));
            String str4 = "";
            sb.append(z ? ", animated" : "");
            sb.append(this.Y != null ? ", on screen" : ", off screen");
            sb.append(uptimeMillis >= 0 ? zo8.n(uptimeMillis, ", running ", " ms") : ", not running");
            if (this.a0 != null) {
                StringBuilder sb2 = new StringBuilder(", session ");
                sb2.append(this.a0.p);
                sb2.append(this.a0.f != null ? " (snapshot)" : "");
                z zVar = this.a0.e;
                sb2.append((zVar == null || !zVar.I) ? ", scripts held" : "");
                str3 = sb2.toString();
            } else {
                str3 = ", no widget yet";
            }
            sb.append(str3);
            if (j >= 0 && j < 5000) {
                str4 = zo8.n(j, ", touched ", " ms ago");
            }
            nm9.r(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.Y != null) {
            k6d k6dVar = this.a0;
            if ((k6dVar == null || k6dVar.h <= 0) && l0() != this.l0) {
                r0("on screen: ".concat(str), false);
                return;
            }
            return;
        }
        int l0 = l0();
        int i = this.l0;
        if (l0 == i) {
            return;
        }
        String str2 = this.n0;
        this.l0 = l0;
        this.n0 = e6d.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        bq9 bq9Var = this.a;
        bq9Var.P();
        z77 z77Var = bq9Var.b;
        if (z77Var != null) {
            z77Var.M1 = true;
        }
        this.q0 = true;
    }

    public final void r0(String str, boolean z) {
        int l0 = l0();
        int i = this.l0;
        boolean z2 = false;
        boolean z3 = l0 != i;
        String str2 = this.n0;
        this.l0 = l0;
        this.n0 = e6d.j(this.Z.url, this.a0, v0());
        bq9 bq9Var = this.a;
        if (z3) {
            p0(i, str, str2, z);
            bq9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        z77 z77Var = bq9Var.b;
        if (z77Var != null) {
            z77Var.M1 = true;
        }
        yc2 yc2Var = bq9Var.E;
        sc2 sc2Var = bq9Var.F;
        View view = this.Y;
        if (view == null || yc2Var == null || sc2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !j0() && (yc2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) yc2Var.getParent();
            if (yc2Var.getBottom() > view2.getPaddingTop() && yc2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            sc2Var.u1(yc2Var, z2, z2);
        } else {
            sc2Var.l2(yc2Var, z2, z2);
        }
    }

    public final void s0() {
        z77 z77Var;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        bq9 bq9Var = this.a;
        yc2 yc2Var = bq9Var.E;
        atb resourcesProvider = yc2Var != null ? yc2Var.getResourcesProvider() : null;
        this.c0 = w6d.e(resourcesProvider, bq9Var.D());
        this.a0.k(w6d.a(resourcesProvider, bq9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        b6d b6dVar = (b6d) e6d.a.get(this.Z.url);
        if (b6dVar != null) {
            b6dVar.w = this;
        }
        e6d.u(this.a0);
        boolean z = this.q0 && (z77Var = bq9Var.b) != null && z77Var.M1;
        this.q0 = false;
        if (z || l0() != this.l0) {
            gl.d3(new b88((byte) 6, (Object) this, z));
        }
    }

    @Override // o6d
    public final void setCursor(String str) {
        View view = this.Y;
        if (view == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        vh0.l(view, str);
    }

    public final void t0() {
        if (this.h0) {
            this.h0 = false;
            gl.r(this.k0);
            this.g0.q(false);
            this.g0.r();
            k6d k6dVar = this.a0;
            if (k6dVar != null) {
                e6d.r(k6dVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
