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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t2a extends j0a implements q6f {
    public static final AtomicInteger y0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed c0;
    public m6f d0;
    public final boolean e0;
    public int f0;
    private final Path g0;
    public final float[] h0;
    public final int i0;
    public r6f j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final bx9 n0;
    public int o0;
    public int p0;
    public String q0;
    public c7f r0;
    public rod[] s0;
    public boolean t0;
    public long u0;
    public boolean v0;
    public boolean w0;
    public float x0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t2a(n1a n1aVar, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(n1aVar, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.g0 = new Path();
        this.h0 = new float[8];
        this.i0 = y0.incrementAndGet();
        this.n0 = new bx9(this, (byte) 7);
        this.c0 = pageblockembed;
        this.e0 = z;
        this.d0 = g6f.h(pageblockembed.url);
        this.o0 = l0();
        String j = g6f.j(pageblockembed.url, this.d0, v0());
        this.q0 = j;
        if (j.equals("placeholder") || this.q0.startsWith("cache of width")) {
            an.h3(new uy5(pageblockembed.url, v0(), n1aVar.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = g6f.a;
        c6f c6fVar = (c6f) concurrentHashMap.get(str);
        t2a t2aVar = c6fVar == null ? null : c6fVar.w;
        if (t2aVar != null && t2aVar != this && t2aVar.o0 != this.o0) {
            p0(t2aVar.o0, "new layout, width " + Math.round(t2aVar.v0() / an.p) + " -> " + Math.round(v0() / an.p), t2aVar.q0, false);
        }
        c6f c6fVar2 = (c6f) concurrentHashMap.get(pageblockembed.url);
        if (c6fVar2 != null) {
            c6fVar2.w = this;
        }
        hh7 hh7Var = this.a.b;
        if (this.d0 == null || hh7Var == null || hh7Var.k == null) {
            return;
        }
        if ((pwa.B0 && !hh7Var.a4()) || (!TextUtils.isEmpty(hh7Var.k.message) && !hh7Var.k.invert_media)) {
            this.d0.j(0.0f, 0.0f, false);
            return;
        }
        if (!hh7Var.r1) {
            TLRPC.Message message2 = hh7Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || hh7Var.k3())) {
                z2 = true;
                String e4 = vf2.e4(hh7Var, hh7Var, z2, hh7Var.k.edit_date);
                paint = fqd.N2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(an.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(e4));
                message = hh7Var.k;
                if ((message.flags & 1024) != 0 && fqd.G3 != null) {
                    String S = oo6.S(null, Math.max(1, message.views));
                    Drawable drawable = fqd.G3;
                    ceil = (int) ((((paint.getTextSize() - an.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + an.M(10.0f) + ceil);
                }
                this.d0.j(m0(an.M(23.0f)), m0(u0(ceil, hh7Var.a4())), false);
            }
        }
        z2 = false;
        String e42 = vf2.e4(hh7Var, hh7Var, z2, hh7Var.k.edit_date);
        paint = fqd.N2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(e42));
        message = hh7Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = oo6.S(null, Math.max(1, message.views));
            Drawable drawable2 = fqd.G3;
            ceil = (int) ((((paint.getTextSize() - an.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + an.M(10.0f) + ceil);
        }
        this.d0.j(m0(an.M(23.0f)), m0(u0(ceil, hh7Var.a4())), false);
    }

    public static int k0() {
        int i = pwa.U0;
        return (an.M(9.0f) + (i >= 15 ? an.M(2.0f) : i >= 11 ? an.M(1.0f) : 0)) - an.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / an.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return an.M(4.0f) + an.M(6.0f) + i + (an.M(pwa.U0 < 10 ? 4.0f : 6.0f) << 1) + (z ? an.M(20.0f) : 0);
    }

    @Override // j0a
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.o0 + rect.bottom;
    }

    @Override // j0a
    public final rod[] M() {
        return this.s0;
    }

    @Override // j0a
    public final boolean Q() {
        r6f r6fVar = this.j0;
        if (r6fVar == null || !this.k0 || !r6fVar.w || (r6fVar.L & 3) == 2) {
            return false;
        }
        return r6fVar.z || r6fVar.o();
    }

    @Override // j0a
    public final void U() {
        m6f m6fVar = this.d0;
        TL_iv.pageBlockEmbed pageblockembed = this.c0;
        if (m6fVar == null) {
            m6fVar = g6f.h(pageblockembed.url);
            this.d0 = m6fVar;
        }
        if (m6fVar == null) {
            return;
        }
        if (this.j0 == null) {
            this.j0 = new r6f(this, an.p);
        }
        c6f c6fVar = (c6f) g6f.a.get(pageblockembed.url);
        if (c6fVar != null) {
            ArrayList arrayList = c6fVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (g6f.p(arrayList) != this) {
                r6f r6fVar = this.j0;
                m6f m6fVar2 = this.d0;
                r6fVar.r();
                r6fVar.p = m6fVar2;
                r6fVar.r = m6fVar2 != null;
                return;
            }
            t2a t2aVar = c6fVar.y;
            c6fVar.y = this;
            if (t2aVar != null && t2aVar != this && t2aVar.k0 && t2aVar.j0 != null) {
                t2aVar.t0();
                r6f r6fVar2 = t2aVar.j0;
                m6f m6fVar3 = t2aVar.d0;
                r6fVar2.r();
                r6fVar2.p = m6fVar3;
                r6fVar2.r = m6fVar3 != null;
                View view = t2aVar.b0;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // j0a
    public final void W() {
        r6f r6fVar;
        if (this.j0 != null) {
            t0();
            this.j0.r();
            c6f c6fVar = (c6f) g6f.a.get(this.c0.url);
            if (c6fVar != null) {
                ArrayList arrayList = c6fVar.x;
                arrayList.remove(this);
                if (c6fVar.y == this) {
                    t2a p = g6f.p(arrayList);
                    c6fVar.y = p;
                    if (p == null || p.k0 || p.b0 == null || (r6fVar = p.j0) == null || p.d0 == null) {
                        return;
                    }
                    r6fVar.r();
                    p.s0();
                    p.b0.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // j0a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        vf2 vf2Var;
        if (this.j0 == null) {
            return;
        }
        int i2 = this.f0;
        n1a n1aVar = this.a;
        vf2 vf2Var2 = n1aVar.E;
        cg2 cg2Var = null;
        if (i2 != x6f.e(vf2Var2 != null ? vf2Var2.getResourcesProvider() : null, n1aVar.D())) {
            vf2 vf2Var3 = n1aVar.E;
            bqd resourcesProvider = vf2Var3 != null ? vf2Var3.getResourcesProvider() : null;
            this.f0 = x6f.e(resourcesProvider, n1aVar.D());
            this.d0.k(x6f.a(resourcesProvider, n1aVar.D()));
        }
        this.p0 = R() ? 0 : Math.max(0, Math.min(k0(), n1aVar.S - an.M(2.0f)));
        int v0 = v0();
        float f3 = this.o0;
        if (this.u0 != 0 && (vf2Var = n1aVar.E) != null) {
            cg2Var = vf2Var.getTransitionParams();
        }
        if (cg2Var != null) {
            if (cg2Var.x0) {
                this.v0 = true;
                f2 = cg2Var.k0 + 0.0f;
                f3 += cg2Var.j0;
                f = j0() ? cg2Var.j0 : cg2Var.k0;
                if (j0()) {
                    f += this.o0 - l0();
                }
                this.x0 = f3;
                canvas.save();
                canvas.translate(-this.p0, 0.0f);
                this.g0.rewind();
                i = pwa.U0;
                if (i > 2) {
                    i -= 2;
                }
                int M = an.M(i);
                int min = Math.min(an.M(3.0f), M);
                boolean z = this.e0;
                float f4 = (z || n1aVar.A() || (!n1aVar.D() && n1aVar.F())) ? min : M;
                float f5 = (z || (n1aVar.D() && n1aVar.F())) ? min : M;
                float[] fArr = this.h0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.w0 || !n1aVar.D()) ? min : M;
                float f7 = (this.w0 || n1aVar.D()) ? min : M;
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
        i = pwa.U0;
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

    @Override // j0a
    public final boolean Z(MotionEvent motionEvent) {
        if (this.j0 == null || !this.k0) {
            return false;
        }
        String str = this.c0.url;
        c6f c6fVar = g6f.m(str) ? (c6f) g6f.a.get(str) : null;
        if (c6fVar != null && c6fVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.p0, 0.0f);
        try {
            return this.j0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.p0, 0.0f);
        }
    }

    @Override // q6f
    public final void d() {
        vf2 vf2Var = this.a.E;
        if (vf2Var == null || vf2Var.rb == null) {
            return;
        }
        try {
            vf2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        vf2Var.rb.w(vf2Var, vf2Var.k1, vf2Var.l1);
    }

    @Override // q6f
    public final void h() {
        m6f m6fVar = this.d0;
        v6f d = m6fVar == null ? null : m6fVar.d();
        c7f c7fVar = d == null ? null : d.g;
        if (c7fVar != this.r0) {
            this.r0 = c7fVar;
            if (c7fVar != null) {
                ArrayList arrayList = c7fVar.a;
                this.s0 = new rod[arrayList.size()];
                int i = 0;
                while (true) {
                    rod[] rodVarArr = this.s0;
                    if (i >= rodVarArr.length) {
                        break;
                    }
                    rodVarArr[i] = new hv9(this, (a7f) arrayList.get(i));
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
        m6f m6fVar = this.d0;
        ConcurrentHashMap concurrentHashMap = g6f.a;
        if (m6fVar != null && m6fVar.h > 0) {
            return m6fVar.k;
        }
        c6f c6fVar = g6f.m(str) ? (c6f) g6f.a.get(str) : null;
        d6f d6fVar = c6fVar != null ? (d6f) g6f.b.get(c6fVar.a()) : null;
        if (d6fVar != null) {
            synchronized (d6fVar) {
                if (!d6fVar.a.isEmpty() && ((int[]) d6fVar.a.get(0)).length > 2) {
                    if (((int[]) d6fVar.a.get(0))[2] != 0) {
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

    @Override // q6f
    public final void k() {
        bx9 bx9Var = this.n0;
        an.r(bx9Var);
        if (this.m0) {
            if (SystemClock.uptimeMillis() - this.l0 < 1500) {
                an.i3(bx9Var, 200L);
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
            an.i3(bx9Var, 1500L);
            return;
        }
        this.m0 = true;
        this.l0 = SystemClock.uptimeMillis();
        if (l0() != this.o0) {
            r0("on screen, loaded", true);
        }
    }

    public final int l0() {
        return g6f.c(this.c0.url, this.d0, v0());
    }

    public final float n0() {
        return this.b.top + this.x0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.p0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        String str3;
        if (z31.a) {
            long j = -1;
            long uptimeMillis = this.k0 ? SystemClock.uptimeMillis() - this.l0 : -1L;
            r6f r6fVar = this.j0;
            if (r6fVar != null && r6fVar.s != 0) {
                j = SystemClock.uptimeMillis() - r6fVar.s;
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
            sb.append(uptimeMillis >= 0 ? g09.n(uptimeMillis, ", running ", " ms") : ", not running");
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
                str4 = g09.n(j, ", touched ", " ms ago");
            }
            dd9.r(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.b0 != null) {
            m6f m6fVar = this.d0;
            if ((m6fVar == null || m6fVar.h <= 0) && l0() != this.o0) {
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
        this.q0 = g6f.j(this.c0.url, this.d0, v0());
        p0(i, "away: ".concat(str), str2, false);
        n1a n1aVar = this.a;
        n1aVar.P();
        hh7 hh7Var = n1aVar.b;
        if (hh7Var != null) {
            hh7Var.M1 = true;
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
        this.q0 = g6f.j(this.c0.url, this.d0, v0());
        n1a n1aVar = this.a;
        if (z3) {
            p0(i, str, str2, z);
            n1aVar.P();
            if (z) {
                this.u0 = SystemClock.uptimeMillis();
                this.v0 = false;
            }
        }
        hh7 hh7Var = n1aVar.b;
        if (hh7Var != null) {
            hh7Var.M1 = true;
        }
        vf2 vf2Var = n1aVar.E;
        of2 of2Var = n1aVar.F;
        View view = this.b0;
        if (view == null || vf2Var == null || of2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !j0() && (vf2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) vf2Var.getParent();
            if (vf2Var.getBottom() > view2.getPaddingTop() && vf2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            of2Var.r1(vf2Var, z2, z2);
        } else {
            of2Var.h2(vf2Var, z2, z2);
        }
    }

    public final void s0() {
        hh7 hh7Var;
        this.k0 = true;
        this.l0 = SystemClock.uptimeMillis();
        this.m0 = this.d0.e();
        this.d0.m(v0());
        n1a n1aVar = this.a;
        vf2 vf2Var = n1aVar.E;
        bqd resourcesProvider = vf2Var != null ? vf2Var.getResourcesProvider() : null;
        this.f0 = x6f.e(resourcesProvider, n1aVar.D());
        this.d0.k(x6f.a(resourcesProvider, n1aVar.D()));
        this.j0.b(this.d0);
        this.j0.q(true);
        c6f c6fVar = (c6f) g6f.a.get(this.c0.url);
        if (c6fVar != null) {
            c6fVar.w = this;
        }
        g6f.u(this.d0);
        boolean z = this.t0 && (hh7Var = n1aVar.b) != null && hh7Var.M1;
        this.t0 = false;
        if (z || l0() != this.o0) {
            an.h3(new hj8((byte) 6, (Object) this, z));
        }
    }

    @Override // q6f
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
            m6f m6fVar = this.d0;
            if (m6fVar != null) {
                g6f.r(m6fVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
