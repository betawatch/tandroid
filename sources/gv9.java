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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gv9 extends vs9 implements obd {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public kbd a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public pbd g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final fv9 k0;
    public int l0;
    public int m0;
    public String n0;
    public acd o0;
    public iwb[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    /* JADX WARN: Removed duplicated region for block: B:43:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gv9(zt9 zt9Var, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(zt9Var, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.d0 = new Path();
        this.e0 = new float[8];
        this.f0 = v0.incrementAndGet();
        this.k0 = new fv9(this, (byte) 0);
        this.Z = pageblockembed;
        this.b0 = z;
        this.a0 = ebd.h(pageblockembed.url);
        this.l0 = l0();
        String j = ebd.j(pageblockembed.url, this.a0, v0());
        this.n0 = j;
        if (j.equals("placeholder") || this.n0.startsWith("cache of width")) {
            bm.f3(new ys5(pageblockembed.url, v0(), zt9Var.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = ebd.a;
        bbd bbdVar = (bbd) concurrentHashMap.get(str);
        gv9 gv9Var = bbdVar == null ? null : bbdVar.w;
        if (gv9Var != null && gv9Var != this && gv9Var.l0 != this.l0) {
            p0(gv9Var.l0, "new layout, width " + Math.round(gv9Var.v0() / bm.p) + " -> " + Math.round(v0() / bm.p), gv9Var.n0, false);
        }
        bbd bbdVar2 = (bbd) concurrentHashMap.get(pageblockembed.url);
        if (bbdVar2 != null) {
            bbdVar2.w = this;
        }
        xa7 xa7Var = this.a.b;
        if (this.a0 == null || xa7Var == null || xa7Var.k == null) {
            return;
        }
        if ((xa7Var.R2() && !xa7Var.Q3()) || (!TextUtils.isEmpty(xa7Var.k.message) && !xa7Var.k.invert_media)) {
            this.a0.j(0.0f, 0.0f, false);
            return;
        }
        if (!xa7Var.r1) {
            TLRPC.Message message2 = xa7Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || xa7Var.a3())) {
                z2 = true;
                String R3 = yd2.R3(xa7Var, xa7Var, z2, xa7Var.k.edit_date);
                paint = vxb.N2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(bm.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(R3));
                message = xa7Var.k;
                if ((message.flags & 1024) != 0 && vxb.G3 != null) {
                    String S = fi6.S(null, Math.max(1, message.views));
                    Drawable drawable = vxb.G3;
                    ceil = (int) ((((paint.getTextSize() - bm.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + bm.M(10.0f) + ceil);
                }
                this.a0.j(m0(bm.M(23.0f)), m0(u0(ceil, xa7Var.Q3())), false);
            }
        }
        z2 = false;
        String R32 = yd2.R3(xa7Var, xa7Var, z2, xa7Var.k.edit_date);
        paint = vxb.N2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(R32));
        message = xa7Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = fi6.S(null, Math.max(1, message.views));
            Drawable drawable2 = vxb.G3;
            ceil = (int) ((((paint.getTextSize() - bm.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + bm.M(10.0f) + ceil);
        }
        this.a0.j(m0(bm.M(23.0f)), m0(u0(ceil, xa7Var.Q3())), false);
    }

    public static int k0() {
        int i = doa.U0;
        return (bm.M(9.0f) + (i >= 15 ? bm.M(2.0f) : i >= 11 ? bm.M(1.0f) : 0)) - bm.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / bm.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return bm.M(4.0f) + bm.M(6.0f) + i + (bm.M(doa.U0 < 10 ? 4.0f : 6.0f) << 1) + (z ? bm.M(20.0f) : 0);
    }

    @Override // vs9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override // vs9
    public final iwb[] M() {
        return this.p0;
    }

    @Override // vs9
    public final boolean R() {
        pbd pbdVar = this.g0;
        if (pbdVar == null || !this.h0 || !pbdVar.w || (pbdVar.L & 3) == 2) {
            return false;
        }
        return pbdVar.z || pbdVar.o();
    }

    @Override // vs9
    public final void U() {
        kbd kbdVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (kbdVar == null) {
            kbdVar = ebd.h(pageblockembed.url);
            this.a0 = kbdVar;
        }
        if (kbdVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new pbd(this, bm.p);
        }
        bbd bbdVar = (bbd) ebd.a.get(pageblockembed.url);
        if (bbdVar != null) {
            ArrayList arrayList = bbdVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (ebd.p(arrayList) != this) {
                pbd pbdVar = this.g0;
                kbd kbdVar2 = this.a0;
                pbdVar.r();
                pbdVar.p = kbdVar2;
                pbdVar.r = kbdVar2 != null;
                return;
            }
            gv9 gv9Var = bbdVar.y;
            bbdVar.y = this;
            if (gv9Var != null && gv9Var != this && gv9Var.h0 && gv9Var.g0 != null) {
                gv9Var.t0();
                pbd pbdVar2 = gv9Var.g0;
                kbd kbdVar3 = gv9Var.a0;
                pbdVar2.r();
                pbdVar2.p = kbdVar3;
                pbdVar2.r = kbdVar3 != null;
                View view = gv9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // vs9
    public final void W() {
        pbd pbdVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            bbd bbdVar = (bbd) ebd.a.get(this.Z.url);
            if (bbdVar != null) {
                ArrayList arrayList = bbdVar.x;
                arrayList.remove(this);
                if (bbdVar.y == this) {
                    gv9 p = ebd.p(arrayList);
                    bbdVar.y = p;
                    if (p == null || p.h0 || p.Y == null || (pbdVar = p.g0) == null || p.a0 == null) {
                        return;
                    }
                    pbdVar.r();
                    p.s0();
                    p.Y.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // vs9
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
        zt9 zt9Var = this.a;
        yd2 yd2Var2 = zt9Var.E;
        fe2 fe2Var = null;
        if (i2 != vbd.e(yd2Var2 != null ? yd2Var2.getResourcesProvider() : null, zt9Var.D())) {
            yd2 yd2Var3 = zt9Var.E;
            rxb resourcesProvider = yd2Var3 != null ? yd2Var3.getResourcesProvider() : null;
            this.c0 = vbd.e(resourcesProvider, zt9Var.D());
            this.a0.k(vbd.a(resourcesProvider, zt9Var.D()));
        }
        this.m0 = S() ? 0 : Math.max(0, Math.min(k0(), zt9Var.S - bm.M(2.0f)));
        int v02 = v0();
        float f3 = this.l0;
        if (this.r0 != 0 && (yd2Var = zt9Var.E) != null) {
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
                i = doa.U0;
                if (i > 2) {
                    i -= 2;
                }
                int M = bm.M(i);
                int min = Math.min(bm.M(3.0f), M);
                boolean z = this.b0;
                float f4 = (z || zt9Var.A() || (!zt9Var.D() && zt9Var.F())) ? min : M;
                float f5 = (z || (zt9Var.D() && zt9Var.F())) ? min : M;
                float[] fArr = this.e0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.t0 || !zt9Var.D()) ? min : M;
                float f7 = (this.t0 || zt9Var.D()) ? min : M;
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
        i = doa.U0;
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

    @Override // vs9
    public final boolean Z(MotionEvent motionEvent) {
        if (this.g0 == null || !this.h0) {
            return false;
        }
        String str = this.Z.url;
        bbd bbdVar = ebd.m(str) ? (bbd) ebd.a.get(str) : null;
        if (bbdVar != null && bbdVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.m0, 0.0f);
        try {
            return this.g0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.m0, 0.0f);
        }
    }

    @Override // obd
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

    @Override // obd
    public final void h() {
        kbd kbdVar = this.a0;
        tbd d = kbdVar == null ? null : kbdVar.d();
        acd acdVar = d == null ? null : d.g;
        if (acdVar != this.o0) {
            this.o0 = acdVar;
            if (acdVar != null) {
                ArrayList arrayList = acdVar.a;
                this.p0 = new iwb[arrayList.size()];
                int i = 0;
                while (true) {
                    iwb[] iwbVarArr = this.p0;
                    if (i >= iwbVarArr.length) {
                        break;
                    }
                    iwbVarArr[i] = new sn9(this, (ybd) arrayList.get(i));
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

    @Override // obd
    public final void j() {
        fv9 fv9Var = this.k0;
        bm.r(fv9Var);
        if (this.j0) {
            if (SystemClock.uptimeMillis() - this.i0 < 1500) {
                bm.g3(fv9Var, 200L);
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
            bm.g3(fv9Var, 1500L);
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
        kbd kbdVar = this.a0;
        ConcurrentHashMap concurrentHashMap = ebd.a;
        if (kbdVar != null && kbdVar.h > 0) {
            return kbdVar.k;
        }
        bbd bbdVar = ebd.m(str) ? (bbd) ebd.a.get(str) : null;
        cbd cbdVar = bbdVar != null ? (cbd) ebd.b.get(bbdVar.a()) : null;
        if (cbdVar != null) {
            synchronized (cbdVar) {
                if (!cbdVar.a.isEmpty() && ((int[]) cbdVar.a.get(0)).length > 2) {
                    if (((int[]) cbdVar.a.get(0))[2] != 0) {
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
        return ebd.c(this.Z.url, this.a0, v0());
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
            pbd pbdVar = this.g0;
            if (pbdVar != null && pbdVar.s != 0) {
                j = SystemClock.uptimeMillis() - pbdVar.s;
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
            sb.append(uptimeMillis >= 0 ? zs8.n(uptimeMillis, ", running ", " ms") : ", not running");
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
                str4 = zs8.n(j, ", touched ", " ms ago");
            }
            ms9.r(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.Y != null) {
            kbd kbdVar = this.a0;
            if ((kbdVar == null || kbdVar.h <= 0) && l0() != this.l0) {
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
        this.n0 = ebd.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        zt9 zt9Var = this.a;
        zt9Var.P();
        xa7 xa7Var = zt9Var.b;
        if (xa7Var != null) {
            xa7Var.M1 = true;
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
        this.n0 = ebd.j(this.Z.url, this.a0, v0());
        zt9 zt9Var = this.a;
        if (z3) {
            p0(i, str, str2, z);
            zt9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        xa7 xa7Var = zt9Var.b;
        if (xa7Var != null) {
            xa7Var.M1 = true;
        }
        yd2 yd2Var = zt9Var.E;
        sd2 sd2Var = zt9Var.F;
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
        xa7 xa7Var;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        zt9 zt9Var = this.a;
        yd2 yd2Var = zt9Var.E;
        rxb resourcesProvider = yd2Var != null ? yd2Var.getResourcesProvider() : null;
        this.c0 = vbd.e(resourcesProvider, zt9Var.D());
        this.a0.k(vbd.a(resourcesProvider, zt9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        bbd bbdVar = (bbd) ebd.a.get(this.Z.url);
        if (bbdVar != null) {
            bbdVar.w = this;
        }
        ebd.u(this.a0);
        boolean z = this.q0 && (xa7Var = zt9Var.b) != null && xa7Var.M1;
        this.q0 = false;
        if (z || l0() != this.l0) {
            bm.f3(new ec8((byte) 6, (Object) this, z));
        }
    }

    @Override // obd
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
            kbd kbdVar = this.a0;
            if (kbdVar != null) {
                ebd.r(kbdVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
