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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ku9 extends bs9 implements pyf {
    public static final AtomicInteger y0 = new AtomicInteger();
    public final TL_iv.pageBlockEmbed c0;
    public lyf d0;
    public final boolean e0;
    public int f0;
    private final Path g0;
    public final float[] h0;
    public final int i0;
    public qyf j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final vm9 n0;
    public int o0;
    public int p0;
    public String q0;
    public bzf r0;
    public mhe[] s0;
    public boolean t0;
    public long u0;
    public boolean v0;
    public boolean w0;
    public float x0;

    /* JADX WARN: Removed duplicated region for block: B:44:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ku9(ft9 ft9Var, Rect rect, int i, TL_iv.pageBlockEmbed pageblockembed, boolean z) {
        super(ft9Var, rect, i);
        boolean z2;
        Paint paint;
        int ceil;
        TLRPC.Message message;
        this.g0 = new Path();
        this.h0 = new float[8];
        this.i0 = y0.incrementAndGet();
        this.n0 = new vm9(this, (byte) 10);
        this.c0 = pageblockembed;
        this.e0 = z;
        this.d0 = fyf.h(pageblockembed.url);
        this.o0 = l0();
        String j = fyf.j(pageblockembed.url, this.d0, v0());
        this.q0 = j;
        if (j.equals("placeholder") || this.q0.startsWith("cache of width")) {
            nm.h3(new ht5(pageblockembed.url, v0(), ft9Var.D()));
        }
        String str = pageblockembed.url;
        ConcurrentHashMap concurrentHashMap = fyf.a;
        cyf cyfVar = (cyf) concurrentHashMap.get(str);
        ku9 ku9Var = cyfVar == null ? null : cyfVar.w;
        if (ku9Var != null && ku9Var != this && ku9Var.o0 != this.o0) {
            p0(ku9Var.o0, "new layout, width " + Math.round(ku9Var.v0() / nm.p) + " -> " + Math.round(v0() / nm.p), ku9Var.q0, false);
        }
        cyf cyfVar2 = (cyf) concurrentHashMap.get(pageblockembed.url);
        if (cyfVar2 != null) {
            cyfVar2.w = this;
        }
        xa7 xa7Var = this.a.b;
        if (this.d0 == null || xa7Var == null || xa7Var.k == null) {
            return;
        }
        if ((fna.B0 && !xa7Var.b4()) || (!TextUtils.isEmpty(xa7Var.k.message) && !xa7Var.k.invert_media)) {
            this.d0.j(0.0f, 0.0f, false);
            return;
        }
        if (!xa7Var.r1) {
            TLRPC.Message message2 = xa7Var.k;
            if (!message2.edit_hide && ((message2.flags & 32768) != 0 || xa7Var.l3())) {
                z2 = true;
                String e4 = od2.e4(xa7Var, xa7Var, z2, xa7Var.k.edit_date);
                paint = aje.N2;
                if (paint == null) {
                    paint = new Paint(1);
                    paint.setTextSize(nm.M(12.0f));
                }
                ceil = (int) Math.ceil(paint.measureText(e4));
                message = xa7Var.k;
                if ((message.flags & 1024) != 0 && aje.G3 != null) {
                    String S = ki6.S(null, Math.max(1, message.views));
                    Drawable drawable = aje.G3;
                    ceil = (int) ((((paint.getTextSize() - nm.M(2.0f)) * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S))) + nm.M(10.0f) + ceil);
                }
                this.d0.j(m0(nm.M(23.0f)), m0(u0(ceil, xa7Var.b4())), false);
            }
        }
        z2 = false;
        String e42 = od2.e4(xa7Var, xa7Var, z2, xa7Var.k.edit_date);
        paint = aje.N2;
        if (paint == null) {
        }
        ceil = (int) Math.ceil(paint.measureText(e42));
        message = xa7Var.k;
        if ((message.flags & 1024) != 0) {
            String S2 = ki6.S(null, Math.max(1, message.views));
            Drawable drawable2 = aje.G3;
            ceil = (int) ((((paint.getTextSize() - nm.M(2.0f)) * drawable2.getIntrinsicWidth()) / drawable2.getIntrinsicHeight()) + ((int) Math.ceil(paint.measureText(S2))) + nm.M(10.0f) + ceil);
        }
        this.d0.j(m0(nm.M(23.0f)), m0(u0(ceil, xa7Var.b4())), false);
    }

    public static int k0() {
        int i = fna.U0;
        return (nm.M(9.0f) + (i >= 15 ? nm.M(2.0f) : i >= 11 ? nm.M(1.0f) : 0)) - nm.M(2.0f);
    }

    public static float m0(int i) {
        return (float) Math.ceil((i / nm.p) - 0.01f);
    }

    public static int u0(int i, boolean z) {
        return nm.M(4.0f) + nm.M(6.0f) + i + (nm.M(fna.U0 < 10 ? 4.0f : 6.0f) << 1) + (z ? nm.M(20.0f) : 0);
    }

    @Override // bs9
    public final int J() {
        Rect rect = this.b;
        return rect.top + this.o0 + rect.bottom;
    }

    @Override // bs9
    public final mhe[] M() {
        return this.s0;
    }

    @Override // bs9
    public final boolean Q() {
        qyf qyfVar = this.j0;
        if (qyfVar == null || !this.k0 || !qyfVar.w || (qyfVar.L & 3) == 2) {
            return false;
        }
        return qyfVar.z || qyfVar.o();
    }

    @Override // bs9
    public final void U() {
        lyf lyfVar = this.d0;
        TL_iv.pageBlockEmbed pageblockembed = this.c0;
        if (lyfVar == null) {
            lyfVar = fyf.h(pageblockembed.url);
            this.d0 = lyfVar;
        }
        if (lyfVar == null) {
            return;
        }
        if (this.j0 == null) {
            this.j0 = new qyf(this, nm.p);
        }
        cyf cyfVar = (cyf) fyf.a.get(pageblockembed.url);
        if (cyfVar != null) {
            ArrayList arrayList = cyfVar.x;
            if (!arrayList.contains(this)) {
                arrayList.add(this);
            }
            if (fyf.p(arrayList) != this) {
                qyf qyfVar = this.j0;
                lyf lyfVar2 = this.d0;
                qyfVar.r();
                qyfVar.p = lyfVar2;
                qyfVar.r = lyfVar2 != null;
                return;
            }
            ku9 ku9Var = cyfVar.y;
            cyfVar.y = this;
            if (ku9Var != null && ku9Var != this && ku9Var.k0 && ku9Var.j0 != null) {
                ku9Var.t0();
                qyf qyfVar2 = ku9Var.j0;
                lyf lyfVar3 = ku9Var.d0;
                qyfVar2.r();
                qyfVar2.p = lyfVar3;
                qyfVar2.r = lyfVar3 != null;
                View view = ku9Var.b0;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
        s0();
    }

    @Override // bs9
    public final void W() {
        qyf qyfVar;
        if (this.j0 != null) {
            t0();
            this.j0.r();
            cyf cyfVar = (cyf) fyf.a.get(this.c0.url);
            if (cyfVar != null) {
                ArrayList arrayList = cyfVar.x;
                arrayList.remove(this);
                if (cyfVar.y == this) {
                    ku9 p = fyf.p(arrayList);
                    cyfVar.y = p;
                    if (p == null || p.k0 || p.b0 == null || (qyfVar = p.j0) == null || p.d0 == null) {
                        return;
                    }
                    qyfVar.r();
                    p.s0();
                    p.b0.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    @Override // bs9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(Canvas canvas) {
        float f;
        float f2;
        int i;
        View view;
        od2 od2Var;
        if (this.j0 == null) {
            return;
        }
        int i2 = this.f0;
        ft9 ft9Var = this.a;
        od2 od2Var2 = ft9Var.E;
        vd2 vd2Var = null;
        if (i2 != wyf.e(od2Var2 != null ? od2Var2.getResourcesProvider() : null, ft9Var.D())) {
            od2 od2Var3 = ft9Var.E;
            wie resourcesProvider = od2Var3 != null ? od2Var3.getResourcesProvider() : null;
            this.f0 = wyf.e(resourcesProvider, ft9Var.D());
            this.d0.k(wyf.a(resourcesProvider, ft9Var.D()));
        }
        this.p0 = R() ? 0 : Math.max(0, Math.min(k0(), ft9Var.S - nm.M(2.0f)));
        int v0 = v0();
        float f3 = this.o0;
        if (this.u0 != 0 && (od2Var = ft9Var.E) != null) {
            vd2Var = od2Var.getTransitionParams();
        }
        if (vd2Var != null) {
            if (vd2Var.x0) {
                this.v0 = true;
                f2 = vd2Var.k0 + 0.0f;
                f3 += vd2Var.j0;
                f = j0() ? vd2Var.j0 : vd2Var.k0;
                if (j0()) {
                    f += this.o0 - l0();
                }
                this.x0 = f3;
                canvas.save();
                canvas.translate(-this.p0, 0.0f);
                this.g0.rewind();
                i = fna.U0;
                if (i > 2) {
                    i -= 2;
                }
                int M = nm.M(i);
                int min = Math.min(nm.M(3.0f), M);
                boolean z = this.e0;
                float f4 = (z || ft9Var.A() || (!ft9Var.D() && ft9Var.F())) ? min : M;
                float f5 = (z || (ft9Var.D() && ft9Var.F())) ? min : M;
                float[] fArr = this.h0;
                fArr[1] = f4;
                fArr[0] = f4;
                fArr[3] = f5;
                fArr[2] = f5;
                float f6 = (this.w0 || !ft9Var.D()) ? min : M;
                float f7 = (this.w0 || ft9Var.D()) ? min : M;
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
        i = fna.U0;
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

    @Override // bs9
    public final boolean Z(MotionEvent motionEvent) {
        if (this.j0 == null || !this.k0) {
            return false;
        }
        String str = this.c0.url;
        cyf cyfVar = fyf.m(str) ? (cyf) fyf.a.get(str) : null;
        if (cyfVar != null && cyfVar.k) {
            return false;
        }
        motionEvent.offsetLocation(this.p0, 0.0f);
        try {
            return this.j0.n(motionEvent);
        } finally {
            motionEvent.offsetLocation(-this.p0, 0.0f);
        }
    }

    @Override // pyf
    public final void c() {
        od2 od2Var = this.a.E;
        if (od2Var == null || od2Var.rb == null) {
            return;
        }
        try {
            od2Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        od2Var.rb.z(od2Var, od2Var.k1, od2Var.l1);
    }

    @Override // pyf
    public final void d() {
        lyf lyfVar = this.d0;
        uyf d = lyfVar == null ? null : lyfVar.d();
        bzf bzfVar = d == null ? null : d.g;
        if (bzfVar != this.r0) {
            this.r0 = bzfVar;
            if (bzfVar != null) {
                ArrayList arrayList = bzfVar.a;
                this.s0 = new mhe[arrayList.size()];
                int i = 0;
                while (true) {
                    mhe[] mheVarArr = this.s0;
                    if (i >= mheVarArr.length) {
                        break;
                    }
                    mheVarArr[i] = new bn9(this, (zyf) arrayList.get(i));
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

    @Override // pyf
    public final void h() {
        vm9 vm9Var = this.n0;
        nm.r(vm9Var);
        if (this.m0) {
            if (SystemClock.uptimeMillis() - this.l0 < 1500) {
                nm.i3(vm9Var, 200L);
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
            nm.i3(vm9Var, 1500L);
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
        lyf lyfVar = this.d0;
        ConcurrentHashMap concurrentHashMap = fyf.a;
        if (lyfVar != null && lyfVar.h > 0) {
            return lyfVar.k;
        }
        cyf cyfVar = fyf.m(str) ? (cyf) fyf.a.get(str) : null;
        dyf dyfVar = cyfVar != null ? (dyf) fyf.b.get(cyfVar.a()) : null;
        if (dyfVar != null) {
            synchronized (dyfVar) {
                if (!dyfVar.a.isEmpty() && ((int[]) dyfVar.a.get(0)).length > 2) {
                    if (((int[]) dyfVar.a.get(0))[2] != 0) {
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
        return fyf.c(this.c0.url, this.d0, v0());
    }

    public final float n0() {
        return this.b.top + this.x0;
    }

    public final float o0() {
        return v0() + (this.b.left - this.p0);
    }

    public final void p0(int i, String str, String str2, boolean z) {
        String str3;
        if (y21.a) {
            long j = -1;
            long uptimeMillis = this.k0 ? SystemClock.uptimeMillis() - this.l0 : -1L;
            qyf qyfVar = this.j0;
            if (qyfVar != null && qyfVar.s != 0) {
                j = SystemClock.uptimeMillis() - qyfVar.s;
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
            sb.append(uptimeMillis >= 0 ? vs8.n(uptimeMillis, ", running ", " ms") : ", not running");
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
                str4 = vs8.n(j, ", touched ", " ms ago");
            }
            g59.r(str4, sb);
        }
    }

    public final void q0(String str) {
        if (this.b0 != null) {
            lyf lyfVar = this.d0;
            if ((lyfVar == null || lyfVar.h <= 0) && l0() != this.o0) {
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
        this.q0 = fyf.j(this.c0.url, this.d0, v0());
        p0(i, "away: ".concat(str), str2, false);
        ft9 ft9Var = this.a;
        ft9Var.P();
        xa7 xa7Var = ft9Var.b;
        if (xa7Var != null) {
            xa7Var.M1 = true;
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
        this.q0 = fyf.j(this.c0.url, this.d0, v0());
        ft9 ft9Var = this.a;
        if (z3) {
            p0(i, str, str2, z);
            ft9Var.P();
            if (z) {
                this.u0 = SystemClock.uptimeMillis();
                this.v0 = false;
            }
        }
        xa7 xa7Var = ft9Var.b;
        if (xa7Var != null) {
            xa7Var.M1 = true;
        }
        od2 od2Var = ft9Var.E;
        hd2 hd2Var = ft9Var.F;
        View view = this.b0;
        if (view == null || od2Var == null || hd2Var == null) {
            if (view != null) {
                view.requestLayout();
                return;
            }
            return;
        }
        if (z3 && !j0() && (od2Var.getParent() instanceof RecyclerView)) {
            View view2 = (View) od2Var.getParent();
            if (od2Var.getBottom() > view2.getPaddingTop() && od2Var.getTop() < view2.getHeight() - view2.getPaddingBottom()) {
                z2 = true;
            }
        }
        if (z) {
            hd2Var.y1(od2Var, z2, z2);
        } else {
            hd2Var.f2(od2Var, z2, z2);
        }
    }

    public final void s0() {
        xa7 xa7Var;
        this.k0 = true;
        this.l0 = SystemClock.uptimeMillis();
        this.m0 = this.d0.e();
        this.d0.m(v0());
        ft9 ft9Var = this.a;
        od2 od2Var = ft9Var.E;
        wie resourcesProvider = od2Var != null ? od2Var.getResourcesProvider() : null;
        this.f0 = wyf.e(resourcesProvider, ft9Var.D());
        this.d0.k(wyf.a(resourcesProvider, ft9Var.D()));
        this.j0.b(this.d0);
        this.j0.q(true);
        cyf cyfVar = (cyf) fyf.a.get(this.c0.url);
        if (cyfVar != null) {
            cyfVar.w = this;
        }
        fyf.u(this.d0);
        boolean z = this.t0 && (xa7Var = ft9Var.b) != null && xa7Var.M1;
        this.t0 = false;
        if (z || l0() != this.o0) {
            nm.h3(new dc8((Object) this, z, (byte) 6));
        }
    }

    @Override // pyf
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
            lyf lyfVar = this.d0;
            if (lyfVar != null) {
                fyf.r(lyfVar);
            }
        }
    }

    public final int v0() {
        return this.c + (k0() << 1);
    }
}
