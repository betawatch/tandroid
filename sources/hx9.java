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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hx9 extends wu9 implements jfd {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public ffd a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public kfd g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final gx9 k0;
    public int l0;
    public int m0;
    public String n0;
    public wfd o0;
    public azb[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    /* JADX WARN: Removed duplicated region for block: B:43:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hx9(aw9 aw9Var, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(aw9Var, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.d0 = new Path();
        this.e0 = new float[8];
        this.f0 = v0.incrementAndGet();
        this.k0 = new gx9(this, (byte) 0);
        this.Z = pageblockembed;
        this.b0 = z;
        this.a0 = zed.h(pageblockembed.url);
        this.l0 = l0();
        String j = zed.j(pageblockembed.url, this.a0, v0());
        this.n0 = j;
        if (j.equals("placeholder") || this.n0.startsWith("cache of width")) {
            bm.g3(new ot5(pageblockembed.url, v0(), aw9Var.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = zed.a;
        wed wedVar = (wed) concurrentHashMap.get(str);
        hx9 hx9Var = wedVar == null ? null : wedVar.w;
        if (hx9Var != null && hx9Var != this && hx9Var.l0 != this.l0) {
            p0(hx9Var.l0, "new layout, width " + Math.round(hx9Var.v0() / bm.p) + " -> " + Math.round(v0() / bm.p), hx9Var.n0, false);
        }
        wed wedVar2 = (wed) concurrentHashMap.get(pageblockembed.url);
        if (wedVar2 != null) {
            wedVar2.w = this;
        }
        fc7 fc7Var = this.a.b;
        if (this.a0 == null || fc7Var == null || fc7Var.k == null) {
            return;
        }
        if ((fc7Var.Y2() && !fc7Var.Y3()) || (!TextUtils.isEmpty(fc7Var.k.message) && !fc7Var.k.invert_media)) {
            this.a0.j(0.0f, 0.0f, false);
            return;
        }
        if (!fc7Var.r1) {
            TLRPC.Message message2 = fc7Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || fc7Var.i3())) {
                z2 = true;
                String c4 = yd2.c4(fc7Var, fc7Var, z2, fc7Var.k.edit_date);
                paint = p0c.N2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(bm.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(c4));
                message = fc7Var.k;
                if ((message.flags & 1024) != 0 && p0c.G3 != null) {
                    String S = wi6.S(null, Math.max(1, message.views));
                    Drawable drawable = p0c.G3;
                    ceil = (int) ((((paint.getTextSize() - bm.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + bm.M(10.0f) + ceil);
                }
                this.a0.j(m0(bm.M(23.0f)), m0(u0(ceil, fc7Var.Y3())), false);
            }
        }
        z2 = false;
        String c42 = yd2.c4(fc7Var, fc7Var, z2, fc7Var.k.edit_date);
        paint = p0c.N2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(c42));
        message = fc7Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = wi6.S(null, Math.max(1, message.views));
            Drawable drawable2 = p0c.G3;
            ceil = (int) ((((paint.getTextSize() - bm.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + bm.M(10.0f) + ceil);
        }
        this.a0.j(m0(bm.M(23.0f)), m0(u0(ceil, fc7Var.Y3())), false);
    }

    public static int k0() {
        int i = hqa.V0;
        return (bm.M(9.0f) + (i >= 15 ? bm.M(2.0f) : i >= 11 ? bm.M(1.0f) : 0)) - bm.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / bm.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return bm.M(4.0f) + bm.M(6.0f) + i + (bm.M(hqa.V0 < 10 ? 4.0f : 6.0f) << 1) + (z ? bm.M(20.0f) : 0);
    }

    @Override // wu9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override // wu9
    public final azb[] M() {
        return this.p0;
    }

    @Override // wu9
    public final boolean R() {
        kfd kfdVar = this.g0;
        if (kfdVar == null || !this.h0 || !kfdVar.w || (kfdVar.L & 3) == 2) {
            return false;
        }
        return kfdVar.z || kfdVar.o();
    }

    @Override // wu9
    public final void U() {
        ffd ffdVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (ffdVar == null) {
            ffdVar = zed.h(pageblockembed.url);
            this.a0 = ffdVar;
        }
        if (ffdVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new kfd(this, bm.p);
        }
        wed wedVar = (wed) zed.a.get(pageblockembed.url);
        if (wedVar != null) {
            ArrayList arrayList = wedVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (zed.p(arrayList) != this) {
                kfd kfdVar = this.g0;
                ffd ffdVar2 = this.a0;
                kfdVar.r();
                kfdVar.p = ffdVar2;
                kfdVar.r = ffdVar2 != null;
                return;
            }
            hx9 hx9Var = wedVar.y;
            wedVar.y = this;
            if (hx9Var != null && hx9Var != this && hx9Var.h0 && hx9Var.g0 != null) {
                hx9Var.t0();
                kfd kfdVar2 = hx9Var.g0;
                ffd ffdVar3 = hx9Var.a0;
                kfdVar2.r();
                kfdVar2.p = ffdVar3;
                kfdVar2.r = ffdVar3 != null;
                View view = hx9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // wu9
    public final void W() {
        kfd kfdVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            wed wedVar = (wed) zed.a.get(this.Z.url);
            if (wedVar != null) {
                ArrayList arrayList = wedVar.x;
                arrayList.remove(this);
                if (wedVar.y == this) {
                    hx9 p = zed.p(arrayList);
                    wedVar.y = p;
                    if (p == null || p.h0 || p.Y == null || (kfdVar = p.g0) == null || p.a0 == null) {
                        return;
                    }
                    kfdVar.r();
                    p.s0();
                    p.Y.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // wu9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        yd2 yd2Var;
        if (this.g0 == null) {
            return;
        }
        int i2 = this.c0;
        aw9 aw9Var = this.a;
        yd2 yd2Var2 = aw9Var.E;
        fe2 fe2Var = null;
        if (i2 != rfd.e(yd2Var2 != null ? yd2Var2.getResourcesProvider() : null, aw9Var.D())) {
            yd2 yd2Var3 = aw9Var.E;
            k0c resourcesProvider = yd2Var3 != null ? yd2Var3.getResourcesProvider() : null;
            this.c0 = rfd.e(resourcesProvider, aw9Var.D());
            this.a0.k(rfd.a(resourcesProvider, aw9Var.D()));
        }
        this.m0 = S() ? 0 : Math.max(0, Math.min(k0(), aw9Var.S - bm.M(2.0f)));
        int v02 = v0();
        float f3 = this.l0;
        if (this.r0 != 0 && (yd2Var = aw9Var.E) != null) {
            fe2Var = yd2Var.getTransitionParams();
        }
        if (fe2Var != null) {
            if (fe2Var.x0) {
                this.s0 = true;
                f2 = fe2Var.k0 + 0.0f;
                f3 += fe2Var.j0;
                f = j0() ? fe2Var.j0 : fe2Var.k0;
                if (j0()) {
                    f += this.l0 - l0();
                }
                this.u0 = f3;
                canvas.save();
                canvas.translate(-this.m0, 0.0f);
                this.d0.rewind();
                i = hqa.V0;
                if (i > 2) {
                    i -= 2;
                }
                int M = bm.M(i);
                int min = Math.min(bm.M(3.0f), M);
                boolean z = this.b0;
                float f4 = (z || aw9Var.A() || (!aw9Var.D() && aw9Var.F())) ? min : M;
                float f5 = (z || (aw9Var.D() && aw9Var.F())) ? min : M;
                float[] fArr = this.e0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.t0 || !aw9Var.D()) ? min : M;
                float f7 = (this.t0 || aw9Var.D()) ? min : M;
                fArr[5] = f7;
                fArr[4] = f7;
                fArr[7] = f6;
                fArr[6] = f6;
                RectF rectF = bm.P;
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
        i = hqa.V0;
        if (i > 2) {
        }
        int M2 = bm.M(i);
        int min2 = Math.min(bm.M(3.0f), M2);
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
        RectF rectF2 = bm.P;
        rectF2.set(0.0f, f2, v02, f3);
        this.d0.addRoundRect(rectF2, fArr2, Path.Direction.CW);
        canvas.clipPath(this.d0);
        canvas.translate(0.0f, f);
        if (this.g0.c(canvas, v02)) {
            view.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    @Override // wu9
    public final boolean Z(MotionEvent motionEvent) {
        if (this.g0 == null || !this.h0) {
            return false;
        }
        String str = this.Z.url;
        wed wedVar = zed.m(str) ? (wed) zed.a.get(str) : null;
        if (wedVar != null && wedVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.m0, 0.0f);
        try {
            return this.g0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.m0, 0.0f);
        }
    }

    @Override // jfd
    public final void d() {
        yd2 yd2Var = this.a.E;
        if (yd2Var == null || yd2Var.kb == null) {
            return;
        }
        try {
            yd2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        yd2Var.kb.z(yd2Var, yd2Var.h1, yd2Var.i1);
    }

    @Override // jfd
    public final void i() {
        ffd ffdVar = this.a0;
        pfd d = ffdVar == null ? null : ffdVar.d();
        wfd wfdVar = d == null ? null : d.g;
        if (wfdVar != this.o0) {
            this.o0 = wfdVar;
            if (wfdVar != null) {
                ArrayList arrayList = wfdVar.a;
                this.p0 = new azb[arrayList.size()];
                int i = 0;
                while (true) {
                    azb[] azbVarArr = this.p0;
                    if (i >= azbVarArr.length) {
                        break;
                    }
                    azbVarArr[i] = new tp9(this, (ufd) arrayList.get(i));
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

    @Override // jfd
    public final void j() {
        gx9 gx9Var = this.k0;
        bm.r(gx9Var);
        if (this.j0) {
            if (SystemClock.uptimeMillis() - this.i0 < 1500) {
                bm.h3(gx9Var, 200L);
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
            bm.h3(gx9Var, 1500L);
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
        ffd ffdVar = this.a0;
        ConcurrentHashMap concurrentHashMap = zed.a;
        if (ffdVar != null && ffdVar.h > 0) {
            return ffdVar.k;
        }
        wed wedVar = zed.m(str) ? (wed) zed.a.get(str) : null;
        xed xedVar = wedVar != null ? (xed) zed.b.get(wedVar.a()) : null;
        if (xedVar != null) {
            synchronized (xedVar) {
                if (!xedVar.a.isEmpty() && ((int[]) xedVar.a.get(0)).length > 2) {
                    if (((int[]) xedVar.a.get(0))[2] != 0) {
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
        return zed.c(this.Z.url, this.a0, v0());
    }

    public final float n0() {
        return this.b.top + this.u0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.m0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        String str3;
        if (l21.a) {
            long j = -1;
            long uptimeMillis = this.h0 ? SystemClock.uptimeMillis() - this.i0 : -1L;
            kfd kfdVar = this.g0;
            if (kfdVar != null && kfdVar.s != 0) {
                j = SystemClock.uptimeMillis() - kfdVar.s;
            }
            StringBuilder sb = new StringBuilder("widget height ");
            sb.append(this.Z.url.substring(10));
            sb.append(": ");
            sb.append(str);
            sb.append(", ");
            sb.append(Math.round(i / bm.p));
            sb.append(" (");
            sb.append(str2);
            sb.append(") -> ");
            sb.append(Math.round(this.l0 / bm.p));
            sb.append(" (");
            sb.append(this.n0);
            sb.append("), width ");
            sb.append(Math.round(v0() / bm.p));
            String str4 = "";
            sb.append(z ? ", animated" : "");
            sb.append(this.Y != null ? ", on screen" : ", off screen");
            sb.append(uptimeMillis >= 0 ? vu8.n(uptimeMillis, ", running ", " ms") : ", not running");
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
                str4 = vu8.n(j, ", touched ", " ms ago");
            }
            nu9.s(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.Y != null) {
            ffd ffdVar = this.a0;
            if ((ffdVar == null || ffdVar.h <= 0) && l0() != this.l0) {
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
        this.n0 = zed.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        aw9 aw9Var = this.a;
        aw9Var.P();
        fc7 fc7Var = aw9Var.b;
        if (fc7Var != null) {
            fc7Var.M1 = true;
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
        this.n0 = zed.j(this.Z.url, this.a0, v0());
        aw9 aw9Var = this.a;
        if (z3) {
            p0(i, str, str2, z);
            aw9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        fc7 fc7Var = aw9Var.b;
        if (fc7Var != null) {
            fc7Var.M1 = true;
        }
        yd2 yd2Var = aw9Var.E;
        rd2 rd2Var = aw9Var.F;
        View view = this.Y;
        if (view == null || yd2Var == null || rd2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !j0() && (yd2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) yd2Var.getParent();
            if (yd2Var.getBottom() > view2.getPaddingTop() && yd2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            rd2Var.B1(yd2Var, z2, z2);
        } else {
            rd2Var.t2(yd2Var, z2, z2);
        }
    }

    public final void s0() {
        fc7 fc7Var;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        aw9 aw9Var = this.a;
        yd2 yd2Var = aw9Var.E;
        k0c resourcesProvider = yd2Var != null ? yd2Var.getResourcesProvider() : null;
        this.c0 = rfd.e(resourcesProvider, aw9Var.D());
        this.a0.k(rfd.a(resourcesProvider, aw9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        wed wedVar = (wed) zed.a.get(this.Z.url);
        if (wedVar != null) {
            wedVar.w = this;
        }
        zed.u(this.a0);
        boolean z = this.q0 && (fc7Var = aw9Var.b) != null && fc7Var.M1;
        this.q0 = false;
        if (z || l0() != this.l0) {
            bm.g3(new n68((byte) 7, (Object) this, z));
        }
    }

    @Override // jfd
    public final void setCursor(String str) {
        View view = this.Y;
        if (view == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        ui0.l(view, str);
    }

    public final void t0() {
        if (this.h0) {
            this.h0 = false;
            bm.r(this.k0);
            this.g0.q(false);
            this.g0.r();
            ffd ffdVar = this.a0;
            if (ffdVar != null) {
                zed.r(ffdVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
