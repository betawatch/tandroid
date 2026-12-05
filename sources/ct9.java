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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ct9 extends rq9 implements d9d {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public z8d a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public e9d g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final l79 k0;
    public int l0;
    public int m0;
    public String n0;
    public p9d o0;
    public wtb[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ct9(vr9 vr9Var, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(vr9Var, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.d0 = new Path();
        this.e0 = new float[8];
        this.f0 = v0.incrementAndGet();
        this.k0 = new l79(this, (byte) 23);
        this.Z = pageblockembed;
        this.b0 = z;
        this.a0 = t8d.h(pageblockembed.url);
        this.l0 = l0();
        String j = t8d.j(pageblockembed.url, this.a0, v0());
        this.n0 = j;
        if (j.equals("placeholder") || this.n0.startsWith("cache of width")) {
            pl.e3(new tq5(pageblockembed.url, v0(), vr9Var.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = t8d.a;
        q8d q8dVar = (q8d) concurrentHashMap.get(str);
        ct9 ct9Var = q8dVar == null ? null : q8dVar.w;
        if (ct9Var != null && ct9Var != this && ct9Var.l0 != this.l0) {
            p0(ct9Var.l0, "new layout, width " + Math.round(ct9Var.v0() / pl.p) + " -> " + Math.round(v0() / pl.p), ct9Var.n0, false);
        }
        q8d q8dVar2 = (q8d) concurrentHashMap.get(pageblockembed.url);
        if (q8dVar2 != null) {
            q8dVar2.w = this;
        }
        e97 e97Var = this.a.b;
        if (this.a0 == null || e97Var == null || e97Var.k == null) {
            return;
        }
        if ((e97Var.Q2() && !e97Var.P3()) || (!TextUtils.isEmpty(e97Var.k.message) && !e97Var.k.invert_media)) {
            this.a0.j(0.0f, 0.0f, false);
            return;
        }
        if (!e97Var.r1) {
            TLRPC.Message message2 = e97Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || e97Var.Z2())) {
                z2 = true;
                String O3 = ld2.O3(e97Var, e97Var, z2, e97Var.k.edit_date);
                paint = lvb.T2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(pl.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(O3));
                message = e97Var.k;
                if ((message.flags & 1024) != 0 && lvb.M3 != null) {
                    String S = ag6.S(null, Math.max(1, message.views));
                    Drawable drawable = lvb.M3;
                    ceil = (int) ((((paint.getTextSize() - pl.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + pl.M(10.0f) + ceil);
                }
                this.a0.j(m0(pl.M(23.0f)), m0(u0(ceil, e97Var.P3())), false);
            }
        }
        z2 = false;
        String O32 = ld2.O3(e97Var, e97Var, z2, e97Var.k.edit_date);
        paint = lvb.T2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(O32));
        message = e97Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = ag6.S(null, Math.max(1, message.views));
            Drawable drawable2 = lvb.M3;
            ceil = (int) ((((paint.getTextSize() - pl.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + pl.M(10.0f) + ceil);
        }
        this.a0.j(m0(pl.M(23.0f)), m0(u0(ceil, e97Var.P3())), false);
    }

    public static int k0() {
        int i = tla.T0;
        return (pl.M(9.0f) + (i >= 15 ? pl.M(2.0f) : i >= 11 ? pl.M(1.0f) : 0)) - pl.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / pl.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return pl.M(4.0f) + pl.M(6.0f) + i + (pl.M(tla.T0 < 10 ? 4.0f : 6.0f) << 1) + (z ? pl.M(20.0f) : 0);
    }

    @Override // rq9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override // rq9
    public final wtb[] M() {
        return this.p0;
    }

    @Override // rq9
    public final boolean R() {
        e9d e9dVar = this.g0;
        if (e9dVar == null || !this.h0 || !e9dVar.w || (e9dVar.L & 3) == 2) {
            return false;
        }
        return e9dVar.z || e9dVar.o();
    }

    @Override // rq9
    public final void U() {
        z8d z8dVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (z8dVar == null) {
            z8dVar = t8d.h(pageblockembed.url);
            this.a0 = z8dVar;
        }
        if (z8dVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new e9d(this, pl.p);
        }
        q8d q8dVar = (q8d) t8d.a.get(pageblockembed.url);
        if (q8dVar != null) {
            ArrayList arrayList = q8dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (t8d.p(arrayList) != this) {
                e9d e9dVar = this.g0;
                z8d z8dVar2 = this.a0;
                e9dVar.r();
                e9dVar.p = z8dVar2;
                e9dVar.r = z8dVar2 != null;
                return;
            }
            ct9 ct9Var = q8dVar.y;
            q8dVar.y = this;
            if (ct9Var != null && ct9Var != this && ct9Var.h0 && ct9Var.g0 != null) {
                ct9Var.t0();
                e9d e9dVar2 = ct9Var.g0;
                z8d z8dVar3 = ct9Var.a0;
                e9dVar2.r();
                e9dVar2.p = z8dVar3;
                e9dVar2.r = z8dVar3 != null;
                View view = ct9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // rq9
    public final void W() {
        e9d e9dVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            q8d q8dVar = (q8d) t8d.a.get(this.Z.url);
            if (q8dVar != null) {
                ArrayList arrayList = q8dVar.x;
                arrayList.remove(this);
                if (q8dVar.y == this) {
                    ct9 p = t8d.p(arrayList);
                    q8dVar.y = p;
                    if (p == null || p.h0 || p.Y == null || (e9dVar = p.g0) == null || p.a0 == null) {
                        return;
                    }
                    e9dVar.r();
                    p.s0();
                    p.Y.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // rq9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        ld2 ld2Var;
        if (this.g0 == null) {
            return;
        }
        int i2 = this.c0;
        vr9 vr9Var = this.a;
        ld2 ld2Var2 = vr9Var.E;
        sd2 sd2Var = null;
        if (i2 != k9d.e(ld2Var2 != null ? ld2Var2.getResourcesProvider() : null, vr9Var.D())) {
            ld2 ld2Var3 = vr9Var.E;
            hvb resourcesProvider = ld2Var3 != null ? ld2Var3.getResourcesProvider() : null;
            this.c0 = k9d.e(resourcesProvider, vr9Var.D());
            this.a0.k(k9d.a(resourcesProvider, vr9Var.D()));
        }
        this.m0 = S() ? 0 : Math.max(0, Math.min(k0(), vr9Var.S - pl.M(2.0f)));
        int v02 = v0();
        float f3 = this.l0;
        if (this.r0 != 0 && (ld2Var = vr9Var.E) != null) {
            sd2Var = ld2Var.getTransitionParams();
        }
        if (sd2Var != null) {
            if (sd2Var.x0) {
                this.s0 = true;
                f2 = sd2Var.k0 + 0.0f;
                f3 += sd2Var.j0;
                f = j0() ? sd2Var.j0 : sd2Var.k0;
                if (j0()) {
                    f += this.l0 - l0();
                }
                this.u0 = f3;
                canvas.save();
                canvas.translate(-this.m0, 0.0f);
                this.d0.rewind();
                i = tla.T0;
                if (i > 2) {
                    i -= 2;
                }
                int M = pl.M(i);
                int min = Math.min(pl.M(3.0f), M);
                boolean z = this.b0;
                float f4 = (z || vr9Var.A() || (!vr9Var.D() && vr9Var.F())) ? min : M;
                float f5 = (z || (vr9Var.D() && vr9Var.F())) ? min : M;
                float[] fArr = this.e0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.t0 || !vr9Var.D()) ? min : M;
                float f7 = (this.t0 || vr9Var.D()) ? min : M;
                fArr[5] = f7;
                fArr[4] = f7;
                fArr[7] = f6;
                fArr[6] = f6;
                RectF rectF = pl.P;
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
        i = tla.T0;
        if (i > 2) {
        }
        int M2 = pl.M(i);
        int min2 = Math.min(pl.M(3.0f), M2);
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
        RectF rectF2 = pl.P;
        rectF2.set(0.0f, f2, v02, f3);
        this.d0.addRoundRect(rectF2, fArr2, Path.Direction.CW);
        canvas.clipPath(this.d0);
        canvas.translate(0.0f, f);
        if (this.g0.c(canvas, v02)) {
            view.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    @Override // rq9
    public final boolean Z(MotionEvent motionEvent) {
        if (this.g0 == null || !this.h0) {
            return false;
        }
        String str = this.Z.url;
        q8d q8dVar = t8d.m(str) ? (q8d) t8d.a.get(str) : null;
        if (q8dVar != null && q8dVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.m0, 0.0f);
        try {
            return this.g0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.m0, 0.0f);
        }
    }

    @Override // d9d
    public final void d() {
        ld2 ld2Var = this.a.E;
        if (ld2Var == null || ld2Var.ib == null) {
            return;
        }
        try {
            ld2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        ld2Var.ib.u(ld2Var, ld2Var.h1, ld2Var.i1);
    }

    @Override // d9d
    public final void h() {
        z8d z8dVar = this.a0;
        i9d d = z8dVar == null ? null : z8dVar.d();
        p9d p9dVar = d == null ? null : d.g;
        if (p9dVar != this.o0) {
            this.o0 = p9dVar;
            if (p9dVar != null) {
                ArrayList arrayList = p9dVar.a;
                this.p0 = new wtb[arrayList.size()];
                int i = 0;
                while (true) {
                    wtb[] wtbVarArr = this.p0;
                    if (i >= wtbVarArr.length) {
                        break;
                    }
                    wtbVarArr[i] = new rl9(this, (n9d) arrayList.get(i));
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
        z8d z8dVar = this.a0;
        ConcurrentHashMap concurrentHashMap = t8d.a;
        if (z8dVar != null && z8dVar.h > 0) {
            return z8dVar.k;
        }
        q8d q8dVar = t8d.m(str) ? (q8d) t8d.a.get(str) : null;
        r8d r8dVar = q8dVar != null ? (r8d) t8d.b.get(q8dVar.a()) : null;
        if (r8dVar != null) {
            synchronized (r8dVar) {
                if (!r8dVar.a.isEmpty() && ((int[]) r8dVar.a.get(0)).length > 2) {
                    if (((int[]) r8dVar.a.get(0))[2] != 0) {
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

    @Override // d9d
    public final void k() {
        l79 l79Var = this.k0;
        pl.r(l79Var);
        if (this.j0) {
            if (SystemClock.uptimeMillis() - this.i0 < 1500) {
                pl.f3(l79Var, 200L);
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
            pl.f3(l79Var, 1500L);
            return;
        }
        this.j0 = true;
        this.i0 = SystemClock.uptimeMillis();
        if (l0() != this.l0) {
            r0("on screen, loaded", true);
        }
    }

    public final int l0() {
        return t8d.c(this.Z.url, this.a0, v0());
    }

    public final float n0() {
        return this.b.top + this.u0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.m0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        String str3;
        if (e21.a) {
            long j = -1;
            long uptimeMillis = this.h0 ? SystemClock.uptimeMillis() - this.i0 : -1L;
            e9d e9dVar = this.g0;
            if (e9dVar != null && e9dVar.s != 0) {
                j = SystemClock.uptimeMillis() - e9dVar.s;
            }
            StringBuilder sb = new StringBuilder("widget height ");
            sb.append(this.Z.url.substring(10));
            sb.append(": ");
            sb.append(str);
            sb.append(", ");
            sb.append(Math.round(i / pl.p));
            sb.append(" (");
            sb.append(str2);
            sb.append(") -> ");
            sb.append(Math.round(this.l0 / pl.p));
            sb.append(" (");
            sb.append(this.n0);
            sb.append("), width ");
            sb.append(Math.round(v0() / pl.p));
            String str4 = "";
            sb.append(z ? ", animated" : "");
            sb.append(this.Y != null ? ", on screen" : ", off screen");
            sb.append(uptimeMillis >= 0 ? xq8.n(uptimeMillis, ", running ", " ms") : ", not running");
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
                str4 = xq8.n(j, ", touched ", " ms ago");
            }
            io9.r(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.Y != null) {
            z8d z8dVar = this.a0;
            if ((z8dVar == null || z8dVar.h <= 0) && l0() != this.l0) {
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
        this.n0 = t8d.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        vr9 vr9Var = this.a;
        vr9Var.P();
        e97 e97Var = vr9Var.b;
        if (e97Var != null) {
            e97Var.M1 = true;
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
        this.n0 = t8d.j(this.Z.url, this.a0, v0());
        vr9 vr9Var = this.a;
        if (z3) {
            p0(i, str, str2, z);
            vr9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        e97 e97Var = vr9Var.b;
        if (e97Var != null) {
            e97Var.M1 = true;
        }
        ld2 ld2Var = vr9Var.E;
        fd2 fd2Var = vr9Var.F;
        View view = this.Y;
        if (view == null || ld2Var == null || fd2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !j0() && (ld2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) ld2Var.getParent();
            if (ld2Var.getBottom() > view2.getPaddingTop() && ld2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            fd2Var.s1(ld2Var, z2, z2);
        } else {
            fd2Var.j2(ld2Var, z2, z2);
        }
    }

    public final void s0() {
        e97 e97Var;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        vr9 vr9Var = this.a;
        ld2 ld2Var = vr9Var.E;
        hvb resourcesProvider = ld2Var != null ? ld2Var.getResourcesProvider() : null;
        this.c0 = k9d.e(resourcesProvider, vr9Var.D());
        this.a0.k(k9d.a(resourcesProvider, vr9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        q8d q8dVar = (q8d) t8d.a.get(this.Z.url);
        if (q8dVar != null) {
            q8dVar.w = this;
        }
        t8d.u(this.a0);
        boolean z = this.q0 && (e97Var = vr9Var.b) != null && e97Var.M1;
        this.q0 = false;
        if (z || l0() != this.l0) {
            pl.e3(new z98((byte) 6, (Object) this, z));
        }
    }

    @Override // d9d
    public final void setCursor(String str) {
        View view = this.Y;
        if (view == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        ji0.l(view, str);
    }

    public final void t0() {
        if (this.h0) {
            this.h0 = false;
            pl.r(this.k0);
            this.g0.q(false);
            this.g0.r();
            z8d z8dVar = this.a0;
            if (z8dVar != null) {
                t8d.r(z8dVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
