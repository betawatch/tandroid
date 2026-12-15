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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jv9 extends ys9 implements xbd {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public tbd a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public ybd g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final iv9 k0;
    public int l0;
    public int m0;
    public String n0;
    public jcd o0;
    public pwb[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    /* JADX WARN: Removed duplicated region for block: B:43:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jv9(cu9 cu9Var, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(cu9Var, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.d0 = new Path();
        this.e0 = new float[8];
        this.f0 = v0.incrementAndGet();
        this.k0 = new iv9(this, (byte) 0);
        this.Z = pageblockembed;
        this.b0 = z;
        this.a0 = nbd.h(pageblockembed.url);
        this.l0 = l0();
        String j = nbd.j(pageblockembed.url, this.a0, v0());
        this.n0 = j;
        if (j.equals("placeholder") || this.n0.startsWith("cache of width")) {
            bm.f3(new at5(pageblockembed.url, v0(), cu9Var.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = nbd.a;
        kbd kbdVar = (kbd) concurrentHashMap.get(str);
        jv9 jv9Var = kbdVar == null ? null : kbdVar.w;
        if (jv9Var != null && jv9Var != this && jv9Var.l0 != this.l0) {
            p0(jv9Var.l0, "new layout, width " + Math.round(jv9Var.v0() / bm.p) + " -> " + Math.round(v0() / bm.p), jv9Var.n0, false);
        }
        kbd kbdVar2 = (kbd) concurrentHashMap.get(pageblockembed.url);
        if (kbdVar2 != null) {
            kbdVar2.w = this;
        }
        ab7 ab7Var = this.a.b;
        if (this.a0 == null || ab7Var == null || ab7Var.k == null) {
            return;
        }
        if ((ab7Var.R2() && !ab7Var.Q3()) || (!TextUtils.isEmpty(ab7Var.k.message) && !ab7Var.k.invert_media)) {
            this.a0.j(0.0f, 0.0f, false);
            return;
        }
        if (!ab7Var.r1) {
            TLRPC.Message message2 = ab7Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || ab7Var.a3())) {
                z2 = true;
                String S3 = yd2.S3(ab7Var, ab7Var, z2, ab7Var.k.edit_date);
                paint = cyb.N2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(bm.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(S3));
                message = ab7Var.k;
                if ((message.flags & 1024) != 0 && cyb.G3 != null) {
                    String S = hi6.S(null, Math.max(1, message.views));
                    Drawable drawable = cyb.G3;
                    ceil = (int) ((((paint.getTextSize() - bm.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + bm.M(10.0f) + ceil);
                }
                this.a0.j(m0(bm.M(23.0f)), m0(u0(ceil, ab7Var.Q3())), false);
            }
        }
        z2 = false;
        String S32 = yd2.S3(ab7Var, ab7Var, z2, ab7Var.k.edit_date);
        paint = cyb.N2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(S32));
        message = ab7Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = hi6.S(null, Math.max(1, message.views));
            Drawable drawable2 = cyb.G3;
            ceil = (int) ((((paint.getTextSize() - bm.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + bm.M(10.0f) + ceil);
        }
        this.a0.j(m0(bm.M(23.0f)), m0(u0(ceil, ab7Var.Q3())), false);
    }

    public static int k0() {
        int i = goa.U0;
        return (bm.M(9.0f) + (i >= 15 ? bm.M(2.0f) : i >= 11 ? bm.M(1.0f) : 0)) - bm.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / bm.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return bm.M(4.0f) + bm.M(6.0f) + i + (bm.M(goa.U0 < 10 ? 4.0f : 6.0f) << 1) + (z ? bm.M(20.0f) : 0);
    }

    @Override // ys9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override // ys9
    public final pwb[] M() {
        return this.p0;
    }

    @Override // ys9
    public final boolean R() {
        ybd ybdVar = this.g0;
        if (ybdVar == null || !this.h0 || !ybdVar.w || (ybdVar.L & 3) == 2) {
            return false;
        }
        return ybdVar.z || ybdVar.o();
    }

    @Override // ys9
    public final void U() {
        tbd tbdVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (tbdVar == null) {
            tbdVar = nbd.h(pageblockembed.url);
            this.a0 = tbdVar;
        }
        if (tbdVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new ybd(this, bm.p);
        }
        kbd kbdVar = (kbd) nbd.a.get(pageblockembed.url);
        if (kbdVar != null) {
            ArrayList arrayList = kbdVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (nbd.p(arrayList) != this) {
                ybd ybdVar = this.g0;
                tbd tbdVar2 = this.a0;
                ybdVar.r();
                ybdVar.p = tbdVar2;
                ybdVar.r = tbdVar2 != null;
                return;
            }
            jv9 jv9Var = kbdVar.y;
            kbdVar.y = this;
            if (jv9Var != null && jv9Var != this && jv9Var.h0 && jv9Var.g0 != null) {
                jv9Var.t0();
                ybd ybdVar2 = jv9Var.g0;
                tbd tbdVar3 = jv9Var.a0;
                ybdVar2.r();
                ybdVar2.p = tbdVar3;
                ybdVar2.r = tbdVar3 != null;
                View view = jv9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // ys9
    public final void W() {
        ybd ybdVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            kbd kbdVar = (kbd) nbd.a.get(this.Z.url);
            if (kbdVar != null) {
                ArrayList arrayList = kbdVar.x;
                arrayList.remove(this);
                if (kbdVar.y == this) {
                    jv9 p = nbd.p(arrayList);
                    kbdVar.y = p;
                    if (p == null || p.h0 || p.Y == null || (ybdVar = p.g0) == null || p.a0 == null) {
                        return;
                    }
                    ybdVar.r();
                    p.s0();
                    p.Y.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // ys9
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
        cu9 cu9Var = this.a;
        yd2 yd2Var2 = cu9Var.E;
        fe2 fe2Var = null;
        if (i2 != ecd.e(yd2Var2 != null ? yd2Var2.getResourcesProvider() : null, cu9Var.D())) {
            yd2 yd2Var3 = cu9Var.E;
            yxb resourcesProvider = yd2Var3 != null ? yd2Var3.getResourcesProvider() : null;
            this.c0 = ecd.e(resourcesProvider, cu9Var.D());
            this.a0.k(ecd.a(resourcesProvider, cu9Var.D()));
        }
        this.m0 = S() ? 0 : Math.max(0, Math.min(k0(), cu9Var.S - bm.M(2.0f)));
        int v02 = v0();
        float f3 = this.l0;
        if (this.r0 != 0 && (yd2Var = cu9Var.E) != null) {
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
                i = goa.U0;
                if (i > 2) {
                    i -= 2;
                }
                int M = bm.M(i);
                int min = Math.min(bm.M(3.0f), M);
                boolean z = this.b0;
                float f4 = (z || cu9Var.A() || (!cu9Var.D() && cu9Var.F())) ? min : M;
                float f5 = (z || (cu9Var.D() && cu9Var.F())) ? min : M;
                float[] fArr = this.e0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.t0 || !cu9Var.D()) ? min : M;
                float f7 = (this.t0 || cu9Var.D()) ? min : M;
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
        i = goa.U0;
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

    @Override // ys9
    public final boolean Z(MotionEvent motionEvent) {
        if (this.g0 == null || !this.h0) {
            return false;
        }
        String str = this.Z.url;
        kbd kbdVar = nbd.m(str) ? (kbd) nbd.a.get(str) : null;
        if (kbdVar != null && kbdVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.m0, 0.0f);
        try {
            return this.g0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.m0, 0.0f);
        }
    }

    @Override // xbd
    public final void d() {
        yd2 yd2Var = this.a.E;
        if (yd2Var == null || yd2Var.kb == null) {
            return;
        }
        try {
            yd2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        yd2Var.kb.B(yd2Var, yd2Var.h1, yd2Var.i1);
    }

    @Override // xbd
    public final void h() {
        tbd tbdVar = this.a0;
        ccd d = tbdVar == null ? null : tbdVar.d();
        jcd jcdVar = d == null ? null : d.g;
        if (jcdVar != this.o0) {
            this.o0 = jcdVar;
            if (jcdVar != null) {
                ArrayList arrayList = jcdVar.a;
                this.p0 = new pwb[arrayList.size()];
                int i = 0;
                while (true) {
                    pwb[] pwbVarArr = this.p0;
                    if (i >= pwbVarArr.length) {
                        break;
                    }
                    pwbVarArr[i] = new vn9(this, (hcd) arrayList.get(i));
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

    @Override // xbd
    public final void j() {
        iv9 iv9Var = this.k0;
        bm.r(iv9Var);
        if (this.j0) {
            if (SystemClock.uptimeMillis() - this.i0 < 1500) {
                bm.g3(iv9Var, 200L);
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
            bm.g3(iv9Var, 1500L);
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
        tbd tbdVar = this.a0;
        ConcurrentHashMap concurrentHashMap = nbd.a;
        if (tbdVar != null && tbdVar.h > 0) {
            return tbdVar.k;
        }
        kbd kbdVar = nbd.m(str) ? (kbd) nbd.a.get(str) : null;
        lbd lbdVar = kbdVar != null ? (lbd) nbd.b.get(kbdVar.a()) : null;
        if (lbdVar != null) {
            synchronized (lbdVar) {
                if (!lbdVar.a.isEmpty() && ((int[]) lbdVar.a.get(0)).length > 2) {
                    if (((int[]) lbdVar.a.get(0))[2] != 0) {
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
        return nbd.c(this.Z.url, this.a0, v0());
    }

    public final float n0() {
        return this.b.top + this.u0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.m0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        String str3;
        if (o21.a) {
            long j = -1;
            long uptimeMillis = this.h0 ? SystemClock.uptimeMillis() - this.i0 : -1L;
            ybd ybdVar = this.g0;
            if (ybdVar != null && ybdVar.s != 0) {
                j = SystemClock.uptimeMillis() - ybdVar.s;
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
            sb.append(uptimeMillis >= 0 ? ct8.n(uptimeMillis, ", running ", " ms") : ", not running");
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
                str4 = ct8.n(j, ", touched ", " ms ago");
            }
            ps9.r(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.Y != null) {
            tbd tbdVar = this.a0;
            if ((tbdVar == null || tbdVar.h <= 0) && l0() != this.l0) {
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
        this.n0 = nbd.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        cu9 cu9Var = this.a;
        cu9Var.P();
        ab7 ab7Var = cu9Var.b;
        if (ab7Var != null) {
            ab7Var.M1 = true;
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
        this.n0 = nbd.j(this.Z.url, this.a0, v0());
        cu9 cu9Var = this.a;
        if (z3) {
            p0(i, str, str2, z);
            cu9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        ab7 ab7Var = cu9Var.b;
        if (ab7Var != null) {
            ab7Var.M1 = true;
        }
        yd2 yd2Var = cu9Var.E;
        sd2 sd2Var = cu9Var.F;
        View view = this.Y;
        if (view == null || yd2Var == null || sd2Var == null) {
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
            sd2Var.H1(yd2Var, z2, z2);
        } else {
            sd2Var.u2(yd2Var, z2, z2);
        }
    }

    public final void s0() {
        ab7 ab7Var;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        cu9 cu9Var = this.a;
        yd2 yd2Var = cu9Var.E;
        yxb resourcesProvider = yd2Var != null ? yd2Var.getResourcesProvider() : null;
        this.c0 = ecd.e(resourcesProvider, cu9Var.D());
        this.a0.k(ecd.a(resourcesProvider, cu9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        kbd kbdVar = (kbd) nbd.a.get(this.Z.url);
        if (kbdVar != null) {
            kbdVar.w = this;
        }
        nbd.u(this.a0);
        boolean z = this.q0 && (ab7Var = cu9Var.b) != null && ab7Var.M1;
        this.q0 = false;
        if (z || l0() != this.l0) {
            bm.f3(new hc8((byte) 6, (Object) this, z));
        }
    }

    @Override // xbd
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
            tbd tbdVar = this.a0;
            if (tbdVar != null) {
                nbd.r(tbdVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
