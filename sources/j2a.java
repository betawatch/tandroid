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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class j2a extends yz9 implements lmd {
    public static final AtomicInteger y0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed c0;
    public hmd d0;
    public final boolean e0;
    public int f0;
    private final Path g0;
    public final float[] h0;
    public final int i0;
    public mmd j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final w0a n0;
    public int o0;
    public int p0;
    public String q0;
    public xmd r0;
    public u4c[] s0;
    public boolean t0;
    public long u0;
    public boolean v0;
    public boolean w0;
    public float x0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j2a(d1a d1aVar, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(d1aVar, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.g0 = new Path();
        this.h0 = new float[8];
        this.i0 = y0.incrementAndGet();
        this.n0 = new w0a(this, (byte) 2);
        this.c0 = pageblockembed;
        this.e0 = z;
        this.d0 = amd.h(pageblockembed.url);
        this.o0 = l0();
        String j = amd.j(pageblockembed.url, this.d0, v0());
        this.q0 = j;
        if (j.equals("placeholder") || this.q0.startsWith("cache of width")) {
            cm.f3(new yx5(pageblockembed.url, v0(), d1aVar.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = amd.a;
        xld xldVar = (xld) concurrentHashMap.get(str);
        j2a j2aVar = xldVar == null ? null : xldVar.w;
        if (j2aVar != null && j2aVar != this && j2aVar.o0 != this.o0) {
            p0(j2aVar.o0, "new layout, width " + Math.round(j2aVar.v0() / cm.p) + " -> " + Math.round(v0() / cm.p), j2aVar.q0, false);
        }
        xld xldVar2 = (xld) concurrentHashMap.get(pageblockembed.url);
        if (xldVar2 != null) {
            xldVar2.w = this;
        }
        ug7 ug7Var = this.a.b;
        if (this.d0 == null || ug7Var == null || ug7Var.k == null) {
            return;
        }
        if ((ug7Var.U2() && !ug7Var.T3()) || (!TextUtils.isEmpty(ug7Var.k.message) && !ug7Var.k.invert_media)) {
            this.d0.j(0.0f, 0.0f, false);
            return;
        }
        if (!ug7Var.r1) {
            TLRPC.Message message2 = ug7Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || ug7Var.d3())) {
                z2 = true;
                String U3 = bf2.U3(ug7Var, ug7Var, z2, ug7Var.k.edit_date);
                paint = j6c.N2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(cm.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(U3));
                message = ug7Var.k;
                if ((message.flags & 1024) != 0 && j6c.G3 != null) {
                    String S = on6.S(null, Math.max(1, message.views));
                    Drawable drawable = j6c.G3;
                    ceil = (int) ((((paint.getTextSize() - cm.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + cm.M(10.0f) + ceil);
                }
                this.d0.j(m0(cm.M(23.0f)), m0(u0(ceil, ug7Var.T3())), false);
            }
        }
        z2 = false;
        String U32 = bf2.U3(ug7Var, ug7Var, z2, ug7Var.k.edit_date);
        paint = j6c.N2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(U32));
        message = ug7Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = on6.S(null, Math.max(1, message.views));
            Drawable drawable2 = j6c.G3;
            ceil = (int) ((((paint.getTextSize() - cm.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + cm.M(10.0f) + ceil);
        }
        this.d0.j(m0(cm.M(23.0f)), m0(u0(ceil, ug7Var.T3())), false);
    }

    public static int k0() {
        int i = hwa.U0;
        return (cm.M(9.0f) + (i >= 15 ? cm.M(2.0f) : i >= 11 ? cm.M(1.0f) : 0)) - cm.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / cm.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return cm.M(4.0f) + cm.M(6.0f) + i + (cm.M(hwa.U0 < 10 ? 4.0f : 6.0f) << 1) + (z ? cm.M(20.0f) : 0);
    }

    @Override // yz9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.o0 + rect.bottom;
    }

    @Override // yz9
    public final u4c[] M() {
        return this.s0;
    }

    @Override // yz9
    public final boolean Q() {
        mmd mmdVar = this.j0;
        if (mmdVar == null || !this.k0 || !mmdVar.w || (mmdVar.L & 3) == 2) {
            return false;
        }
        return mmdVar.z || mmdVar.o();
    }

    @Override // yz9
    public final void U() {
        hmd hmdVar = this.d0;
        TL_iv.pageBlockEmbed pageblockembed = this.c0;
        if (hmdVar == null) {
            hmdVar = amd.h(pageblockembed.url);
            this.d0 = hmdVar;
        }
        if (hmdVar == null) {
            return;
        }
        if (this.j0 == null) {
            this.j0 = new mmd(this, cm.p);
        }
        xld xldVar = (xld) amd.a.get(pageblockembed.url);
        if (xldVar != null) {
            ArrayList arrayList = xldVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (amd.p(arrayList) != this) {
                mmd mmdVar = this.j0;
                hmd hmdVar2 = this.d0;
                mmdVar.r();
                mmdVar.p = hmdVar2;
                mmdVar.r = hmdVar2 != null;
                return;
            }
            j2a j2aVar = xldVar.y;
            xldVar.y = this;
            if (j2aVar != null && j2aVar != this && j2aVar.k0 && j2aVar.j0 != null) {
                j2aVar.t0();
                mmd mmdVar2 = j2aVar.j0;
                hmd hmdVar3 = j2aVar.d0;
                mmdVar2.r();
                mmdVar2.p = hmdVar3;
                mmdVar2.r = hmdVar3 != null;
                View view = j2aVar.b0;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // yz9
    public final void W() {
        mmd mmdVar;
        if (this.j0 != null) {
            t0();
            this.j0.r();
            xld xldVar = (xld) amd.a.get(this.c0.url);
            if (xldVar != null) {
                ArrayList arrayList = xldVar.x;
                arrayList.remove(this);
                if (xldVar.y == this) {
                    j2a p = amd.p(arrayList);
                    xldVar.y = p;
                    if (p == null || p.k0 || p.b0 == null || (mmdVar = p.j0) == null || p.d0 == null) {
                        return;
                    }
                    mmdVar.r();
                    p.s0();
                    p.b0.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // yz9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        bf2 bf2Var;
        if (this.j0 == null) {
            return;
        }
        int i2 = this.f0;
        d1a d1aVar = this.a;
        bf2 bf2Var2 = d1aVar.E;
        if2 if2Var = null;
        if (i2 != smd.e(bf2Var2 != null ? bf2Var2.getResourcesProvider() : null, d1aVar.D())) {
            bf2 bf2Var3 = d1aVar.E;
            f6c resourcesProvider = bf2Var3 != null ? bf2Var3.getResourcesProvider() : null;
            this.f0 = smd.e(resourcesProvider, d1aVar.D());
            this.d0.k(smd.a(resourcesProvider, d1aVar.D()));
        }
        this.p0 = R() ? 0 : Math.max(0, Math.min(k0(), d1aVar.S - cm.M(2.0f)));
        int v0 = v0();
        float f3 = this.o0;
        if (this.u0 != 0 && (bf2Var = d1aVar.E) != null) {
            if2Var = bf2Var.getTransitionParams();
        }
        if (if2Var != null) {
            if (if2Var.x0) {
                this.v0 = true;
                f2 = if2Var.k0 + 0.0f;
                f3 += if2Var.j0;
                f = j0() ? if2Var.j0 : if2Var.k0;
                if (j0()) {
                    f += this.o0 - l0();
                }
                this.x0 = f3;
                canvas.save();
                canvas.translate(-this.p0, 0.0f);
                this.g0.rewind();
                i = hwa.U0;
                if (i > 2) {
                    i -= 2;
                }
                int M = cm.M(i);
                int min = Math.min(cm.M(3.0f), M);
                boolean z = this.e0;
                float f4 = (z || d1aVar.A() || (!d1aVar.D() && d1aVar.F())) ? min : M;
                float f5 = (z || (d1aVar.D() && d1aVar.F())) ? min : M;
                float[] fArr = this.h0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.w0 || !d1aVar.D()) ? min : M;
                float f7 = (this.w0 || d1aVar.D()) ? min : M;
                fArr[5] = f7;
                fArr[4] = f7;
                fArr[7] = f6;
                fArr[6] = f6;
                RectF rectF = cm.P;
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
        i = hwa.U0;
        if (i > 2) {
        }
        int M2 = cm.M(i);
        int min2 = Math.min(cm.M(3.0f), M2);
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
        RectF rectF2 = cm.P;
        rectF2.set(0.0f, f2, v0, f3);
        this.g0.addRoundRect(rectF2, fArr2, Path.Direction.CW);
        canvas.clipPath(this.g0);
        canvas.translate(0.0f, f);
        if (this.j0.c(canvas, v0)) {
            view.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    @Override // yz9
    public final boolean Z(MotionEvent motionEvent) {
        if (this.j0 == null || !this.k0) {
            return false;
        }
        String str = this.c0.url;
        xld xldVar = amd.m(str) ? (xld) amd.a.get(str) : null;
        if (xldVar != null && xldVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.p0, 0.0f);
        try {
            return this.j0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.p0, 0.0f);
        }
    }

    @Override // lmd
    public final void d() {
        bf2 bf2Var = this.a.E;
        if (bf2Var == null || bf2Var.rb == null) {
            return;
        }
        try {
            bf2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        bf2Var.rb.v(bf2Var, bf2Var.k1, bf2Var.l1);
    }

    @Override // lmd
    public final void h() {
        hmd hmdVar = this.d0;
        qmd d = hmdVar == null ? null : hmdVar.d();
        xmd xmdVar = d == null ? null : d.g;
        if (xmdVar != this.r0) {
            this.r0 = xmdVar;
            if (xmdVar != null) {
                ArrayList arrayList = xmdVar.a;
                this.s0 = new u4c[arrayList.size()];
                int i = 0;
                while (true) {
                    u4c[] u4cVarArr = this.s0;
                    if (i >= u4cVarArr.length) {
                        break;
                    }
                    u4cVarArr[i] = new vu9(this, (vmd) arrayList.get(i));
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

    @Override // lmd
    public final void j() {
        w0a w0aVar = this.n0;
        cm.r(w0aVar);
        if (this.m0) {
            if (SystemClock.uptimeMillis() - this.l0 < 1500) {
                cm.g3(w0aVar, 200L);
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
            cm.g3(w0aVar, 1500L);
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
        hmd hmdVar = this.d0;
        ConcurrentHashMap concurrentHashMap = amd.a;
        if (hmdVar != null && hmdVar.h > 0) {
            return hmdVar.k;
        }
        xld xldVar = amd.m(str) ? (xld) amd.a.get(str) : null;
        yld yldVar = xldVar != null ? (yld) amd.b.get(xldVar.a()) : null;
        if (yldVar != null) {
            synchronized (yldVar) {
                if (!yldVar.a.isEmpty() && ((int[]) yldVar.a.get(0)).length > 2) {
                    if (((int[]) yldVar.a.get(0))[2] != 0) {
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
        return amd.c(this.c0.url, this.d0, v0());
    }

    public final float n0() {
        return this.b.top + this.x0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.p0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        String str3;
        if (g31.a) {
            long j = -1;
            long uptimeMillis = this.k0 ? SystemClock.uptimeMillis() - this.l0 : -1L;
            mmd mmdVar = this.j0;
            if (mmdVar != null && mmdVar.s != 0) {
                j = SystemClock.uptimeMillis() - mmdVar.s;
            }
            StringBuilder sb = new StringBuilder("widget height ");
            sb.append(this.c0.url.substring(10));
            sb.append(": ");
            sb.append(str);
            sb.append(", ");
            sb.append(Math.round(i / cm.p));
            sb.append(" (");
            sb.append(str2);
            sb.append(") -> ");
            sb.append(Math.round(this.o0 / cm.p));
            sb.append(" (");
            sb.append(this.q0);
            sb.append("), width ");
            sb.append(Math.round(v0() / cm.p));
            String str4 = "";
            sb.append(z ? ", animated" : "");
            sb.append(this.b0 != null ? ", on screen" : ", off screen");
            sb.append(uptimeMillis >= 0 ? wz8.n(uptimeMillis, ", running ", " ms") : ", not running");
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
                str4 = wz8.n(j, ", touched ", " ms ago");
            }
            le9.s(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.b0 != null) {
            hmd hmdVar = this.d0;
            if ((hmdVar == null || hmdVar.h <= 0) && l0() != this.o0) {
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
        this.q0 = amd.j(this.c0.url, this.d0, v0());
        p0(i, "away: ".concat(str), str2, false);
        d1a d1aVar = this.a;
        d1aVar.P();
        ug7 ug7Var = d1aVar.b;
        if (ug7Var != null) {
            ug7Var.M1 = true;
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
        this.q0 = amd.j(this.c0.url, this.d0, v0());
        d1a d1aVar = this.a;
        if (z3) {
            p0(i, str, str2, z);
            d1aVar.P();
            if (z) {
                this.u0 = SystemClock.uptimeMillis();
                this.v0 = false;
            }
        }
        ug7 ug7Var = d1aVar.b;
        if (ug7Var != null) {
            ug7Var.M1 = true;
        }
        bf2 bf2Var = d1aVar.E;
        ve2 ve2Var = d1aVar.F;
        View view = this.b0;
        if (view == null || bf2Var == null || ve2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !j0() && (bf2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) bf2Var.getParent();
            if (bf2Var.getBottom() > view2.getPaddingTop() && bf2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            ve2Var.q1(bf2Var, z2, z2);
        } else {
            ve2Var.a2(bf2Var, z2, z2);
        }
    }

    public final void s0() {
        ug7 ug7Var;
        this.k0 = true;
        this.l0 = SystemClock.uptimeMillis();
        this.m0 = this.d0.e();
        this.d0.m(v0());
        d1a d1aVar = this.a;
        bf2 bf2Var = d1aVar.E;
        f6c resourcesProvider = bf2Var != null ? bf2Var.getResourcesProvider() : null;
        this.f0 = smd.e(resourcesProvider, d1aVar.D());
        this.d0.k(smd.a(resourcesProvider, d1aVar.D()));
        this.j0.b(this.d0);
        this.j0.q(true);
        xld xldVar = (xld) amd.a.get(this.c0.url);
        if (xldVar != null) {
            xldVar.w = this;
        }
        amd.u(this.d0);
        boolean z = this.t0 && (ug7Var = d1aVar.b) != null && ug7Var.M1;
        this.t0 = false;
        if (z || l0() != this.o0) {
            cm.f3(new lb8((byte) 7, (Object) this, z));
        }
    }

    @Override // lmd
    public final void setCursor(String str) {
        View view = this.b0;
        if (view == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        gj0.l(view, str);
    }

    public final void t0() {
        if (this.k0) {
            this.k0 = false;
            cm.r(this.n0);
            this.j0.q(false);
            this.j0.r();
            hmd hmdVar = this.d0;
            if (hmdVar != null) {
                amd.r(hmdVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
