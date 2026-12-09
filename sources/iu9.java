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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class iu9 extends xr9 implements cad {
    public static final AtomicInteger v0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed Z;
    public y9d a0;
    public final boolean b0;
    public int c0;
    private final Path d0;
    public final float[] e0;
    public final int f0;
    public dad g0;
    public boolean h0;
    public long i0;
    public boolean j0;
    public final o39 k0;
    public int l0;
    public int m0;
    public String n0;
    public oad o0;
    public zub[] p0;
    public boolean q0;
    public long r0;
    public boolean s0;
    public boolean t0;
    public float u0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public iu9(bt9 bt9Var, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(bt9Var, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.d0 = new Path();
        this.e0 = new float[8];
        this.f0 = v0.incrementAndGet();
        this.k0 = new o39(this, (byte) 29);
        this.Z = pageblockembed;
        this.b0 = z;
        this.a0 = s9d.h(pageblockembed.url);
        this.l0 = l0();
        String j = s9d.j(pageblockembed.url, this.a0, v0());
        this.n0 = j;
        if (j.equals("placeholder") || this.n0.startsWith("cache of width")) {
            bm.f3(new es5(pageblockembed.url, v0(), bt9Var.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = s9d.a;
        p9d p9dVar = (p9d) concurrentHashMap.get(str);
        iu9 iu9Var = p9dVar == null ? null : p9dVar.w;
        if (iu9Var != null && iu9Var != this && iu9Var.l0 != this.l0) {
            p0(iu9Var.l0, "new layout, width " + Math.round(iu9Var.v0() / bm.p) + " -> " + Math.round(v0() / bm.p), iu9Var.n0, false);
        }
        p9d p9dVar2 = (p9d) concurrentHashMap.get(pageblockembed.url);
        if (p9dVar2 != null) {
            p9dVar2.w = this;
        }
        pa7 pa7Var = this.a.b;
        if (this.a0 == null || pa7Var == null || pa7Var.k == null) {
            return;
        }
        if ((pa7Var.Q2() && !pa7Var.P3()) || (!TextUtils.isEmpty(pa7Var.k.message) && !pa7Var.k.invert_media)) {
            this.a0.j(0.0f, 0.0f, false);
            return;
        }
        if (!pa7Var.r1) {
            TLRPC.Message message2 = pa7Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || pa7Var.Z2())) {
                z2 = true;
                String L3 = vd2.L3(pa7Var, pa7Var, z2, pa7Var.k.edit_date);
                paint = nwb.T2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(bm.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(L3));
                message = pa7Var.k;
                if ((message.flags & 1024) != 0 && nwb.M3 != null) {
                    String S = kh6.S(null, Math.max(1, message.views));
                    Drawable drawable = nwb.M3;
                    ceil = (int) ((((paint.getTextSize() - bm.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + bm.M(10.0f) + ceil);
                }
                this.a0.j(m0(bm.M(23.0f)), m0(u0(ceil, pa7Var.P3())), false);
            }
        }
        z2 = false;
        String L32 = vd2.L3(pa7Var, pa7Var, z2, pa7Var.k.edit_date);
        paint = nwb.T2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(L32));
        message = pa7Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = kh6.S(null, Math.max(1, message.views));
            Drawable drawable2 = nwb.M3;
            ceil = (int) ((((paint.getTextSize() - bm.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + bm.M(10.0f) + ceil);
        }
        this.a0.j(m0(bm.M(23.0f)), m0(u0(ceil, pa7Var.P3())), false);
    }

    public static int k0() {
        int i = bna.T0;
        return (bm.M(9.0f) + (i >= 15 ? bm.M(2.0f) : i >= 11 ? bm.M(1.0f) : 0)) - bm.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / bm.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return bm.M(4.0f) + bm.M(6.0f) + i + (bm.M(bna.T0 < 10 ? 4.0f : 6.0f) << 1) + (z ? bm.M(20.0f) : 0);
    }

    @Override // xr9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.l0 + rect.bottom;
    }

    @Override // xr9
    public final zub[] M() {
        return this.p0;
    }

    @Override // xr9
    public final boolean R() {
        dad dadVar = this.g0;
        if (dadVar == null || !this.h0 || !dadVar.w || (dadVar.L & 3) == 2) {
            return false;
        }
        return dadVar.z || dadVar.o();
    }

    @Override // xr9
    public final void U() {
        y9d y9dVar = this.a0;
        TL_iv.pageBlockEmbed pageblockembed = this.Z;
        if (y9dVar == null) {
            y9dVar = s9d.h(pageblockembed.url);
            this.a0 = y9dVar;
        }
        if (y9dVar == null) {
            return;
        }
        if (this.g0 == null) {
            this.g0 = new dad(this, bm.p);
        }
        p9d p9dVar = (p9d) s9d.a.get(pageblockembed.url);
        if (p9dVar != null) {
            ArrayList arrayList = p9dVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (s9d.p(arrayList) != this) {
                dad dadVar = this.g0;
                y9d y9dVar2 = this.a0;
                dadVar.r();
                dadVar.p = y9dVar2;
                dadVar.r = y9dVar2 != null;
                return;
            }
            iu9 iu9Var = p9dVar.y;
            p9dVar.y = this;
            if (iu9Var != null && iu9Var != this && iu9Var.h0 && iu9Var.g0 != null) {
                iu9Var.t0();
                dad dadVar2 = iu9Var.g0;
                y9d y9dVar3 = iu9Var.a0;
                dadVar2.r();
                dadVar2.p = y9dVar3;
                dadVar2.r = y9dVar3 != null;
                View view = iu9Var.Y;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // xr9
    public final void W() {
        dad dadVar;
        if (this.g0 != null) {
            t0();
            this.g0.r();
            p9d p9dVar = (p9d) s9d.a.get(this.Z.url);
            if (p9dVar != null) {
                ArrayList arrayList = p9dVar.x;
                arrayList.remove(this);
                if (p9dVar.y == this) {
                    iu9 p = s9d.p(arrayList);
                    p9dVar.y = p;
                    if (p == null || p.h0 || p.Y == null || (dadVar = p.g0) == null || p.a0 == null) {
                        return;
                    }
                    dadVar.r();
                    p.s0();
                    p.Y.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // xr9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        vd2 vd2Var;
        if (this.g0 == null) {
            return;
        }
        int i2 = this.c0;
        bt9 bt9Var = this.a;
        vd2 vd2Var2 = bt9Var.E;
        ce2 ce2Var = null;
        if (i2 != jad.e(vd2Var2 != null ? vd2Var2.getResourcesProvider() : null, bt9Var.D())) {
            vd2 vd2Var3 = bt9Var.E;
            iwb resourcesProvider = vd2Var3 != null ? vd2Var3.getResourcesProvider() : null;
            this.c0 = jad.e(resourcesProvider, bt9Var.D());
            this.a0.k(jad.a(resourcesProvider, bt9Var.D()));
        }
        this.m0 = S() ? 0 : Math.max(0, Math.min(k0(), bt9Var.S - bm.M(2.0f)));
        int v02 = v0();
        float f3 = this.l0;
        if (this.r0 != 0 && (vd2Var = bt9Var.E) != null) {
            ce2Var = vd2Var.getTransitionParams();
        }
        if (ce2Var != null) {
            if (ce2Var.x0) {
                this.s0 = true;
                f2 = ce2Var.k0 + 0.0f;
                f3 += ce2Var.j0;
                f = j0() ? ce2Var.j0 : ce2Var.k0;
                if (j0()) {
                    f += this.l0 - l0();
                }
                this.u0 = f3;
                canvas.save();
                canvas.translate(-this.m0, 0.0f);
                this.d0.rewind();
                i = bna.T0;
                if (i > 2) {
                    i -= 2;
                }
                int M = bm.M(i);
                int min = Math.min(bm.M(3.0f), M);
                boolean z = this.b0;
                float f4 = (z || bt9Var.A() || (!bt9Var.D() && bt9Var.F())) ? min : M;
                float f5 = (z || (bt9Var.D() && bt9Var.F())) ? min : M;
                float[] fArr = this.e0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.t0 || !bt9Var.D()) ? min : M;
                float f7 = (this.t0 || bt9Var.D()) ? min : M;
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
        i = bna.T0;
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

    @Override // xr9
    public final boolean Z(MotionEvent motionEvent) {
        if (this.g0 == null || !this.h0) {
            return false;
        }
        String str = this.Z.url;
        p9d p9dVar = s9d.m(str) ? (p9d) s9d.a.get(str) : null;
        if (p9dVar != null && p9dVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.m0, 0.0f);
        try {
            return this.g0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.m0, 0.0f);
        }
    }

    @Override // cad
    public final void d() {
        vd2 vd2Var = this.a.E;
        if (vd2Var == null || vd2Var.hb == null) {
            return;
        }
        try {
            vd2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        vd2Var.hb.u(vd2Var, vd2Var.g1, vd2Var.h1);
    }

    @Override // cad
    public final void i() {
        y9d y9dVar = this.a0;
        had d = y9dVar == null ? null : y9dVar.d();
        oad oadVar = d == null ? null : d.g;
        if (oadVar != this.o0) {
            this.o0 = oadVar;
            if (oadVar != null) {
                ArrayList arrayList = oadVar.a;
                this.p0 = new zub[arrayList.size()];
                int i = 0;
                while (true) {
                    zub[] zubVarArr = this.p0;
                    if (i >= zubVarArr.length) {
                        break;
                    }
                    zubVarArr[i] = new wm9(this, (mad) arrayList.get(i));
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

    @Override // cad
    public final void j() {
        o39 o39Var = this.k0;
        bm.r(o39Var);
        if (this.j0) {
            if (SystemClock.uptimeMillis() - this.i0 < 1500) {
                bm.g3(o39Var, 200L);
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
            bm.g3(o39Var, 1500L);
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
        y9d y9dVar = this.a0;
        ConcurrentHashMap concurrentHashMap = s9d.a;
        if (y9dVar != null && y9dVar.h > 0) {
            return y9dVar.k;
        }
        p9d p9dVar = s9d.m(str) ? (p9d) s9d.a.get(str) : null;
        q9d q9dVar = p9dVar != null ? (q9d) s9d.b.get(p9dVar.a()) : null;
        if (q9dVar != null) {
            synchronized (q9dVar) {
                if (!q9dVar.a.isEmpty() && ((int[]) q9dVar.a.get(0)).length > 2) {
                    if (((int[]) q9dVar.a.get(0))[2] != 0) {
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
        return s9d.c(this.Z.url, this.a0, v0());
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
            dad dadVar = this.g0;
            if (dadVar != null && dadVar.s != 0) {
                j = SystemClock.uptimeMillis() - dadVar.s;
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
            sb.append(uptimeMillis >= 0 ? js8.n(uptimeMillis, ", running ", " ms") : ", not running");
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
                str4 = js8.n(j, ", touched ", " ms ago");
            }
            op9.s(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.Y != null) {
            y9d y9dVar = this.a0;
            if ((y9dVar == null || y9dVar.h <= 0) && l0() != this.l0) {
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
        this.n0 = s9d.j(this.Z.url, this.a0, v0());
        p0(i, "away: ".concat(str), str2, false);
        bt9 bt9Var = this.a;
        bt9Var.P();
        pa7 pa7Var = bt9Var.b;
        if (pa7Var != null) {
            pa7Var.M1 = true;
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
        this.n0 = s9d.j(this.Z.url, this.a0, v0());
        bt9 bt9Var = this.a;
        if (z3) {
            p0(i, str, str2, z);
            bt9Var.P();
            if (z) {
                this.r0 = SystemClock.uptimeMillis();
                this.s0 = false;
            }
        }
        pa7 pa7Var = bt9Var.b;
        if (pa7Var != null) {
            pa7Var.M1 = true;
        }
        vd2 vd2Var = bt9Var.E;
        pd2 pd2Var = bt9Var.F;
        View view = this.Y;
        if (view == null || vd2Var == null || pd2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !j0() && (vd2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) vd2Var.getParent();
            if (vd2Var.getBottom() > view2.getPaddingTop() && vd2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            pd2Var.u1(vd2Var, z2, z2);
        } else {
            pd2Var.i2(vd2Var, z2, z2);
        }
    }

    public final void s0() {
        pa7 pa7Var;
        this.h0 = true;
        this.i0 = SystemClock.uptimeMillis();
        this.j0 = this.a0.e();
        this.a0.m(v0());
        bt9 bt9Var = this.a;
        vd2 vd2Var = bt9Var.E;
        iwb resourcesProvider = vd2Var != null ? vd2Var.getResourcesProvider() : null;
        this.c0 = jad.e(resourcesProvider, bt9Var.D());
        this.a0.k(jad.a(resourcesProvider, bt9Var.D()));
        this.g0.b(this.a0);
        this.g0.q(true);
        p9d p9dVar = (p9d) s9d.a.get(this.Z.url);
        if (p9dVar != null) {
            p9dVar.w = this;
        }
        s9d.u(this.a0);
        boolean z = this.q0 && (pa7Var = bt9Var.b) != null && pa7Var.M1;
        this.q0 = false;
        if (z || l0() != this.l0) {
            bm.f3(new lb8((byte) 6, (Object) this, z));
        }
    }

    @Override // cad
    public final void setCursor(String str) {
        View view = this.Y;
        if (view == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        ti0.l(view, str);
    }

    public final void t0() {
        if (this.h0) {
            this.h0 = false;
            bm.r(this.k0);
            this.g0.q(false);
            this.g0.r();
            y9d y9dVar = this.a0;
            if (y9dVar != null) {
                s9d.r(y9dVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
