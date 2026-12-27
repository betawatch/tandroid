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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class km9 {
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
    public final gra K;
    public float O;
    public float P;
    public hm9 Q;
    public boolean R;
    public wg9 S;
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
    public final ai0 w;
    public vh7 x;
    public krd y;
    public Integer z;
    public static final Paint T = new Paint(1);
    public static final Paint U = new Paint(1);
    public static final Paint V = new Paint(1);
    public static final TextPaint W = new TextPaint(1);
    public static final gm9 Y = new gm9();
    public static int Z = 1;
    public static final sv7 a0 = new sv7(19);
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final HashMap u = new HashMap();
    public final HashMap v = new HashMap();
    public final HashMap E = new HashMap();
    public final ArrayList L = new ArrayList();
    public final RectF M = new RectF();
    public final Rect N = new Rect();
    public final int l = mfe.w0;

    public km9(ai0 ai0Var, gra graVar) {
        this.w = ai0Var;
        this.K = graVar;
        n(this.y);
        this.q = ViewConfiguration.get(a.b).getScaledTouchSlop();
    }

    public static boolean g(TLRPC.Reaction reaction, TLRPC.Reaction reaction2) {
        return ((reaction instanceof TLRPC.TL_reactionEmoji) && (reaction2 instanceof TLRPC.TL_reactionEmoji)) ? TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, ((TLRPC.TL_reactionEmoji) reaction2).emoticon) : (reaction instanceof TLRPC.TL_reactionCustomEmoji) && (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id;
    }

    public static void h(RectF rectF, RectF rectF2, Path path) {
        path.rewind();
        float f = rectF.left;
        rectF2.set(f, rectF.top, an.M(12.0f) + f, rectF.top + an.M(12.0f));
        path.arcTo(rectF2, -90.0f, -90.0f, false);
        rectF2.set(rectF.left, rectF.bottom - an.M(12.0f), rectF.left + an.M(12.0f), rectF.bottom);
        path.arcTo(rectF2, -180.0f, -90.0f, false);
        float f2 = rectF.height() > ((float) an.M(26.0f)) ? 1.4f : 0.0f;
        float O = rectF.right - an.O(9.09f);
        float O2 = O - an.O(0.056f);
        float O3 = an.O(1.22f) + O;
        float O4 = an.O(3.07f) + O;
        float O5 = an.O(2.406f) + O;
        float O6 = an.O(8.27f + f2) + O;
        float O7 = an.O(8.923f + f2) + O;
        float O8 = an.O(1.753f) + rectF.top;
        float O9 = rectF.bottom - an.O(1.753f);
        float O10 = an.O(0.663f) + rectF.top;
        float O11 = rectF.bottom - an.O(0.663f);
        float f3 = 10.263f + f2;
        float O12 = an.O(f3) + rectF.top;
        float O13 = rectF.bottom - an.O(f3);
        float f4 = f2 + 11.333f;
        float O14 = an.O(f4) + rectF.top;
        float O15 = rectF.bottom - an.O(f4);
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

    public static void n(krd krdVar) {
        T.setColor(ord.u0(ord.Te, krdVar));
        int u0 = ord.u0(ord.Bi, krdVar);
        TextPaint textPaint = W;
        textPaint.setColor(u0);
        de9.o(textPaint, an.M(12.0f));
        V.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final boolean a() {
        ArrayList arrayList;
        af0 af0Var;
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
            ((hm9) arrayList.get(i3)).b();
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
            hm9 hm9Var = (hm9) arrayList2.get(i4);
            String str = hm9Var.n;
            t23 t23Var = hm9Var.E;
            hm9 hm9Var2 = (hm9) hashMap.get(str);
            if (hm9Var2 != null) {
                hashMap.remove(hm9Var.n);
                int i5 = hm9Var.w;
                int i6 = hm9Var2.w;
                if (i5 == i6 && hm9Var.x == hm9Var2.x && hm9Var.z == hm9Var2.z && hm9Var.v == hm9Var2.v && hm9Var.o == hm9Var2.o && hm9Var.S == null && hm9Var2.S == null) {
                    hm9Var.b = (byte) 0;
                    i4++;
                } else {
                    hm9Var.c = i6;
                    hm9Var.d = hm9Var2.x;
                    hm9Var.e = hm9Var2.z;
                    hm9Var.h = hm9Var2.M;
                    hm9Var.f = hm9Var2.N;
                    hm9Var.g = hm9Var2.O;
                    hm9Var.b = (byte) 3;
                    int i7 = hm9Var.v;
                    int i8 = hm9Var2.v;
                    if (i7 != i8 && t23Var != null) {
                        t23Var.c(i8, false);
                        t23Var.c(hm9Var.v, true);
                    }
                    if (hm9Var.S == null) {
                        if (hm9Var2.S != null) {
                            hm9Var.p(new ArrayList());
                        }
                    }
                    if (hm9Var2.S == null) {
                        hm9Var2.p(new ArrayList());
                    }
                    ArrayList arrayList3 = hm9Var2.T;
                    ArrayList arrayList4 = hm9Var.T;
                    if (arrayList3 != null && arrayList4 != null && arrayList3.size() == arrayList4.size()) {
                        for (0; i2 < arrayList3.size(); i2 + 1) {
                            TLObject tLObject = (TLObject) arrayList3.get(i2);
                            TLObject tLObject2 = (TLObject) arrayList4.get(i2);
                            i2 = (tLObject == null || tLObject2 == null || j(tLObject) != j(tLObject2)) ? 0 : i2 + 1;
                        }
                    }
                    af0 af0Var2 = hm9Var.S;
                    if (af0Var2 != null && (af0Var = hm9Var2.S) != null) {
                        ValueAnimator valueAnimator = af0Var.f;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            if (af0Var2.w) {
                                af0Var2.w = false;
                                af0Var2.k();
                            }
                        }
                        TLObject[] tLObjectArr = new TLObject[3];
                        int i9 = 0;
                        while (true) {
                            i = this.l;
                            if (i9 >= 3) {
                                break;
                            }
                            tLObjectArr[i9] = af0Var2.b[i9].h;
                            af0Var2.j(i9, i, af0Var.b[i9].h);
                            i9++;
                        }
                        af0Var2.a(false, true);
                        for (int i10 = 0; i10 < 3; i10++) {
                            af0Var2.j(i10, i, tLObjectArr[i10]);
                        }
                        af0Var2.d = true;
                        af0Var2.a(true, false);
                    }
                }
            } else {
                hm9Var.b = (byte) 1;
            }
            z = true;
            i4++;
        }
        if (!hashMap.isEmpty()) {
            arrayList.addAll(hashMap.values());
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((hm9) arrayList.get(i11)).k = ((hm9) arrayList.get(i11)).m;
                ((hm9) arrayList.get(i11)).a();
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

    public final void b(jm9 jm9Var) {
        int i = 0;
        if (jm9Var.g == 0) {
            HashMap hashMap = this.E;
            if (hashMap.get(jm9Var) == null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.o0(this.w);
                int i2 = X;
                X = i2 + 1;
                imageReceiver.y1 = Integer.toString(i2);
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(this.l).r.get(jm9Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.c0(oz5.b(tL_availableReaction.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction, 1);
                }
                imageReceiver.L(0);
                imageReceiver.H();
                hashMap.put(jm9Var, imageReceiver);
                return;
            }
        }
        if (!this.J || jm9Var.g == 0) {
            return;
        }
        while (true) {
            ArrayList arrayList = this.s;
            if (i >= arrayList.size()) {
                return;
            }
            if (jm9Var.f(((hm9) arrayList.get(i)).q)) {
                ((hm9) arrayList.get(i)).q();
                return;
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c(MotionEvent motionEvent) {
        vh7 vh7Var;
        TLRPC.Message message;
        int i = 0;
        if (this.p || (vh7Var = this.x) == null || (message = vh7Var.k) == null || message.reactions == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ai0 ai0Var = this.w;
        float paddingTop = y - ai0Var.getPaddingTop();
        if (ai0Var instanceof zn1) {
            x -= ((zn1) ai0Var).M / 2.0f;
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
                if (f <= ((hm9) arrayList.get(i)).w || f >= ((hm9) arrayList.get(i)).w + ((hm9) arrayList.get(i)).z || f2 <= ((hm9) arrayList.get(i)).x || f2 >= ((hm9) arrayList.get(i)).x + ((hm9) arrayList.get(i)).A) {
                    i++;
                } else {
                    this.O = motionEvent.getX();
                    this.P = paddingTop;
                    this.Q = (hm9) arrayList.get(i);
                    wg9 wg9Var = this.S;
                    if (wg9Var != null) {
                        an.r(wg9Var);
                        this.S = null;
                    }
                    this.Q.X.c(true);
                    wg9 wg9Var2 = new wg9(this, this.Q, (byte) 14);
                    this.S = wg9Var2;
                    an.i3(wg9Var2, ViewConfiguration.getLongPressTimeout());
                    this.R = true;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            boolean z = this.R;
            float f3 = this.q;
            if ((z && Math.abs(motionEvent.getX() - this.O) > f3) || Math.abs(paddingTop - this.P) > f3) {
                this.R = false;
                hm9 hm9Var = this.Q;
                if (hm9Var != null) {
                    hm9Var.X.c(false);
                }
                this.Q = null;
                wg9 wg9Var3 = this.S;
                if (wg9Var3 != null) {
                    an.r(wg9Var3);
                    this.S = null;
                }
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            wg9 wg9Var4 = this.S;
            if (wg9Var4 != null) {
                an.r(wg9Var4);
                this.S = null;
            }
            if (this.R && this.Q != null && motionEvent.getAction() == 1) {
                ((rw5) ai0Var).c(this.Q.a, false, motionEvent.getX(), paddingTop);
            }
            this.R = false;
            hm9 hm9Var2 = this.Q;
            if (hm9Var2 != null) {
                hm9Var2.X.c(false);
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
            hm9 hm9Var = (hm9) arrayList2.get(i2);
            if (this.z == null && num == null && this.A < 0.5f) {
                hm9Var.c();
            }
            if (!Integer.valueOf(hm9Var.q.hashCode()).equals(this.z) && (num == null || hm9Var.q.hashCode() == num.intValue())) {
                canvas2.save();
                float f10 = hm9Var.w;
                float f11 = hm9Var.x;
                if (f != 1.0f && hm9Var.b == 3) {
                    float f12 = 1.0f - f;
                    f10 = (f10 * f) + (hm9Var.c * f12);
                    f11 = (f11 * f) + (hm9Var.d * f12);
                }
                if (f == 1.0f || hm9Var.b != 1) {
                    f2 = 1.0f;
                } else {
                    float f13 = (f * 0.5f) + 0.5f;
                    canvas2.scale(f13, f13, (hm9Var.z / 2.0f) + f8 + f10, (hm9Var.A / 2.0f) + f9 + f11);
                    f2 = f;
                }
                float f14 = f10 + f8;
                float f15 = f11 + f9;
                if (hm9Var.b == 3) {
                    f3 = f2;
                    f4 = f;
                } else {
                    f3 = f2;
                    f4 = 1.0f;
                }
                hm9Var.d(canvas2, f14, f15, f4, f3, num != null, this.B, this.A);
                canvas2.restore();
            }
            i2++;
        }
        while (i < arrayList.size()) {
            hm9 hm9Var2 = (hm9) arrayList.get(i);
            float f16 = 1.0f - f;
            float f17 = (f16 * 0.5f) + 0.5f;
            canvas2.save();
            canvas2.scale(f17, f17, (hm9Var2.z / 2.0f) + hm9Var2.w + f8, (hm9Var2.A / 2.0f) + hm9Var2.x + f9);
            ((hm9) arrayList.get(i)).d(canvas2, hm9Var2.w + f8, hm9Var2.x + f9, 1.0f, f16, false, this.B, this.A);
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
            hm9 hm9Var = (hm9) arrayList2.get(i);
            if (hm9Var.l) {
                canvas.save();
                float f7 = hm9Var.w;
                float f8 = hm9Var.x;
                if (f != f5) {
                    f2 = f5;
                    if (hm9Var.b == 3) {
                        float f9 = f2 - f;
                        f7 = (f7 * f) + (hm9Var.c * f9);
                        f8 = (f8 * f) + (hm9Var.d * f9);
                    }
                } else {
                    f2 = f5;
                }
                if (f != f5 && hm9Var.b == 1) {
                    float f10 = (f * 0.5f) + 0.5f;
                    canvas.scale(f10, f10, (hm9Var.z / 2.0f) + f3 + f7, (hm9Var.A / 2.0f) + f4 + f8);
                }
                z2 = z2 || hm9Var.f(canvas, f7 + f3, f8 + f4);
                canvas.restore();
            } else {
                f2 = f5;
            }
            i++;
            f5 = f2;
        }
        float f11 = f5;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            hm9 hm9Var2 = (hm9) arrayList.get(i2);
            if (hm9Var2.l) {
                float f12 = ((f11 - f) * 0.5f) + 0.5f;
                canvas.save();
                canvas.scale(f12, f12, (hm9Var2.z / 2.0f) + hm9Var2.w + f3, (hm9Var2.A / 2.0f) + hm9Var2.x + f4);
                boolean z3 = z2 || ((hm9) arrayList.get(i2)).f(canvas, ((float) hm9Var2.w) + f3, ((float) hm9Var2.x) + f4);
                canvas.restore();
                z2 = z3;
            }
        }
    }

    public final void f(ew1 ew1Var, Canvas canvas, int i, Integer num) {
        if (this.p && this.t.isEmpty()) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 >= arrayList.size()) {
                return;
            }
            hm9 hm9Var = (hm9) arrayList.get(i2);
            if (num != null && hm9Var.q.hashCode() == num.intValue()) {
                RectF rectF = an.P;
                rectF.set(hm9Var.s);
                float M = an.M(140.0f);
                float M2 = an.M(14.0f);
                float i3 = Utilities.i(rectF.left - an.M(12.0f), ((this.w instanceof wf2 ? ((wf2) r8).getParentWidth() : an.q.x) - M) - an.M(24.0f), an.M(24.0f));
                float f = rectF.top - M2;
                float f2 = i;
                float f3 = f + f2;
                RectF rectF2 = this.M;
                rectF2.set(i3, (f - M) + f2, M + i3, f3);
                float interpolation = d93.h.getInterpolation(this.A);
                an.Z1(interpolation, rectF, rectF2, rectF2);
                int i4 = hm9Var.U;
                jm9 jm9Var = hm9Var.r;
                View view = hm9Var.V;
                if (hm9Var.e0 == null && hm9Var.f0 == null) {
                    if (view != null && (view.getParent() instanceof View)) {
                        view = (View) view.getParent();
                    }
                    if (hm9Var.q != null && !jm9Var.a) {
                        if (jm9Var.f != null) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(i4).r.get(jm9Var.f);
                            if (tL_availableReaction != null && tL_availableReaction.activate_animation != null) {
                                j0c f4 = bw3.f(tL_availableReaction.static_icon, ord.U6, 1.0f, null);
                                ImageReceiver imageReceiver = new ImageReceiver(view);
                                hm9Var.e0 = imageReceiver;
                                imageReceiver.l0(7);
                                hm9Var.e0.H();
                                hm9Var.e0.p0(an.M(14.0f));
                                ImageReceiver imageReceiver2 = hm9Var.e0;
                                imageReceiver2.y0 = true;
                                imageReceiver2.x0 = true;
                                imageReceiver2.L(1);
                                ImageReceiver imageReceiver3 = hm9Var.e0;
                                imageReceiver3.A0 = true;
                                imageReceiver3.c0(oz5.b(tL_availableReaction.activate_animation), "140_140", f4, null, tL_availableReaction, 1);
                            }
                        } else if (jm9Var.g != 0) {
                            pn pnVar = new pn(24, i4, jm9Var.g);
                            hm9Var.f0 = pnVar;
                            pnVar.b(view);
                        }
                    }
                }
                this.N.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                if (interpolation > 0.0f) {
                    ImageReceiver imageReceiver4 = hm9Var.e0;
                    if (imageReceiver4 != null) {
                        imageReceiver4.j0(rectF2);
                        hm9Var.e0.setAlpha(interpolation);
                        hm9Var.e0.g(canvas);
                    } else {
                        pn pnVar2 = hm9Var.f0;
                        if (pnVar2 != null) {
                            pnVar2.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                            hm9Var.f0.setAlpha((int) (interpolation * 255.0f));
                            hm9Var.f0.draw(canvas);
                        }
                    }
                    ew1Var.invalidate();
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

    public final hm9 k(jm9 jm9Var) {
        String l;
        if (jm9Var.a) {
            l = "stars";
        } else {
            String str = jm9Var.f;
            l = str != null ? str : Long.toString(jm9Var.g);
        }
        return l(l);
    }

    public final hm9 l(String str) {
        return (hm9) this.u.get(str);
    }

    public final boolean m() {
        if (this.I) {
            return !(this.p && this.t.isEmpty()) && il6.e(8200) && il6.e(131072);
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
        ai0 ai0Var = this.w;
        boolean z2 = ai0Var instanceof wf2;
        float f3 = 26.0f;
        int reactionHeight = z2 ? ((wf2) ai0Var).getReactionHeight() : an.M(26.0f);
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
            hm9 hm9Var = (hm9) arrayList.get(i6);
            hm9Var.getClass();
            hp hpVar = hm9Var.F;
            t23 t23Var = hm9Var.E;
            ai0 ai0Var2 = ai0Var;
            if (hm9Var.R) {
                hm9Var.z = an.M(42.0f);
                hm9Var.A = an.M(f);
                if (hm9Var.t) {
                    hm9Var.z = (int) (hpVar.d + an.M(8.0f) + hm9Var.z);
                } else if (t23Var != null && hm9Var.v > 1) {
                    z = z2;
                    hm9Var.z = de9.v(8.0f, (int) Math.ceil(t23Var.l), hm9Var.z);
                    i3 = i6;
                    i4 = i7;
                }
                z = z2;
                i3 = i6;
                i4 = i7;
            } else {
                z = z2;
                hm9Var.z = an.M(hm9Var.C != null ? 6.0f : 4.0f) + an.M(20.0f) + an.M(8.0f);
                if (hm9Var.S != null && hm9Var.T.size() > 0) {
                    hm9Var.T.size();
                    hm9Var.z = (int) (((hm9Var.T.size() > 1 ? hm9Var.T.size() - 1 : 0) * an.M(20.0f) * 0.8f) + an.M(20.0f) + an.M(2.0f) + an.M(1.0f) + hm9Var.z);
                    hm9Var.S.o = reactionHeight;
                } else if (hm9Var.t) {
                    hm9Var.z = (int) (hpVar.d + an.M(8.0f) + hm9Var.z);
                } else {
                    int ceil = (int) Math.ceil(t23Var.l);
                    int i11 = hm9Var.z;
                    if (ceil > 0) {
                        i3 = i6;
                        i4 = i7;
                        hm9Var.z = de9.v((z && ((wf2) ai0Var2).D2()) ? 9.0f : 8.0f, (int) Math.ceil(t23Var.l), i11);
                    } else {
                        i3 = i6;
                        i4 = i7;
                        hm9Var.z = i11 - an.M(1.0f);
                    }
                    hm9Var.A = reactionHeight;
                    t23Var.d(reactionHeight, an.M(100.0f));
                }
                i3 = i6;
                i4 = i7;
                hm9Var.A = reactionHeight;
                t23Var.d(reactionHeight, an.M(100.0f));
            }
            if (i4 + hm9Var.z > i) {
                arrayList2.add(Integer.valueOf(i4));
                f2 = 4.0f;
                i9 = de9.v(4.0f, hm9Var.A, i9);
                i10++;
                i5 = 0;
            } else {
                f2 = 4.0f;
                i5 = i4;
            }
            hm9Var.w = i5;
            hm9Var.x = i9;
            hm9Var.y = i10;
            i7 = de9.v(f2, hm9Var.z, i5);
            if (i7 > i8) {
                i8 = i7;
            }
            i6 = i3 + 1;
            f3 = f;
            ai0Var = ai0Var2;
            z2 = z;
        }
        int i12 = i7;
        arrayList2.add(Integer.valueOf(i12));
        if (i2 == 5 && !arrayList.isEmpty()) {
            int i13 = ((hm9) arrayList.get(0)).x;
            int i14 = 0;
            for (int i15 = 0; i15 < arrayList.size(); i15++) {
                if (((hm9) arrayList.get(i15)).x != i13) {
                    int i16 = i15 - 1;
                    int i17 = i - (((hm9) arrayList.get(i16)).w + ((hm9) arrayList.get(i16)).z);
                    while (i14 < i15) {
                        ((hm9) arrayList.get(i14)).w += i17;
                        i14++;
                    }
                    i14 = i15;
                }
            }
            int size = arrayList.size() - 1;
            int i18 = i - (((hm9) arrayList.get(size)).w + ((hm9) arrayList.get(size)).z);
            while (i14 <= size) {
                ((hm9) arrayList.get(i14)).w += i18;
                i14++;
            }
        } else if (i2 == 1 && !arrayList.isEmpty()) {
            for (int i19 = 0; i19 < arrayList.size(); i19++) {
                hm9 hm9Var2 = (hm9) arrayList.get(i19);
                int i20 = hm9Var2.y;
                hm9Var2.w = (int) xr1.x(i, (i20 < 0 || i20 >= arrayList2.size()) ? 0.0f : ((Integer) arrayList2.get(hm9Var2.y)).intValue(), 2.0f, hm9Var2.w);
            }
        }
        this.r = i12;
        if (i2 == 5 || i2 == 1) {
            this.o = i;
        } else {
            this.o = i8;
        }
        this.m = i9 + (arrayList.size() == 0 ? 0 : ((hm9) arrayList.get(0)).R ? an.M(f) : reactionHeight);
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
            ((hm9) arrayList.get(i)).b();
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
            hashMap.put(((hm9) arrayList.get(i)).n, (hm9) arrayList.get(i));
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
    public final void r(vh7 vh7Var, boolean z, krd krdVar) {
        int i;
        ?? r7;
        TLRPC.TL_messageReactions tL_messageReactions;
        boolean z2;
        int i2;
        TLRPC.ReactionCount reactionCount;
        hm9 hm9Var;
        boolean z3;
        int i3;
        int i4;
        int i5;
        boolean z4 = z;
        this.y = krdVar;
        this.J = z4;
        this.x = vh7Var;
        ArrayList arrayList = this.s;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ?? r5 = 0;
        r5 = 0;
        r5 = 0;
        this.H = false;
        this.I = false;
        arrayList.clear();
        if (vh7Var != null) {
            long E0 = vh7.E0(vh7Var.k);
            gm9 gm9Var = Y;
            gm9Var.a = E0;
            TLRPC.TL_messageReactions tL_messageReactions2 = vh7Var.k.reactions;
            if (tL_messageReactions2 != null && tL_messageReactions2.results != null) {
                int i6 = 0;
                for (int i7 = 0; i7 < vh7Var.k.reactions.results.size(); i7++) {
                    i6 += vh7Var.k.reactions.results.get(i7).count;
                }
                int i8 = this.l;
                TLRPC.ChatFull P0 = kq7.w1(i8).P0(-vh7.E0(vh7Var.k));
                if (!vh7Var.k.reactions.results.isEmpty() && P0 != null && P0.paid_reactions_available) {
                    boolean z5 = false;
                    for (int i9 = 0; i9 < vh7Var.k.reactions.results.size(); i9++) {
                        TLRPC.Reaction reaction = vh7Var.k.reactions.results.get(i9).reaction;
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
                        while (i2 < vh7Var.k.reactions.results.size()) {
                            if (i2 < 0) {
                                reactionCount = new TLRPC.TL_reactionCount();
                                reactionCount.reaction = (TLRPC.Reaction) arrayList3.get(arrayList3.size() + i2);
                                reactionCount.chosen = r5;
                                reactionCount.count = r5 == true ? 1 : 0;
                            } else {
                                reactionCount = vh7Var.k.reactions.results.get(i2);
                            }
                            int i10 = r5 == true ? 1 : 0;
                            while (true) {
                                if (i10 >= arrayList2.size()) {
                                    hm9Var = null;
                                    break;
                                }
                                hm9Var = (hm9) arrayList2.get(i10);
                                if (hm9Var.q.equals(reactionCount.reaction)) {
                                    break;
                                } else {
                                    i10++;
                                }
                            }
                            im9 im9Var = new im9(this, hm9Var, reactionCount, z4);
                            im9Var.Q = vh7Var.J2();
                            arrayList.add(im9Var);
                            this.I = (this.I || im9Var.l) ? true : r5 == true ? 1 : 0;
                            if (!z4) {
                                TLRPC.Message message = vh7Var.k;
                                if (message.reactions.recent_reactions != null) {
                                    long E02 = vh7.E0(message);
                                    t23 t23Var = im9Var.E;
                                    if (E02 <= 0 || zfe.A(vh7.E0(vh7Var.k))) {
                                        i3 = i8;
                                        if (reactionCount.count <= 3 && i6 <= 3) {
                                            int i11 = 0;
                                            ArrayList arrayList4 = null;
                                            while (i11 < vh7Var.k.reactions.recent_reactions.size()) {
                                                TLRPC.MessagePeerReaction messagePeerReaction = vh7Var.k.reactions.recent_reactions.get(i11);
                                                jm9 d = jm9.d(messagePeerReaction.reaction);
                                                jm9 d2 = jm9.d(reactionCount.reaction);
                                                int i12 = i11;
                                                int i13 = i6;
                                                int i14 = i2;
                                                TLObject f2 = kq7.w1(i3).f2(vh7.F1(messagePeerReaction.peer_id));
                                                if (d.equals(d2) && f2 != null) {
                                                    if (arrayList4 == null) {
                                                        arrayList4 = new ArrayList();
                                                    }
                                                    arrayList4.add(f2);
                                                }
                                                i11 = i12 + 1;
                                                i6 = i13;
                                                i2 = i14;
                                            }
                                            i4 = i6;
                                            i5 = i2;
                                            im9Var.p(arrayList4);
                                            if (arrayList4 != null && !arrayList4.isEmpty()) {
                                                z3 = false;
                                                im9Var.v = 0;
                                                t23Var.c(0, false);
                                                if (!this.D) {
                                                    im9Var.a();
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
                                        TLRPC.User f = mfe.h(i8).f();
                                        TLRPC.User b2 = kq7.w1(i8).b2(Long.valueOf(vh7.E0(vh7Var.k)));
                                        i3 = i8;
                                        if (reactionCount.count == 2) {
                                            if (f != null) {
                                                arrayList5.add(f);
                                            }
                                            if (b2 != null) {
                                                arrayList5.add(b2);
                                            }
                                        } else if (reactionCount.chosen) {
                                            if (f != null) {
                                                arrayList5.add(f);
                                            }
                                        } else if (b2 != null) {
                                            arrayList5.add(b2);
                                        }
                                        im9Var.p(arrayList5);
                                        if (!arrayList5.isEmpty()) {
                                            im9Var.v = 0;
                                            t23Var.c(0, false);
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
                while (i2 < vh7Var.k.reactions.results.size()) {
                }
            }
            i = r5;
            if (!arrayList.isEmpty()) {
                Collections.sort(arrayList, gm9Var);
                for (int i15 = i; i15 < arrayList.size(); i15++) {
                    TLRPC.ReactionCount reactionCount2 = ((hm9) arrayList.get(i15)).a;
                    int i16 = Z;
                    Z = i16 + 1;
                    reactionCount2.lastDrawnPosition = i16;
                }
            }
            TLRPC.Message message2 = vh7Var.k;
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
            ((hm9) arrayList2.get(i18)).b();
        }
        this.p = arrayList.isEmpty();
    }
}
