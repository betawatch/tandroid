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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ew9 extends tt9 implements j2g {
    public static final AtomicInteger y0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed c0;
    public f2g d0;
    public final boolean e0;
    public int f0;
    private final Path g0;
    public final float[] h0;
    public final int i0;
    public k2g j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final um9 n0;
    public int o0;
    public int p0;
    public String q0;
    public v2g r0;
    public ike[] s0;
    public boolean t0;
    public long u0;
    public boolean v0;
    public boolean w0;
    public float x0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ew9(xu9 xu9Var, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(xu9Var, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.g0 = new Path();
        this.h0 = new float[8];
        this.i0 = y0.incrementAndGet();
        this.n0 = new um9(this, (byte) 12);
        this.c0 = pageblockembed;
        this.e0 = z;
        this.d0 = z1g.h(pageblockembed.url);
        this.o0 = l0();
        String j = z1g.j(pageblockembed.url, this.d0, v0());
        this.q0 = j;
        if (j.equals("placeholder") || this.q0.startsWith("cache of width")) {
            nm.h3(new jt5(pageblockembed.url, v0(), xu9Var.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = z1g.a;
        w1g w1gVar = (w1g) concurrentHashMap.get(str);
        ew9 ew9Var = w1gVar == null ? null : w1gVar.w;
        if (ew9Var != null && ew9Var != this && ew9Var.o0 != this.o0) {
            p0(ew9Var.o0, "new layout, width " + Math.round(ew9Var.v0() / nm.p) + " -> " + Math.round(v0() / nm.p), ew9Var.q0, false);
        }
        w1g w1gVar2 = (w1g) concurrentHashMap.get(pageblockembed.url);
        if (w1gVar2 != null) {
            w1gVar2.w = this;
        }
        dc7 dc7Var = this.a.b;
        if (this.d0 == null || dc7Var == null || dc7Var.k == null) {
            return;
        }
        if ((apa.B0 && !dc7Var.c4()) || (!TextUtils.isEmpty(dc7Var.k.message) && !dc7Var.k.invert_media)) {
            this.d0.j(0.0f, 0.0f, false);
            return;
        }
        if (!dc7Var.r1) {
            TLRPC.Message message2 = dc7Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || dc7Var.m3())) {
                z2 = true;
                String i4 = pd2.i4(dc7Var, dc7Var, z2, dc7Var.k.edit_date);
                paint = yle.N2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(nm.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(i4));
                message = dc7Var.k;
                if ((message.flags & 1024) != 0 && yle.G3 != null) {
                    String S = fj6.S(null, Math.max(1, message.views));
                    Drawable drawable = yle.G3;
                    ceil = (int) ((((paint.getTextSize() - nm.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + nm.M(10.0f) + ceil);
                }
                this.d0.j(m0(nm.M(23.0f)), m0(u0(ceil, dc7Var.c4())), false);
            }
        }
        z2 = false;
        String i42 = pd2.i4(dc7Var, dc7Var, z2, dc7Var.k.edit_date);
        paint = yle.N2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(i42));
        message = dc7Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = fj6.S(null, Math.max(1, message.views));
            Drawable drawable2 = yle.G3;
            ceil = (int) ((((paint.getTextSize() - nm.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + nm.M(10.0f) + ceil);
        }
        this.d0.j(m0(nm.M(23.0f)), m0(u0(ceil, dc7Var.c4())), false);
    }

    public static int k0() {
        int i = apa.U0;
        return (nm.M(9.0f) + (i >= 15 ? nm.M(2.0f) : i >= 11 ? nm.M(1.0f) : 0)) - nm.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / nm.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return nm.M(4.0f) + nm.M(6.0f) + i + (nm.M(apa.U0 < 10 ? 4.0f : 6.0f) << 1) + (z ? nm.M(20.0f) : 0);
    }

    @Override // tt9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.o0 + rect.bottom;
    }

    @Override // tt9
    public final ike[] M() {
        return this.s0;
    }

    @Override // tt9
    public final boolean Q() {
        k2g k2gVar = this.j0;
        if (k2gVar == null || !this.k0 || !k2gVar.w || (k2gVar.L & 3) == 2) {
            return false;
        }
        return k2gVar.z || k2gVar.o();
    }

    @Override // tt9
    public final void U() {
        f2g f2gVar = this.d0;
        TL_iv.pageBlockEmbed pageblockembed = this.c0;
        if (f2gVar == null) {
            f2gVar = z1g.h(pageblockembed.url);
            this.d0 = f2gVar;
        }
        if (f2gVar == null) {
            return;
        }
        if (this.j0 == null) {
            this.j0 = new k2g(this, nm.p);
        }
        w1g w1gVar = (w1g) z1g.a.get(pageblockembed.url);
        if (w1gVar != null) {
            ArrayList arrayList = w1gVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (z1g.p(arrayList) != this) {
                k2g k2gVar = this.j0;
                f2g f2gVar2 = this.d0;
                k2gVar.r();
                k2gVar.p = f2gVar2;
                k2gVar.r = f2gVar2 != null;
                return;
            }
            ew9 ew9Var = w1gVar.y;
            w1gVar.y = this;
            if (ew9Var != null && ew9Var != this && ew9Var.k0 && ew9Var.j0 != null) {
                ew9Var.t0();
                k2g k2gVar2 = ew9Var.j0;
                f2g f2gVar3 = ew9Var.d0;
                k2gVar2.r();
                k2gVar2.p = f2gVar3;
                k2gVar2.r = f2gVar3 != null;
                View view = ew9Var.b0;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // tt9
    public final void W() {
        k2g k2gVar;
        if (this.j0 != null) {
            t0();
            this.j0.r();
            w1g w1gVar = (w1g) z1g.a.get(this.c0.url);
            if (w1gVar != null) {
                ArrayList arrayList = w1gVar.x;
                arrayList.remove(this);
                if (w1gVar.y == this) {
                    ew9 p = z1g.p(arrayList);
                    w1gVar.y = p;
                    if (p == null || p.k0 || p.b0 == null || (k2gVar = p.j0) == null || p.d0 == null) {
                        return;
                    }
                    k2gVar.r();
                    p.s0();
                    p.b0.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // tt9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        pd2 pd2Var;
        if (this.j0 == null) {
            return;
        }
        int i2 = this.f0;
        xu9 xu9Var = this.a;
        pd2 pd2Var2 = xu9Var.E;
        wd2 wd2Var = null;
        if (i2 != q2g.e(pd2Var2 != null ? pd2Var2.getResourcesProvider() : null, xu9Var.D())) {
            pd2 pd2Var3 = xu9Var.E;
            ule resourcesProvider = pd2Var3 != null ? pd2Var3.getResourcesProvider() : null;
            this.f0 = q2g.e(resourcesProvider, xu9Var.D());
            this.d0.k(q2g.a(resourcesProvider, xu9Var.D()));
        }
        this.p0 = R() ? 0 : Math.max(0, Math.min(k0(), xu9Var.S - nm.M(2.0f)));
        int v0 = v0();
        float f3 = this.o0;
        if (this.u0 != 0 && (pd2Var = xu9Var.E) != null) {
            wd2Var = pd2Var.getTransitionParams();
        }
        if (wd2Var != null) {
            if (wd2Var.x0) {
                this.v0 = true;
                f2 = wd2Var.k0 + 0.0f;
                f3 += wd2Var.j0;
                f = j0() ? wd2Var.j0 : wd2Var.k0;
                if (j0()) {
                    f += this.o0 - l0();
                }
                this.x0 = f3;
                canvas.save();
                canvas.translate(-this.p0, 0.0f);
                this.g0.rewind();
                i = apa.U0;
                if (i > 2) {
                    i -= 2;
                }
                int M = nm.M(i);
                int min = Math.min(nm.M(3.0f), M);
                boolean z = this.e0;
                float f4 = (z || xu9Var.A() || (!xu9Var.D() && xu9Var.F())) ? min : M;
                float f5 = (z || (xu9Var.D() && xu9Var.F())) ? min : M;
                float[] fArr = this.h0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.w0 || !xu9Var.D()) ? min : M;
                float f7 = (this.w0 || xu9Var.D()) ? min : M;
                fArr[5] = f7;
                fArr[4] = f7;
                fArr[7] = f6;
                fArr[6] = f6;
                RectF rectF = nm.P;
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
        i = apa.U0;
        if (i > 2) {
        }
        int M2 = nm.M(i);
        int min2 = Math.min(nm.M(3.0f), M2);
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
        RectF rectF2 = nm.P;
        rectF2.set(0.0f, f2, v0, f3);
        this.g0.addRoundRect(rectF2, fArr2, Path.Direction.CW);
        canvas.clipPath(this.g0);
        canvas.translate(0.0f, f);
        if (this.j0.c(canvas, v0)) {
            view.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    @Override // tt9
    public final boolean Z(MotionEvent motionEvent) {
        if (this.j0 == null || !this.k0) {
            return false;
        }
        String str = this.c0.url;
        w1g w1gVar = z1g.m(str) ? (w1g) z1g.a.get(str) : null;
        if (w1gVar != null && w1gVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.p0, 0.0f);
        try {
            return this.j0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.p0, 0.0f);
        }
    }

    @Override // j2g
    public final void c() {
        pd2 pd2Var = this.a.E;
        if (pd2Var == null || pd2Var.Eb == null) {
            return;
        }
        try {
            pd2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        pd2Var.Eb.z(pd2Var, pd2Var.k1, pd2Var.l1);
    }

    @Override // j2g
    public final void d() {
        f2g f2gVar = this.d0;
        o2g d = f2gVar == null ? null : f2gVar.d();
        v2g v2gVar = d == null ? null : d.g;
        if (v2gVar != this.r0) {
            this.r0 = v2gVar;
            if (v2gVar != null) {
                ArrayList arrayList = v2gVar.a;
                this.s0 = new ike[arrayList.size()];
                int i = 0;
                while (true) {
                    ike[] ikeVarArr = this.s0;
                    if (i >= ikeVarArr.length) {
                        break;
                    }
                    ikeVarArr[i] = new uo9(this, (t2g) arrayList.get(i));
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

    @Override // j2g
    public final void h() {
        um9 um9Var = this.n0;
        nm.r(um9Var);
        if (this.m0) {
            if (SystemClock.uptimeMillis() - this.l0 < 1500) {
                nm.i3(um9Var, 200L);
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
            nm.i3(um9Var, 1500L);
            return;
        }
        this.m0 = true;
        this.l0 = SystemClock.uptimeMillis();
        if (l0() != this.o0) {
            r0("on screen, loaded", true);
        }
    }

    public final boolean j0() {
        boolean z;
        String str = this.c0.url;
        f2g f2gVar = this.d0;
        ConcurrentHashMap concurrentHashMap = z1g.a;
        if (f2gVar != null && f2gVar.h > 0) {
            return f2gVar.k;
        }
        w1g w1gVar = z1g.m(str) ? (w1g) z1g.a.get(str) : null;
        x1g x1gVar = w1gVar != null ? (x1g) z1g.b.get(w1gVar.a()) : null;
        if (x1gVar != null) {
            synchronized (x1gVar) {
                if (!x1gVar.a.isEmpty() && ((int[]) x1gVar.a.get(0)).length > 2) {
                    if (((int[]) x1gVar.a.get(0))[2] != 0) {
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
        return z1g.c(this.c0.url, this.d0, v0());
    }

    public final float n0() {
        return this.b.top + this.x0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.p0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        String str3;
        if (z21.a) {
            long j = -1;
            long uptimeMillis = this.k0 ? SystemClock.uptimeMillis() - this.l0 : -1L;
            k2g k2gVar = this.j0;
            if (k2gVar != null && k2gVar.s != 0) {
                j = SystemClock.uptimeMillis() - k2gVar.s;
            }
            StringBuilder sb = new StringBuilder("widget height ");
            sb.append(this.c0.url.substring(10));
            sb.append(": ");
            sb.append(str);
            sb.append(", ");
            sb.append(Math.round(i / nm.p));
            sb.append(" (");
            sb.append(str2);
            sb.append(") -> ");
            sb.append(Math.round(this.o0 / nm.p));
            sb.append(" (");
            sb.append(this.q0);
            sb.append("), width ");
            sb.append(Math.round(v0() / nm.p));
            String str4 = "";
            sb.append(z ? ", animated" : "");
            sb.append(this.b0 != null ? ", on screen" : ", off screen");
            sb.append(uptimeMillis >= 0 ? nu8.n(uptimeMillis, ", running ", " ms") : ", not running");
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
                str4 = nu8.n(j, ", touched ", " ms ago");
            }
            y69.r(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.b0 != null) {
            f2g f2gVar = this.d0;
            if ((f2gVar == null || f2gVar.h <= 0) && l0() != this.o0) {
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
        this.q0 = z1g.j(this.c0.url, this.d0, v0());
        p0(i, "away: ".concat(str), str2, false);
        xu9 xu9Var = this.a;
        xu9Var.P();
        dc7 dc7Var = xu9Var.b;
        if (dc7Var != null) {
            dc7Var.M1 = true;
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
        this.q0 = z1g.j(this.c0.url, this.d0, v0());
        xu9 xu9Var = this.a;
        if (z3) {
            p0(i, str, str2, z);
            xu9Var.P();
            if (z) {
                this.u0 = SystemClock.uptimeMillis();
                this.v0 = false;
            }
        }
        dc7 dc7Var = xu9Var.b;
        if (dc7Var != null) {
            dc7Var.M1 = true;
        }
        pd2 pd2Var = xu9Var.E;
        id2 id2Var = xu9Var.F;
        View view = this.b0;
        if (view == null || pd2Var == null || id2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !j0() && (pd2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) pd2Var.getParent();
            if (pd2Var.getBottom() > view2.getPaddingTop() && pd2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            id2Var.y1(pd2Var, z2, z2);
        } else {
            id2Var.f2(pd2Var, z2, z2);
        }
    }

    public final void s0() {
        dc7 dc7Var;
        this.k0 = true;
        this.l0 = SystemClock.uptimeMillis();
        this.m0 = this.d0.e();
        this.d0.m(v0());
        xu9 xu9Var = this.a;
        pd2 pd2Var = xu9Var.E;
        ule resourcesProvider = pd2Var != null ? pd2Var.getResourcesProvider() : null;
        this.f0 = q2g.e(resourcesProvider, xu9Var.D());
        this.d0.k(q2g.a(resourcesProvider, xu9Var.D()));
        this.j0.b(this.d0);
        this.j0.q(true);
        w1g w1gVar = (w1g) z1g.a.get(this.c0.url);
        if (w1gVar != null) {
            w1gVar.w = this;
        }
        z1g.u(this.d0);
        boolean z = this.t0 && (dc7Var = xu9Var.b) != null && dc7Var.M1;
        this.t0 = false;
        if (z || l0() != this.o0) {
            nm.h3(new f18((Object) this, z, (byte) 8));
        }
    }

    @Override // j2g
    public final void setCursor(String str) {
        View view = this.b0;
        if (view == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        kj0.m(view, str);
    }

    public final void t0() {
        if (this.k0) {
            this.k0 = false;
            nm.r(this.n0);
            this.j0.q(false);
            this.j0.r();
            f2g f2gVar = this.d0;
            if (f2gVar != null) {
                z1g.r(f2gVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
