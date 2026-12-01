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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class n99 {
    public static int W;
    public float A;
    public boolean B;
    public int C;
    public boolean D;
    public int F;
    public int G;
    public boolean H;
    public boolean I;
    public boolean J;
    public float N;
    public float O;
    public k99 P;
    public boolean Q;
    public f49 R;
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
    public final tf0 w;
    public a87 x;
    public ysb y;
    public Integer z;
    public static final Paint S = new Paint(1);
    public static final Paint T = new Paint(1);
    public static final Paint U = new Paint(1);
    public static final TextPaint V = new TextPaint(1);
    public static final j99 X = new j99();
    public static int Y = 1;
    public static final yp7 Z = new yp7(14);
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final HashMap u = new HashMap();
    public final HashMap v = new HashMap();
    public final HashMap E = new HashMap();
    public final ArrayList K = new ArrayList();
    public final RectF L = new RectF();
    public final Rect M = new Rect();
    public final int l = bgc.t0;

    public n99(tf0 tf0Var) {
        this.w = tf0Var;
        n(this.y);
        this.q = ViewConfiguration.get(a.b).getScaledTouchSlop();
    }

    public static boolean g(TLRPC.Reaction reaction, TLRPC.Reaction reaction2) {
        return ((reaction instanceof TLRPC.TL_reactionEmoji) && (reaction2 instanceof TLRPC.TL_reactionEmoji)) ? TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, ((TLRPC.TL_reactionEmoji) reaction2).emoticon) : (reaction instanceof TLRPC.TL_reactionCustomEmoji) && (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id;
    }

    public static void h(RectF rectF, RectF rectF2, Path path) {
        path.rewind();
        float f = rectF.left;
        rectF2.set(f, rectF.top, gl.M(12.0f) + f, rectF.top + gl.M(12.0f));
        path.arcTo(rectF2, -90.0f, -90.0f, false);
        rectF2.set(rectF.left, rectF.bottom - gl.M(12.0f), rectF.left + gl.M(12.0f), rectF.bottom);
        path.arcTo(rectF2, -180.0f, -90.0f, false);
        float f2 = rectF.height() > ((float) gl.M(26.0f)) ? 1.4f : 0.0f;
        float O = rectF.right - gl.O(9.09f);
        float O2 = O - gl.O(0.056f);
        float O3 = gl.O(1.22f) + O;
        float O4 = gl.O(3.07f) + O;
        float O5 = gl.O(2.406f) + O;
        float O6 = gl.O(8.27f + f2) + O;
        float O7 = gl.O(8.923f + f2) + O;
        float O8 = gl.O(1.753f) + rectF.top;
        float O9 = rectF.bottom - gl.O(1.753f);
        float O10 = gl.O(0.663f) + rectF.top;
        float O11 = rectF.bottom - gl.O(0.663f);
        float f3 = 10.263f + f2;
        float O12 = gl.O(f3) + rectF.top;
        float O13 = rectF.bottom - gl.O(f3);
        float f4 = f2 + 11.333f;
        float O14 = gl.O(f4) + rectF.top;
        float O15 = rectF.bottom - gl.O(f4);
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

    public static void n(ysb ysbVar) {
        S.setColor(ctb.v0(ctb.Ze, ysbVar));
        int v0 = ctb.v0(ctb.Ji, ysbVar);
        TextPaint textPaint = V;
        textPaint.setColor(v0);
        mm9.o(textPaint, gl.M(12.0f));
        U.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final boolean a() {
        ArrayList arrayList;
        sc0 sc0Var;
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
            ((k99) arrayList.get(i3)).b();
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
            k99 k99Var = (k99) arrayList2.get(i4);
            String str = k99Var.n;
            hz2 hz2Var = k99Var.E;
            k99 k99Var2 = (k99) hashMap.get(str);
            if (k99Var2 != null) {
                hashMap.remove(k99Var.n);
                int i5 = k99Var.w;
                int i6 = k99Var2.w;
                if (i5 == i6 && k99Var.x == k99Var2.x && k99Var.z == k99Var2.z && k99Var.v == k99Var2.v && k99Var.o == k99Var2.o && k99Var.S == null && k99Var2.S == null) {
                    k99Var.b = (byte) 0;
                    i4++;
                } else {
                    k99Var.c = i6;
                    k99Var.d = k99Var2.x;
                    k99Var.e = k99Var2.z;
                    k99Var.h = k99Var2.M;
                    k99Var.f = k99Var2.N;
                    k99Var.g = k99Var2.O;
                    k99Var.b = (byte) 3;
                    int i7 = k99Var.v;
                    int i8 = k99Var2.v;
                    if (i7 != i8 && hz2Var != null) {
                        hz2Var.c(i8, false);
                        hz2Var.c(k99Var.v, true);
                    }
                    if (k99Var.S == null) {
                        if (k99Var2.S != null) {
                            k99Var.o(new ArrayList());
                        }
                    }
                    if (k99Var2.S == null) {
                        k99Var2.o(new ArrayList());
                    }
                    ArrayList arrayList3 = k99Var2.T;
                    ArrayList arrayList4 = k99Var.T;
                    if (arrayList3 != null && arrayList4 != null && arrayList3.size() == arrayList4.size()) {
                        for (0; i2 < arrayList3.size(); i2 + 1) {
                            TLObject tLObject = (TLObject) arrayList3.get(i2);
                            TLObject tLObject2 = (TLObject) arrayList4.get(i2);
                            i2 = (tLObject == null || tLObject2 == null || j(tLObject) != j(tLObject2)) ? 0 : i2 + 1;
                        }
                    }
                    sc0 sc0Var2 = k99Var.S;
                    if (sc0Var2 != null && (sc0Var = k99Var2.S) != null) {
                        ValueAnimator valueAnimator = sc0Var.f;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            if (sc0Var2.w) {
                                sc0Var2.w = false;
                                sc0Var2.k();
                            }
                        }
                        TLObject[] tLObjectArr = new TLObject[3];
                        int i9 = 0;
                        while (true) {
                            i = this.l;
                            if (i9 >= 3) {
                                break;
                            }
                            tLObjectArr[i9] = sc0Var2.b[i9].h;
                            sc0Var2.j(i9, i, sc0Var.b[i9].h);
                            i9++;
                        }
                        sc0Var2.a(false, true);
                        for (int i10 = 0; i10 < 3; i10++) {
                            sc0Var2.j(i10, i, tLObjectArr[i10]);
                        }
                        sc0Var2.d = true;
                        sc0Var2.a(true, false);
                    }
                }
            } else {
                k99Var.b = (byte) 1;
            }
            z = true;
            i4++;
        }
        if (!hashMap.isEmpty()) {
            arrayList.addAll(hashMap.values());
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((k99) arrayList.get(i11)).k = ((k99) arrayList.get(i11)).m;
                ((k99) arrayList.get(i11)).a();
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

    public final void b(m99 m99Var) {
        int i = 0;
        if (m99Var.g == 0) {
            HashMap hashMap = this.E;
            if (hashMap.get(m99Var) == null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.p0(this.w);
                int i2 = W;
                W = i2 + 1;
                imageReceiver.w1 = Integer.toString(i2);
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ov6.d0(this.l).r.get(m99Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.d0(jq5.b(tL_availableReaction.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction, 1);
                }
                imageReceiver.M(0);
                imageReceiver.I();
                hashMap.put(m99Var, imageReceiver);
                return;
            }
        }
        if (!this.J || m99Var.g == 0) {
            return;
        }
        while (true) {
            ArrayList arrayList = this.s;
            if (i >= arrayList.size()) {
                return;
            }
            if (m99Var.f(((k99) arrayList.get(i)).q)) {
                ((k99) arrayList.get(i)).p();
                return;
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c(MotionEvent motionEvent) {
        a87 a87Var;
        TLRPC.Message message;
        int i = 0;
        if (this.p || (a87Var = this.x) == null || (message = a87Var.k) == null || message.reactions == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        tf0 tf0Var = this.w;
        float paddingTop = y - tf0Var.getPaddingTop();
        if (tf0Var instanceof rl1) {
            x -= ((rl1) tf0Var).k0 / 2.0f;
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
                if (f <= ((k99) arrayList.get(i)).w || f >= ((k99) arrayList.get(i)).w + ((k99) arrayList.get(i)).z || f2 <= ((k99) arrayList.get(i)).x || f2 >= ((k99) arrayList.get(i)).x + ((k99) arrayList.get(i)).A) {
                    i++;
                } else {
                    this.N = motionEvent.getX();
                    this.O = paddingTop;
                    this.P = (k99) arrayList.get(i);
                    f49 f49Var = this.R;
                    if (f49Var != null) {
                        gl.r(f49Var);
                        this.R = null;
                    }
                    this.P.X.c(true);
                    f49 f49Var2 = new f49(this, this.P, (byte) 12);
                    this.R = f49Var2;
                    gl.e3(f49Var2, ViewConfiguration.getLongPressTimeout());
                    this.Q = true;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            boolean z = this.Q;
            float f3 = this.q;
            if ((z && Math.abs(motionEvent.getX() - this.N) > f3) || Math.abs(paddingTop - this.O) > f3) {
                this.Q = false;
                k99 k99Var = this.P;
                if (k99Var != null) {
                    k99Var.X.c(false);
                }
                this.P = null;
                f49 f49Var3 = this.R;
                if (f49Var3 != null) {
                    gl.r(f49Var3);
                    this.R = null;
                }
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            f49 f49Var4 = this.R;
            if (f49Var4 != null) {
                gl.r(f49Var4);
                this.R = null;
            }
            if (this.Q && this.P != null && motionEvent.getAction() == 1) {
                ((qn5) tf0Var).c(this.P.a, false, motionEvent.getX(), paddingTop);
            }
            this.Q = false;
            k99 k99Var2 = this.P;
            if (k99Var2 != null) {
                k99Var2.X.c(false);
            }
            this.P = null;
        }
        return this.Q;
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
            k99 k99Var = (k99) arrayList2.get(i2);
            if (this.z == null && num == null && this.A < 0.5f) {
                k99Var.c();
            }
            if (!Integer.valueOf(k99Var.q.hashCode()).equals(this.z) && (num == null || k99Var.q.hashCode() == num.intValue())) {
                canvas2.save();
                float f10 = k99Var.w;
                float f11 = k99Var.x;
                if (f != 1.0f && k99Var.b == 3) {
                    float f12 = 1.0f - f;
                    f10 = (f10 * f) + (k99Var.c * f12);
                    f11 = (f11 * f) + (k99Var.d * f12);
                }
                if (f == 1.0f || k99Var.b != 1) {
                    f2 = 1.0f;
                } else {
                    float f13 = (f * 0.5f) + 0.5f;
                    canvas2.scale(f13, f13, (k99Var.z / 2.0f) + f8 + f10, (k99Var.A / 2.0f) + f9 + f11);
                    f2 = f;
                }
                float f14 = f10 + f8;
                float f15 = f11 + f9;
                if (k99Var.b == 3) {
                    f3 = f2;
                    f4 = f;
                } else {
                    f3 = f2;
                    f4 = 1.0f;
                }
                k99Var.d(canvas2, f14, f15, f4, f3, num != null, this.B, this.A);
                canvas2.restore();
            }
            i2++;
        }
        while (i < arrayList.size()) {
            k99 k99Var2 = (k99) arrayList.get(i);
            float f16 = 1.0f - f;
            float f17 = (f16 * 0.5f) + 0.5f;
            canvas2.save();
            canvas2.scale(f17, f17, (k99Var2.z / 2.0f) + k99Var2.w + f8, (k99Var2.A / 2.0f) + k99Var2.x + f9);
            ((k99) arrayList.get(i)).d(canvas2, k99Var2.w + f8, k99Var2.x + f9, 1.0f, f16, false, this.B, this.A);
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
            k99 k99Var = (k99) arrayList2.get(i);
            if (k99Var.l) {
                canvas.save();
                float f7 = k99Var.w;
                float f8 = k99Var.x;
                if (f != f5) {
                    f2 = f5;
                    if (k99Var.b == 3) {
                        float f9 = f2 - f;
                        f7 = (f7 * f) + (k99Var.c * f9);
                        f8 = (f8 * f) + (k99Var.d * f9);
                    }
                } else {
                    f2 = f5;
                }
                if (f != f5 && k99Var.b == 1) {
                    float f10 = (f * 0.5f) + 0.5f;
                    canvas.scale(f10, f10, (k99Var.z / 2.0f) + f3 + f7, (k99Var.A / 2.0f) + f4 + f8);
                }
                z2 = z2 || k99Var.f(canvas, f7 + f3, f8 + f4);
                canvas.restore();
            } else {
                f2 = f5;
            }
            i++;
            f5 = f2;
        }
        float f11 = f5;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            k99 k99Var2 = (k99) arrayList.get(i2);
            if (k99Var2.l) {
                float f12 = ((f11 - f) * 0.5f) + 0.5f;
                canvas.save();
                canvas.scale(f12, f12, (k99Var2.z / 2.0f) + k99Var2.w + f3, (k99Var2.A / 2.0f) + k99Var2.x + f4);
                boolean z3 = z2 || ((k99) arrayList.get(i2)).f(canvas, ((float) k99Var2.w) + f3, ((float) k99Var2.x) + f4);
                canvas.restore();
                z2 = z3;
            }
        }
    }

    public final void f(cu1 cu1Var, Canvas canvas, int i, Integer num) {
        if (this.p && this.t.isEmpty()) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 >= arrayList.size()) {
                return;
            }
            k99 k99Var = (k99) arrayList.get(i2);
            if (num != null && k99Var.q.hashCode() == num.intValue()) {
                RectF rectF = gl.P;
                rectF.set(k99Var.s);
                float M = gl.M(140.0f);
                float M2 = gl.M(14.0f);
                float i3 = Utilities.i(rectF.left - gl.M(12.0f), ((this.w instanceof yc2 ? ((yc2) r8).getParentWidth() : gl.q.x) - M) - gl.M(24.0f), gl.M(24.0f));
                float f = rectF.top - M2;
                float f2 = i;
                float f3 = f + f2;
                RectF rectF2 = this.L;
                rectF2.set(i3, (f - M) + f2, M + i3, f3);
                float interpolation = q53.h.getInterpolation(this.A);
                gl.W1(interpolation, rectF, rectF2, rectF2);
                int i4 = k99Var.U;
                m99 m99Var = k99Var.r;
                View view = k99Var.V;
                if (k99Var.e0 == null && k99Var.f0 == null) {
                    if (view != null && (view.getParent() instanceof View)) {
                        view = (View) view.getParent();
                    }
                    if (k99Var.q != null && !m99Var.a) {
                        if (m99Var.f != null) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ov6.d0(i4).r.get(m99Var.f);
                            if (tL_availableReaction != null && tL_availableReaction.activate_animation != null) {
                                ilb f4 = sq3.f(tL_availableReaction.static_icon, ctb.a7, 1.0f, null);
                                ImageReceiver imageReceiver = new ImageReceiver(view);
                                k99Var.e0 = imageReceiver;
                                imageReceiver.m0(7);
                                k99Var.e0.I();
                                k99Var.e0.q0(gl.M(14.0f));
                                ImageReceiver imageReceiver2 = k99Var.e0;
                                imageReceiver2.v0 = true;
                                imageReceiver2.u0 = true;
                                imageReceiver2.M(1);
                                ImageReceiver imageReceiver3 = k99Var.e0;
                                imageReceiver3.x0 = true;
                                imageReceiver3.d0(jq5.b(tL_availableReaction.activate_animation), "140_140", f4, null, tL_availableReaction, 1);
                            }
                        } else if (m99Var.g != 0) {
                            vl vlVar = new vl(24, i4, m99Var.g);
                            k99Var.f0 = vlVar;
                            vlVar.b(view);
                        }
                    }
                }
                this.M.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                if (interpolation > 0.0f) {
                    ImageReceiver imageReceiver4 = k99Var.e0;
                    if (imageReceiver4 != null) {
                        imageReceiver4.k0(rectF2);
                        k99Var.e0.setAlpha(interpolation);
                        k99Var.e0.h(canvas, null);
                    } else {
                        vl vlVar2 = k99Var.f0;
                        if (vlVar2 != null) {
                            vlVar2.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                            k99Var.f0.setAlpha((int) (interpolation * 255.0f));
                            k99Var.f0.draw(canvas);
                        }
                    }
                    cu1Var.invalidate();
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

    public final k99 k(m99 m99Var) {
        String l;
        if (m99Var.a) {
            l = "stars";
        } else {
            String str = m99Var.f;
            l = str != null ? str : Long.toString(m99Var.g);
        }
        return l(l);
    }

    public final k99 l(String str) {
        return (k99) this.u.get(str);
    }

    public final boolean m() {
        if (this.I) {
            return !(this.p && this.t.isEmpty()) && mb6.e(8200) && mb6.e(131072);
        }
        return false;
    }

    public final void o(int i, int i2) {
        ArrayList arrayList;
        this.m = 0;
        this.o = 0;
        this.k = 0;
        this.n = 0;
        if (this.p) {
            return;
        }
        ArrayList arrayList2 = this.K;
        arrayList2.clear();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.s;
            if (i3 >= arrayList.size()) {
                break;
            }
            k99 k99Var = (k99) arrayList.get(i3);
            k99Var.getClass();
            gn gnVar = k99Var.F;
            hz2 hz2Var = k99Var.E;
            if (k99Var.R) {
                k99Var.z = gl.M(42.0f);
                k99Var.A = gl.M(26.0f);
                if (k99Var.t) {
                    k99Var.z = (int) (gnVar.d + gl.M(8.0f) + k99Var.z);
                } else if (hz2Var != null && k99Var.v > 1) {
                    k99Var.z = mm9.v(8.0f, (int) Math.ceil(hz2Var.m), k99Var.z);
                }
            } else {
                k99Var.z = gl.M(k99Var.C != null ? 6.0f : 4.0f) + gl.M(20.0f) + gl.M(8.0f);
                if (k99Var.S != null && k99Var.T.size() > 0) {
                    k99Var.T.size();
                    k99Var.z = (int) ((gl.M(20.0f) * (k99Var.T.size() > 1 ? k99Var.T.size() - 1 : 0) * 0.8f) + gl.M(20.0f) + gl.M(2.0f) + gl.M(1.0f) + k99Var.z);
                    k99Var.S.o = gl.M(26.0f);
                } else if (k99Var.t) {
                    k99Var.z = (int) (gnVar.d + gl.M(8.0f) + k99Var.z);
                } else {
                    int ceil = (int) Math.ceil(hz2Var.m);
                    int i8 = k99Var.z;
                    if (ceil > 0) {
                        k99Var.z = mm9.v(8.0f, (int) Math.ceil(hz2Var.m), i8);
                    } else {
                        k99Var.z = i8 - gl.M(1.0f);
                    }
                }
                k99Var.A = gl.M(26.0f);
            }
            if (k99Var.z + i4 > i) {
                arrayList2.add(Integer.valueOf(i4));
                i6 = mm9.v(4.0f, k99Var.A, i6);
                i7++;
                i4 = 0;
            }
            k99Var.w = i4;
            k99Var.x = i6;
            k99Var.y = i7;
            i4 = mm9.v(4.0f, k99Var.z, i4);
            if (i4 > i5) {
                i5 = i4;
            }
            i3++;
        }
        arrayList2.add(Integer.valueOf(i4));
        if (i2 == 5 && !arrayList.isEmpty()) {
            int i9 = ((k99) arrayList.get(0)).x;
            int i10 = 0;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if (((k99) arrayList.get(i11)).x != i9) {
                    int i12 = i11 - 1;
                    int i13 = i - (((k99) arrayList.get(i12)).w + ((k99) arrayList.get(i12)).z);
                    while (i10 < i11) {
                        ((k99) arrayList.get(i10)).w += i13;
                        i10++;
                    }
                    i10 = i11;
                }
            }
            int size = arrayList.size() - 1;
            int i14 = i - (((k99) arrayList.get(size)).w + ((k99) arrayList.get(size)).z);
            while (i10 <= size) {
                ((k99) arrayList.get(i10)).w += i14;
                i10++;
            }
        } else if (i2 == 1 && !arrayList.isEmpty()) {
            for (int i15 = 0; i15 < arrayList.size(); i15++) {
                k99 k99Var2 = (k99) arrayList.get(i15);
                int i16 = k99Var2.y;
                k99Var2.w = (int) pp1.z(i, (i16 < 0 || i16 >= arrayList2.size()) ? 0.0f : ((Integer) arrayList2.get(k99Var2.y)).intValue(), 2.0f, k99Var2.w);
            }
        }
        this.r = i4;
        if (i2 == 5 || i2 == 1) {
            this.o = i;
        } else {
            this.o = i5;
        }
        this.m = i6 + (arrayList.size() == 0 ? 0 : gl.M(26.0f));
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
            ((k99) arrayList.get(i)).b();
            i++;
        }
        HashMap hashMap = this.E;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                ((ImageReceiver) it.next()).K();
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
            hashMap.put(((k99) arrayList.get(i)).n, (k99) arrayList.get(i));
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
    public final void r(a87 a87Var, boolean z, ysb ysbVar) {
        int i;
        ?? r7;
        TLRPC.TL_messageReactions tL_messageReactions;
        boolean z2;
        int i2;
        TLRPC.ReactionCount reactionCount;
        k99 k99Var;
        boolean z3;
        int i3;
        int i4;
        int i5;
        boolean z4 = z;
        this.y = ysbVar;
        this.J = z4;
        this.x = a87Var;
        ArrayList arrayList = this.s;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ?? r5 = 0;
        r5 = 0;
        r5 = 0;
        this.H = false;
        this.I = false;
        arrayList.clear();
        if (a87Var != null) {
            long B0 = a87.B0(a87Var.k);
            j99 j99Var = X;
            j99Var.a = B0;
            TLRPC.TL_messageReactions tL_messageReactions2 = a87Var.k.reactions;
            if (tL_messageReactions2 != null && tL_messageReactions2.results != null) {
                int i6 = 0;
                for (int i7 = 0; i7 < a87Var.k.reactions.results.size(); i7++) {
                    i6 += a87Var.k.reactions.results.get(i7).count;
                }
                int i8 = this.l;
                TLRPC.ChatFull N0 = fg7.s1(i8).N0(-a87.B0(a87Var.k));
                if (!a87Var.k.reactions.results.isEmpty() && N0 != null && N0.paid_reactions_available) {
                    boolean z5 = false;
                    for (int i9 = 0; i9 < a87Var.k.reactions.results.size(); i9++) {
                        TLRPC.Reaction reaction = a87Var.k.reactions.results.get(i9).reaction;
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
                        while (i2 < a87Var.k.reactions.results.size()) {
                            if (i2 < 0) {
                                reactionCount = new TLRPC.TL_reactionCount();
                                reactionCount.reaction = (TLRPC.Reaction) arrayList3.get(arrayList3.size() + i2);
                                reactionCount.chosen = r5;
                                reactionCount.count = r5 == true ? 1 : 0;
                            } else {
                                reactionCount = a87Var.k.reactions.results.get(i2);
                            }
                            int i10 = r5 == true ? 1 : 0;
                            while (true) {
                                if (i10 >= arrayList2.size()) {
                                    k99Var = null;
                                    break;
                                }
                                k99Var = (k99) arrayList2.get(i10);
                                if (k99Var.q.equals(reactionCount.reaction)) {
                                    break;
                                } else {
                                    i10++;
                                }
                            }
                            l99 l99Var = new l99(this, k99Var, reactionCount, z4);
                            l99Var.Q = a87Var.z2();
                            arrayList.add(l99Var);
                            this.I = (this.I || l99Var.l) ? true : r5 == true ? 1 : 0;
                            if (!z4) {
                                TLRPC.Message message = a87Var.k;
                                if (message.reactions.recent_reactions != null) {
                                    long B02 = a87.B0(message);
                                    hz2 hz2Var = l99Var.E;
                                    if (B02 <= 0 || ogc.A(a87.B0(a87Var.k))) {
                                        i3 = i8;
                                        if (reactionCount.count <= 3 && i6 <= 3) {
                                            int i11 = 0;
                                            ArrayList arrayList4 = null;
                                            while (i11 < a87Var.k.reactions.recent_reactions.size()) {
                                                TLRPC.MessagePeerReaction messagePeerReaction = a87Var.k.reactions.recent_reactions.get(i11);
                                                m99 d = m99.d(messagePeerReaction.reaction);
                                                m99 d2 = m99.d(reactionCount.reaction);
                                                int i12 = i11;
                                                int i13 = i6;
                                                int i14 = i2;
                                                TLObject b2 = fg7.s1(i3).b2(a87.B1(messagePeerReaction.peer_id));
                                                if (d.equals(d2) && b2 != null) {
                                                    if (arrayList4 == null) {
                                                        arrayList4 = new ArrayList();
                                                    }
                                                    arrayList4.add(b2);
                                                }
                                                i11 = i12 + 1;
                                                i6 = i13;
                                                i2 = i14;
                                            }
                                            i4 = i6;
                                            i5 = i2;
                                            l99Var.o(arrayList4);
                                            if (arrayList4 != null && !arrayList4.isEmpty()) {
                                                z3 = false;
                                                l99Var.v = 0;
                                                hz2Var.c(0, false);
                                                if (!this.D) {
                                                    l99Var.a();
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
                                        TLRPC.User f = bgc.h(i8).f();
                                        TLRPC.User X1 = fg7.s1(i8).X1(Long.valueOf(a87.B0(a87Var.k)));
                                        i3 = i8;
                                        if (reactionCount.count == 2) {
                                            if (f != null) {
                                                arrayList5.add(f);
                                            }
                                            if (X1 != null) {
                                                arrayList5.add(X1);
                                            }
                                        } else if (reactionCount.chosen) {
                                            if (f != null) {
                                                arrayList5.add(f);
                                            }
                                        } else if (X1 != null) {
                                            arrayList5.add(X1);
                                        }
                                        l99Var.o(arrayList5);
                                        if (!arrayList5.isEmpty()) {
                                            l99Var.v = 0;
                                            hz2Var.c(0, false);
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
                while (i2 < a87Var.k.reactions.results.size()) {
                }
            }
            i = r5;
            if (!arrayList.isEmpty()) {
                Collections.sort(arrayList, j99Var);
                for (int i15 = i; i15 < arrayList.size(); i15++) {
                    TLRPC.ReactionCount reactionCount2 = ((k99) arrayList.get(i15)).a;
                    int i16 = Y;
                    Y = i16 + 1;
                    reactionCount2.lastDrawnPosition = i16;
                }
            }
            TLRPC.Message message2 = a87Var.k;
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
            ((k99) arrayList2.get(i18)).b();
        }
        this.p = arrayList.isEmpty();
    }
}
