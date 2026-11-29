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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fp9 extends vm9 implements c4d {
    public static final AtomicInteger t0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed X;
    public y3d Y;
    public final boolean Z;
    public int a0;
    private final Path b0;
    public final float[] c0;
    public final int d0;
    public d4d e0;
    public boolean f0;
    public long g0;
    public boolean h0;
    public final j89 i0;
    public int j0;
    public int k0;
    public String l0;
    public p4d m0;
    public mpb[] n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public boolean r0;
    public float s0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fp9(zn9 zn9Var, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(zn9Var, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.b0 = new Path();
        this.c0 = new float[8];
        this.d0 = t0.incrementAndGet();
        this.i0 = new j89(this, (byte) 16);
        this.X = pageblockembed;
        this.Z = z;
        this.Y = r3d.h(pageblockembed.url);
        this.j0 = j0();
        String j = r3d.j(pageblockembed.url, this.Y, t0());
        this.l0 = j;
        if (j.equals("placeholder") || this.l0.startsWith("cache of width")) {
            hm.c3(new lo5(pageblockembed.url, t0(), zn9Var.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = r3d.a;
        o3d o3dVar = (o3d) concurrentHashMap.get(str);
        fp9 fp9Var = o3dVar == null ? null : o3dVar.w;
        if (fp9Var != null && fp9Var != this && fp9Var.j0 != this.j0) {
            n0(fp9Var.j0, "new layout, width " + Math.round(fp9Var.t0() / hm.p) + " -> " + Math.round(t0() / hm.p), fp9Var.l0, false);
        }
        o3d o3dVar2 = (o3d) concurrentHashMap.get(pageblockembed.url);
        if (o3dVar2 != null) {
            o3dVar2.w = this;
        }
        s67 s67Var = this.a.b;
        if (this.Y == null || s67Var == null || s67Var.k == null) {
            return;
        }
        if ((s67Var.P2() && !s67Var.O3()) || (!TextUtils.isEmpty(s67Var.k.message) && !s67Var.k.invert_media)) {
            this.Y.j(0.0f, 0.0f, false);
            return;
        }
        if (!s67Var.r1) {
            TLRPC.Message message2 = s67Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || s67Var.Y2())) {
                z2 = true;
                String N3 = bd2.N3(s67Var, s67Var, z2, s67Var.k.edit_date);
                paint = brb.T2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(hm.L(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(N3));
                message = s67Var.k;
                if ((message.flags & 1024) != 0 && brb.M3 != null) {
                    String S = nd6.S(null, Math.max(1, message.views));
                    Drawable drawable = brb.M3;
                    ceil = (int) ((((paint.getTextSize() - hm.L(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + hm.L(10.0f) + ceil);
                }
                this.Y.j(k0(hm.L(23.0f)), k0(s0(ceil, s67Var.O3())), false);
            }
        }
        z2 = false;
        String N32 = bd2.N3(s67Var, s67Var, z2, s67Var.k.edit_date);
        paint = brb.T2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(N32));
        message = s67Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = nd6.S(null, Math.max(1, message.views));
            Drawable drawable2 = brb.M3;
            ceil = (int) ((((paint.getTextSize() - hm.L(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + hm.L(10.0f) + ceil);
        }
        this.Y.j(k0(hm.L(23.0f)), k0(s0(ceil, s67Var.O3())), false);
    }

    public static int i0() {
        int i = rha.U0;
        return (hm.L(9.0f) + (i >= 15 ? hm.L(2.0f) : i >= 11 ? hm.L(1.0f) : 0)) - hm.L(2.0f);
    }

    public static float k0(int i) {
        return (float) Math.ceil((i / hm.p) - 0.01f);
    }

    public static int s0(int i, boolean z) {
        return hm.L(4.0f) + hm.L(6.0f) + i + (hm.L(rha.U0 < 10 ? 4.0f : 6.0f) << 1) + (z ? hm.L(20.0f) : 0);
    }

    @Override // vm9
    public final int H() {
        Rect rect = this.b;
        return rect.top + this.j0 + rect.bottom;
    }

    @Override // vm9
    public final mpb[] K() {
        return this.n0;
    }

    @Override // vm9
    public final boolean P() {
        d4d d4dVar = this.e0;
        if (d4dVar == null || !this.f0 || !d4dVar.w || (d4dVar.L & 3) == 2) {
            return false;
        }
        return d4dVar.z || d4dVar.o();
    }

    @Override // vm9
    public final void S() {
        y3d y3dVar = this.Y;
        TL_iv.pageBlockEmbed pageblockembed = this.X;
        if (y3dVar == null) {
            y3dVar = r3d.h(pageblockembed.url);
            this.Y = y3dVar;
        }
        if (y3dVar == null) {
            return;
        }
        if (this.e0 == null) {
            this.e0 = new d4d(this, hm.p);
        }
        o3d o3dVar = (o3d) r3d.a.get(pageblockembed.url);
        if (o3dVar != null) {
            ArrayList arrayList = o3dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (r3d.p(arrayList) != this) {
                d4d d4dVar = this.e0;
                y3d y3dVar2 = this.Y;
                d4dVar.r();
                d4dVar.p = y3dVar2;
                d4dVar.r = y3dVar2 != null;
                return;
            }
            fp9 fp9Var = o3dVar.y;
            o3dVar.y = this;
            if (fp9Var != null && fp9Var != this && fp9Var.f0 && fp9Var.e0 != null) {
                fp9Var.r0();
                d4d d4dVar2 = fp9Var.e0;
                y3d y3dVar3 = fp9Var.Y;
                d4dVar2.r();
                d4dVar2.p = y3dVar3;
                d4dVar2.r = y3dVar3 != null;
                View view = fp9Var.W;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        q0();
    }

    @Override // vm9
    public final void U() {
        d4d d4dVar;
        if (this.e0 != null) {
            r0();
            this.e0.r();
            o3d o3dVar = (o3d) r3d.a.get(this.X.url);
            if (o3dVar != null) {
                ArrayList arrayList = o3dVar.x;
                arrayList.remove(this);
                if (o3dVar.y == this) {
                    fp9 p = r3d.p(arrayList);
                    o3dVar.y = p;
                    if (p == null || p.f0 || p.W == null || (d4dVar = p.e0) == null || p.Y == null) {
                        return;
                    }
                    d4dVar.r();
                    p.q0();
                    p.W.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // vm9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        bd2 bd2Var;
        if (this.e0 == null) {
            return;
        }
        int i2 = this.a0;
        zn9 zn9Var = this.a;
        bd2 bd2Var2 = zn9Var.E;
        id2 id2Var = null;
        if (i2 != k4d.e(bd2Var2 != null ? bd2Var2.getResourcesProvider() : null, zn9Var.D())) {
            bd2 bd2Var3 = zn9Var.E;
            wqb resourcesProvider = bd2Var3 != null ? bd2Var3.getResourcesProvider() : null;
            this.a0 = k4d.e(resourcesProvider, zn9Var.D());
            this.Y.k(k4d.a(resourcesProvider, zn9Var.D()));
        }
        this.k0 = Q() ? 0 : Math.max(0, Math.min(i0(), zn9Var.S - hm.L(2.0f)));
        int t02 = t0();
        float f3 = this.j0;
        if (this.p0 != 0 && (bd2Var = zn9Var.E) != null) {
            id2Var = bd2Var.getTransitionParams();
        }
        if (id2Var != null) {
            if (id2Var.x0) {
                this.q0 = true;
                f2 = id2Var.k0 + 0.0f;
                f3 += id2Var.j0;
                f = h0() ? id2Var.j0 : id2Var.k0;
                if (h0()) {
                    f += this.j0 - j0();
                }
                this.s0 = f3;
                canvas.save();
                canvas.translate(-this.k0, 0.0f);
                this.b0.rewind();
                i = rha.U0;
                if (i > 2) {
                    i -= 2;
                }
                int L = hm.L(i);
                int min = Math.min(hm.L(3.0f), L);
                boolean z = this.Z;
                float f4 = (z || zn9Var.A() || (!zn9Var.D() && zn9Var.F())) ? min : L;
                float f5 = (z || (zn9Var.D() && zn9Var.F())) ? min : L;
                float[] fArr = this.c0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.r0 || !zn9Var.D()) ? min : L;
                float f7 = (this.r0 || zn9Var.D()) ? min : L;
                fArr[5] = f7;
                fArr[4] = f7;
                fArr[7] = f6;
                fArr[6] = f6;
                RectF rectF = hm.P;
                rectF.set(0.0f, f2, t02, f3);
                this.b0.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.clipPath(this.b0);
                canvas.translate(0.0f, f);
                if (this.e0.c(canvas, t02) && (view = this.W) != null) {
                    view.postInvalidateOnAnimation();
                }
                canvas.restore();
            }
            if (this.q0 || SystemClock.uptimeMillis() - this.p0 > 250) {
                this.p0 = 0L;
                this.q0 = false;
            }
        }
        f = 0.0f;
        f2 = 0.0f;
        if (h0()) {
        }
        this.s0 = f3;
        canvas.save();
        canvas.translate(-this.k0, 0.0f);
        this.b0.rewind();
        i = rha.U0;
        if (i > 2) {
        }
        int L2 = hm.L(i);
        int min2 = Math.min(hm.L(3.0f), L2);
        boolean z2 = this.Z;
        if (z2) {
        }
        if (z2) {
        }
        float[] fArr2 = this.c0;
        fArr2[1] = f4;
        fArr2[0] = f4;
        fArr2[3] = f5;
        fArr2[2] = f5;
        if (this.r0) {
        }
        if (this.r0) {
        }
        fArr2[5] = f7;
        fArr2[4] = f7;
        fArr2[7] = f6;
        fArr2[6] = f6;
        RectF rectF2 = hm.P;
        rectF2.set(0.0f, f2, t02, f3);
        this.b0.addRoundRect(rectF2, fArr2, Path.Direction.CW);
        canvas.clipPath(this.b0);
        canvas.translate(0.0f, f);
        if (this.e0.c(canvas, t02)) {
            view.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    @Override // vm9
    public final boolean X(MotionEvent motionEvent) {
        if (this.e0 == null || !this.f0) {
            return false;
        }
        String str = this.X.url;
        o3d o3dVar = r3d.m(str) ? (o3d) r3d.a.get(str) : null;
        if (o3dVar != null && o3dVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.k0, 0.0f);
        try {
            return this.e0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.k0, 0.0f);
        }
    }

    @Override // c4d
    public final void d() {
        bd2 bd2Var = this.a.E;
        if (bd2Var == null || bd2Var.fb == null) {
            return;
        }
        try {
            bd2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        bd2Var.fb.u(bd2Var, bd2Var.h1, bd2Var.i1);
    }

    @Override // c4d
    public final void f() {
        y3d y3dVar = this.Y;
        i4d d = y3dVar == null ? null : y3dVar.d();
        p4d p4dVar = d == null ? null : d.g;
        if (p4dVar != this.m0) {
            this.m0 = p4dVar;
            if (p4dVar != null) {
                ArrayList arrayList = p4dVar.a;
                this.n0 = new mpb[arrayList.size()];
                int i = 0;
                while (true) {
                    mpb[] mpbVarArr = this.n0;
                    if (i >= mpbVarArr.length) {
                        break;
                    }
                    mpbVarArr[i] = new sh9(this, (n4d) arrayList.get(i));
                    i++;
                }
            } else {
                this.n0 = null;
            }
            this.a.P();
        }
        View view = this.W;
        if (view != null) {
            view.invalidate();
        }
    }

    public final boolean h0() {
        boolean z;
        String str = this.X.url;
        y3d y3dVar = this.Y;
        ConcurrentHashMap concurrentHashMap = r3d.a;
        if (y3dVar != null && y3dVar.h > 0) {
            return y3dVar.k;
        }
        o3d o3dVar = r3d.m(str) ? (o3d) r3d.a.get(str) : null;
        p3d p3dVar = o3dVar != null ? (p3d) r3d.b.get(o3dVar.a()) : null;
        if (p3dVar != null) {
            synchronized (p3dVar) {
                if (!p3dVar.a.isEmpty() && ((int[]) p3dVar.a.get(0)).length > 2) {
                    if (((int[]) p3dVar.a.get(0))[2] != 0) {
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

    @Override // c4d
    public final void i() {
        j89 j89Var = this.i0;
        hm.r(j89Var);
        if (this.h0) {
            if (SystemClock.uptimeMillis() - this.g0 < 1500) {
                hm.d3(j89Var, 200L);
                return;
            } else {
                if (j0() != this.j0) {
                    p0("on screen", true);
                    return;
                }
                return;
            }
        }
        if (!this.Y.e()) {
            hm.d3(j89Var, 1500L);
            return;
        }
        this.h0 = true;
        this.g0 = SystemClock.uptimeMillis();
        if (j0() != this.j0) {
            p0("on screen, loaded", true);
        }
    }

    public final int j0() {
        return r3d.c(this.X.url, this.Y, t0());
    }

    public final float l0() {
        return this.b.top + this.s0;
    }

    public final float m0() {
        return t0() + (this.b.left - this.k0);
    }

    public final void n0(int i, String str, String str2, boolean z) {
        String str3;
        if (f21.a) {
            long j = -1;
            long uptimeMillis = this.f0 ? SystemClock.uptimeMillis() - this.g0 : -1L;
            d4d d4dVar = this.e0;
            if (d4dVar != null && d4dVar.s != 0) {
                j = SystemClock.uptimeMillis() - d4dVar.s;
            }
            StringBuilder sb = new StringBuilder("widget height ");
            sb.append(this.X.url.substring(10));
            sb.append(": ");
            sb.append(str);
            sb.append(", ");
            sb.append(Math.round(i / hm.p));
            sb.append(" (");
            sb.append(str2);
            sb.append(") -> ");
            sb.append(Math.round(this.j0 / hm.p));
            sb.append(" (");
            sb.append(this.l0);
            sb.append("), width ");
            sb.append(Math.round(t0() / hm.p));
            String str4 = "";
            sb.append(z ? ", animated" : "");
            sb.append(this.W != null ? ", on screen" : ", off screen");
            sb.append(uptimeMillis >= 0 ? um8.n(uptimeMillis, ", running ", " ms") : ", not running");
            if (this.Y != null) {
                StringBuilder sb2 = new StringBuilder(", session ");
                sb2.append(this.Y.p);
                sb2.append(this.Y.f != null ? " (snapshot)" : "");
                z zVar = this.Y.e;
                sb2.append((zVar == null || !zVar.I) ? ", scripts held" : "");
                str3 = sb2.toString();
            } else {
                str3 = ", no widget yet";
            }
            sb.append(str3);
            if (j >= 0 && j < 5000) {
                str4 = um8.n(j, ", touched ", " ms ago");
            }
            mk9.s(str4, sb);
        }
    }

    public final void o0(String str) {
        if (this.W != null) {
            y3d y3dVar = this.Y;
            if ((y3dVar == null || y3dVar.h <= 0) && j0() != this.j0) {
                p0("on screen: ".concat(str), false);
                return;
            }
            return;
        }
        int j0 = j0();
        int i = this.j0;
        if (j0 == i) {
            return;
        }
        String str2 = this.l0;
        this.j0 = j0;
        this.l0 = r3d.j(this.X.url, this.Y, t0());
        n0(i, "away: ".concat(str), str2, false);
        zn9 zn9Var = this.a;
        zn9Var.P();
        s67 s67Var = zn9Var.b;
        if (s67Var != null) {
            s67Var.M1 = true;
        }
        this.o0 = true;
    }

    public final void p0(String str, boolean z) {
        int j0 = j0();
        int i = this.j0;
        boolean z2 = false;
        boolean z3 = j0 != i;
        String str2 = this.l0;
        this.j0 = j0;
        this.l0 = r3d.j(this.X.url, this.Y, t0());
        zn9 zn9Var = this.a;
        if (z3) {
            n0(i, str, str2, z);
            zn9Var.P();
            if (z) {
                this.p0 = SystemClock.uptimeMillis();
                this.q0 = false;
            }
        }
        s67 s67Var = zn9Var.b;
        if (s67Var != null) {
            s67Var.M1 = true;
        }
        bd2 bd2Var = zn9Var.E;
        vc2 vc2Var = zn9Var.F;
        View view = this.W;
        if (view == null || bd2Var == null || vc2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !h0() && (bd2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) bd2Var.getParent();
            if (bd2Var.getBottom() > view2.getPaddingTop() && bd2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            vc2Var.r1(bd2Var, z2, z2);
        } else {
            vc2Var.h2(bd2Var, z2, z2);
        }
    }

    public final void q0() {
        s67 s67Var;
        this.f0 = true;
        this.g0 = SystemClock.uptimeMillis();
        this.h0 = this.Y.e();
        this.Y.m(t0());
        zn9 zn9Var = this.a;
        bd2 bd2Var = zn9Var.E;
        wqb resourcesProvider = bd2Var != null ? bd2Var.getResourcesProvider() : null;
        this.a0 = k4d.e(resourcesProvider, zn9Var.D());
        this.Y.k(k4d.a(resourcesProvider, zn9Var.D()));
        this.e0.b(this.Y);
        this.e0.q(true);
        o3d o3dVar = (o3d) r3d.a.get(this.X.url);
        if (o3dVar != null) {
            o3dVar.w = this;
        }
        r3d.u(this.Y);
        boolean z = this.o0 && (s67Var = zn9Var.b) != null && s67Var.M1;
        this.o0 = false;
        if (z || j0() != this.j0) {
            hm.c3(new z58((byte) 6, (Object) this, z));
        }
    }

    public final void r0() {
        if (this.f0) {
            this.f0 = false;
            hm.r(this.i0);
            this.e0.q(false);
            this.e0.r();
            y3d y3dVar = this.Y;
            if (y3dVar != null) {
                r3d.r(y3dVar);
            }
        }
    }

    @Override // c4d
    public final void setCursor(String str) {
        View view = this.W;
        if (view == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        li0.k(view, str);
    }

    public final int t0() {
        return this.c + (i0() << 1);
    }
}
