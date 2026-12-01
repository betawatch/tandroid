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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gr9 extends vo9 implements n6d {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public j6d a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public o6d g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final ba9 k0;
    public int l0;
    public int m0;
    public String n0;
    public a7d o0;
    public orb[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gr9(zp9 zp9Var, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(zp9Var, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.d0 = new Path();
        this.e0 = new float[8];
        this.f0 = v0.incrementAndGet();
        this.k0 = new ba9(this, (byte) 17);
        this.Z = pageblockembed;
        this.b0 = z;
        this.a0 = d6d.h(pageblockembed.url);
        this.l0 = l0();
        String j = d6d.j(pageblockembed.url, this.a0, v0());
        this.n0 = j;
        if (j.equals("placeholder") || this.n0.startsWith("cache of width")) {
            gl.d3(new rp5(pageblockembed.url, v0(), zp9Var.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = d6d.a;
        z5d z5dVar = (z5d) concurrentHashMap.get(str);
        gr9 gr9Var = z5dVar == null ? null : z5dVar.w;
        if (gr9Var != null && gr9Var != this && gr9Var.l0 != this.l0) {
            p0(gr9Var.l0, "new layout, width " + Math.round(gr9Var.v0() / gl.p) + " -> " + Math.round(v0() / gl.p), gr9Var.n0, false);
        }
        z5d z5dVar2 = (z5d) concurrentHashMap.get(pageblockembed.url);
        if (z5dVar2 != null) {
            z5dVar2.w = this;
        }
        a87 a87Var = this.a.b;
        if (this.a0 == null || a87Var == null || a87Var.k == null) {
            return;
        }
        if ((a87Var.P2() && !a87Var.O3()) || (!TextUtils.isEmpty(a87Var.k.message) && !a87Var.k.invert_media)) {
            this.a0.j(0.0f, 0.0f, false);
            return;
        }
        if (!a87Var.r1) {
            TLRPC.Message message2 = a87Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || a87Var.Y2())) {
                z2 = true;
                String N3 = yc2.N3(a87Var, a87Var, z2, a87Var.k.edit_date);
                paint = ctb.T2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(gl.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(N3));
                message = a87Var.k;
                if ((message.flags & 1024) != 0 && ctb.M3 != null) {
                    String S = ve6.S(null, Math.max(1, message.views));
                    Drawable drawable = ctb.M3;
                    ceil = (int) ((((paint.getTextSize() - gl.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + gl.M(10.0f) + ceil);
                }
                this.a0.j(m0(gl.M(23.0f)), m0(u0(ceil, a87Var.O3())), false);
            }
        }
        z2 = false;
        String N32 = yc2.N3(a87Var, a87Var, z2, a87Var.k.edit_date);
        paint = ctb.T2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(N32));
        message = a87Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = ve6.S(null, Math.max(1, message.views));
            Drawable drawable2 = ctb.M3;
            ceil = (int) ((((paint.getTextSize() - gl.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + gl.M(10.0f) + ceil);
        }
        this.a0.j(m0(gl.M(23.0f)), m0(u0(ceil, a87Var.O3())), false);
    }

    public static int k0() {
        int i = vja.U0;
        return (gl.M(9.0f) + (i >= 15 ? gl.M(2.0f) : i >= 11 ? gl.M(1.0f) : 0)) - gl.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / gl.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return gl.M(4.0f) + gl.M(6.0f) + i + (gl.M(vja.U0 < 10 ? 4.0f : 6.0f) << 1) + (z ? gl.M(20.0f) : 0);
    }

    @Override // vo9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override // vo9
    public final orb[] M() {
        return this.p0;
    }

    @Override // vo9
    public final boolean R() {
        o6d o6dVar = this.g0;
        if (o6dVar == null || !this.h0 || !o6dVar.w || (o6dVar.L & 3) == 2) {
            return false;
        }
        return o6dVar.z || o6dVar.o();
    }

    @Override // vo9
    public final void U() {
        j6d j6dVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (j6dVar == null) {
            j6dVar = d6d.h(pageblockembed.url);
            this.a0 = j6dVar;
        }
        if (j6dVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new o6d(this, gl.p);
        }
        z5d z5dVar = (z5d) d6d.a.get(pageblockembed.url);
        if (z5dVar != null) {
            ArrayList arrayList = z5dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (d6d.p(arrayList) != this) {
                o6d o6dVar = this.g0;
                j6d j6dVar2 = this.a0;
                o6dVar.r();
                o6dVar.p = j6dVar2;
                o6dVar.r = j6dVar2 != null;
                return;
            }
            gr9 gr9Var = z5dVar.y;
            z5dVar.y = this;
            if (gr9Var != null && gr9Var != this && gr9Var.h0 && gr9Var.g0 != null) {
                gr9Var.t0();
                o6d o6dVar2 = gr9Var.g0;
                j6d j6dVar3 = gr9Var.a0;
                o6dVar2.r();
                o6dVar2.p = j6dVar3;
                o6dVar2.r = j6dVar3 != null;
                View view = gr9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // vo9
    public final void W() {
        o6d o6dVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            z5d z5dVar = (z5d) d6d.a.get(this.Z.url);
            if (z5dVar != null) {
                ArrayList arrayList = z5dVar.x;
                arrayList.remove(this);
                if (z5dVar.y == this) {
                    gr9 p = d6d.p(arrayList);
                    z5dVar.y = p;
                    if (p == null || p.h0 || p.Y == null || (o6dVar = p.g0) == null || p.a0 == null) {
                        return;
                    }
                    o6dVar.r();
                    p.s0();
                    p.Y.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // vo9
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
        zp9 zp9Var = this.a;
        yc2 yc2Var2 = zp9Var.E;
        fd2 fd2Var = null;
        if (i2 != v6d.e(yc2Var2 != null ? yc2Var2.getResourcesProvider() : null, zp9Var.D())) {
            yc2 yc2Var3 = zp9Var.E;
            ysb resourcesProvider = yc2Var3 != null ? yc2Var3.getResourcesProvider() : null;
            this.c0 = v6d.e(resourcesProvider, zp9Var.D());
            this.a0.k(v6d.a(resourcesProvider, zp9Var.D()));
        }
        this.m0 = S() ? 0 : Math.max(0, Math.min(k0(), zp9Var.S - gl.M(2.0f)));
        int v02 = v0();
        float f3 = this.l0;
        if (this.r0 != 0 && (yc2Var = zp9Var.E) != null) {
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
                i = vja.U0;
                if (i > 2) {
                    i -= 2;
                }
                int M = gl.M(i);
                int min = Math.min(gl.M(3.0f), M);
                boolean z = this.b0;
                float f4 = (z || zp9Var.A() || (!zp9Var.D() && zp9Var.F())) ? min : M;
                float f5 = (z || (zp9Var.D() && zp9Var.F())) ? min : M;
                float[] fArr = this.e0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.t0 || !zp9Var.D()) ? min : M;
                float f7 = (this.t0 || zp9Var.D()) ? min : M;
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
        i = vja.U0;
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

    @Override // vo9
    public final boolean Z(MotionEvent motionEvent) {
        if (this.g0 == null || !this.h0) {
            return false;
        }
        String str = this.Z.url;
        z5d z5dVar = d6d.m(str) ? (z5d) d6d.a.get(str) : null;
        if (z5dVar != null && z5dVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.m0, 0.0f);
        try {
            return this.g0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.m0, 0.0f);
        }
    }

    @Override // n6d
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

    @Override // n6d
    public final void i() {
        j6d j6dVar = this.a0;
        t6d d = j6dVar == null ? null : j6dVar.d();
        a7d a7dVar = d == null ? null : d.g;
        if (a7dVar != this.o0) {
            this.o0 = a7dVar;
            if (a7dVar != null) {
                ArrayList arrayList = a7dVar.a;
                this.p0 = new orb[arrayList.size()];
                int i = 0;
                while (true) {
                    orb[] orbVarArr = this.p0;
                    if (i >= orbVarArr.length) {
                        break;
                    }
                    orbVarArr[i] = new uj9(this, (y6d) arrayList.get(i));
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
        j6d j6dVar = this.a0;
        ConcurrentHashMap concurrentHashMap = d6d.a;
        if (j6dVar != null && j6dVar.h > 0) {
            return j6dVar.k;
        }
        z5d z5dVar = d6d.m(str) ? (z5d) d6d.a.get(str) : null;
        a6d a6dVar = z5dVar != null ? (a6d) d6d.b.get(z5dVar.a()) : null;
        if (a6dVar != null) {
            synchronized (a6dVar) {
                if (!a6dVar.a.isEmpty() && ((int[]) a6dVar.a.get(0)).length > 2) {
                    if (((int[]) a6dVar.a.get(0))[2] != 0) {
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

    @Override // n6d
    public final void k() {
        ba9 ba9Var = this.k0;
        gl.r(ba9Var);
        if (this.j0) {
            if (SystemClock.uptimeMillis() - this.i0 < 1500) {
                gl.e3(ba9Var, 200L);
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
            gl.e3(ba9Var, 1500L);
            return;
        }
        this.j0 = true;
        this.i0 = SystemClock.uptimeMillis();
        if (l0() != this.l0) {
            r0("on screen, loaded", true);
        }
    }

    public final int l0() {
        return d6d.c(this.Z.url, this.a0, v0());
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
            o6d o6dVar = this.g0;
            if (o6dVar != null && o6dVar.s != 0) {
                j = SystemClock.uptimeMillis() - o6dVar.s;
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
            sb.append(uptimeMillis >= 0 ? yo8.n(uptimeMillis, ", running ", " ms") : ", not running");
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
                str4 = yo8.n(j, ", touched ", " ms ago");
            }
            mm9.r(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.Y != null) {
            j6d j6dVar = this.a0;
            if ((j6dVar == null || j6dVar.h <= 0) && l0() != this.l0) {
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
        this.n0 = d6d.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        zp9 zp9Var = this.a;
        zp9Var.P();
        a87 a87Var = zp9Var.b;
        if (a87Var != null) {
            a87Var.M1 = true;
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
        this.n0 = d6d.j(this.Z.url, this.a0, v0());
        zp9 zp9Var = this.a;
        if (z3) {
            p0(i, str, str2, z);
            zp9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        a87 a87Var = zp9Var.b;
        if (a87Var != null) {
            a87Var.M1 = true;
        }
        yc2 yc2Var = zp9Var.E;
        sc2 sc2Var = zp9Var.F;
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
        a87 a87Var;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        zp9 zp9Var = this.a;
        yc2 yc2Var = zp9Var.E;
        ysb resourcesProvider = yc2Var != null ? yc2Var.getResourcesProvider() : null;
        this.c0 = v6d.e(resourcesProvider, zp9Var.D());
        this.a0.k(v6d.a(resourcesProvider, zp9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        z5d z5dVar = (z5d) d6d.a.get(this.Z.url);
        if (z5dVar != null) {
            z5dVar.w = this;
        }
        d6d.u(this.a0);
        boolean z = this.q0 && (a87Var = zp9Var.b) != null && a87Var.M1;
        this.q0 = false;
        if (z || l0() != this.l0) {
            gl.d3(new a88((byte) 6, (Object) this, z));
        }
    }

    @Override // n6d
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
            j6d j6dVar = this.a0;
            if (j6dVar != null) {
                d6d.r(j6dVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
