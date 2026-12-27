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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class s3a extends i1a implements f8f {
    public static final AtomicInteger y0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed c0;
    public b8f d0;
    public final boolean e0;
    public int f0;
    private final Path g0;
    public final float[] h0;
    public final int i0;
    public g8f j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final ay9 n0;
    public int o0;
    public int p0;
    public String q0;
    public r8f r0;
    public aqd[] s0;
    public boolean t0;
    public long u0;
    public boolean v0;
    public boolean w0;
    public float x0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s3a(m2a m2aVar, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(m2aVar, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.g0 = new Path();
        this.h0 = new float[8];
        this.i0 = y0.incrementAndGet();
        this.n0 = new ay9(this, (byte) 7);
        this.c0 = pageblockembed;
        this.e0 = z;
        this.d0 = v7f.h(pageblockembed.url);
        this.o0 = l0();
        String j = v7f.j(pageblockembed.url, this.d0, v0());
        this.q0 = j;
        if (j.equals("placeholder") || this.q0.startsWith("cache of width")) {
            an.h3(new wy5(pageblockembed.url, v0(), m2aVar.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = v7f.a;
        r7f r7fVar = (r7f) concurrentHashMap.get(str);
        s3a s3aVar = r7fVar == null ? null : r7fVar.w;
        if (s3aVar != null && s3aVar != this && s3aVar.o0 != this.o0) {
            p0(s3aVar.o0, "new layout, width " + Math.round(s3aVar.v0() / an.p) + " -> " + Math.round(v0() / an.p), s3aVar.q0, false);
        }
        r7f r7fVar2 = (r7f) concurrentHashMap.get(pageblockembed.url);
        if (r7fVar2 != null) {
            r7fVar2.w = this;
        }
        vh7 vh7Var = this.a.b;
        if (this.d0 == null || vh7Var == null || vh7Var.k == null) {
            return;
        }
        if ((pxa.B0 && !vh7Var.a4()) || (!TextUtils.isEmpty(vh7Var.k.message) && !vh7Var.k.invert_media)) {
            this.d0.j(0.0f, 0.0f, false);
            return;
        }
        if (!vh7Var.r1) {
            TLRPC.Message message2 = vh7Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || vh7Var.k3())) {
                z2 = true;
                String e4 = wf2.e4(vh7Var, vh7Var, z2, vh7Var.k.edit_date);
                paint = ord.N2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(an.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(e4));
                message = vh7Var.k;
                if ((message.flags & 1024) != 0 && ord.G3 != null) {
                    String S = qo6.S(null, Math.max(1, message.views));
                    Drawable drawable = ord.G3;
                    ceil = (int) ((((paint.getTextSize() - an.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + an.M(10.0f) + ceil);
                }
                this.d0.j(m0(an.M(23.0f)), m0(u0(ceil, vh7Var.a4())), false);
            }
        }
        z2 = false;
        String e42 = wf2.e4(vh7Var, vh7Var, z2, vh7Var.k.edit_date);
        paint = ord.N2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(e42));
        message = vh7Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = qo6.S(null, Math.max(1, message.views));
            Drawable drawable2 = ord.G3;
            ceil = (int) ((((paint.getTextSize() - an.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + an.M(10.0f) + ceil);
        }
        this.d0.j(m0(an.M(23.0f)), m0(u0(ceil, vh7Var.a4())), false);
    }

    public static int k0() {
        int i = pxa.U0;
        return (an.M(9.0f) + (i >= 15 ? an.M(2.0f) : i >= 11 ? an.M(1.0f) : 0)) - an.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / an.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return an.M(4.0f) + an.M(6.0f) + i + (an.M(pxa.U0 < 10 ? 4.0f : 6.0f) << 1) + (z ? an.M(20.0f) : 0);
    }

    @Override // i1a
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.o0 + rect.bottom;
    }

    @Override // i1a
    public final aqd[] M() {
        return this.s0;
    }

    @Override // i1a
    public final boolean Q() {
        g8f g8fVar = this.j0;
        if (g8fVar == null || !this.k0 || !g8fVar.w || (g8fVar.L & 3) == 2) {
            return false;
        }
        return g8fVar.z || g8fVar.o();
    }

    @Override // i1a
    public final void U() {
        b8f b8fVar = this.d0;
        TL_iv.pageBlockEmbed pageblockembed = this.c0;
        if (b8fVar == null) {
            b8fVar = v7f.h(pageblockembed.url);
            this.d0 = b8fVar;
        }
        if (b8fVar == null) {
            return;
        }
        if (this.j0 == null) {
            this.j0 = new g8f(this, an.p);
        }
        r7f r7fVar = (r7f) v7f.a.get(pageblockembed.url);
        if (r7fVar != null) {
            ArrayList arrayList = r7fVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (v7f.p(arrayList) != this) {
                g8f g8fVar = this.j0;
                b8f b8fVar2 = this.d0;
                g8fVar.r();
                g8fVar.p = b8fVar2;
                g8fVar.r = b8fVar2 != null;
                return;
            }
            s3a s3aVar = r7fVar.y;
            r7fVar.y = this;
            if (s3aVar != null && s3aVar != this && s3aVar.k0 && s3aVar.j0 != null) {
                s3aVar.t0();
                g8f g8fVar2 = s3aVar.j0;
                b8f b8fVar3 = s3aVar.d0;
                g8fVar2.r();
                g8fVar2.p = b8fVar3;
                g8fVar2.r = b8fVar3 != null;
                View view = s3aVar.b0;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // i1a
    public final void W() {
        g8f g8fVar;
        if (this.j0 != null) {
            t0();
            this.j0.r();
            r7f r7fVar = (r7f) v7f.a.get(this.c0.url);
            if (r7fVar != null) {
                ArrayList arrayList = r7fVar.x;
                arrayList.remove(this);
                if (r7fVar.y == this) {
                    s3a p = v7f.p(arrayList);
                    r7fVar.y = p;
                    if (p == null || p.k0 || p.b0 == null || (g8fVar = p.j0) == null || p.d0 == null) {
                        return;
                    }
                    g8fVar.r();
                    p.s0();
                    p.b0.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // i1a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        wf2 wf2Var;
        if (this.j0 == null) {
            return;
        }
        int i2 = this.f0;
        m2a m2aVar = this.a;
        wf2 wf2Var2 = m2aVar.E;
        dg2 dg2Var = null;
        if (i2 != m8f.e(wf2Var2 != null ? wf2Var2.getResourcesProvider() : null, m2aVar.D())) {
            wf2 wf2Var3 = m2aVar.E;
            krd resourcesProvider = wf2Var3 != null ? wf2Var3.getResourcesProvider() : null;
            this.f0 = m8f.e(resourcesProvider, m2aVar.D());
            this.d0.k(m8f.a(resourcesProvider, m2aVar.D()));
        }
        this.p0 = R() ? 0 : Math.max(0, Math.min(k0(), m2aVar.S - an.M(2.0f)));
        int v0 = v0();
        float f3 = this.o0;
        if (this.u0 != 0 && (wf2Var = m2aVar.E) != null) {
            dg2Var = wf2Var.getTransitionParams();
        }
        if (dg2Var != null) {
            if (dg2Var.x0) {
                this.v0 = true;
                f2 = dg2Var.k0 + 0.0f;
                f3 += dg2Var.j0;
                f = j0() ? dg2Var.j0 : dg2Var.k0;
                if (j0()) {
                    f += this.o0 - l0();
                }
                this.x0 = f3;
                canvas.save();
                canvas.translate(-this.p0, 0.0f);
                this.g0.rewind();
                i = pxa.U0;
                if (i > 2) {
                    i -= 2;
                }
                int M = an.M(i);
                int min = Math.min(an.M(3.0f), M);
                boolean z = this.e0;
                float f4 = (z || m2aVar.A() || (!m2aVar.D() && m2aVar.F())) ? min : M;
                float f5 = (z || (m2aVar.D() && m2aVar.F())) ? min : M;
                float[] fArr = this.h0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.w0 || !m2aVar.D()) ? min : M;
                float f7 = (this.w0 || m2aVar.D()) ? min : M;
                fArr[5] = f7;
                fArr[4] = f7;
                fArr[7] = f6;
                fArr[6] = f6;
                RectF rectF = an.P;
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
        i = pxa.U0;
        if (i > 2) {
        }
        int M2 = an.M(i);
        int min2 = Math.min(an.M(3.0f), M2);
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
        RectF rectF2 = an.P;
        rectF2.set(0.0f, f2, v0, f3);
        this.g0.addRoundRect(rectF2, fArr2, Path.Direction.CW);
        canvas.clipPath(this.g0);
        canvas.translate(0.0f, f);
        if (this.j0.c(canvas, v0)) {
            view.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    @Override // i1a
    public final boolean Z(MotionEvent motionEvent) {
        if (this.j0 == null || !this.k0) {
            return false;
        }
        String str = this.c0.url;
        r7f r7fVar = v7f.m(str) ? (r7f) v7f.a.get(str) : null;
        if (r7fVar != null && r7fVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.p0, 0.0f);
        try {
            return this.j0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.p0, 0.0f);
        }
    }

    @Override // f8f
    public final void d() {
        wf2 wf2Var = this.a.E;
        if (wf2Var == null || wf2Var.rb == null) {
            return;
        }
        try {
            wf2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        wf2Var.rb.w(wf2Var, wf2Var.k1, wf2Var.l1);
    }

    @Override // f8f
    public final void h() {
        b8f b8fVar = this.d0;
        k8f d = b8fVar == null ? null : b8fVar.d();
        r8f r8fVar = d == null ? null : d.g;
        if (r8fVar != this.r0) {
            this.r0 = r8fVar;
            if (r8fVar != null) {
                ArrayList arrayList = r8fVar.a;
                this.s0 = new aqd[arrayList.size()];
                int i = 0;
                while (true) {
                    aqd[] aqdVarArr = this.s0;
                    if (i >= aqdVarArr.length) {
                        break;
                    }
                    aqdVarArr[i] = new gw9(this, (p8f) arrayList.get(i));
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
        b8f b8fVar = this.d0;
        ConcurrentHashMap concurrentHashMap = v7f.a;
        if (b8fVar != null && b8fVar.h > 0) {
            return b8fVar.k;
        }
        r7f r7fVar = v7f.m(str) ? (r7f) v7f.a.get(str) : null;
        s7f s7fVar = r7fVar != null ? (s7f) v7f.b.get(r7fVar.a()) : null;
        if (s7fVar != null) {
            synchronized (s7fVar) {
                if (!s7fVar.a.isEmpty() && ((int[]) s7fVar.a.get(0)).length > 2) {
                    if (((int[]) s7fVar.a.get(0))[2] != 0) {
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

    @Override // f8f
    public final void k() {
        ay9 ay9Var = this.n0;
        an.r(ay9Var);
        if (this.m0) {
            if (SystemClock.uptimeMillis() - this.l0 < 1500) {
                an.i3(ay9Var, 200L);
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
            an.i3(ay9Var, 1500L);
            return;
        }
        this.m0 = true;
        this.l0 = SystemClock.uptimeMillis();
        if (l0() != this.o0) {
            r0("on screen, loaded", true);
        }
    }

    public final int l0() {
        return v7f.c(this.c0.url, this.d0, v0());
    }

    public final float n0() {
        return this.b.top + this.x0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.p0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        String str3;
        if (a41.a) {
            long j = -1;
            long uptimeMillis = this.k0 ? SystemClock.uptimeMillis() - this.l0 : -1L;
            g8f g8fVar = this.j0;
            if (g8fVar != null && g8fVar.s != 0) {
                j = SystemClock.uptimeMillis() - g8fVar.s;
            }
            StringBuilder sb = new StringBuilder("widget height ");
            sb.append(this.c0.url.substring(10));
            sb.append(": ");
            sb.append(str);
            sb.append(", ");
            sb.append(Math.round(i / an.p));
            sb.append(" (");
            sb.append(str2);
            sb.append(") -> ");
            sb.append(Math.round(this.o0 / an.p));
            sb.append(" (");
            sb.append(this.q0);
            sb.append("), width ");
            sb.append(Math.round(v0() / an.p));
            String str4 = "";
            sb.append(z ? ", animated" : "");
            sb.append(this.b0 != null ? ", on screen" : ", off screen");
            sb.append(uptimeMillis >= 0 ? g19.n(uptimeMillis, ", running ", " ms") : ", not running");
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
                str4 = g19.n(j, ", touched ", " ms ago");
            }
            de9.r(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.b0 != null) {
            b8f b8fVar = this.d0;
            if ((b8fVar == null || b8fVar.h <= 0) && l0() != this.o0) {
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
        this.q0 = v7f.j(this.c0.url, this.d0, v0());
        p0(i, "away: ".concat(str), str2, false);
        m2a m2aVar = this.a;
        m2aVar.P();
        vh7 vh7Var = m2aVar.b;
        if (vh7Var != null) {
            vh7Var.M1 = true;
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
        this.q0 = v7f.j(this.c0.url, this.d0, v0());
        m2a m2aVar = this.a;
        if (z3) {
            p0(i, str, str2, z);
            m2aVar.P();
            if (z) {
                this.u0 = SystemClock.uptimeMillis();
                this.v0 = false;
            }
        }
        vh7 vh7Var = m2aVar.b;
        if (vh7Var != null) {
            vh7Var.M1 = true;
        }
        wf2 wf2Var = m2aVar.E;
        pf2 pf2Var = m2aVar.F;
        View view = this.b0;
        if (view == null || wf2Var == null || pf2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !j0() && (wf2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) wf2Var.getParent();
            if (wf2Var.getBottom() > view2.getPaddingTop() && wf2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            pf2Var.s1(wf2Var, z2, z2);
        } else {
            pf2Var.h2(wf2Var, z2, z2);
        }
    }

    public final void s0() {
        vh7 vh7Var;
        this.k0 = true;
        this.l0 = SystemClock.uptimeMillis();
        this.m0 = this.d0.e();
        this.d0.m(v0());
        m2a m2aVar = this.a;
        wf2 wf2Var = m2aVar.E;
        krd resourcesProvider = wf2Var != null ? wf2Var.getResourcesProvider() : null;
        this.f0 = m8f.e(resourcesProvider, m2aVar.D());
        this.d0.k(m8f.a(resourcesProvider, m2aVar.D()));
        this.j0.b(this.d0);
        this.j0.q(true);
        r7f r7fVar = (r7f) v7f.a.get(this.c0.url);
        if (r7fVar != null) {
            r7fVar.w = this;
        }
        v7f.u(this.d0);
        boolean z = this.t0 && (vh7Var = m2aVar.b) != null && vh7Var.M1;
        this.t0 = false;
        if (z || l0() != this.o0) {
            an.h3(new vc8((byte) 7, (Object) this, z));
        }
    }

    @Override // f8f
    public final void setCursor(String str) {
        View view = this.b0;
        if (view == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        dk0.m(view, str);
    }

    public final void t0() {
        if (this.k0) {
            this.k0 = false;
            an.r(this.n0);
            this.j0.q(false);
            this.j0.r();
            b8f b8fVar = this.d0;
            if (b8fVar != null) {
                v7f.r(b8fVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
