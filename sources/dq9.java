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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dq9 extends sn9 implements j5d {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public f5d a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public k5d g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final j99 k0;
    public int l0;
    public int m0;
    public String n0;
    public w5d o0;
    public iqb[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dq9(wo9 wo9Var, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(wo9Var, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.d0 = new Path();
        this.e0 = new float[8];
        this.f0 = v0.incrementAndGet();
        this.k0 = new j99(this, (byte) 15);
        this.Z = pageblockembed;
        this.b0 = z;
        this.a0 = z4d.h(pageblockembed.url);
        this.l0 = l0();
        String j = z4d.j(pageblockembed.url, this.a0, v0());
        this.n0 = j;
        if (j.equals("placeholder") || this.n0.startsWith("cache of width")) {
            hl.d3(new uo5(pageblockembed.url, v0(), wo9Var.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = z4d.a;
        w4d w4dVar = (w4d) concurrentHashMap.get(str);
        dq9 dq9Var = w4dVar == null ? null : w4dVar.w;
        if (dq9Var != null && dq9Var != this && dq9Var.l0 != this.l0) {
            p0(dq9Var.l0, "new layout, width " + Math.round(dq9Var.v0() / hl.p) + " -> " + Math.round(v0() / hl.p), dq9Var.n0, false);
        }
        w4d w4dVar2 = (w4d) concurrentHashMap.get(pageblockembed.url);
        if (w4dVar2 != null) {
            w4dVar2.w = this;
        }
        a77 a77Var = this.a.b;
        if (this.a0 == null || a77Var == null || a77Var.k == null) {
            return;
        }
        if ((a77Var.P2() && !a77Var.O3()) || (!TextUtils.isEmpty(a77Var.k.message) && !a77Var.k.invert_media)) {
            this.a0.j(0.0f, 0.0f, false);
            return;
        }
        if (!a77Var.r1) {
            TLRPC.Message message2 = a77Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || a77Var.Y2())) {
                z2 = true;
                String N3 = fc2.N3(a77Var, a77Var, z2, a77Var.k.edit_date);
                paint = xrb.T2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(hl.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(N3));
                message = a77Var.k;
                if ((message.flags & 1024) != 0 && xrb.M3 != null) {
                    String S = xd6.S(null, Math.max(1, message.views));
                    Drawable drawable = xrb.M3;
                    ceil = (int) ((((paint.getTextSize() - hl.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + hl.M(10.0f) + ceil);
                }
                this.a0.j(m0(hl.M(23.0f)), m0(u0(ceil, a77Var.O3())), false);
            }
        }
        z2 = false;
        String N32 = fc2.N3(a77Var, a77Var, z2, a77Var.k.edit_date);
        paint = xrb.T2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(N32));
        message = a77Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = xd6.S(null, Math.max(1, message.views));
            Drawable drawable2 = xrb.M3;
            ceil = (int) ((((paint.getTextSize() - hl.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + hl.M(10.0f) + ceil);
        }
        this.a0.j(m0(hl.M(23.0f)), m0(u0(ceil, a77Var.O3())), false);
    }

    public static int k0() {
        int i = qia.U0;
        return (hl.M(9.0f) + (i >= 15 ? hl.M(2.0f) : i >= 11 ? hl.M(1.0f) : 0)) - hl.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / hl.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return hl.M(4.0f) + hl.M(6.0f) + i + (hl.M(qia.U0 < 10 ? 4.0f : 6.0f) << 1) + (z ? hl.M(20.0f) : 0);
    }

    @Override // sn9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override // sn9
    public final iqb[] N() {
        return this.p0;
    }

    @Override // sn9
    public final boolean R() {
        k5d k5dVar = this.g0;
        if (k5dVar == null || !this.h0 || !k5dVar.w || (k5dVar.L & 3) == 2) {
            return false;
        }
        return k5dVar.z || k5dVar.o();
    }

    @Override // sn9
    public final void U() {
        f5d f5dVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (f5dVar == null) {
            f5dVar = z4d.h(pageblockembed.url);
            this.a0 = f5dVar;
        }
        if (f5dVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new k5d(this, hl.p);
        }
        w4d w4dVar = (w4d) z4d.a.get(pageblockembed.url);
        if (w4dVar != null) {
            ArrayList arrayList = w4dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (z4d.p(arrayList) != this) {
                k5d k5dVar = this.g0;
                f5d f5dVar2 = this.a0;
                k5dVar.r();
                k5dVar.p = f5dVar2;
                k5dVar.r = f5dVar2 != null;
                return;
            }
            dq9 dq9Var = w4dVar.y;
            w4dVar.y = this;
            if (dq9Var != null && dq9Var != this && dq9Var.h0 && dq9Var.g0 != null) {
                dq9Var.t0();
                k5d k5dVar2 = dq9Var.g0;
                f5d f5dVar3 = dq9Var.a0;
                k5dVar2.r();
                k5dVar2.p = f5dVar3;
                k5dVar2.r = f5dVar3 != null;
                View view = dq9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // sn9
    public final void W() {
        k5d k5dVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            w4d w4dVar = (w4d) z4d.a.get(this.Z.url);
            if (w4dVar != null) {
                ArrayList arrayList = w4dVar.x;
                arrayList.remove(this);
                if (w4dVar.y == this) {
                    dq9 p = z4d.p(arrayList);
                    w4dVar.y = p;
                    if (p == null || p.h0 || p.Y == null || (k5dVar = p.g0) == null || p.a0 == null) {
                        return;
                    }
                    k5dVar.r();
                    p.s0();
                    p.Y.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // sn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        fc2 fc2Var;
        if (this.g0 == null) {
            return;
        }
        int i2 = this.c0;
        wo9 wo9Var = this.a;
        fc2 fc2Var2 = wo9Var.E;
        mc2 mc2Var = null;
        if (i2 != r5d.e(fc2Var2 != null ? fc2Var2.getResourcesProvider() : null, wo9Var.D())) {
            fc2 fc2Var3 = wo9Var.E;
            trb resourcesProvider = fc2Var3 != null ? fc2Var3.getResourcesProvider() : null;
            this.c0 = r5d.e(resourcesProvider, wo9Var.D());
            this.a0.k(r5d.a(resourcesProvider, wo9Var.D()));
        }
        this.m0 = S() ? 0 : Math.max(0, Math.min(k0(), wo9Var.S - hl.M(2.0f)));
        int v02 = v0();
        float f3 = this.l0;
        if (this.r0 != 0 && (fc2Var = wo9Var.E) != null) {
            mc2Var = fc2Var.getTransitionParams();
        }
        if (mc2Var != null) {
            if (mc2Var.x0) {
                this.s0 = true;
                f2 = mc2Var.k0 + 0.0f;
                f3 += mc2Var.j0;
                f = j0() ? mc2Var.j0 : mc2Var.k0;
                if (j0()) {
                    f += this.l0 - l0();
                }
                this.u0 = f3;
                canvas.save();
                canvas.translate(-this.m0, 0.0f);
                this.d0.rewind();
                i = qia.U0;
                if (i > 2) {
                    i -= 2;
                }
                int M = hl.M(i);
                int min = Math.min(hl.M(3.0f), M);
                boolean z = this.b0;
                float f4 = (z || wo9Var.A() || (!wo9Var.D() && wo9Var.F())) ? min : M;
                float f5 = (z || (wo9Var.D() && wo9Var.F())) ? min : M;
                float[] fArr = this.e0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.t0 || !wo9Var.D()) ? min : M;
                float f7 = (this.t0 || wo9Var.D()) ? min : M;
                fArr[5] = f7;
                fArr[4] = f7;
                fArr[7] = f6;
                fArr[6] = f6;
                RectF rectF = hl.P;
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
        i = qia.U0;
        if (i > 2) {
        }
        int M2 = hl.M(i);
        int min2 = Math.min(hl.M(3.0f), M2);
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
        RectF rectF2 = hl.P;
        rectF2.set(0.0f, f2, v02, f3);
        this.d0.addRoundRect(rectF2, fArr2, Path.Direction.CW);
        canvas.clipPath(this.d0);
        canvas.translate(0.0f, f);
        if (this.g0.c(canvas, v02)) {
            view.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    @Override // sn9
    public final boolean Z(MotionEvent motionEvent) {
        if (this.g0 == null || !this.h0) {
            return false;
        }
        String str = this.Z.url;
        w4d w4dVar = z4d.m(str) ? (w4d) z4d.a.get(str) : null;
        if (w4dVar != null && w4dVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.m0, 0.0f);
        try {
            return this.g0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.m0, 0.0f);
        }
    }

    @Override // j5d
    public final void d() {
        fc2 fc2Var = this.a.E;
        if (fc2Var == null || fc2Var.fb == null) {
            return;
        }
        try {
            fc2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        fc2Var.fb.u(fc2Var, fc2Var.h1, fc2Var.i1);
    }

    @Override // j5d
    public final void i() {
        f5d f5dVar = this.a0;
        p5d d = f5dVar == null ? null : f5dVar.d();
        w5d w5dVar = d == null ? null : d.g;
        if (w5dVar != this.o0) {
            this.o0 = w5dVar;
            if (w5dVar != null) {
                ArrayList arrayList = w5dVar.a;
                this.p0 = new iqb[arrayList.size()];
                int i = 0;
                while (true) {
                    iqb[] iqbVarArr = this.p0;
                    if (i >= iqbVarArr.length) {
                        break;
                    }
                    iqbVarArr[i] = new ri9(this, (u5d) arrayList.get(i));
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
        f5d f5dVar = this.a0;
        ConcurrentHashMap concurrentHashMap = z4d.a;
        if (f5dVar != null && f5dVar.h > 0) {
            return f5dVar.k;
        }
        w4d w4dVar = z4d.m(str) ? (w4d) z4d.a.get(str) : null;
        x4d x4dVar = w4dVar != null ? (x4d) z4d.b.get(w4dVar.a()) : null;
        if (x4dVar != null) {
            synchronized (x4dVar) {
                if (!x4dVar.a.isEmpty() && ((int[]) x4dVar.a.get(0)).length > 2) {
                    if (((int[]) x4dVar.a.get(0))[2] != 0) {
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

    @Override // j5d
    public final void k() {
        j99 j99Var = this.k0;
        hl.r(j99Var);
        if (this.j0) {
            if (SystemClock.uptimeMillis() - this.i0 < 1500) {
                hl.e3(j99Var, 200L);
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
            hl.e3(j99Var, 1500L);
            return;
        }
        this.j0 = true;
        this.i0 = SystemClock.uptimeMillis();
        if (l0() != this.l0) {
            r0("on screen, loaded", true);
        }
    }

    public final int l0() {
        return z4d.c(this.Z.url, this.a0, v0());
    }

    public final float n0() {
        return this.b.top + this.u0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.m0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        String str3;
        if (g11.a) {
            long j = -1;
            long uptimeMillis = this.h0 ? SystemClock.uptimeMillis() - this.i0 : -1L;
            k5d k5dVar = this.g0;
            if (k5dVar != null && k5dVar.s != 0) {
                j = SystemClock.uptimeMillis() - k5dVar.s;
            }
            StringBuilder sb = new StringBuilder("widget height ");
            sb.append(this.Z.url.substring(10));
            sb.append(": ");
            sb.append(str);
            sb.append(", ");
            sb.append(Math.round(i / hl.p));
            sb.append(" (");
            sb.append(str2);
            sb.append(") -> ");
            sb.append(Math.round(this.l0 / hl.p));
            sb.append(" (");
            sb.append(this.n0);
            sb.append("), width ");
            sb.append(Math.round(v0() / hl.p));
            String str4 = "";
            sb.append(z ? ", animated" : "");
            sb.append(this.Y != null ? ", on screen" : ", off screen");
            sb.append(uptimeMillis >= 0 ? tn8.n(uptimeMillis, ", running ", " ms") : ", not running");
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
                str4 = tn8.n(j, ", touched ", " ms ago");
            }
            jl9.r(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.Y != null) {
            f5d f5dVar = this.a0;
            if ((f5dVar == null || f5dVar.h <= 0) && l0() != this.l0) {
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
        this.n0 = z4d.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        wo9 wo9Var = this.a;
        wo9Var.P();
        a77 a77Var = wo9Var.b;
        if (a77Var != null) {
            a77Var.M1 = true;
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
        this.n0 = z4d.j(this.Z.url, this.a0, v0());
        wo9 wo9Var = this.a;
        if (z3) {
            p0(i, str, str2, z);
            wo9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        a77 a77Var = wo9Var.b;
        if (a77Var != null) {
            a77Var.M1 = true;
        }
        fc2 fc2Var = wo9Var.E;
        zb2 zb2Var = wo9Var.F;
        View view = this.Y;
        if (view == null || fc2Var == null || zb2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !j0() && (fc2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) fc2Var.getParent();
            if (fc2Var.getBottom() > view2.getPaddingTop() && fc2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            zb2Var.r1(fc2Var, z2, z2);
        } else {
            zb2Var.h2(fc2Var, z2, z2);
        }
    }

    public final void s0() {
        a77 a77Var;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        wo9 wo9Var = this.a;
        fc2 fc2Var = wo9Var.E;
        trb resourcesProvider = fc2Var != null ? fc2Var.getResourcesProvider() : null;
        this.c0 = r5d.e(resourcesProvider, wo9Var.D());
        this.a0.k(r5d.a(resourcesProvider, wo9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        w4d w4dVar = (w4d) z4d.a.get(this.Z.url);
        if (w4dVar != null) {
            w4dVar.w = this;
        }
        z4d.u(this.a0);
        boolean z = this.q0 && (a77Var = wo9Var.b) != null && a77Var.M1;
        this.q0 = false;
        if (z || l0() != this.l0) {
            hl.d3(new x68((byte) 6, (Object) this, z));
        }
    }

    @Override // j5d
    public final void setCursor(String str) {
        View view = this.Y;
        if (view == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        lh0.k(view, str);
    }

    public final void t0() {
        if (this.h0) {
            this.h0 = false;
            hl.r(this.k0);
            this.g0.q(false);
            this.g0.r();
            f5d f5dVar = this.a0;
            if (f5dVar != null) {
                z4d.r(f5dVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
