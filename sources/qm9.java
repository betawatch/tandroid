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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qm9 {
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
    public final ora K;
    public float O;
    public float P;
    public nm9 Q;
    public boolean R;
    public bh9 S;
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
    public final di0 w;
    public fi7 x;
    public h8c y;
    public Integer z;
    public static final Paint T = new Paint(1);
    public static final Paint U = new Paint(1);
    public static final Paint V = new Paint(1);
    public static final TextPaint W = new TextPaint(1);
    public static final mm9 Y = new mm9();
    public static int Z = 1;
    public static final wv7 a0 = new wv7((byte) 19);
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final HashMap u = new HashMap();
    public final HashMap v = new HashMap();
    public final HashMap E = new HashMap();
    public final ArrayList L = new ArrayList();
    public final RectF M = new RectF();
    public final Rect N = new Rect();
    public final int l = hwc.w0;

    public qm9(di0 di0Var, ora oraVar) {
        this.w = di0Var;
        this.K = oraVar;
        n(this.y);
        this.q = ViewConfiguration.get(a.b).getScaledTouchSlop();
    }

    public static boolean g(TLRPC.Reaction reaction, TLRPC.Reaction reaction2) {
        return ((reaction instanceof TLRPC.TL_reactionEmoji) && (reaction2 instanceof TLRPC.TL_reactionEmoji)) ? TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, ((TLRPC.TL_reactionEmoji) reaction2).emoticon) : (reaction instanceof TLRPC.TL_reactionCustomEmoji) && (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id;
    }

    public static void h(RectF rectF, RectF rectF2, Path path) {
        path.rewind();
        float f = rectF.left;
        rectF2.set(f, rectF.top, cn.M(12.0f) + f, rectF.top + cn.M(12.0f));
        path.arcTo(rectF2, -90.0f, -90.0f, false);
        rectF2.set(rectF.left, rectF.bottom - cn.M(12.0f), rectF.left + cn.M(12.0f), rectF.bottom);
        path.arcTo(rectF2, -180.0f, -90.0f, false);
        float f2 = rectF.height() > ((float) cn.M(26.0f)) ? 1.4f : 0.0f;
        float O = rectF.right - cn.O(9.09f);
        float O2 = O - cn.O(0.056f);
        float O3 = cn.O(1.22f) + O;
        float O4 = cn.O(3.07f) + O;
        float O5 = cn.O(2.406f) + O;
        float O6 = cn.O(8.27f + f2) + O;
        float O7 = cn.O(8.923f + f2) + O;
        float O8 = cn.O(1.753f) + rectF.top;
        float O9 = rectF.bottom - cn.O(1.753f);
        float O10 = cn.O(0.663f) + rectF.top;
        float O11 = rectF.bottom - cn.O(0.663f);
        float f3 = 10.263f + f2;
        float O12 = cn.O(f3) + rectF.top;
        float O13 = rectF.bottom - cn.O(f3);
        float f4 = f2 + 11.333f;
        float O14 = cn.O(f4) + rectF.top;
        float O15 = rectF.bottom - cn.O(f4);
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
        if (tLObject instanceof TLRPC.User) {
            return ((TLRPC.User) tLObject).id;
        }
        if (tLObject instanceof TLRPC.Chat) {
            return ((TLRPC.Chat) tLObject).id;
        }
        return 0L;
    }

    public static void n(h8c h8cVar) {
        T.setColor(l8c.u0(l8c.Te, h8cVar));
        int u0 = l8c.u0(l8c.Bi, h8cVar);
        TextPaint textPaint = W;
        textPaint.setColor(u0);
        dg9.p(textPaint, cn.M(12.0f));
        V.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final boolean a() {
        ArrayList arrayList;
        cf0 cf0Var;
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
            ((nm9) arrayList.get(i3)).b();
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
            nm9 nm9Var = (nm9) arrayList2.get(i4);
            String str = nm9Var.n;
            b33 b33Var = nm9Var.E;
            nm9 nm9Var2 = (nm9) hashMap.get(str);
            if (nm9Var2 != null) {
                hashMap.remove(nm9Var.n);
                int i5 = nm9Var.w;
                int i6 = nm9Var2.w;
                if (i5 == i6 && nm9Var.x == nm9Var2.x && nm9Var.z == nm9Var2.z && nm9Var.v == nm9Var2.v && nm9Var.o == nm9Var2.o && nm9Var.S == null && nm9Var2.S == null) {
                    nm9Var.b = (byte) 0;
                    i4++;
                } else {
                    nm9Var.c = i6;
                    nm9Var.d = nm9Var2.x;
                    nm9Var.e = nm9Var2.z;
                    nm9Var.h = nm9Var2.M;
                    nm9Var.f = nm9Var2.N;
                    nm9Var.g = nm9Var2.O;
                    nm9Var.b = (byte) 3;
                    int i7 = nm9Var.v;
                    int i8 = nm9Var2.v;
                    if (i7 != i8 && b33Var != null) {
                        b33Var.c(i8, false);
                        b33Var.c(nm9Var.v, true);
                    }
                    if (nm9Var.S == null) {
                        if (nm9Var2.S != null) {
                            nm9Var.p(new ArrayList());
                        }
                    }
                    if (nm9Var2.S == null) {
                        nm9Var2.p(new ArrayList());
                    }
                    ArrayList arrayList3 = nm9Var2.T;
                    ArrayList arrayList4 = nm9Var.T;
                    if (arrayList3 != null && arrayList4 != null && arrayList3.size() == arrayList4.size()) {
                        for (0; i2 < arrayList3.size(); i2 + 1) {
                            TLObject tLObject = (TLObject) arrayList3.get(i2);
                            TLObject tLObject2 = (TLObject) arrayList4.get(i2);
                            i2 = (tLObject == null || tLObject2 == null || j(tLObject) != j(tLObject2)) ? 0 : i2 + 1;
                        }
                    }
                    cf0 cf0Var2 = nm9Var.S;
                    if (cf0Var2 != null && (cf0Var = nm9Var2.S) != null) {
                        ValueAnimator valueAnimator = cf0Var.f;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            if (cf0Var2.w) {
                                cf0Var2.w = false;
                                cf0Var2.k();
                            }
                        }
                        TLObject[] tLObjectArr = new TLObject[3];
                        int i9 = 0;
                        while (true) {
                            i = this.l;
                            if (i9 >= 3) {
                                break;
                            }
                            tLObjectArr[i9] = cf0Var2.b[i9].h;
                            cf0Var2.j(i9, i, cf0Var.b[i9].h);
                            i9++;
                        }
                        cf0Var2.a(false, true);
                        for (int i10 = 0; i10 < 3; i10++) {
                            cf0Var2.j(i10, i, tLObjectArr[i10]);
                        }
                        cf0Var2.d = true;
                        cf0Var2.a(true, false);
                    }
                }
            } else {
                nm9Var.b = (byte) 1;
            }
            z = true;
            i4++;
        }
        if (!hashMap.isEmpty()) {
            arrayList.addAll(hashMap.values());
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((nm9) arrayList.get(i11)).k = ((nm9) arrayList.get(i11)).m;
                ((nm9) arrayList.get(i11)).a();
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

    public final void b(pm9 pm9Var) {
        int i = 0;
        if (pm9Var.g == 0) {
            HashMap hashMap = this.E;
            if (hashMap.get(pm9Var) == null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.o0(this.w);
                int i2 = X;
                X = i2 + 1;
                imageReceiver.y1 = Integer.toString(i2);
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(this.l).r.get(pm9Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.c0(xz5.b(tL_availableReaction.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction, 1);
                }
                imageReceiver.L(0);
                imageReceiver.H();
                hashMap.put(pm9Var, imageReceiver);
                return;
            }
        }
        if (!this.J || pm9Var.g == 0) {
            return;
        }
        while (true) {
            ArrayList arrayList = this.s;
            if (i >= arrayList.size()) {
                return;
            }
            if (pm9Var.f(((nm9) arrayList.get(i)).q)) {
                ((nm9) arrayList.get(i)).q();
                return;
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c(MotionEvent motionEvent) {
        fi7 fi7Var;
        TLRPC.Message message;
        int i = 0;
        if (this.p || (fi7Var = this.x) == null || (message = fi7Var.k) == null || message.reactions == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        di0 di0Var = this.w;
        float paddingTop = y - di0Var.getPaddingTop();
        if (di0Var instanceof fo1) {
            x -= ((fo1) di0Var).M / 2.0f;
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
                if (f <= ((nm9) arrayList.get(i)).w || f >= ((nm9) arrayList.get(i)).w + ((nm9) arrayList.get(i)).z || f2 <= ((nm9) arrayList.get(i)).x || f2 >= ((nm9) arrayList.get(i)).x + ((nm9) arrayList.get(i)).A) {
                    i++;
                } else {
                    this.O = motionEvent.getX();
                    this.P = paddingTop;
                    this.Q = (nm9) arrayList.get(i);
                    bh9 bh9Var = this.S;
                    if (bh9Var != null) {
                        cn.r(bh9Var);
                        this.S = null;
                    }
                    this.Q.X.c(true);
                    bh9 bh9Var2 = new bh9(this, this.Q, (byte) 14);
                    this.S = bh9Var2;
                    cn.h3(bh9Var2, ViewConfiguration.getLongPressTimeout());
                    this.R = true;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            boolean z = this.R;
            float f3 = this.q;
            if ((z && Math.abs(motionEvent.getX() - this.O) > f3) || Math.abs(paddingTop - this.P) > f3) {
                this.R = false;
                nm9 nm9Var = this.Q;
                if (nm9Var != null) {
                    nm9Var.X.c(false);
                }
                this.Q = null;
                bh9 bh9Var3 = this.S;
                if (bh9Var3 != null) {
                    cn.r(bh9Var3);
                    this.S = null;
                }
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            bh9 bh9Var4 = this.S;
            if (bh9Var4 != null) {
                cn.r(bh9Var4);
                this.S = null;
            }
            if (this.R && this.Q != null && motionEvent.getAction() == 1) {
                ((ax5) di0Var).c(this.Q.a, false, motionEvent.getX(), paddingTop);
            }
            this.R = false;
            nm9 nm9Var2 = this.Q;
            if (nm9Var2 != null) {
                nm9Var2.X.c(false);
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
            nm9 nm9Var = (nm9) arrayList2.get(i2);
            if (this.z == null && num == null && this.A < 0.5f) {
                nm9Var.c();
            }
            if (!Integer.valueOf(nm9Var.q.hashCode()).equals(this.z) && (num == null || nm9Var.q.hashCode() == num.intValue())) {
                canvas2.save();
                float f10 = nm9Var.w;
                float f11 = nm9Var.x;
                if (f != 1.0f && nm9Var.b == 3) {
                    float f12 = 1.0f - f;
                    f10 = (f10 * f) + (nm9Var.c * f12);
                    f11 = (f11 * f) + (nm9Var.d * f12);
                }
                if (f == 1.0f || nm9Var.b != 1) {
                    f2 = 1.0f;
                } else {
                    float f13 = (f * 0.5f) + 0.5f;
                    canvas2.scale(f13, f13, (nm9Var.z / 2.0f) + f8 + f10, (nm9Var.A / 2.0f) + f9 + f11);
                    f2 = f;
                }
                float f14 = f10 + f8;
                float f15 = f11 + f9;
                if (nm9Var.b == 3) {
                    f3 = f2;
                    f4 = f;
                } else {
                    f3 = f2;
                    f4 = 1.0f;
                }
                nm9Var.d(canvas2, f14, f15, f4, f3, num != null, this.B, this.A);
                canvas2.restore();
            }
            i2++;
        }
        while (i < arrayList.size()) {
            nm9 nm9Var2 = (nm9) arrayList.get(i);
            float f16 = 1.0f - f;
            float f17 = (f16 * 0.5f) + 0.5f;
            canvas2.save();
            canvas2.scale(f17, f17, (nm9Var2.z / 2.0f) + nm9Var2.w + f8, (nm9Var2.A / 2.0f) + nm9Var2.x + f9);
            ((nm9) arrayList.get(i)).d(canvas2, nm9Var2.w + f8, nm9Var2.x + f9, 1.0f, f16, false, this.B, this.A);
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
            nm9 nm9Var = (nm9) arrayList2.get(i);
            if (nm9Var.l) {
                canvas.save();
                float f7 = nm9Var.w;
                float f8 = nm9Var.x;
                if (f != f5) {
                    f2 = f5;
                    if (nm9Var.b == 3) {
                        float f9 = f2 - f;
                        f7 = (f7 * f) + (nm9Var.c * f9);
                        f8 = (f8 * f) + (nm9Var.d * f9);
                    }
                } else {
                    f2 = f5;
                }
                if (f != f5 && nm9Var.b == 1) {
                    float f10 = (f * 0.5f) + 0.5f;
                    canvas.scale(f10, f10, (nm9Var.z / 2.0f) + f3 + f7, (nm9Var.A / 2.0f) + f4 + f8);
                }
                z2 = z2 || nm9Var.f(canvas, f7 + f3, f8 + f4);
                canvas.restore();
            } else {
                f2 = f5;
            }
            i++;
            f5 = f2;
        }
        float f11 = f5;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            nm9 nm9Var2 = (nm9) arrayList.get(i2);
            if (nm9Var2.l) {
                float f12 = ((f11 - f) * 0.5f) + 0.5f;
                canvas.save();
                canvas.scale(f12, f12, (nm9Var2.z / 2.0f) + nm9Var2.w + f3, (nm9Var2.A / 2.0f) + nm9Var2.x + f4);
                boolean z3 = z2 || ((nm9) arrayList.get(i2)).f(canvas, ((float) nm9Var2.w) + f3, ((float) nm9Var2.x) + f4);
                canvas.restore();
                z2 = z3;
            }
        }
    }

    public final void f(lw1 lw1Var, Canvas canvas, int i, Integer num) {
        if (this.p && this.t.isEmpty()) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 >= arrayList.size()) {
                return;
            }
            nm9 nm9Var = (nm9) arrayList.get(i2);
            if (num != null && nm9Var.q.hashCode() == num.intValue()) {
                RectF rectF = cn.P;
                rectF.set(nm9Var.s);
                float M = cn.M(140.0f);
                float M2 = cn.M(14.0f);
                float i3 = Utilities.i(rectF.left - cn.M(12.0f), ((this.w instanceof eg2 ? ((eg2) r8).getParentWidth() : cn.q.x) - M) - cn.M(24.0f), cn.M(24.0f));
                float f = rectF.top - M2;
                float f2 = i;
                float f3 = f + f2;
                RectF rectF2 = this.M;
                rectF2.set(i3, (f - M) + f2, M + i3, f3);
                float interpolation = m93.h.getInterpolation(this.A);
                cn.Z1(interpolation, rectF, rectF2, rectF2);
                int i4 = nm9Var.U;
                pm9 pm9Var = nm9Var.r;
                View view = nm9Var.V;
                if (nm9Var.e0 == null && nm9Var.f0 == null) {
                    if (view != null && (view.getParent() instanceof View)) {
                        view = (View) view.getParent();
                    }
                    if (nm9Var.q != null && !pm9Var.a) {
                        if (pm9Var.f != null) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(i4).r.get(pm9Var.f);
                            if (tL_availableReaction != null && tL_availableReaction.activate_animation != null) {
                                q0c f4 = hw3.f(tL_availableReaction.static_icon, l8c.U6, 1.0f, null);
                                ImageReceiver imageReceiver = new ImageReceiver(view);
                                nm9Var.e0 = imageReceiver;
                                imageReceiver.l0(7);
                                nm9Var.e0.H();
                                nm9Var.e0.p0(cn.M(14.0f));
                                ImageReceiver imageReceiver2 = nm9Var.e0;
                                imageReceiver2.y0 = true;
                                imageReceiver2.x0 = true;
                                imageReceiver2.L(1);
                                ImageReceiver imageReceiver3 = nm9Var.e0;
                                imageReceiver3.A0 = true;
                                imageReceiver3.c0(xz5.b(tL_availableReaction.activate_animation), "140_140", f4, null, tL_availableReaction, 1);
                            }
                        } else if (pm9Var.g != 0) {
                            rn rnVar = new rn(24, i4, pm9Var.g);
                            nm9Var.f0 = rnVar;
                            rnVar.b(view);
                        }
                    }
                }
                this.N.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                if (interpolation > 0.0f) {
                    ImageReceiver imageReceiver4 = nm9Var.e0;
                    if (imageReceiver4 != null) {
                        imageReceiver4.j0(rectF2);
                        nm9Var.e0.setAlpha(interpolation);
                        nm9Var.e0.g(canvas);
                    } else {
                        rn rnVar2 = nm9Var.f0;
                        if (rnVar2 != null) {
                            rnVar2.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                            nm9Var.f0.setAlpha((int) (interpolation * 255.0f));
                            nm9Var.f0.draw(canvas);
                        }
                    }
                    lw1Var.invalidate();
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

    public final nm9 k(pm9 pm9Var) {
        String l;
        if (pm9Var.a) {
            l = "stars";
        } else {
            String str = pm9Var.f;
            l = str != null ? str : Long.toString(pm9Var.g);
        }
        return l(l);
    }

    public final nm9 l(String str) {
        return (nm9) this.u.get(str);
    }

    public final boolean m() {
        if (this.I) {
            return !(this.p && this.t.isEmpty()) && ol6.e(8200) && ol6.e(131072);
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
        di0 di0Var = this.w;
        boolean z2 = di0Var instanceof eg2;
        float f3 = 26.0f;
        int reactionHeight = z2 ? ((eg2) di0Var).getReactionHeight() : cn.M(26.0f);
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
            nm9 nm9Var = (nm9) arrayList.get(i6);
            nm9Var.getClass();
            jp jpVar = nm9Var.F;
            b33 b33Var = nm9Var.E;
            di0 di0Var2 = di0Var;
            if (nm9Var.R) {
                nm9Var.z = cn.M(42.0f);
                nm9Var.A = cn.M(f);
                if (nm9Var.t) {
                    nm9Var.z = (int) (jpVar.d + cn.M(8.0f) + nm9Var.z);
                } else if (b33Var != null && nm9Var.v > 1) {
                    z = z2;
                    nm9Var.z = dg9.w(8.0f, (int) Math.ceil(b33Var.l), nm9Var.z);
                    i3 = i6;
                    i4 = i7;
                }
                z = z2;
                i3 = i6;
                i4 = i7;
            } else {
                z = z2;
                nm9Var.z = cn.M(nm9Var.C != null ? 6.0f : 4.0f) + cn.M(20.0f) + cn.M(8.0f);
                if (nm9Var.S != null && nm9Var.T.size() > 0) {
                    nm9Var.T.size();
                    nm9Var.z = (int) (((nm9Var.T.size() > 1 ? nm9Var.T.size() - 1 : 0) * cn.M(20.0f) * 0.8f) + cn.M(20.0f) + cn.M(2.0f) + cn.M(1.0f) + nm9Var.z);
                    nm9Var.S.o = reactionHeight;
                } else if (nm9Var.t) {
                    nm9Var.z = (int) (jpVar.d + cn.M(8.0f) + nm9Var.z);
                } else {
                    int ceil = (int) Math.ceil(b33Var.l);
                    int i11 = nm9Var.z;
                    if (ceil > 0) {
                        i3 = i6;
                        i4 = i7;
                        nm9Var.z = dg9.w((z && ((eg2) di0Var2).C2()) ? 9.0f : 8.0f, (int) Math.ceil(b33Var.l), i11);
                    } else {
                        i3 = i6;
                        i4 = i7;
                        nm9Var.z = i11 - cn.M(1.0f);
                    }
                    nm9Var.A = reactionHeight;
                    b33Var.d(reactionHeight, cn.M(100.0f));
                }
                i3 = i6;
                i4 = i7;
                nm9Var.A = reactionHeight;
                b33Var.d(reactionHeight, cn.M(100.0f));
            }
            if (i4 + nm9Var.z > i) {
                arrayList2.add(Integer.valueOf(i4));
                f2 = 4.0f;
                i9 = dg9.w(4.0f, nm9Var.A, i9);
                i10++;
                i5 = 0;
            } else {
                f2 = 4.0f;
                i5 = i4;
            }
            nm9Var.w = i5;
            nm9Var.x = i9;
            nm9Var.y = i10;
            i7 = dg9.w(f2, nm9Var.z, i5);
            if (i7 > i8) {
                i8 = i7;
            }
            i6 = i3 + 1;
            f3 = f;
            di0Var = di0Var2;
            z2 = z;
        }
        int i12 = i7;
        arrayList2.add(Integer.valueOf(i12));
        if (i2 == 5 && !arrayList.isEmpty()) {
            int i13 = ((nm9) arrayList.get(0)).x;
            int i14 = 0;
            for (int i15 = 0; i15 < arrayList.size(); i15++) {
                if (((nm9) arrayList.get(i15)).x != i13) {
                    int i16 = i15 - 1;
                    int i17 = i - (((nm9) arrayList.get(i16)).w + ((nm9) arrayList.get(i16)).z);
                    while (i14 < i15) {
                        ((nm9) arrayList.get(i14)).w += i17;
                        i14++;
                    }
                    i14 = i15;
                }
            }
            int size = arrayList.size() - 1;
            int i18 = i - (((nm9) arrayList.get(size)).w + ((nm9) arrayList.get(size)).z);
            while (i14 <= size) {
                ((nm9) arrayList.get(i14)).w += i18;
                i14++;
            }
        } else if (i2 == 1 && !arrayList.isEmpty()) {
            for (int i19 = 0; i19 < arrayList.size(); i19++) {
                nm9 nm9Var2 = (nm9) arrayList.get(i19);
                int i20 = nm9Var2.y;
                nm9Var2.w = (int) ds1.x(i, (i20 < 0 || i20 >= arrayList2.size()) ? 0.0f : ((Integer) arrayList2.get(nm9Var2.y)).intValue(), 2.0f, nm9Var2.w);
            }
        }
        this.r = i12;
        if (i2 == 5 || i2 == 1) {
            this.o = i;
        } else {
            this.o = i8;
        }
        this.m = i9 + (arrayList.size() == 0 ? 0 : ((nm9) arrayList.get(0)).R ? cn.M(f) : reactionHeight);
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
            ((nm9) arrayList.get(i)).b();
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
            hashMap.put(((nm9) arrayList.get(i)).n, (nm9) arrayList.get(i));
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0226 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(fi7 fi7Var, boolean z, h8c h8cVar) {
        int i;
        ?? r7;
        TLRPC.TL_messageReactions tL_messageReactions;
        boolean z2;
        int i2;
        TLRPC.ReactionCount reactionCount;
        nm9 nm9Var;
        boolean z3;
        int i3;
        int i4;
        int i5;
        boolean z4 = z;
        this.y = h8cVar;
        this.J = z4;
        this.x = fi7Var;
        ArrayList arrayList = this.s;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ?? r5 = 0;
        r5 = 0;
        r5 = 0;
        this.H = false;
        this.I = false;
        arrayList.clear();
        if (fi7Var != null) {
            long E0 = fi7.E0(fi7Var.k);
            mm9 mm9Var = Y;
            mm9Var.a = E0;
            TLRPC.TL_messageReactions tL_messageReactions2 = fi7Var.k.reactions;
            if (tL_messageReactions2 != null && tL_messageReactions2.results != null) {
                int i6 = 0;
                for (int i7 = 0; i7 < fi7Var.k.reactions.results.size(); i7++) {
                    i6 += fi7Var.k.reactions.results.get(i7).count;
                }
                int i8 = this.l;
                TLRPC.ChatFull O0 = pq7.v1(i8).O0(-fi7.E0(fi7Var.k));
                if (!fi7Var.k.reactions.results.isEmpty() && O0 != null && O0.paid_reactions_available) {
                    boolean z5 = false;
                    for (int i9 = 0; i9 < fi7Var.k.reactions.results.size(); i9++) {
                        TLRPC.Reaction reaction = fi7Var.k.reactions.results.get(i9).reaction;
                        if (reaction instanceof TLRPC.TL_reactionPaid) {
                            z5 = true;
                        }
                        if (reaction instanceof TLRPC.TL_reactionEmoji) {
                            String str = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
                            TextUtils.equals("👍", str);
                            TextUtils.equals("👎", str);
                        }
                    }
                    if (!z5) {
                        z2 = true;
                        ArrayList arrayList3 = new ArrayList();
                        if (z2) {
                            arrayList3.add(new TLRPC.TL_reactionPaid());
                        }
                        i2 = -arrayList3.size();
                        while (i2 < fi7Var.k.reactions.results.size()) {
                            if (i2 < 0) {
                                reactionCount = new TLRPC.TL_reactionCount();
                                reactionCount.reaction = (TLRPC.Reaction) arrayList3.get(arrayList3.size() + i2);
                                reactionCount.chosen = r5;
                                reactionCount.count = r5 == true ? 1 : 0;
                            } else {
                                reactionCount = fi7Var.k.reactions.results.get(i2);
                            }
                            int i10 = r5 == true ? 1 : 0;
                            while (true) {
                                if (i10 >= arrayList2.size()) {
                                    nm9Var = null;
                                    break;
                                }
                                nm9Var = (nm9) arrayList2.get(i10);
                                if (nm9Var.q.equals(reactionCount.reaction)) {
                                    break;
                                } else {
                                    i10++;
                                }
                            }
                            om9 om9Var = new om9(this, nm9Var, reactionCount, z4);
                            om9Var.Q = fi7Var.J2();
                            arrayList.add(om9Var);
                            this.I = (this.I || om9Var.l) ? true : r5 == true ? 1 : 0;
                            if (!z4) {
                                TLRPC.Message message = fi7Var.k;
                                if (message.reactions.recent_reactions != null) {
                                    long E02 = fi7.E0(message);
                                    b33 b33Var = om9Var.E;
                                    if (E02 <= 0 || uwc.A(fi7.E0(fi7Var.k))) {
                                        i3 = i8;
                                        if (reactionCount.count <= 3 && i6 <= 3) {
                                            int i11 = 0;
                                            ArrayList arrayList4 = null;
                                            while (i11 < fi7Var.k.reactions.recent_reactions.size()) {
                                                TLRPC.MessagePeerReaction messagePeerReaction = fi7Var.k.reactions.recent_reactions.get(i11);
                                                pm9 d = pm9.d(messagePeerReaction.reaction);
                                                pm9 d2 = pm9.d(reactionCount.reaction);
                                                int i12 = i11;
                                                int i13 = i6;
                                                int i14 = i2;
                                                TLObject e2 = pq7.v1(i3).e2(fi7.F1(messagePeerReaction.peer_id));
                                                if (d.equals(d2) && e2 != null) {
                                                    if (arrayList4 == null) {
                                                        arrayList4 = new ArrayList();
                                                    }
                                                    arrayList4.add(e2);
                                                }
                                                i11 = i12 + 1;
                                                i6 = i13;
                                                i2 = i14;
                                            }
                                            i4 = i6;
                                            i5 = i2;
                                            om9Var.p(arrayList4);
                                            if (arrayList4 != null && !arrayList4.isEmpty()) {
                                                z3 = false;
                                                om9Var.v = 0;
                                                b33Var.c(0, false);
                                                if (!this.D) {
                                                    om9Var.a();
                                                }
                                                i2 = i5 + 1;
                                                r5 = z3;
                                                i8 = i3;
                                                i6 = i4;
                                                z4 = z;
                                            }
                                            z3 = false;
                                            if (!this.D) {
                                            }
                                            i2 = i5 + 1;
                                            r5 = z3;
                                            i8 = i3;
                                            i6 = i4;
                                            z4 = z;
                                        }
                                    } else {
                                        ArrayList arrayList5 = new ArrayList();
                                        TLRPC.User f = hwc.h(i8).f();
                                        TLRPC.User a2 = pq7.v1(i8).a2(Long.valueOf(fi7.E0(fi7Var.k)));
                                        i3 = i8;
                                        if (reactionCount.count == 2) {
                                            if (f != null) {
                                                arrayList5.add(f);
                                            }
                                            if (a2 != null) {
                                                arrayList5.add(a2);
                                            }
                                        } else if (reactionCount.chosen) {
                                            if (f != null) {
                                                arrayList5.add(f);
                                            }
                                        } else if (a2 != null) {
                                            arrayList5.add(a2);
                                        }
                                        om9Var.p(arrayList5);
                                        if (!arrayList5.isEmpty()) {
                                            om9Var.v = 0;
                                            b33Var.c(0, false);
                                        }
                                    }
                                    i4 = i6;
                                    i5 = i2;
                                    z3 = false;
                                    if (!this.D) {
                                    }
                                    i2 = i5 + 1;
                                    r5 = z3;
                                    i8 = i3;
                                    i6 = i4;
                                    z4 = z;
                                }
                            }
                            z3 = r5 == true ? 1 : 0;
                            i3 = i8;
                            i4 = i6;
                            i5 = i2;
                            if (!this.D) {
                            }
                            i2 = i5 + 1;
                            r5 = z3;
                            i8 = i3;
                            i6 = i4;
                            z4 = z;
                        }
                    }
                }
                z2 = false;
                ArrayList arrayList32 = new ArrayList();
                if (z2) {
                }
                i2 = -arrayList32.size();
                while (i2 < fi7Var.k.reactions.results.size()) {
                }
            }
            i = r5;
            if (!arrayList.isEmpty()) {
                Collections.sort(arrayList, mm9Var);
                for (int i15 = i; i15 < arrayList.size(); i15++) {
                    TLRPC.ReactionCount reactionCount2 = ((nm9) arrayList.get(i15)).a;
                    int i16 = Z;
                    Z = i16 + 1;
                    reactionCount2.lastDrawnPosition = i16;
                }
            }
            TLRPC.Message message2 = fi7Var.k;
            if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                for (int i17 = i; i17 < tL_messageReactions.recent_reactions.size(); i17++) {
                    if (tL_messageReactions.recent_reactions.get(i17).unread) {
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
            ((nm9) arrayList2.get(i18)).b();
        }
        this.p = arrayList.isEmpty();
    }
}
