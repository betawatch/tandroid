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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bf9 {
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
    public final xia K;
    public float O;
    public float P;
    public ye9 Q;
    public boolean R;
    public n99 S;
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
    public final hh0 w;
    public dc7 x;
    public ule y;
    public Integer z;
    public static final Paint T = new Paint(1);
    public static final Paint U = new Paint(1);
    public static final Paint V = new Paint(1);
    public static final TextPaint W = new TextPaint(1);
    public static final xe9 Y = new xe9();
    public static int Z = 1;
    public static final il7 a0 = new il7(23);
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final HashMap u = new HashMap();
    public final HashMap v = new HashMap();
    public final HashMap E = new HashMap();
    public final ArrayList L = new ArrayList();
    public final RectF M = new RectF();
    public final Rect N = new Rect();
    public final int l = t9f.w0;

    public bf9(hh0 hh0Var, xia xiaVar) {
        this.w = hh0Var;
        this.K = xiaVar;
        n(this.y);
        this.q = ViewConfiguration.get(a.b).getScaledTouchSlop();
    }

    public static boolean g(TLRPC.Reaction reaction, TLRPC.Reaction reaction2) {
        return ((reaction instanceof TLRPC.TL_reactionEmoji) && (reaction2 instanceof TLRPC.TL_reactionEmoji)) ? TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, ((TLRPC.TL_reactionEmoji) reaction2).emoticon) : (reaction instanceof TLRPC.TL_reactionCustomEmoji) && (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id;
    }

    public static void h(RectF rectF, RectF rectF2, Path path) {
        path.rewind();
        float f = rectF.left;
        rectF2.set(f, rectF.top, nm.M(12.0f) + f, rectF.top + nm.M(12.0f));
        path.arcTo(rectF2, -90.0f, -90.0f, false);
        rectF2.set(rectF.left, rectF.bottom - nm.M(12.0f), rectF.left + nm.M(12.0f), rectF.bottom);
        path.arcTo(rectF2, -180.0f, -90.0f, false);
        float f2 = rectF.height() > ((float) nm.M(26.0f)) ? 1.4f : 0.0f;
        float O = rectF.right - nm.O(9.09f);
        float O2 = O - nm.O(0.056f);
        float O3 = nm.O(1.22f) + O;
        float O4 = nm.O(3.07f) + O;
        float O5 = nm.O(2.406f) + O;
        float O6 = nm.O(8.27f + f2) + O;
        float O7 = nm.O(8.923f + f2) + O;
        float O8 = nm.O(1.753f) + rectF.top;
        float O9 = rectF.bottom - nm.O(1.753f);
        float O10 = nm.O(0.663f) + rectF.top;
        float O11 = rectF.bottom - nm.O(0.663f);
        float f3 = 10.263f + f2;
        float O12 = nm.O(f3) + rectF.top;
        float O13 = rectF.bottom - nm.O(f3);
        float f4 = f2 + 11.333f;
        float O14 = nm.O(f4) + rectF.top;
        float O15 = rectF.bottom - nm.O(f4);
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
        if (tLObject instanceof k2d) {
            return ((k2d) tLObject).id;
        }
        if (tLObject instanceof bxb) {
            return ((bxb) tLObject).id;
        }
        return 0L;
    }

    public static void n(ule uleVar) {
        T.setColor(yle.u0(yle.Te, uleVar));
        int u0 = yle.u0(yle.Bi, uleVar);
        TextPaint textPaint = W;
        textPaint.setColor(u0);
        y69.o(textPaint, nm.M(12.0f));
        V.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final boolean a() {
        ArrayList arrayList;
        he0 he0Var;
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
            ((ye9) arrayList.get(i3)).b();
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
            ye9 ye9Var = (ye9) arrayList2.get(i4);
            String str = ye9Var.n;
            a03 a03Var = ye9Var.E;
            ye9 ye9Var2 = (ye9) hashMap.get(str);
            if (ye9Var2 != null) {
                hashMap.remove(ye9Var.n);
                int i5 = ye9Var.w;
                int i6 = ye9Var2.w;
                if (i5 == i6 && ye9Var.x == ye9Var2.x && ye9Var.z == ye9Var2.z && ye9Var.v == ye9Var2.v && ye9Var.o == ye9Var2.o && ye9Var.S == null && ye9Var2.S == null) {
                    ye9Var.b = (byte) 0;
                    i4++;
                } else {
                    ye9Var.c = i6;
                    ye9Var.d = ye9Var2.x;
                    ye9Var.e = ye9Var2.z;
                    ye9Var.h = ye9Var2.M;
                    ye9Var.f = ye9Var2.N;
                    ye9Var.g = ye9Var2.O;
                    ye9Var.b = (byte) 3;
                    int i7 = ye9Var.v;
                    int i8 = ye9Var2.v;
                    if (i7 != i8 && a03Var != null) {
                        a03Var.c(i8, false);
                        a03Var.c(ye9Var.v, true);
                    }
                    if (ye9Var.S == null) {
                        if (ye9Var2.S != null) {
                            ye9Var.p(new ArrayList());
                        }
                    }
                    if (ye9Var2.S == null) {
                        ye9Var2.p(new ArrayList());
                    }
                    ArrayList arrayList3 = ye9Var2.T;
                    ArrayList arrayList4 = ye9Var.T;
                    if (arrayList3 != null && arrayList4 != null && arrayList3.size() == arrayList4.size()) {
                        for (0; i2 < arrayList3.size(); i2 + 1) {
                            TLObject tLObject = (TLObject) arrayList3.get(i2);
                            TLObject tLObject2 = (TLObject) arrayList4.get(i2);
                            i2 = (tLObject == null || tLObject2 == null || j(tLObject) != j(tLObject2)) ? 0 : i2 + 1;
                        }
                    }
                    he0 he0Var2 = ye9Var.S;
                    if (he0Var2 != null && (he0Var = ye9Var2.S) != null) {
                        ValueAnimator valueAnimator = he0Var.f;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            if (he0Var2.w) {
                                he0Var2.w = false;
                                he0Var2.k();
                            }
                        }
                        TLObject[] tLObjectArr = new TLObject[3];
                        int i9 = 0;
                        while (true) {
                            i = this.l;
                            if (i9 >= 3) {
                                break;
                            }
                            tLObjectArr[i9] = he0Var2.b[i9].h;
                            he0Var2.j(i9, i, he0Var.b[i9].h);
                            i9++;
                        }
                        he0Var2.a(false, true);
                        for (int i10 = 0; i10 < 3; i10++) {
                            he0Var2.j(i10, i, tLObjectArr[i10]);
                        }
                        he0Var2.d = true;
                        he0Var2.a(true, false);
                    }
                }
            } else {
                ye9Var.b = (byte) 1;
            }
            z = true;
            i4++;
        }
        if (!hashMap.isEmpty()) {
            arrayList.addAll(hashMap.values());
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((ye9) arrayList.get(i11)).k = ((ye9) arrayList.get(i11)).m;
                ((ye9) arrayList.get(i11)).a();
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

    public final void b(af9 af9Var) {
        int i = 0;
        if (af9Var.g == 0) {
            HashMap hashMap = this.E;
            if (hashMap.get(af9Var) == null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.n0(this.w);
                int i2 = X;
                X = i2 + 1;
                imageReceiver.y1 = Integer.toString(i2);
                lsb lsbVar = (lsb) zz6.e0(this.l).r.get(af9Var.f);
                if (lsbVar != null) {
                    imageReceiver.b0(au5.b(lsbVar.center_icon), "40_40_nolimit", null, "tgs", lsbVar, 1);
                }
                imageReceiver.L(0);
                imageReceiver.H();
                hashMap.put(af9Var, imageReceiver);
                return;
            }
        }
        if (!this.J || af9Var.g == 0) {
            return;
        }
        while (true) {
            ArrayList arrayList = this.s;
            if (i >= arrayList.size()) {
                return;
            }
            if (af9Var.f(((ye9) arrayList.get(i)).q)) {
                ((ye9) arrayList.get(i)).q();
                return;
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c(MotionEvent motionEvent) {
        dc7 dc7Var;
        TLRPC.Message message;
        int i = 0;
        if (this.p || (dc7Var = this.x) == null || (message = dc7Var.k) == null || message.reactions == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        hh0 hh0Var = this.w;
        float paddingTop = y - hh0Var.getPaddingTop();
        if (hh0Var instanceof pm1) {
            x -= ((pm1) hh0Var).M / 2.0f;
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
                if (f <= ((ye9) arrayList.get(i)).w || f >= ((ye9) arrayList.get(i)).w + ((ye9) arrayList.get(i)).z || f2 <= ((ye9) arrayList.get(i)).x || f2 >= ((ye9) arrayList.get(i)).x + ((ye9) arrayList.get(i)).A) {
                    i++;
                } else {
                    this.O = motionEvent.getX();
                    this.P = paddingTop;
                    this.Q = (ye9) arrayList.get(i);
                    n99 n99Var = this.S;
                    if (n99Var != null) {
                        nm.r(n99Var);
                        this.S = null;
                    }
                    this.Q.X.c(true);
                    n99 n99Var2 = new n99(this, this.Q, (byte) 16);
                    this.S = n99Var2;
                    nm.i3(n99Var2, ViewConfiguration.getLongPressTimeout());
                    this.R = true;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            boolean z = this.R;
            float f3 = this.q;
            if ((z && Math.abs(motionEvent.getX() - this.O) > f3) || Math.abs(paddingTop - this.P) > f3) {
                this.R = false;
                ye9 ye9Var = this.Q;
                if (ye9Var != null) {
                    ye9Var.X.c(false);
                }
                this.Q = null;
                n99 n99Var3 = this.S;
                if (n99Var3 != null) {
                    nm.r(n99Var3);
                    this.S = null;
                }
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            n99 n99Var4 = this.S;
            if (n99Var4 != null) {
                nm.r(n99Var4);
                this.S = null;
            }
            if (this.R && this.Q != null && motionEvent.getAction() == 1) {
                ((er5) hh0Var).c(this.Q.a, false, motionEvent.getX(), paddingTop);
            }
            this.R = false;
            ye9 ye9Var2 = this.Q;
            if (ye9Var2 != null) {
                ye9Var2.X.c(false);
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
            ye9 ye9Var = (ye9) arrayList2.get(i2);
            if (this.z == null && num == null && this.A < 0.5f) {
                ye9Var.c();
            }
            if (!Integer.valueOf(ye9Var.q.hashCode()).equals(this.z) && (num == null || ye9Var.q.hashCode() == num.intValue())) {
                canvas2.save();
                float f10 = ye9Var.w;
                float f11 = ye9Var.x;
                if (f != 1.0f && ye9Var.b == 3) {
                    float f12 = 1.0f - f;
                    f10 = (f10 * f) + (ye9Var.c * f12);
                    f11 = (f11 * f) + (ye9Var.d * f12);
                }
                if (f == 1.0f || ye9Var.b != 1) {
                    f2 = 1.0f;
                } else {
                    float f13 = (f * 0.5f) + 0.5f;
                    canvas2.scale(f13, f13, (ye9Var.z / 2.0f) + f8 + f10, (ye9Var.A / 2.0f) + f9 + f11);
                    f2 = f;
                }
                float f14 = f10 + f8;
                float f15 = f11 + f9;
                if (ye9Var.b == 3) {
                    f3 = f2;
                    f4 = f;
                } else {
                    f3 = f2;
                    f4 = 1.0f;
                }
                ye9Var.d(canvas2, f14, f15, f4, f3, num != null, this.B, this.A);
                canvas2.restore();
            }
            i2++;
        }
        while (i < arrayList.size()) {
            ye9 ye9Var2 = (ye9) arrayList.get(i);
            float f16 = 1.0f - f;
            float f17 = (f16 * 0.5f) + 0.5f;
            canvas2.save();
            canvas2.scale(f17, f17, (ye9Var2.z / 2.0f) + ye9Var2.w + f8, (ye9Var2.A / 2.0f) + ye9Var2.x + f9);
            ((ye9) arrayList.get(i)).d(canvas2, ye9Var2.w + f8, ye9Var2.x + f9, 1.0f, f16, false, this.B, this.A);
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
            ye9 ye9Var = (ye9) arrayList2.get(i);
            if (ye9Var.l) {
                canvas.save();
                float f7 = ye9Var.w;
                float f8 = ye9Var.x;
                if (f != f5) {
                    f2 = f5;
                    if (ye9Var.b == 3) {
                        float f9 = f2 - f;
                        f7 = (f7 * f) + (ye9Var.c * f9);
                        f8 = (f8 * f) + (ye9Var.d * f9);
                    }
                } else {
                    f2 = f5;
                }
                if (f != f5 && ye9Var.b == 1) {
                    float f10 = (f * 0.5f) + 0.5f;
                    canvas.scale(f10, f10, (ye9Var.z / 2.0f) + f3 + f7, (ye9Var.A / 2.0f) + f4 + f8);
                }
                z2 = z2 || ye9Var.f(canvas, f7 + f3, f8 + f4);
                canvas.restore();
            } else {
                f2 = f5;
            }
            i++;
            f5 = f2;
        }
        float f11 = f5;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ye9 ye9Var2 = (ye9) arrayList.get(i2);
            if (ye9Var2.l) {
                float f12 = ((f11 - f) * 0.5f) + 0.5f;
                canvas.save();
                canvas.scale(f12, f12, (ye9Var2.z / 2.0f) + ye9Var2.w + f3, (ye9Var2.A / 2.0f) + ye9Var2.x + f4);
                boolean z3 = z2 || ((ye9) arrayList.get(i2)).f(canvas, ((float) ye9Var2.w) + f3, ((float) ye9Var2.x) + f4);
                canvas.restore();
                z2 = z3;
            }
        }
    }

    public final void f(qu1 qu1Var, Canvas canvas, int i, Integer num) {
        if (this.p && this.t.isEmpty()) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 >= arrayList.size()) {
                return;
            }
            ye9 ye9Var = (ye9) arrayList.get(i2);
            if (num != null && ye9Var.q.hashCode() == num.intValue()) {
                RectF rectF = nm.P;
                rectF.set(ye9Var.s);
                float M = nm.M(140.0f);
                float M2 = nm.M(14.0f);
                float i3 = Utilities.i(rectF.left - nm.M(12.0f), ((this.w instanceof pd2 ? ((pd2) r8).getParentWidth() : nm.q.x) - M) - nm.M(24.0f), nm.M(24.0f));
                float f = rectF.top - M2;
                float f2 = i;
                float f3 = f + f2;
                RectF rectF2 = this.M;
                rectF2.set(i3, (f - M) + f2, M + i3, f3);
                float interpolation = i63.h.getInterpolation(this.A);
                nm.Z1(interpolation, rectF, rectF2, rectF2);
                int i4 = ye9Var.U;
                af9 af9Var = ye9Var.r;
                View view = ye9Var.V;
                if (ye9Var.e0 == null && ye9Var.f0 == null) {
                    if (view != null && (view.getParent() instanceof View)) {
                        view = (View) view.getParent();
                    }
                    if (ye9Var.q != null && !af9Var.a) {
                        if (af9Var.f != null) {
                            lsb lsbVar = (lsb) zz6.e0(i4).r.get(af9Var.f);
                            if (lsbVar != null && lsbVar.activate_animation != null) {
                                tqb f4 = bt3.f(lsbVar.static_icon, yle.U6, 1.0f, null);
                                ImageReceiver imageReceiver = new ImageReceiver(view);
                                ye9Var.e0 = imageReceiver;
                                imageReceiver.k0(7);
                                ye9Var.e0.H();
                                ye9Var.e0.o0(nm.M(14.0f));
                                ImageReceiver imageReceiver2 = ye9Var.e0;
                                imageReceiver2.y0 = true;
                                imageReceiver2.x0 = true;
                                imageReceiver2.L(1);
                                ImageReceiver imageReceiver3 = ye9Var.e0;
                                imageReceiver3.A0 = true;
                                imageReceiver3.b0(au5.b(lsbVar.activate_animation), "140_140", f4, null, lsbVar, 1);
                            }
                        } else if (af9Var.g != 0) {
                            cn cnVar = new cn(24, i4, af9Var.g);
                            ye9Var.f0 = cnVar;
                            cnVar.b(view);
                        }
                    }
                }
                this.N.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                if (interpolation > 0.0f) {
                    ImageReceiver imageReceiver4 = ye9Var.e0;
                    if (imageReceiver4 != null) {
                        imageReceiver4.i0(rectF2);
                        ye9Var.e0.setAlpha(interpolation);
                        ye9Var.e0.g(canvas);
                    } else {
                        cn cnVar2 = ye9Var.f0;
                        if (cnVar2 != null) {
                            cnVar2.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                            ye9Var.f0.setAlpha((int) (interpolation * 255.0f));
                            ye9Var.f0.draw(canvas);
                        }
                    }
                    qu1Var.invalidate();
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

    public final ye9 k(af9 af9Var) {
        String l;
        if (af9Var.a) {
            l = "stars";
        } else {
            String str = af9Var.f;
            l = str != null ? str : Long.toString(af9Var.g);
        }
        return l(l);
    }

    public final ye9 l(String str) {
        return (ye9) this.u.get(str);
    }

    public final boolean m() {
        if (this.I) {
            return !(this.p && this.t.isEmpty()) && tuh.e(8200) && tuh.e(131072);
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
        hh0 hh0Var = this.w;
        boolean z2 = hh0Var instanceof pd2;
        float f3 = 26.0f;
        int reactionHeight = z2 ? ((pd2) hh0Var).getReactionHeight() : nm.M(26.0f);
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
            ye9 ye9Var = (ye9) arrayList.get(i6);
            ye9Var.getClass();
            uo uoVar = ye9Var.F;
            a03 a03Var = ye9Var.E;
            hh0 hh0Var2 = hh0Var;
            if (ye9Var.R) {
                ye9Var.z = nm.M(42.0f);
                ye9Var.A = nm.M(f);
                if (ye9Var.t) {
                    ye9Var.z = (int) (uoVar.d + nm.M(8.0f) + ye9Var.z);
                } else if (a03Var != null && ye9Var.v > 1) {
                    z = z2;
                    ye9Var.z = y69.v(8.0f, (int) Math.ceil(a03Var.l), ye9Var.z);
                    i3 = i6;
                    i4 = i7;
                }
                z = z2;
                i3 = i6;
                i4 = i7;
            } else {
                z = z2;
                ye9Var.z = nm.M(ye9Var.C != null ? 6.0f : 4.0f) + nm.M(20.0f) + nm.M(8.0f);
                if (ye9Var.S != null && ye9Var.T.size() > 0) {
                    ye9Var.T.size();
                    ye9Var.z = (int) (((ye9Var.T.size() > 1 ? ye9Var.T.size() - 1 : 0) * nm.M(20.0f) * 0.8f) + nm.M(20.0f) + nm.M(2.0f) + nm.M(1.0f) + ye9Var.z);
                    ye9Var.S.o = reactionHeight;
                } else if (ye9Var.t) {
                    ye9Var.z = (int) (uoVar.d + nm.M(8.0f) + ye9Var.z);
                } else {
                    int ceil = (int) Math.ceil(a03Var.l);
                    int i11 = ye9Var.z;
                    if (ceil > 0) {
                        i3 = i6;
                        i4 = i7;
                        ye9Var.z = y69.v((z && ((pd2) hh0Var2).F2()) ? 9.0f : 8.0f, (int) Math.ceil(a03Var.l), i11);
                    } else {
                        i3 = i6;
                        i4 = i7;
                        ye9Var.z = i11 - nm.M(1.0f);
                    }
                    ye9Var.A = reactionHeight;
                    a03Var.d(reactionHeight, nm.M(100.0f));
                }
                i3 = i6;
                i4 = i7;
                ye9Var.A = reactionHeight;
                a03Var.d(reactionHeight, nm.M(100.0f));
            }
            if (i4 + ye9Var.z > i) {
                arrayList2.add(Integer.valueOf(i4));
                f2 = 4.0f;
                i9 = y69.v(4.0f, ye9Var.A, i9);
                i10++;
                i5 = 0;
            } else {
                f2 = 4.0f;
                i5 = i4;
            }
            ye9Var.w = i5;
            ye9Var.x = i9;
            ye9Var.y = i10;
            i7 = y69.v(f2, ye9Var.z, i5);
            if (i7 > i8) {
                i8 = i7;
            }
            i6 = i3 + 1;
            f3 = f;
            hh0Var = hh0Var2;
            z2 = z;
        }
        int i12 = i7;
        arrayList2.add(Integer.valueOf(i12));
        if (i2 == 5 && !arrayList.isEmpty()) {
            int i13 = ((ye9) arrayList.get(0)).x;
            int i14 = 0;
            for (int i15 = 0; i15 < arrayList.size(); i15++) {
                if (((ye9) arrayList.get(i15)).x != i13) {
                    int i16 = i15 - 1;
                    int i17 = i - (((ye9) arrayList.get(i16)).w + ((ye9) arrayList.get(i16)).z);
                    while (i14 < i15) {
                        ((ye9) arrayList.get(i14)).w += i17;
                        i14++;
                    }
                    i14 = i15;
                }
            }
            int size = arrayList.size() - 1;
            int i18 = i - (((ye9) arrayList.get(size)).w + ((ye9) arrayList.get(size)).z);
            while (i14 <= size) {
                ((ye9) arrayList.get(i14)).w += i18;
                i14++;
            }
        } else if (i2 == 1 && !arrayList.isEmpty()) {
            for (int i19 = 0; i19 < arrayList.size(); i19++) {
                ye9 ye9Var2 = (ye9) arrayList.get(i19);
                int i20 = ye9Var2.y;
                ye9Var2.w = (int) oq1.x(i, (i20 < 0 || i20 >= arrayList2.size()) ? 0.0f : ((Integer) arrayList2.get(ye9Var2.y)).intValue(), 2.0f, ye9Var2.w);
            }
        }
        this.r = i12;
        if (i2 == 5 || i2 == 1) {
            this.o = i;
        } else {
            this.o = i8;
        }
        this.m = i9 + (arrayList.size() == 0 ? 0 : ((ye9) arrayList.get(0)).R ? nm.M(f) : reactionHeight);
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
            ((ye9) arrayList.get(i)).b();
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
            hashMap.put(((ye9) arrayList.get(i)).n, (ye9) arrayList.get(i));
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
    public final void r(dc7 dc7Var, boolean z, ule uleVar) {
        int i;
        ?? r7;
        iic iicVar;
        boolean z2;
        int i2;
        TLRPC.ReactionCount reactionCount;
        ye9 ye9Var;
        boolean z3;
        int i3;
        int i4;
        int i5;
        boolean z4 = z;
        this.y = uleVar;
        this.J = z4;
        this.x = dc7Var;
        ArrayList arrayList = this.s;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ?? r5 = 0;
        r5 = 0;
        r5 = 0;
        this.H = false;
        this.I = false;
        arrayList.clear();
        if (dc7Var != null) {
            long E0 = dc7.E0(dc7Var.k);
            xe9 xe9Var = Y;
            xe9Var.a = E0;
            iic iicVar2 = dc7Var.k.reactions;
            if (iicVar2 != null && iicVar2.results != null) {
                int i6 = 0;
                for (int i7 = 0; i7 < dc7Var.k.reactions.results.size(); i7++) {
                    i6 += dc7Var.k.reactions.results.get(i7).count;
                }
                int i8 = this.l;
                dxb P0 = mk7.w1(i8).P0(-dc7.E0(dc7Var.k));
                if (!dc7Var.k.reactions.results.isEmpty() && P0 != null && P0.paid_reactions_available) {
                    boolean z5 = false;
                    for (int i9 = 0; i9 < dc7Var.k.reactions.results.size(); i9++) {
                        TLRPC.Reaction reaction = dc7Var.k.reactions.results.get(i9).reaction;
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
                        while (i2 < dc7Var.k.reactions.results.size()) {
                            if (i2 < 0) {
                                reactionCount = new TLRPC.TL_reactionCount();
                                reactionCount.reaction = (TLRPC.Reaction) arrayList3.get(arrayList3.size() + i2);
                                reactionCount.chosen = r5;
                                reactionCount.count = r5 == true ? 1 : 0;
                            } else {
                                reactionCount = dc7Var.k.reactions.results.get(i2);
                            }
                            int i10 = r5 == true ? 1 : 0;
                            while (true) {
                                if (i10 >= arrayList2.size()) {
                                    ye9Var = null;
                                    break;
                                }
                                ye9Var = (ye9) arrayList2.get(i10);
                                if (ye9Var.q.equals(reactionCount.reaction)) {
                                    break;
                                } else {
                                    i10++;
                                }
                            }
                            ze9 ze9Var = new ze9(this, ye9Var, reactionCount, z4);
                            ze9Var.Q = dc7Var.L2();
                            arrayList.add(ze9Var);
                            this.I = (this.I || ze9Var.l) ? true : r5 == true ? 1 : 0;
                            if (!z4) {
                                TLRPC.Message message = dc7Var.k;
                                if (message.reactions.recent_reactions != null) {
                                    long E02 = dc7.E0(message);
                                    a03 a03Var = ze9Var.E;
                                    if (E02 <= 0 || faf.A(dc7.E0(dc7Var.k))) {
                                        i3 = i8;
                                        if (reactionCount.count <= 3 && i6 <= 3) {
                                            int i11 = 0;
                                            ArrayList arrayList4 = null;
                                            while (i11 < dc7Var.k.reactions.recent_reactions.size()) {
                                                cic cicVar = dc7Var.k.reactions.recent_reactions.get(i11);
                                                af9 e = af9.e(cicVar.reaction);
                                                af9 e2 = af9.e(reactionCount.reaction);
                                                int i12 = i11;
                                                int i13 = i6;
                                                int i14 = i2;
                                                TLObject f2 = mk7.w1(i3).f2(dc7.G1(cicVar.peer_id));
                                                if (e.equals(e2) && f2 != null) {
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
                                            ze9Var.p(arrayList4);
                                            if (arrayList4 != null && !arrayList4.isEmpty()) {
                                                z3 = false;
                                                ze9Var.v = 0;
                                                a03Var.c(0, false);
                                                if (!this.D) {
                                                    ze9Var.a();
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
                                        k2d f = t9f.h(i8).f();
                                        k2d b2 = mk7.w1(i8).b2(Long.valueOf(dc7.E0(dc7Var.k)));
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
                                        ze9Var.p(arrayList5);
                                        if (!arrayList5.isEmpty()) {
                                            ze9Var.v = 0;
                                            a03Var.c(0, false);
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
                while (i2 < dc7Var.k.reactions.results.size()) {
                }
            }
            i = r5;
            if (!arrayList.isEmpty()) {
                Collections.sort(arrayList, xe9Var);
                for (int i15 = i; i15 < arrayList.size(); i15++) {
                    TLRPC.ReactionCount reactionCount2 = ((ye9) arrayList.get(i15)).a;
                    int i16 = Z;
                    Z = i16 + 1;
                    reactionCount2.lastDrawnPosition = i16;
                }
            }
            TLRPC.Message message2 = dc7Var.k;
            if (message2 != null && (iicVar = message2.reactions) != null) {
                for (int i17 = i; i17 < iicVar.recent_reactions.size(); i17++) {
                    if (iicVar.recent_reactions.get(i17).unread) {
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
            ((ye9) arrayList2.get(i18)).b();
        }
        this.p = arrayList.isEmpty();
    }
}
