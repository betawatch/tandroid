// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class q99 {
    public static int X;
    public float A;
    public boolean B;
    public int C;
    public boolean D;
    public int F;
    public int G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final qca K;
    public float O;
    public float P;
    public n99 Q;
    public boolean R;
    public e49 S;
    public float a;
    public int b;
    public int c;
    public float d;
    public float e;
    public float f;
    public float g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int k;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public final float q;
    public int r;
    public final bh0 w;
    public z77 x;
    public wue y;
    public Integer z;
    public static final Paint T = new Paint(1);
    public static final Paint U = new Paint(1);
    public static final Paint V = new Paint(1);
    public static final TextPaint W = new TextPaint(1);
    public static final m99 Y = new m99();
    public static int Z = 1;
    public static final eh7 a0 = new eh7(23);
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final HashMap u = new HashMap();
    public final HashMap v = new HashMap();
    public final HashMap E = new HashMap();
    public final ArrayList L = new ArrayList();
    public final RectF M = new RectF();
    public final Rect N = new Rect();
    public final int l = zhf.w0;

    public q99(bh0 bh0Var, qca qcaVar) {
        this.w = bh0Var;
        this.K = qcaVar;
        n(this.y);
        this.q = ViewConfiguration.get(a.b).getScaledTouchSlop();
    }

    public static boolean g(qqc qqcVar, qqc qqcVar2) {
        return ((qqcVar instanceof vqc) && (qqcVar2 instanceof vqc)) ? TextUtils.equals(((vqc) qqcVar).emoticon, ((vqc) qqcVar2).emoticon) : (qqcVar instanceof uqc) && (qqcVar2 instanceof uqc) && ((uqc) qqcVar).document_id == ((uqc) qqcVar2).document_id;
    }

    public static void h(RectF rectF, RectF rectF2, Path path) {
        path.rewind();
        float f = rectF.left;
        rectF2.set(f, rectF.top, pm.M(12.0f) + f, rectF.top + pm.M(12.0f));
        path.arcTo(rectF2, -90.0f, -90.0f, false);
        rectF2.set(rectF.left, rectF.bottom - pm.M(12.0f), rectF.left + pm.M(12.0f), rectF.bottom);
        path.arcTo(rectF2, -180.0f, -90.0f, false);
        float f2 = rectF.height() > ((float) pm.M(26.0f)) ? 1.4f : 0.0f;
        float O = rectF.right - pm.O(9.09f);
        float O2 = O - pm.O(0.056f);
        float O3 = pm.O(1.22f) + O;
        float O4 = pm.O(3.07f) + O;
        float O5 = pm.O(2.406f) + O;
        float O6 = pm.O(8.27f + f2) + O;
        float O7 = pm.O(8.923f + f2) + O;
        float O8 = pm.O(1.753f) + rectF.top;
        float O9 = rectF.bottom - pm.O(1.753f);
        float O10 = pm.O(0.663f) + rectF.top;
        float O11 = rectF.bottom - pm.O(0.663f);
        float f3 = 10.263f + f2;
        float O12 = pm.O(f3) + rectF.top;
        float O13 = rectF.bottom - pm.O(f3);
        float f4 = f2 + 11.333f;
        float O14 = pm.O(f4) + rectF.top;
        float O15 = rectF.bottom - pm.O(f4);
        path.lineTo(O2, rectF.bottom);
        path.cubicTo(O3, rectF.bottom, O5, O11, O4, O9);
        path.lineTo(O6, O13);
        path.cubicTo(O7, O15, O7, O14, O6, O12);
        path.lineTo(O4, O8);
        float f5 = rectF.top;
        path.cubicTo(O5, O10, O3, f5, O2, f5);
        path.close();
    }

    public static long j(TLObject tLObject) {
        if (tLObject instanceof s8d) {
            return ((s8d) tLObject).id;
        }
        if (tLObject instanceof iqb) {
            return ((iqb) tLObject).id;
        }
        return 0L;
    }

    public static void n(wue wueVar) {
        T.setColor(ave.u0(ave.Te, wueVar));
        int u0 = ave.u0(ave.Bi, wueVar);
        TextPaint textPaint = W;
        textPaint.setColor(u0);
        dd8.n(textPaint, pm.M(12.0f));
        V.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final boolean a() {
        ArrayList arrayList;
        ce0 ce0Var;
        int i;
        int i2;
        if (this.x == null) {
            return false;
        }
        HashMap hashMap = this.v;
        hashMap.clear();
        int i3 = 0;
        while (true) {
            arrayList = this.t;
            if (i3 >= arrayList.size()) {
                break;
            }
            ((n99) arrayList.get(i3)).b();
            i3++;
        }
        arrayList.clear();
        hashMap.putAll(this.u);
        int i4 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.s;
            if (i4 >= arrayList2.size()) {
                break;
            }
            n99 n99Var = (n99) arrayList2.get(i4);
            String str = n99Var.n;
            ly2 ly2Var = n99Var.E;
            n99 n99Var2 = (n99) hashMap.get(str);
            if (n99Var2 != null) {
                hashMap.remove(n99Var.n);
                int i5 = n99Var.w;
                int i6 = n99Var2.w;
                if (i5 == i6 && n99Var.x == n99Var2.x && n99Var.z == n99Var2.z && n99Var.v == n99Var2.v && n99Var.o == n99Var2.o && n99Var.S == null && n99Var2.S == null) {
                    n99Var.b = (byte) 0;
                    i4++;
                } else {
                    n99Var.c = i6;
                    n99Var.d = n99Var2.x;
                    n99Var.e = n99Var2.z;
                    n99Var.h = n99Var2.M;
                    n99Var.f = n99Var2.N;
                    n99Var.g = n99Var2.O;
                    n99Var.b = (byte) 3;
                    int i7 = n99Var.v;
                    int i8 = n99Var2.v;
                    if (i7 != i8 && ly2Var != null) {
                        ly2Var.c(i8, false);
                        ly2Var.c(n99Var.v, true);
                    }
                    if (n99Var.S == null) {
                        if (n99Var2.S != null) {
                            n99Var.p(new ArrayList());
                        }
                    }
                    if (n99Var2.S == null) {
                        n99Var2.p(new ArrayList());
                    }
                    ArrayList arrayList3 = n99Var2.T;
                    ArrayList arrayList4 = n99Var.T;
                    if (arrayList3 != null && arrayList4 != null && arrayList3.size() == arrayList4.size()) {
                        for (0; i2 < arrayList3.size(); i2 + 1) {
                            TLObject tLObject = (TLObject) arrayList3.get(i2);
                            TLObject tLObject2 = (TLObject) arrayList4.get(i2);
                            i2 = (tLObject == null || tLObject2 == null || j(tLObject) != j(tLObject2)) ? 0 : i2 + 1;
                        }
                    }
                    ce0 ce0Var2 = n99Var.S;
                    if (ce0Var2 != null && (ce0Var = n99Var2.S) != null) {
                        ValueAnimator valueAnimator = ce0Var.f;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            if (ce0Var2.w) {
                                ce0Var2.w = false;
                                ce0Var2.k();
                            }
                        }
                        TLObject[] tLObjectArr = new TLObject[3];
                        int i9 = 0;
                        while (true) {
                            i = this.l;
                            if (i9 >= 3) {
                                break;
                            }
                            tLObjectArr[i9] = ce0Var2.b[i9].h;
                            ce0Var2.j(i9, i, ce0Var.b[i9].h);
                            i9++;
                        }
                        ce0Var2.a(false, true);
                        for (int i10 = 0; i10 < 3; i10++) {
                            ce0Var2.j(i10, i, tLObjectArr[i10]);
                        }
                        ce0Var2.d = true;
                        ce0Var2.a(true, false);
                    }
                }
            } else {
                n99Var.b = (byte) 1;
            }
            z = true;
            i4++;
        }
        if (!hashMap.isEmpty()) {
            arrayList.addAll(hashMap.values());
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((n99) arrayList.get(i11)).k = ((n99) arrayList.get(i11)).m;
                ((n99) arrayList.get(i11)).a();
            }
            z = true;
        }
        if (this.h) {
            float f = this.f;
            if (f != this.b || this.g != this.c) {
                this.i = true;
                this.d = f;
                this.e = this.g;
                z = true;
            }
        }
        if (this.C != this.o) {
            z = true;
        }
        int i12 = this.F;
        if (i12 == this.n) {
            return z;
        }
        this.j = true;
        this.G = i12;
        return true;
    }

    public final void b(p99 p99Var) {
        int i = 0;
        if (p99Var.g == 0) {
            HashMap hashMap = this.E;
            if (hashMap.get(p99Var) == null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.n0(this.w);
                int i2 = X;
                X = i2 + 1;
                imageReceiver.y1 = Integer.toString(i2);
                blb blbVar = (blb) cw6.e0(this.l).r.get(p99Var.f);
                if (blbVar != null) {
                    imageReceiver.b0(tq5.c(blbVar.center_icon), "40_40_nolimit", null, "tgs", blbVar, 1);
                }
                imageReceiver.L(0);
                imageReceiver.H();
                hashMap.put(p99Var, imageReceiver);
                return;
            }
        }
        if (!this.J || p99Var.g == 0) {
            return;
        }
        while (true) {
            ArrayList arrayList = this.s;
            if (i >= arrayList.size()) {
                return;
            }
            if (p99Var.f(((n99) arrayList.get(i)).q)) {
                ((n99) arrayList.get(i)).q();
                return;
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c(MotionEvent motionEvent) {
        z77 z77Var;
        fac facVar;
        int i = 0;
        if (this.p || (z77Var = this.x) == null || (facVar = z77Var.k) == null || facVar.reactions == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        bh0 bh0Var = this.w;
        float paddingTop = y - bh0Var.getPaddingTop();
        if (bh0Var instanceof wl1) {
            x -= ((wl1) bh0Var).M / 2.0f;
        }
        float f = x - this.b;
        float f2 = paddingTop - this.c;
        if (motionEvent.getAction() == 0) {
            ArrayList arrayList = this.s;
            int size = arrayList.size();
            while (true) {
                if (i >= size) {
                    break;
                }
                if (f <= ((n99) arrayList.get(i)).w || f >= ((n99) arrayList.get(i)).w + ((n99) arrayList.get(i)).z || f2 <= ((n99) arrayList.get(i)).x || f2 >= ((n99) arrayList.get(i)).x + ((n99) arrayList.get(i)).A) {
                    i++;
                } else {
                    this.O = motionEvent.getX();
                    this.P = paddingTop;
                    this.Q = (n99) arrayList.get(i);
                    e49 e49Var = this.S;
                    if (e49Var != null) {
                        pm.r(e49Var);
                        this.S = null;
                    }
                    this.Q.X.c(true);
                    e49 e49Var2 = new e49(this, this.Q, (byte) 16);
                    this.S = e49Var2;
                    pm.i3(e49Var2, ViewConfiguration.getLongPressTimeout());
                    this.R = true;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            boolean z = this.R;
            float f3 = this.q;
            if ((z && Math.abs(motionEvent.getX() - this.O) > f3) || Math.abs(paddingTop - this.P) > f3) {
                this.R = false;
                n99 n99Var = this.Q;
                if (n99Var != null) {
                    n99Var.X.c(false);
                }
                this.Q = null;
                e49 e49Var3 = this.S;
                if (e49Var3 != null) {
                    pm.r(e49Var3);
                    this.S = null;
                }
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            e49 e49Var4 = this.S;
            if (e49Var4 != null) {
                pm.r(e49Var4);
                this.S = null;
            }
            if (this.R && this.Q != null && motionEvent.getAction() == 1) {
                ((yn5) bh0Var).l(this.Q.a, false, motionEvent.getX(), paddingTop);
            }
            this.R = false;
            n99 n99Var2 = this.Q;
            if (n99Var2 != null) {
                n99Var2.X.c(false);
            }
            this.Q = null;
        }
        return this.R;
    }

    public final void d(Canvas canvas, float f, Integer num) {
        float f2;
        float f3;
        float f4;
        Canvas canvas2 = canvas;
        boolean z = this.p;
        ArrayList arrayList = this.t;
        if (z && arrayList.isEmpty()) {
            return;
        }
        float f5 = this.b;
        float f6 = this.c;
        if (this.p) {
            f5 = this.f;
            f6 = this.g;
        } else if (this.i) {
            float f7 = 1.0f - f;
            f5 = (f5 * f) + (this.d * f7);
            f6 = (f6 * f) + (this.e * f7);
        }
        float f8 = f5;
        float f9 = f6;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.s;
            if (i2 >= arrayList2.size()) {
                break;
            }
            n99 n99Var = (n99) arrayList2.get(i2);
            if (this.z == null && num == null && this.A < 0.5f) {
                n99Var.c();
            }
            if (!Integer.valueOf(n99Var.q.hashCode()).equals(this.z) && (num == null || n99Var.q.hashCode() == num.intValue())) {
                canvas2.save();
                float f10 = n99Var.w;
                float f11 = n99Var.x;
                if (f != 1.0f && n99Var.b == 3) {
                    float f12 = 1.0f - f;
                    f10 = (f10 * f) + (n99Var.c * f12);
                    f11 = (f11 * f) + (n99Var.d * f12);
                }
                if (f == 1.0f || n99Var.b != 1) {
                    f2 = 1.0f;
                } else {
                    float f13 = (f * 0.5f) + 0.5f;
                    canvas2.scale(f13, f13, (n99Var.z / 2.0f) + f8 + f10, (n99Var.A / 2.0f) + f9 + f11);
                    f2 = f;
                }
                float f14 = f10 + f8;
                float f15 = f11 + f9;
                if (n99Var.b == 3) {
                    f3 = f2;
                    f4 = f;
                } else {
                    f3 = f2;
                    f4 = 1.0f;
                }
                n99Var.d(canvas2, f14, f15, f4, f3, num != null, this.B, this.A);
                canvas2.restore();
            }
            i2++;
        }
        while (i < arrayList.size()) {
            n99 n99Var2 = (n99) arrayList.get(i);
            float f16 = 1.0f - f;
            float f17 = (f16 * 0.5f) + 0.5f;
            canvas2.save();
            canvas2.scale(f17, f17, (n99Var2.z / 2.0f) + n99Var2.w + f8, (n99Var2.A / 2.0f) + n99Var2.x + f9);
            ((n99) arrayList.get(i)).d(canvas2, n99Var2.w + f8, n99Var2.x + f9, 1.0f, f16, false, this.B, this.A);
            canvas.restore();
            i++;
            canvas2 = canvas;
        }
    }

    public final void e(Canvas canvas, float f) {
        float f2;
        boolean z = this.p;
        ArrayList arrayList = this.t;
        if (z && arrayList.isEmpty()) {
            return;
        }
        float f3 = this.b;
        float f4 = this.c;
        float f5 = 1.0f;
        if (this.p) {
            f3 = this.f;
            f4 = this.g;
        } else if (this.i) {
            float f6 = 1.0f - f;
            f3 = (f3 * f) + (this.d * f6);
            f4 = (f4 * f) + (this.e * f6);
        }
        int i = 0;
        boolean z2 = false;
        while (true) {
            ArrayList arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            n99 n99Var = (n99) arrayList2.get(i);
            if (n99Var.l) {
                canvas.save();
                float f7 = n99Var.w;
                float f8 = n99Var.x;
                if (f != f5) {
                    f2 = f5;
                    if (n99Var.b == 3) {
                        float f9 = f2 - f;
                        f7 = (f7 * f) + (n99Var.c * f9);
                        f8 = (f8 * f) + (n99Var.d * f9);
                    }
                } else {
                    f2 = f5;
                }
                if (f != f5 && n99Var.b == 1) {
                    float f10 = (f * 0.5f) + 0.5f;
                    canvas.scale(f10, f10, (n99Var.z / 2.0f) + f3 + f7, (n99Var.A / 2.0f) + f4 + f8);
                }
                z2 = z2 || n99Var.f(canvas, f7 + f3, f8 + f4);
                canvas.restore();
            } else {
                f2 = f5;
            }
            i++;
            f5 = f2;
        }
        float f11 = f5;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            n99 n99Var2 = (n99) arrayList.get(i2);
            if (n99Var2.l) {
                float f12 = ((f11 - f) * 0.5f) + 0.5f;
                canvas.save();
                canvas.scale(f12, f12, (n99Var2.z / 2.0f) + n99Var2.w + f3, (n99Var2.A / 2.0f) + n99Var2.x + f4);
                boolean z3 = z2 || ((n99) arrayList.get(i2)).f(canvas, ((float) n99Var2.w) + f3, ((float) n99Var2.x) + f4);
                canvas.restore();
                z2 = z3;
            }
        }
    }

    public final void f(st1 st1Var, Canvas canvas, int i, Integer num) {
        if (this.p && this.t.isEmpty()) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 >= arrayList.size()) {
                return;
            }
            n99 n99Var = (n99) arrayList.get(i2);
            if (num != null && n99Var.q.hashCode() == num.intValue()) {
                RectF rectF = pm.P;
                rectF.set(n99Var.s);
                float M = pm.M(140.0f);
                float M2 = pm.M(14.0f);
                float i3 = Utilities.i(rectF.left - pm.M(12.0f), ((this.w instanceof hc2 ? ((hc2) r8).getParentWidth() : pm.q.x) - M) - pm.M(24.0f), pm.M(24.0f));
                float f = rectF.top - M2;
                float f2 = i;
                float f3 = f + f2;
                RectF rectF2 = this.M;
                rectF2.set(i3, (f - M) + f2, M + i3, f3);
                float interpolation = t43.h.getInterpolation(this.A);
                pm.Z1(interpolation, rectF, rectF2, rectF2);
                int i4 = n99Var.U;
                p99 p99Var = n99Var.r;
                View view = n99Var.V;
                if (n99Var.e0 == null && n99Var.f0 == null) {
                    if (view != null && (view.getParent() instanceof View)) {
                        view = (View) view.getParent();
                    }
                    if (n99Var.q != null && !p99Var.a) {
                        if (p99Var.f != null) {
                            blb blbVar = (blb) cw6.e0(i4).r.get(p99Var.f);
                            if (blbVar != null && blbVar.activate_animation != null) {
                                ijb f4 = lr3.f(blbVar.static_icon, ave.U6, 1.0f, null);
                                ImageReceiver imageReceiver = new ImageReceiver(view);
                                n99Var.e0 = imageReceiver;
                                imageReceiver.k0(7);
                                n99Var.e0.H();
                                n99Var.e0.o0(pm.M(14.0f));
                                ImageReceiver imageReceiver2 = n99Var.e0;
                                imageReceiver2.y0 = true;
                                imageReceiver2.x0 = true;
                                imageReceiver2.L(1);
                                ImageReceiver imageReceiver3 = n99Var.e0;
                                imageReceiver3.A0 = true;
                                imageReceiver3.b0(tq5.c(blbVar.activate_animation), "140_140", f4, null, blbVar, 1);
                            }
                        } else if (p99Var.g != 0) {
                            en enVar = new en(24, i4, p99Var.g);
                            n99Var.f0 = enVar;
                            enVar.b(view);
                        }
                    }
                }
                this.N.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                if (interpolation > 0.0f) {
                    ImageReceiver imageReceiver4 = n99Var.e0;
                    if (imageReceiver4 != null) {
                        imageReceiver4.i0(rectF2);
                        n99Var.e0.setAlpha(interpolation);
                        n99Var.e0.g(canvas);
                    } else {
                        en enVar2 = n99Var.f0;
                        if (enVar2 != null) {
                            enVar2.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                            n99Var.f0.setAlpha((int) (interpolation * 255.0f));
                            n99Var.f0.draw(canvas);
                        }
                    }
                    st1Var.invalidate();
                }
            }
            i2++;
        }
    }

    public final float i(float f) {
        if (!this.j) {
            return this.n;
        }
        return (this.n * f) + ((1.0f - f) * this.G);
    }

    public final n99 k(p99 p99Var) {
        String l;
        if (p99Var.a) {
            l = "stars";
        } else {
            String str = p99Var.f;
            l = str != null ? str : Long.toString(p99Var.g);
        }
        return l(l);
    }

    public final n99 l(String str) {
        return (n99) this.u.get(str);
    }

    public final boolean m() {
        if (this.I) {
            return !(this.p && this.t.isEmpty()) && a3i.e(8200) && a3i.e(131072);
        }
        return false;
    }

    public final void o(int i, int i2) {
        ArrayList arrayList;
        float f;
        boolean z;
        int i3;
        int i4;
        float f2;
        int i5;
        this.m = 0;
        this.o = 0;
        this.k = 0;
        this.n = 0;
        if (this.p) {
            return;
        }
        ArrayList arrayList2 = this.L;
        arrayList2.clear();
        bh0 bh0Var = this.w;
        boolean z2 = bh0Var instanceof hc2;
        float f3 = 26.0f;
        int reactionHeight = z2 ? ((hc2) bh0Var).getReactionHeight() : pm.M(26.0f);
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            arrayList = this.s;
            f = f3;
            if (i6 >= arrayList.size()) {
                break;
            }
            n99 n99Var = (n99) arrayList.get(i6);
            n99Var.getClass();
            wo woVar = n99Var.F;
            ly2 ly2Var = n99Var.E;
            bh0 bh0Var2 = bh0Var;
            if (n99Var.R) {
                n99Var.z = pm.M(42.0f);
                n99Var.A = pm.M(f);
                if (n99Var.t) {
                    n99Var.z = (int) (woVar.d + pm.M(8.0f) + n99Var.z);
                } else if (ly2Var != null && n99Var.v > 1) {
                    z = z2;
                    n99Var.z = dd8.v(8.0f, (int) Math.ceil(ly2Var.l), n99Var.z);
                    i3 = i6;
                    i4 = i7;
                }
                z = z2;
                i3 = i6;
                i4 = i7;
            } else {
                z = z2;
                n99Var.z = pm.M(n99Var.C != null ? 6.0f : 4.0f) + pm.M(20.0f) + pm.M(8.0f);
                if (n99Var.S != null && n99Var.T.size() > 0) {
                    n99Var.T.size();
                    n99Var.z = (int) (((n99Var.T.size() > 1 ? n99Var.T.size() - 1 : 0) * pm.M(20.0f) * 0.8f) + pm.M(20.0f) + pm.M(2.0f) + pm.M(1.0f) + n99Var.z);
                    n99Var.S.o = reactionHeight;
                } else if (n99Var.t) {
                    n99Var.z = (int) (woVar.d + pm.M(8.0f) + n99Var.z);
                } else {
                    int ceil = (int) Math.ceil(ly2Var.l);
                    int i11 = n99Var.z;
                    if (ceil > 0) {
                        i3 = i6;
                        i4 = i7;
                        n99Var.z = dd8.v((z && ((hc2) bh0Var2).F2()) ? 9.0f : 8.0f, (int) Math.ceil(ly2Var.l), i11);
                    } else {
                        i3 = i6;
                        i4 = i7;
                        n99Var.z = i11 - pm.M(1.0f);
                    }
                    n99Var.A = reactionHeight;
                    ly2Var.d(reactionHeight, pm.M(100.0f));
                }
                i3 = i6;
                i4 = i7;
                n99Var.A = reactionHeight;
                ly2Var.d(reactionHeight, pm.M(100.0f));
            }
            if (i4 + n99Var.z > i) {
                arrayList2.add(Integer.valueOf(i4));
                f2 = 4.0f;
                i9 = dd8.v(4.0f, n99Var.A, i9);
                i10++;
                i5 = 0;
            } else {
                f2 = 4.0f;
                i5 = i4;
            }
            n99Var.w = i5;
            n99Var.x = i9;
            n99Var.y = i10;
            i7 = dd8.v(f2, n99Var.z, i5);
            if (i7 > i8) {
                i8 = i7;
            }
            i6 = i3 + 1;
            f3 = f;
            bh0Var = bh0Var2;
            z2 = z;
        }
        int i12 = i7;
        arrayList2.add(Integer.valueOf(i12));
        if (i2 == 5 && !arrayList.isEmpty()) {
            int i13 = ((n99) arrayList.get(0)).x;
            int i14 = 0;
            for (int i15 = 0; i15 < arrayList.size(); i15++) {
                if (((n99) arrayList.get(i15)).x != i13) {
                    int i16 = i15 - 1;
                    int i17 = i - (((n99) arrayList.get(i16)).w + ((n99) arrayList.get(i16)).z);
                    while (i14 < i15) {
                        ((n99) arrayList.get(i14)).w += i17;
                        i14++;
                    }
                    i14 = i15;
                }
            }
            int size = arrayList.size() - 1;
            int i18 = i - (((n99) arrayList.get(size)).w + ((n99) arrayList.get(size)).z);
            while (i14 <= size) {
                ((n99) arrayList.get(i14)).w += i18;
                i14++;
            }
        } else if (i2 == 1 && !arrayList.isEmpty()) {
            for (int i19 = 0; i19 < arrayList.size(); i19++) {
                n99 n99Var2 = (n99) arrayList.get(i19);
                int i20 = n99Var2.y;
                n99Var2.w = (int) vp1.x(i, (i20 < 0 || i20 >= arrayList2.size()) ? 0.0f : ((Integer) arrayList2.get(n99Var2.y)).intValue(), 2.0f, n99Var2.w);
            }
        }
        this.r = i12;
        if (i2 == 5 || i2 == 1) {
            this.o = i;
        } else {
            this.o = i8;
        }
        this.m = i9 + (arrayList.size() == 0 ? 0 : ((n99) arrayList.get(0)).R ? pm.M(f) : reactionHeight);
        this.a = 0.0f;
    }

    public final void p() {
        int i = 0;
        this.D = false;
        while (true) {
            ArrayList arrayList = this.s;
            if (i >= arrayList.size()) {
                break;
            }
            ((n99) arrayList.get(i)).b();
            i++;
        }
        HashMap hashMap = this.E;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                ((ImageReceiver) it.next()).J();
            }
        }
        hashMap.clear();
    }

    public final void q() {
        HashMap hashMap = this.u;
        hashMap.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i >= arrayList.size()) {
                this.h = !this.p;
                this.f = this.b;
                this.g = this.c;
                this.C = this.o;
                this.F = this.n;
                return;
            }
            hashMap.put(((n99) arrayList.get(i)).n, (n99) arrayList.get(i));
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x0143, code lost:
    
        if (((uqc) r7).document_id == ((uqc) r15).document_id) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x025d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014b A[LOOP:3: B:41:0x00f7->B:50:0x014b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0153 A[EDGE_INSN: B:51:0x0153->B:52:0x0153 BREAK  A[LOOP:3: B:41:0x00f7->B:50:0x014b], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(z77 z77Var, boolean z, wue wueVar) {
        int i;
        ?? r7;
        ygc ygcVar;
        boolean z2;
        int i2;
        rqc rqcVar;
        int i3;
        n99 n99Var;
        int i4;
        int i5;
        boolean z3;
        boolean z4;
        boolean z5 = z;
        this.y = wueVar;
        this.J = z5;
        this.x = z77Var;
        ArrayList arrayList = this.s;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ?? r5 = 0;
        r5 = 0;
        r5 = 0;
        this.H = false;
        this.I = false;
        arrayList.clear();
        if (z77Var != null) {
            long E0 = z77.E0(z77Var.k);
            m99 m99Var = Y;
            m99Var.a = E0;
            ygc ygcVar2 = z77Var.k.reactions;
            if (ygcVar2 != null && ygcVar2.results != null) {
                int i6 = 0;
                for (int i7 = 0; i7 < z77Var.k.reactions.results.size(); i7++) {
                    i6 += z77Var.k.reactions.results.get(i7).count;
                }
                int i8 = this.l;
                lqb P0 = gg7.w1(i8).P0(-z77.E0(z77Var.k));
                if (!z77Var.k.reactions.results.isEmpty() && P0 != null && P0.paid_reactions_available) {
                    boolean z6 = false;
                    for (int i9 = 0; i9 < z77Var.k.reactions.results.size(); i9++) {
                        qqc qqcVar = z77Var.k.reactions.results.get(i9).reaction;
                        if (qqcVar instanceof xqc) {
                            z6 = true;
                        }
                        if (qqcVar instanceof vqc) {
                            String str = ((vqc) qqcVar).emoticon;
                            TextUtils.equals("👍", str);
                            TextUtils.equals("👎", str);
                        }
                    }
                    if (!z6) {
                        z2 = true;
                        ArrayList arrayList3 = new ArrayList();
                        if (z2) {
                            arrayList3.add(new xqc());
                        }
                        i2 = -arrayList3.size();
                        while (i2 < z77Var.k.reactions.results.size()) {
                            if (i2 < 0) {
                                rqcVar = new sqc();
                                rqcVar.reaction = (qqc) arrayList3.get(arrayList3.size() + i2);
                                rqcVar.chosen = r5;
                                rqcVar.count = r5 == true ? 1 : 0;
                            } else {
                                rqcVar = z77Var.k.reactions.results.get(i2);
                            }
                            int i10 = r5 == true ? 1 : 0;
                            while (true) {
                                if (i10 >= arrayList2.size()) {
                                    i3 = i8;
                                    n99Var = null;
                                    break;
                                }
                                n99Var = (n99) arrayList2.get(i10);
                                qqc qqcVar2 = n99Var.q;
                                qqc qqcVar3 = rqcVar.reaction;
                                qqcVar2.getClass();
                                if ((qqcVar2 instanceof wqc) && (qqcVar3 instanceof wqc)) {
                                    i3 = i8;
                                } else {
                                    if ((qqcVar2 instanceof vqc) && (qqcVar3 instanceof vqc)) {
                                        z4 = TextUtils.equals(((vqc) qqcVar2).emoticon, ((vqc) qqcVar3).emoticon);
                                        i3 = i8;
                                    } else {
                                        if ((qqcVar2 instanceof uqc) && (qqcVar3 instanceof uqc)) {
                                            i3 = i8;
                                        } else {
                                            i3 = i8;
                                        }
                                        z4 = false;
                                    }
                                    if (!z4) {
                                        break;
                                    }
                                    i10++;
                                    i8 = i3;
                                }
                                z4 = true;
                                if (!z4) {
                                }
                            }
                            o99 o99Var = new o99(this, n99Var, rqcVar, z5);
                            o99Var.Q = z77Var.L2();
                            arrayList.add(o99Var);
                            this.I = this.I || o99Var.l;
                            if (!z5) {
                                fac facVar = z77Var.k;
                                if (facVar.reactions.recent_reactions != null) {
                                    long E02 = z77.E0(facVar);
                                    ly2 ly2Var = o99Var.E;
                                    if (E02 > 0 && !iif.A(z77.E0(z77Var.k))) {
                                        ArrayList arrayList4 = new ArrayList();
                                        s8d f = zhf.h(i3).f();
                                        s8d b2 = gg7.w1(i3).b2(Long.valueOf(z77.E0(z77Var.k)));
                                        if (rqcVar.count == 2) {
                                            if (f != null) {
                                                arrayList4.add(f);
                                            }
                                            if (b2 != null) {
                                                arrayList4.add(b2);
                                            }
                                        } else if (rqcVar.chosen) {
                                            if (f != null) {
                                                arrayList4.add(f);
                                            }
                                        } else if (b2 != null) {
                                            arrayList4.add(b2);
                                        }
                                        o99Var.p(arrayList4);
                                        if (!arrayList4.isEmpty()) {
                                            o99Var.v = 0;
                                            ly2Var.c(0, false);
                                        }
                                    } else if (rqcVar.count <= 3 && i6 <= 3) {
                                        int i11 = 0;
                                        ArrayList arrayList5 = null;
                                        while (i11 < z77Var.k.reactions.recent_reactions.size()) {
                                            rgc rgcVar = z77Var.k.reactions.recent_reactions.get(i11);
                                            p99 e = p99.e(rgcVar.reaction);
                                            p99 e2 = p99.e(rqcVar.reaction);
                                            int i12 = i11;
                                            int i13 = i6;
                                            int i14 = i2;
                                            TLObject f2 = gg7.w1(i3).f2(z77.G1(rgcVar.peer_id));
                                            if (e.equals(e2) && f2 != null) {
                                                if (arrayList5 == null) {
                                                    arrayList5 = new ArrayList();
                                                }
                                                arrayList5.add(f2);
                                            }
                                            i11 = i12 + 1;
                                            i6 = i13;
                                            i2 = i14;
                                        }
                                        i4 = i6;
                                        i5 = i2;
                                        o99Var.p(arrayList5);
                                        if (arrayList5 != null && !arrayList5.isEmpty()) {
                                            z3 = false;
                                            o99Var.v = 0;
                                            ly2Var.c(0, false);
                                            if (this.D) {
                                                o99Var.a();
                                            }
                                            i2 = i5 + 1;
                                            r5 = z3;
                                            i8 = i3;
                                            i6 = i4;
                                            z5 = z;
                                        }
                                        z3 = false;
                                        if (this.D) {
                                        }
                                        i2 = i5 + 1;
                                        r5 = z3;
                                        i8 = i3;
                                        i6 = i4;
                                        z5 = z;
                                    }
                                }
                            }
                            i4 = i6;
                            i5 = i2;
                            z3 = false;
                            if (this.D) {
                            }
                            i2 = i5 + 1;
                            r5 = z3;
                            i8 = i3;
                            i6 = i4;
                            z5 = z;
                        }
                    }
                }
                z2 = false;
                ArrayList arrayList32 = new ArrayList();
                if (z2) {
                }
                i2 = -arrayList32.size();
                while (i2 < z77Var.k.reactions.results.size()) {
                }
            }
            i = r5;
            if (!arrayList.isEmpty()) {
                Collections.sort(arrayList, m99Var);
                for (int i15 = i; i15 < arrayList.size(); i15++) {
                    rqc rqcVar2 = ((n99) arrayList.get(i15)).a;
                    int i16 = Z;
                    Z = i16 + 1;
                    rqcVar2.lastDrawnPosition = i16;
                }
            }
            fac facVar2 = z77Var.k;
            if (facVar2 != null && (ygcVar = facVar2.reactions) != null) {
                for (int i17 = i; i17 < ygcVar.recent_reactions.size(); i17++) {
                    if (ygcVar.recent_reactions.get(i17).unread) {
                        r7 = 1;
                        break;
                    }
                }
            }
            r7 = i;
            this.H = r7;
        } else {
            i = 0;
        }
        for (int i18 = i; i18 < arrayList2.size(); i18++) {
            ((n99) arrayList2.get(i18)).b();
        }
        this.p = arrayList.isEmpty();
    }
}
