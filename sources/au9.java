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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class au9 extends qr9 implements u9d {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public q9d a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public v9d g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final b59 k0;
    public int l0;
    public int m0;
    public String n0;
    public gad o0;
    public vub[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public au9(us9 us9Var, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(us9Var, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.d0 = new Path();
        this.e0 = new float[8];
        this.f0 = v0.incrementAndGet();
        this.k0 = new b59(this, (byte) 27);
        this.Z = pageblockembed;
        this.b0 = z;
        this.a0 = j9d.h(pageblockembed.url);
        this.l0 = l0();
        String j = j9d.j(pageblockembed.url, this.a0, v0());
        this.n0 = j;
        if (j.equals("placeholder") || this.n0.startsWith("cache of width")) {
            am.f3(new ds5(pageblockembed.url, v0(), us9Var.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = j9d.a;
        g9d g9dVar = (g9d) concurrentHashMap.get(str);
        au9 au9Var = g9dVar == null ? null : g9dVar.w;
        if (au9Var != null && au9Var != this && au9Var.l0 != this.l0) {
            p0(au9Var.l0, "new layout, width " + Math.round(au9Var.v0() / am.p) + " -> " + Math.round(v0() / am.p), au9Var.n0, false);
        }
        g9d g9dVar2 = (g9d) concurrentHashMap.get(pageblockembed.url);
        if (g9dVar2 != null) {
            g9dVar2.w = this;
        }
        ca7 ca7Var = this.a.b;
        if (this.a0 == null || ca7Var == null || ca7Var.k == null) {
            return;
        }
        if ((ca7Var.Q2() && !ca7Var.P3()) || (!TextUtils.isEmpty(ca7Var.k.message) && !ca7Var.k.invert_media)) {
            this.a0.j(0.0f, 0.0f, false);
            return;
        }
        if (!ca7Var.r1) {
            TLRPC.Message message2 = ca7Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || ca7Var.Z2())) {
                z2 = true;
                String P3 = td2.P3(ca7Var, ca7Var, z2, ca7Var.k.edit_date);
                paint = jwb.T2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(am.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(P3));
                message = ca7Var.k;
                if ((message.flags & 1024) != 0 && jwb.M3 != null) {
                    String S = jh6.S(null, Math.max(1, message.views));
                    Drawable drawable = jwb.M3;
                    ceil = (int) ((((paint.getTextSize() - am.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + am.M(10.0f) + ceil);
                }
                this.a0.j(m0(am.M(23.0f)), m0(u0(ceil, ca7Var.P3())), false);
            }
        }
        z2 = false;
        String P32 = td2.P3(ca7Var, ca7Var, z2, ca7Var.k.edit_date);
        paint = jwb.T2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(P32));
        message = ca7Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = jh6.S(null, Math.max(1, message.views));
            Drawable drawable2 = jwb.M3;
            ceil = (int) ((((paint.getTextSize() - am.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + am.M(10.0f) + ceil);
        }
        this.a0.j(m0(am.M(23.0f)), m0(u0(ceil, ca7Var.P3())), false);
    }

    public static int k0() {
        int i = uma.T0;
        return (am.M(9.0f) + (i >= 15 ? am.M(2.0f) : i >= 11 ? am.M(1.0f) : 0)) - am.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / am.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return am.M(4.0f) + am.M(6.0f) + i + (am.M(uma.T0 < 10 ? 4.0f : 6.0f) << 1) + (z ? am.M(20.0f) : 0);
    }

    @Override // qr9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override // qr9
    public final vub[] M() {
        return this.p0;
    }

    @Override // qr9
    public final boolean R() {
        v9d v9dVar = this.g0;
        if (v9dVar == null || !this.h0 || !v9dVar.w || (v9dVar.L & 3) == 2) {
            return false;
        }
        return v9dVar.z || v9dVar.o();
    }

    @Override // qr9
    public final void U() {
        q9d q9dVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (q9dVar == null) {
            q9dVar = j9d.h(pageblockembed.url);
            this.a0 = q9dVar;
        }
        if (q9dVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new v9d(this, am.p);
        }
        g9d g9dVar = (g9d) j9d.a.get(pageblockembed.url);
        if (g9dVar != null) {
            ArrayList arrayList = g9dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (j9d.p(arrayList) != this) {
                v9d v9dVar = this.g0;
                q9d q9dVar2 = this.a0;
                v9dVar.r();
                v9dVar.p = q9dVar2;
                v9dVar.r = q9dVar2 != null;
                return;
            }
            au9 au9Var = g9dVar.y;
            g9dVar.y = this;
            if (au9Var != null && au9Var != this && au9Var.h0 && au9Var.g0 != null) {
                au9Var.t0();
                v9d v9dVar2 = au9Var.g0;
                q9d q9dVar3 = au9Var.a0;
                v9dVar2.r();
                v9dVar2.p = q9dVar3;
                v9dVar2.r = q9dVar3 != null;
                View view = au9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // qr9
    public final void W() {
        v9d v9dVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            g9d g9dVar = (g9d) j9d.a.get(this.Z.url);
            if (g9dVar != null) {
                ArrayList arrayList = g9dVar.x;
                arrayList.remove(this);
                if (g9dVar.y == this) {
                    au9 p = j9d.p(arrayList);
                    g9dVar.y = p;
                    if (p == null || p.h0 || p.Y == null || (v9dVar = p.g0) == null || p.a0 == null) {
                        return;
                    }
                    v9dVar.r();
                    p.s0();
                    p.Y.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // qr9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        td2 td2Var;
        if (this.g0 == null) {
            return;
        }
        int i2 = this.c0;
        us9 us9Var = this.a;
        td2 td2Var2 = us9Var.E;
        ae2 ae2Var = null;
        if (i2 != bad.e(td2Var2 != null ? td2Var2.getResourcesProvider() : null, us9Var.D())) {
            td2 td2Var3 = us9Var.E;
            ewb resourcesProvider = td2Var3 != null ? td2Var3.getResourcesProvider() : null;
            this.c0 = bad.e(resourcesProvider, us9Var.D());
            this.a0.k(bad.a(resourcesProvider, us9Var.D()));
        }
        this.m0 = S() ? 0 : Math.max(0, Math.min(k0(), us9Var.S - am.M(2.0f)));
        int v02 = v0();
        float f3 = this.l0;
        if (this.r0 != 0 && (td2Var = us9Var.E) != null) {
            ae2Var = td2Var.getTransitionParams();
        }
        if (ae2Var != null) {
            if (ae2Var.x0) {
                this.s0 = true;
                f2 = ae2Var.k0 + 0.0f;
                f3 += ae2Var.j0;
                f = j0() ? ae2Var.j0 : ae2Var.k0;
                if (j0()) {
                    f += this.l0 - l0();
                }
                this.u0 = f3;
                canvas.save();
                canvas.translate(-this.m0, 0.0f);
                this.d0.rewind();
                i = uma.T0;
                if (i > 2) {
                    i -= 2;
                }
                int M = am.M(i);
                int min = Math.min(am.M(3.0f), M);
                boolean z = this.b0;
                float f4 = (z || us9Var.A() || (!us9Var.D() && us9Var.F())) ? min : M;
                float f5 = (z || (us9Var.D() && us9Var.F())) ? min : M;
                float[] fArr = this.e0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.t0 || !us9Var.D()) ? min : M;
                float f7 = (this.t0 || us9Var.D()) ? min : M;
                fArr[5] = f7;
                fArr[4] = f7;
                fArr[7] = f6;
                fArr[6] = f6;
                RectF rectF = am.P;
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
        i = uma.T0;
        if (i > 2) {
        }
        int M2 = am.M(i);
        int min2 = Math.min(am.M(3.0f), M2);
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
        RectF rectF2 = am.P;
        rectF2.set(0.0f, f2, v02, f3);
        this.d0.addRoundRect(rectF2, fArr2, Path.Direction.CW);
        canvas.clipPath(this.d0);
        canvas.translate(0.0f, f);
        if (this.g0.c(canvas, v02)) {
            view.postInvalidateOnAnimation();
        }
        canvas.restore();
    }

    @Override // qr9
    public final boolean Z(MotionEvent motionEvent) {
        if (this.g0 == null || !this.h0) {
            return false;
        }
        String str = this.Z.url;
        g9d g9dVar = j9d.m(str) ? (g9d) j9d.a.get(str) : null;
        if (g9dVar != null && g9dVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.m0, 0.0f);
        try {
            return this.g0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.m0, 0.0f);
        }
    }

    @Override // u9d
    public final void d() {
        td2 td2Var = this.a.E;
        if (td2Var == null || td2Var.hb == null) {
            return;
        }
        try {
            td2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        td2Var.hb.u(td2Var, td2Var.g1, td2Var.h1);
    }

    @Override // u9d
    public final void i() {
        q9d q9dVar = this.a0;
        z9d d = q9dVar == null ? null : q9dVar.d();
        gad gadVar = d == null ? null : d.g;
        if (gadVar != this.o0) {
            this.o0 = gadVar;
            if (gadVar != null) {
                ArrayList arrayList = gadVar.a;
                this.p0 = new vub[arrayList.size()];
                int i = 0;
                while (true) {
                    vub[] vubVarArr = this.p0;
                    if (i >= vubVarArr.length) {
                        break;
                    }
                    vubVarArr[i] = new nm9(this, (ead) arrayList.get(i));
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

    @Override // u9d
    public final void j() {
        b59 b59Var = this.k0;
        am.r(b59Var);
        if (this.j0) {
            if (SystemClock.uptimeMillis() - this.i0 < 1500) {
                am.g3(b59Var, 200L);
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
            am.g3(b59Var, 1500L);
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
        q9d q9dVar = this.a0;
        ConcurrentHashMap concurrentHashMap = j9d.a;
        if (q9dVar != null && q9dVar.h > 0) {
            return q9dVar.k;
        }
        g9d g9dVar = j9d.m(str) ? (g9d) j9d.a.get(str) : null;
        h9d h9dVar = g9dVar != null ? (h9d) j9d.b.get(g9dVar.a()) : null;
        if (h9dVar != null) {
            synchronized (h9dVar) {
                if (!h9dVar.a.isEmpty() && ((int[]) h9dVar.a.get(0)).length > 2) {
                    if (((int[]) h9dVar.a.get(0))[2] != 0) {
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
        return j9d.c(this.Z.url, this.a0, v0());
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
            v9d v9dVar = this.g0;
            if (v9dVar != null && v9dVar.s != 0) {
                j = SystemClock.uptimeMillis() - v9dVar.s;
            }
            StringBuilder sb = new StringBuilder("widget height ");
            sb.append(this.Z.url.substring(10));
            sb.append(": ");
            sb.append(str);
            sb.append(", ");
            sb.append(Math.round(i / am.p));
            sb.append(" (");
            sb.append(str2);
            sb.append(") -> ");
            sb.append(Math.round(this.l0 / am.p));
            sb.append(" (");
            sb.append(this.n0);
            sb.append("), width ");
            sb.append(Math.round(v0() / am.p));
            String str4 = "";
            sb.append(z ? ", animated" : "");
            sb.append(this.Y != null ? ", on screen" : ", off screen");
            sb.append(uptimeMillis >= 0 ? zr8.n(uptimeMillis, ", running ", " ms") : ", not running");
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
                str4 = zr8.n(j, ", touched ", " ms ago");
            }
            gp9.s(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.Y != null) {
            q9d q9dVar = this.a0;
            if ((q9dVar == null || q9dVar.h <= 0) && l0() != this.l0) {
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
        this.n0 = j9d.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        us9 us9Var = this.a;
        us9Var.P();
        ca7 ca7Var = us9Var.b;
        if (ca7Var != null) {
            ca7Var.M1 = true;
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
        this.n0 = j9d.j(this.Z.url, this.a0, v0());
        us9 us9Var = this.a;
        if (z3) {
            p0(i, str, str2, z);
            us9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        ca7 ca7Var = us9Var.b;
        if (ca7Var != null) {
            ca7Var.M1 = true;
        }
        td2 td2Var = us9Var.E;
        nd2 nd2Var = us9Var.F;
        View view = this.Y;
        if (view == null || td2Var == null || nd2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !j0() && (td2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) td2Var.getParent();
            if (td2Var.getBottom() > view2.getPaddingTop() && td2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            nd2Var.v1(td2Var, z2, z2);
        } else {
            nd2Var.h2(td2Var, z2, z2);
        }
    }

    public final void s0() {
        ca7 ca7Var;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        us9 us9Var = this.a;
        td2 td2Var = us9Var.E;
        ewb resourcesProvider = td2Var != null ? td2Var.getResourcesProvider() : null;
        this.c0 = bad.e(resourcesProvider, us9Var.D());
        this.a0.k(bad.a(resourcesProvider, us9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        g9d g9dVar = (g9d) j9d.a.get(this.Z.url);
        if (g9dVar != null) {
            g9dVar.w = this;
        }
        j9d.u(this.a0);
        boolean z = this.q0 && (ca7Var = us9Var.b) != null && ca7Var.M1;
        this.q0 = false;
        if (z || l0() != this.l0) {
            am.f3(new cb8((byte) 6, (Object) this, z));
        }
    }

    @Override // u9d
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
            am.r(this.k0);
            this.g0.q(false);
            this.g0.r();
            q9d q9dVar = this.a0;
            if (q9dVar != null) {
                j9d.r(q9dVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
