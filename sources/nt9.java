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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nt9 extends cr9 implements j9d {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public f9d a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public k9d g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final u79 k0;
    public int l0;
    public int m0;
    public String n0;
    public v9d o0;
    public dub[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nt9(gs9 gs9Var, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(gs9Var, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.d0 = new Path();
        this.e0 = new float[8];
        this.f0 = v0.incrementAndGet();
        this.k0 = new u79(this, (byte) 23);
        this.Z = pageblockembed;
        this.b0 = z;
        this.a0 = z8d.h(pageblockembed.url);
        this.l0 = l0();
        String j = z8d.j(pageblockembed.url, this.a0, v0());
        this.n0 = j;
        if (j.equals("placeholder") || this.n0.startsWith("cache of width")) {
            ul.e3(new ar5(pageblockembed.url, v0(), gs9Var.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = z8d.a;
        w8d w8dVar = (w8d) concurrentHashMap.get(str);
        nt9 nt9Var = w8dVar == null ? null : w8dVar.w;
        if (nt9Var != null && nt9Var != this && nt9Var.l0 != this.l0) {
            p0(nt9Var.l0, "new layout, width " + Math.round(nt9Var.v0() / ul.p) + " -> " + Math.round(v0() / ul.p), nt9Var.n0, false);
        }
        w8d w8dVar2 = (w8d) concurrentHashMap.get(pageblockembed.url);
        if (w8dVar2 != null) {
            w8dVar2.w = this;
        }
        k97 k97Var = this.a.b;
        if (this.a0 == null || k97Var == null || k97Var.k == null) {
            return;
        }
        if ((k97Var.Q2() && !k97Var.P3()) || (!TextUtils.isEmpty(k97Var.k.message) && !k97Var.k.invert_media)) {
            this.a0.j(0.0f, 0.0f, false);
            return;
        }
        if (!k97Var.r1) {
            TLRPC.Message message2 = k97Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || k97Var.Z2())) {
                z2 = true;
                String L3 = qd2.L3(k97Var, k97Var, z2, k97Var.k.edit_date);
                paint = svb.T2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(ul.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(L3));
                message = k97Var.k;
                if ((message.flags & 1024) != 0 && svb.M3 != null) {
                    String S = fg6.S(null, Math.max(1, message.views));
                    Drawable drawable = svb.M3;
                    ceil = (int) ((((paint.getTextSize() - ul.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + ul.M(10.0f) + ceil);
                }
                this.a0.j(m0(ul.M(23.0f)), m0(u0(ceil, k97Var.P3())), false);
            }
        }
        z2 = false;
        String L32 = qd2.L3(k97Var, k97Var, z2, k97Var.k.edit_date);
        paint = svb.T2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(L32));
        message = k97Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = fg6.S(null, Math.max(1, message.views));
            Drawable drawable2 = svb.M3;
            ceil = (int) ((((paint.getTextSize() - ul.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + ul.M(10.0f) + ceil);
        }
        this.a0.j(m0(ul.M(23.0f)), m0(u0(ceil, k97Var.P3())), false);
    }

    public static int k0() {
        int i = fma.T0;
        return (ul.M(9.0f) + (i >= 15 ? ul.M(2.0f) : i >= 11 ? ul.M(1.0f) : 0)) - ul.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / ul.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return ul.M(4.0f) + ul.M(6.0f) + i + (ul.M(fma.T0 < 10 ? 4.0f : 6.0f) << 1) + (z ? ul.M(20.0f) : 0);
    }

    @Override // cr9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override // cr9
    public final dub[] M() {
        return this.p0;
    }

    @Override // cr9
    public final boolean R() {
        k9d k9dVar = this.g0;
        if (k9dVar == null || !this.h0 || !k9dVar.w || (k9dVar.L & 3) == 2) {
            return false;
        }
        return k9dVar.z || k9dVar.o();
    }

    @Override // cr9
    public final void U() {
        f9d f9dVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (f9dVar == null) {
            f9dVar = z8d.h(pageblockembed.url);
            this.a0 = f9dVar;
        }
        if (f9dVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new k9d(this, ul.p);
        }
        w8d w8dVar = (w8d) z8d.a.get(pageblockembed.url);
        if (w8dVar != null) {
            ArrayList arrayList = w8dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (z8d.p(arrayList) != this) {
                k9d k9dVar = this.g0;
                f9d f9dVar2 = this.a0;
                k9dVar.r();
                k9dVar.p = f9dVar2;
                k9dVar.r = f9dVar2 != null;
                return;
            }
            nt9 nt9Var = w8dVar.y;
            w8dVar.y = this;
            if (nt9Var != null && nt9Var != this && nt9Var.h0 && nt9Var.g0 != null) {
                nt9Var.t0();
                k9d k9dVar2 = nt9Var.g0;
                f9d f9dVar3 = nt9Var.a0;
                k9dVar2.r();
                k9dVar2.p = f9dVar3;
                k9dVar2.r = f9dVar3 != null;
                View view = nt9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // cr9
    public final void W() {
        k9d k9dVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            w8d w8dVar = (w8d) z8d.a.get(this.Z.url);
            if (w8dVar != null) {
                ArrayList arrayList = w8dVar.x;
                arrayList.remove(this);
                if (w8dVar.y == this) {
                    nt9 p = z8d.p(arrayList);
                    w8dVar.y = p;
                    if (p == null || p.h0 || p.Y == null || (k9dVar = p.g0) == null || p.a0 == null) {
                        return;
                    }
                    k9dVar.r();
                    p.s0();
                    p.Y.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // cr9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        qd2 qd2Var;
        if (this.g0 == null) {
            return;
        }
        int i2 = this.c0;
        gs9 gs9Var = this.a;
        qd2 qd2Var2 = gs9Var.E;
        xd2 xd2Var = null;
        if (i2 != q9d.e(qd2Var2 != null ? qd2Var2.getResourcesProvider() : null, gs9Var.D())) {
            qd2 qd2Var3 = gs9Var.E;
            nvb resourcesProvider = qd2Var3 != null ? qd2Var3.getResourcesProvider() : null;
            this.c0 = q9d.e(resourcesProvider, gs9Var.D());
            this.a0.k(q9d.a(resourcesProvider, gs9Var.D()));
        }
        this.m0 = S() ? 0 : Math.max(0, Math.min(k0(), gs9Var.S - ul.M(2.0f)));
        int v02 = v0();
        float f3 = this.l0;
        if (this.r0 != 0 && (qd2Var = gs9Var.E) != null) {
            xd2Var = qd2Var.getTransitionParams();
        }
        if (xd2Var != null) {
            if (xd2Var.x0) {
                this.s0 = true;
                f2 = xd2Var.k0 + 0.0f;
                f3 += xd2Var.j0;
                f = j0() ? xd2Var.j0 : xd2Var.k0;
                if (j0()) {
                    f += this.l0 - l0();
                }
                this.u0 = f3;
                canvas.save();
                canvas.translate(-this.m0, 0.0f);
                this.d0.rewind();
                i = fma.T0;
                if (i > 2) {
                    i -= 2;
                }
                int M = ul.M(i);
                int min = Math.min(ul.M(3.0f), M);
                boolean z = this.b0;
                float f4 = (z || gs9Var.A() || (!gs9Var.D() && gs9Var.F())) ? min : M;
                float f5 = (z || (gs9Var.D() && gs9Var.F())) ? min : M;
                float[] fArr = this.e0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.t0 || !gs9Var.D()) ? min : M;
                float f7 = (this.t0 || gs9Var.D()) ? min : M;
                fArr[5] = f7;
                fArr[4] = f7;
                fArr[7] = f6;
                fArr[6] = f6;
                RectF rectF = ul.P;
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
        i = fma.T0;
        if (i > 2) {
        }
        int M2 = ul.M(i);
        int min2 = Math.min(ul.M(3.0f), M2);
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
        RectF rectF2 = ul.P;
        rectF2.set(0.0f, f2, v02, f3);
        this.d0.addRoundRect(rectF2, fArr2, Path.Direction.CW);
        canvas.clipPath(this.d0);
        canvas.translate(0.0f, f);
        if (this.g0.c(canvas, v02)) {
            view.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    @Override // cr9
    public final boolean Z(MotionEvent motionEvent) {
        if (this.g0 == null || !this.h0) {
            return false;
        }
        String str = this.Z.url;
        w8d w8dVar = z8d.m(str) ? (w8d) z8d.a.get(str) : null;
        if (w8dVar != null && w8dVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.m0, 0.0f);
        try {
            return this.g0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.m0, 0.0f);
        }
    }

    @Override // j9d
    public final void d() {
        qd2 qd2Var = this.a.E;
        if (qd2Var == null || qd2Var.hb == null) {
            return;
        }
        try {
            qd2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        qd2Var.hb.u(qd2Var, qd2Var.g1, qd2Var.h1);
    }

    @Override // j9d
    public final void i() {
        f9d f9dVar = this.a0;
        o9d d = f9dVar == null ? null : f9dVar.d();
        v9d v9dVar = d == null ? null : d.g;
        if (v9dVar != this.o0) {
            this.o0 = v9dVar;
            if (v9dVar != null) {
                ArrayList arrayList = v9dVar.a;
                this.p0 = new dub[arrayList.size()];
                int i = 0;
                while (true) {
                    dub[] dubVarArr = this.p0;
                    if (i >= dubVarArr.length) {
                        break;
                    }
                    dubVarArr[i] = new cm9(this, (t9d) arrayList.get(i));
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

    @Override // j9d
    public final void j() {
        u79 u79Var = this.k0;
        ul.r(u79Var);
        if (this.j0) {
            if (SystemClock.uptimeMillis() - this.i0 < 1500) {
                ul.f3(u79Var, 200L);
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
            ul.f3(u79Var, 1500L);
            return;
        }
        this.j0 = true;
        this.i0 = SystemClock.uptimeMillis();
        if (l0() != this.l0) {
            r0("on screen, loaded", true);
        }
    }

    public final boolean j0() {
        boolean z;
        String str = this.Z.url;
        f9d f9dVar = this.a0;
        ConcurrentHashMap concurrentHashMap = z8d.a;
        if (f9dVar != null && f9dVar.h > 0) {
            return f9dVar.k;
        }
        w8d w8dVar = z8d.m(str) ? (w8d) z8d.a.get(str) : null;
        x8d x8dVar = w8dVar != null ? (x8d) z8d.b.get(w8dVar.a()) : null;
        if (x8dVar != null) {
            synchronized (x8dVar) {
                if (!x8dVar.a.isEmpty() && ((int[]) x8dVar.a.get(0)).length > 2) {
                    if (((int[]) x8dVar.a.get(0))[2] != 0) {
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

    public final int l0() {
        return z8d.c(this.Z.url, this.a0, v0());
    }

    public final float n0() {
        return this.b.top + this.u0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.m0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        String str3;
        if (j21.a) {
            long j = -1;
            long uptimeMillis = this.h0 ? SystemClock.uptimeMillis() - this.i0 : -1L;
            k9d k9dVar = this.g0;
            if (k9dVar != null && k9dVar.s != 0) {
                j = SystemClock.uptimeMillis() - k9dVar.s;
            }
            StringBuilder sb = new StringBuilder("widget height ");
            sb.append(this.Z.url.substring(10));
            sb.append(": ");
            sb.append(str);
            sb.append(", ");
            sb.append(Math.round(i / ul.p));
            sb.append(" (");
            sb.append(str2);
            sb.append(") -> ");
            sb.append(Math.round(this.l0 / ul.p));
            sb.append(" (");
            sb.append(this.n0);
            sb.append("), width ");
            sb.append(Math.round(v0() / ul.p));
            String str4 = "";
            sb.append(z ? ", animated" : "");
            sb.append(this.Y != null ? ", on screen" : ", off screen");
            sb.append(uptimeMillis >= 0 ? er8.n(uptimeMillis, ", running ", " ms") : ", not running");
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
                str4 = er8.n(j, ", touched ", " ms ago");
            }
            to9.s(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.Y != null) {
            f9d f9dVar = this.a0;
            if ((f9dVar == null || f9dVar.h <= 0) && l0() != this.l0) {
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
        this.n0 = z8d.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        gs9 gs9Var = this.a;
        gs9Var.P();
        k97 k97Var = gs9Var.b;
        if (k97Var != null) {
            k97Var.M1 = true;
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
        this.n0 = z8d.j(this.Z.url, this.a0, v0());
        gs9 gs9Var = this.a;
        if (z3) {
            p0(i, str, str2, z);
            gs9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        k97 k97Var = gs9Var.b;
        if (k97Var != null) {
            k97Var.M1 = true;
        }
        qd2 qd2Var = gs9Var.E;
        kd2 kd2Var = gs9Var.F;
        View view = this.Y;
        if (view == null || qd2Var == null || kd2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !j0() && (qd2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) qd2Var.getParent();
            if (qd2Var.getBottom() > view2.getPaddingTop() && qd2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            kd2Var.u1(qd2Var, z2, z2);
        } else {
            kd2Var.g2(qd2Var, z2, z2);
        }
    }

    public final void s0() {
        k97 k97Var;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        gs9 gs9Var = this.a;
        qd2 qd2Var = gs9Var.E;
        nvb resourcesProvider = qd2Var != null ? qd2Var.getResourcesProvider() : null;
        this.c0 = q9d.e(resourcesProvider, gs9Var.D());
        this.a0.k(q9d.a(resourcesProvider, gs9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        w8d w8dVar = (w8d) z8d.a.get(this.Z.url);
        if (w8dVar != null) {
            w8dVar.w = this;
        }
        z8d.u(this.a0);
        boolean z = this.q0 && (k97Var = gs9Var.b) != null && k97Var.M1;
        this.q0 = false;
        if (z || l0() != this.l0) {
            ul.e3(new ga8((byte) 6, (Object) this, z));
        }
    }

    @Override // j9d
    public final void setCursor(String str) {
        View view = this.Y;
        if (view == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        oi0.l(view, str);
    }

    public final void t0() {
        if (this.h0) {
            this.h0 = false;
            ul.r(this.k0);
            this.g0.q(false);
            this.g0.r();
            f9d f9dVar = this.a0;
            if (f9dVar != null) {
                z8d.r(f9dVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
