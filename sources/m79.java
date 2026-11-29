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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m79 {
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
    public j79 P;
    public boolean Q;
    public d29 R;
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
    public final jg0 w;
    public s67 x;
    public wqb y;
    public Integer z;
    public static final Paint S = new Paint(1);
    public static final Paint T = new Paint(1);
    public static final Paint U = new Paint(1);
    public static final TextPaint V = new TextPaint(1);
    public static final i79 X = new i79();
    public static int Y = 1;
    public static final jo7 Z = new jo7(14);
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final HashMap u = new HashMap();
    public final HashMap v = new HashMap();
    public final HashMap E = new HashMap();
    public final ArrayList K = new ArrayList();
    public final RectF L = new RectF();
    public final Rect M = new Rect();
    public final int l = aec.t0;

    public m79(jg0 jg0Var) {
        this.w = jg0Var;
        n(this.y);
        this.q = ViewConfiguration.get(a.b).getScaledTouchSlop();
    }

    public static boolean g(TLRPC.Reaction reaction, TLRPC.Reaction reaction2) {
        return ((reaction instanceof TLRPC.TL_reactionEmoji) && (reaction2 instanceof TLRPC.TL_reactionEmoji)) ? TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, ((TLRPC.TL_reactionEmoji) reaction2).emoticon) : (reaction instanceof TLRPC.TL_reactionCustomEmoji) && (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id;
    }

    public static void h(RectF rectF, RectF rectF2, Path path) {
        path.rewind();
        float f = rectF.left;
        rectF2.set(f, rectF.top, hm.L(12.0f) + f, rectF.top + hm.L(12.0f));
        path.arcTo(rectF2, -90.0f, -90.0f, false);
        rectF2.set(rectF.left, rectF.bottom - hm.L(12.0f), rectF.left + hm.L(12.0f), rectF.bottom);
        path.arcTo(rectF2, -180.0f, -90.0f, false);
        float f2 = rectF.height() > ((float) hm.L(26.0f)) ? 1.4f : 0.0f;
        float N = rectF.right - hm.N(9.09f);
        float N2 = N - hm.N(0.056f);
        float N3 = hm.N(1.22f) + N;
        float N4 = hm.N(3.07f) + N;
        float N5 = hm.N(2.406f) + N;
        float N6 = hm.N(8.27f + f2) + N;
        float N7 = hm.N(8.923f + f2) + N;
        float N8 = hm.N(1.753f) + rectF.top;
        float N9 = rectF.bottom - hm.N(1.753f);
        float N10 = hm.N(0.663f) + rectF.top;
        float N11 = rectF.bottom - hm.N(0.663f);
        float f3 = 10.263f + f2;
        float N12 = hm.N(f3) + rectF.top;
        float N13 = rectF.bottom - hm.N(f3);
        float f4 = f2 + 11.333f;
        float N14 = hm.N(f4) + rectF.top;
        float N15 = rectF.bottom - hm.N(f4);
        path.lineTo(N2, rectF.bottom);
        path.cubicTo(N3, rectF.bottom, N5, N11, N4, N9);
        path.lineTo(N6, N13);
        path.cubicTo(N7, N15, N7, N14, N6, N12);
        path.lineTo(N4, N8);
        float f5 = rectF.top;
        path.cubicTo(N5, N10, N3, f5, N2, f5);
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

    public static void n(wqb wqbVar) {
        S.setColor(brb.v0(brb.Ze, wqbVar));
        int v0 = brb.v0(brb.Ji, wqbVar);
        TextPaint textPaint = V;
        textPaint.setColor(v0);
        mk9.p(textPaint, hm.L(12.0f));
        U.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final boolean a() {
        ArrayList arrayList;
        id0 id0Var;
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
            ((j79) arrayList.get(i3)).b();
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
            j79 j79Var = (j79) arrayList2.get(i4);
            String str = j79Var.n;
            jz2 jz2Var = j79Var.E;
            j79 j79Var2 = (j79) hashMap.get(str);
            if (j79Var2 != null) {
                hashMap.remove(j79Var.n);
                int i5 = j79Var.w;
                int i6 = j79Var2.w;
                if (i5 == i6 && j79Var.x == j79Var2.x && j79Var.z == j79Var2.z && j79Var.v == j79Var2.v && j79Var.o == j79Var2.o && j79Var.S == null && j79Var2.S == null) {
                    j79Var.b = (byte) 0;
                    i4++;
                } else {
                    j79Var.c = i6;
                    j79Var.d = j79Var2.x;
                    j79Var.e = j79Var2.z;
                    j79Var.h = j79Var2.M;
                    j79Var.f = j79Var2.N;
                    j79Var.g = j79Var2.O;
                    j79Var.b = (byte) 3;
                    int i7 = j79Var.v;
                    int i8 = j79Var2.v;
                    if (i7 != i8 && jz2Var != null) {
                        jz2Var.c(i8, false);
                        jz2Var.c(j79Var.v, true);
                    }
                    if (j79Var.S == null) {
                        if (j79Var2.S != null) {
                            j79Var.o(new ArrayList());
                        }
                    }
                    if (j79Var2.S == null) {
                        j79Var2.o(new ArrayList());
                    }
                    ArrayList arrayList3 = j79Var2.T;
                    ArrayList arrayList4 = j79Var.T;
                    if (arrayList3 != null && arrayList4 != null && arrayList3.size() == arrayList4.size()) {
                        for (0; i2 < arrayList3.size(); i2 + 1) {
                            TLObject tLObject = (TLObject) arrayList3.get(i2);
                            TLObject tLObject2 = (TLObject) arrayList4.get(i2);
                            i2 = (tLObject == null || tLObject2 == null || j(tLObject) != j(tLObject2)) ? 0 : i2 + 1;
                        }
                    }
                    id0 id0Var2 = j79Var.S;
                    if (id0Var2 != null && (id0Var = j79Var2.S) != null) {
                        ValueAnimator valueAnimator = id0Var.f;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            if (id0Var2.w) {
                                id0Var2.w = false;
                                id0Var2.k();
                            }
                        }
                        TLObject[] tLObjectArr = new TLObject[3];
                        int i9 = 0;
                        while (true) {
                            i = this.l;
                            if (i9 >= 3) {
                                break;
                            }
                            tLObjectArr[i9] = id0Var2.b[i9].h;
                            id0Var2.j(i9, i, id0Var.b[i9].h);
                            i9++;
                        }
                        id0Var2.a(false, true);
                        for (int i10 = 0; i10 < 3; i10++) {
                            id0Var2.j(i10, i, tLObjectArr[i10]);
                        }
                        id0Var2.d = true;
                        id0Var2.a(true, false);
                    }
                }
            } else {
                j79Var.b = (byte) 1;
            }
            z = true;
            i4++;
        }
        if (!hashMap.isEmpty()) {
            arrayList.addAll(hashMap.values());
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((j79) arrayList.get(i11)).k = ((j79) arrayList.get(i11)).m;
                ((j79) arrayList.get(i11)).a();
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

    public final void b(l79 l79Var) {
        int i = 0;
        if (l79Var.g == 0) {
            HashMap hashMap = this.E;
            if (hashMap.get(l79Var) == null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.p0(this.w);
                int i2 = W;
                W = i2 + 1;
                imageReceiver.w1 = Integer.toString(i2);
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(this.l).r.get(l79Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.d0(ep5.b(tL_availableReaction.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction, 1);
                }
                imageReceiver.M(0);
                imageReceiver.I();
                hashMap.put(l79Var, imageReceiver);
                return;
            }
        }
        if (!this.J || l79Var.g == 0) {
            return;
        }
        while (true) {
            ArrayList arrayList = this.s;
            if (i >= arrayList.size()) {
                return;
            }
            if (l79Var.f(((j79) arrayList.get(i)).q)) {
                ((j79) arrayList.get(i)).p();
                return;
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c(MotionEvent motionEvent) {
        s67 s67Var;
        TLRPC.Message message;
        int i = 0;
        if (this.p || (s67Var = this.x) == null || (message = s67Var.k) == null || message.reactions == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        jg0 jg0Var = this.w;
        float paddingTop = y - jg0Var.getPaddingTop();
        if (jg0Var instanceof dm1) {
            x -= ((dm1) jg0Var).k0 / 2.0f;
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
                if (f <= ((j79) arrayList.get(i)).w || f >= ((j79) arrayList.get(i)).w + ((j79) arrayList.get(i)).z || f2 <= ((j79) arrayList.get(i)).x || f2 >= ((j79) arrayList.get(i)).x + ((j79) arrayList.get(i)).A) {
                    i++;
                } else {
                    this.N = motionEvent.getX();
                    this.O = paddingTop;
                    this.P = (j79) arrayList.get(i);
                    d29 d29Var = this.R;
                    if (d29Var != null) {
                        hm.r(d29Var);
                        this.R = null;
                    }
                    this.P.X.c(true);
                    d29 d29Var2 = new d29(this, this.P, (byte) 9);
                    this.R = d29Var2;
                    hm.d3(d29Var2, ViewConfiguration.getLongPressTimeout());
                    this.Q = true;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            boolean z = this.Q;
            float f3 = this.q;
            if ((z && Math.abs(motionEvent.getX() - this.N) > f3) || Math.abs(paddingTop - this.O) > f3) {
                this.Q = false;
                j79 j79Var = this.P;
                if (j79Var != null) {
                    j79Var.X.c(false);
                }
                this.P = null;
                d29 d29Var3 = this.R;
                if (d29Var3 != null) {
                    hm.r(d29Var3);
                    this.R = null;
                }
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            d29 d29Var4 = this.R;
            if (d29Var4 != null) {
                hm.r(d29Var4);
                this.R = null;
            }
            if (this.Q && this.P != null && motionEvent.getAction() == 1) {
                ((jm5) jg0Var).c(this.P.a, false, motionEvent.getX(), paddingTop);
            }
            this.Q = false;
            j79 j79Var2 = this.P;
            if (j79Var2 != null) {
                j79Var2.X.c(false);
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
            j79 j79Var = (j79) arrayList2.get(i2);
            if (this.z == null && num == null && this.A < 0.5f) {
                j79Var.c();
            }
            if (!Integer.valueOf(j79Var.q.hashCode()).equals(this.z) && (num == null || j79Var.q.hashCode() == num.intValue())) {
                canvas2.save();
                float f10 = j79Var.w;
                float f11 = j79Var.x;
                if (f != 1.0f && j79Var.b == 3) {
                    float f12 = 1.0f - f;
                    f10 = (f10 * f) + (j79Var.c * f12);
                    f11 = (f11 * f) + (j79Var.d * f12);
                }
                if (f == 1.0f || j79Var.b != 1) {
                    f2 = 1.0f;
                } else {
                    float f13 = (f * 0.5f) + 0.5f;
                    canvas2.scale(f13, f13, (j79Var.z / 2.0f) + f8 + f10, (j79Var.A / 2.0f) + f9 + f11);
                    f2 = f;
                }
                float f14 = f10 + f8;
                float f15 = f11 + f9;
                if (j79Var.b == 3) {
                    f3 = f2;
                    f4 = f;
                } else {
                    f3 = f2;
                    f4 = 1.0f;
                }
                j79Var.d(canvas2, f14, f15, f4, f3, num != null, this.B, this.A);
                canvas2.restore();
            }
            i2++;
        }
        while (i < arrayList.size()) {
            j79 j79Var2 = (j79) arrayList.get(i);
            float f16 = 1.0f - f;
            float f17 = (f16 * 0.5f) + 0.5f;
            canvas2.save();
            canvas2.scale(f17, f17, (j79Var2.z / 2.0f) + j79Var2.w + f8, (j79Var2.A / 2.0f) + j79Var2.x + f9);
            ((j79) arrayList.get(i)).d(canvas2, j79Var2.w + f8, j79Var2.x + f9, 1.0f, f16, false, this.B, this.A);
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
            j79 j79Var = (j79) arrayList2.get(i);
            if (j79Var.l) {
                canvas.save();
                float f7 = j79Var.w;
                float f8 = j79Var.x;
                if (f != f5) {
                    f2 = f5;
                    if (j79Var.b == 3) {
                        float f9 = f2 - f;
                        f7 = (f7 * f) + (j79Var.c * f9);
                        f8 = (f8 * f) + (j79Var.d * f9);
                    }
                } else {
                    f2 = f5;
                }
                if (f != f5 && j79Var.b == 1) {
                    float f10 = (f * 0.5f) + 0.5f;
                    canvas.scale(f10, f10, (j79Var.z / 2.0f) + f3 + f7, (j79Var.A / 2.0f) + f4 + f8);
                }
                z2 = z2 || j79Var.f(canvas, f7 + f3, f8 + f4);
                canvas.restore();
            } else {
                f2 = f5;
            }
            i++;
            f5 = f2;
        }
        float f11 = f5;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            j79 j79Var2 = (j79) arrayList.get(i2);
            if (j79Var2.l) {
                float f12 = ((f11 - f) * 0.5f) + 0.5f;
                canvas.save();
                canvas.scale(f12, f12, (j79Var2.z / 2.0f) + j79Var2.w + f3, (j79Var2.A / 2.0f) + j79Var2.x + f4);
                boolean z3 = z2 || ((j79) arrayList.get(i2)).f(canvas, ((float) j79Var2.w) + f3, ((float) j79Var2.x) + f4);
                canvas.restore();
                z2 = z3;
            }
        }
    }

    public final void f(nu1 nu1Var, Canvas canvas, int i, Integer num) {
        if (this.p && this.t.isEmpty()) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 >= arrayList.size()) {
                return;
            }
            j79 j79Var = (j79) arrayList.get(i2);
            if (num != null && j79Var.q.hashCode() == num.intValue()) {
                RectF rectF = hm.P;
                rectF.set(j79Var.s);
                float L = hm.L(140.0f);
                float L2 = hm.L(14.0f);
                float i3 = Utilities.i(rectF.left - hm.L(12.0f), ((this.w instanceof bd2 ? ((bd2) r8).getParentWidth() : hm.q.x) - L) - hm.L(24.0f), hm.L(24.0f));
                float f = rectF.top - L2;
                float f2 = i;
                float f3 = f + f2;
                RectF rectF2 = this.L;
                rectF2.set(i3, (f - L) + f2, L + i3, f3);
                float interpolation = r53.h.getInterpolation(this.A);
                hm.X1(rectF, rectF2, interpolation, rectF2);
                int i4 = j79Var.U;
                l79 l79Var = j79Var.r;
                View view = j79Var.V;
                if (j79Var.e0 == null && j79Var.f0 == null) {
                    if (view != null && (view.getParent() instanceof View)) {
                        view = (View) view.getParent();
                    }
                    if (j79Var.q != null && !l79Var.a) {
                        if (l79Var.f != null) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(i4).r.get(l79Var.f);
                            if (tL_availableReaction != null && tL_availableReaction.activate_animation != null) {
                                gjb f4 = sq3.f(tL_availableReaction.static_icon, brb.a7, 1.0f, null);
                                ImageReceiver imageReceiver = new ImageReceiver(view);
                                j79Var.e0 = imageReceiver;
                                imageReceiver.m0(7);
                                j79Var.e0.I();
                                j79Var.e0.q0(hm.L(14.0f));
                                ImageReceiver imageReceiver2 = j79Var.e0;
                                imageReceiver2.v0 = true;
                                imageReceiver2.u0 = true;
                                imageReceiver2.M(1);
                                ImageReceiver imageReceiver3 = j79Var.e0;
                                imageReceiver3.x0 = true;
                                imageReceiver3.d0(ep5.b(tL_availableReaction.activate_animation), "140_140", f4, null, tL_availableReaction, 1);
                            }
                        } else if (l79Var.g != 0) {
                            wm wmVar = new wm(24, i4, l79Var.g);
                            j79Var.f0 = wmVar;
                            wmVar.b(view);
                        }
                    }
                }
                this.M.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                if (interpolation > 0.0f) {
                    ImageReceiver imageReceiver4 = j79Var.e0;
                    if (imageReceiver4 != null) {
                        imageReceiver4.k0(rectF2);
                        j79Var.e0.setAlpha(interpolation);
                        j79Var.e0.h(canvas, null);
                    } else {
                        wm wmVar2 = j79Var.f0;
                        if (wmVar2 != null) {
                            wmVar2.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                            j79Var.f0.setAlpha((int) (interpolation * 255.0f));
                            j79Var.f0.draw(canvas);
                        }
                    }
                    nu1Var.invalidate();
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

    public final j79 k(l79 l79Var) {
        String l;
        if (l79Var.a) {
            l = "stars";
        } else {
            String str = l79Var.f;
            l = str != null ? str : Long.toString(l79Var.g);
        }
        return l(l);
    }

    public final j79 l(String str) {
        return (j79) this.u.get(str);
    }

    public final boolean m() {
        if (this.I) {
            return !(this.p && this.t.isEmpty()) && ga6.e(8200) && ga6.e(131072);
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
            j79 j79Var = (j79) arrayList.get(i3);
            j79Var.getClass();
            io ioVar = j79Var.F;
            jz2 jz2Var = j79Var.E;
            if (j79Var.R) {
                j79Var.z = hm.L(42.0f);
                j79Var.A = hm.L(26.0f);
                if (j79Var.t) {
                    j79Var.z = (int) (ioVar.d + hm.L(8.0f) + j79Var.z);
                } else if (jz2Var != null && j79Var.v > 1) {
                    j79Var.z = mk9.w(8.0f, (int) Math.ceil(jz2Var.m), j79Var.z);
                }
            } else {
                j79Var.z = hm.L(j79Var.C != null ? 6.0f : 4.0f) + hm.L(20.0f) + hm.L(8.0f);
                if (j79Var.S != null && j79Var.T.size() > 0) {
                    j79Var.T.size();
                    j79Var.z = (int) ((hm.L(20.0f) * (j79Var.T.size() > 1 ? j79Var.T.size() - 1 : 0) * 0.8f) + hm.L(20.0f) + hm.L(2.0f) + hm.L(1.0f) + j79Var.z);
                    j79Var.S.o = hm.L(26.0f);
                } else if (j79Var.t) {
                    j79Var.z = (int) (ioVar.d + hm.L(8.0f) + j79Var.z);
                } else {
                    int ceil = (int) Math.ceil(jz2Var.m);
                    int i8 = j79Var.z;
                    if (ceil > 0) {
                        j79Var.z = mk9.w(8.0f, (int) Math.ceil(jz2Var.m), i8);
                    } else {
                        j79Var.z = i8 - hm.L(1.0f);
                    }
                }
                j79Var.A = hm.L(26.0f);
            }
            if (j79Var.z + i4 > i) {
                arrayList2.add(Integer.valueOf(i4));
                i6 = mk9.w(4.0f, j79Var.A, i6);
                i7++;
                i4 = 0;
            }
            j79Var.w = i4;
            j79Var.x = i6;
            j79Var.y = i7;
            i4 = mk9.w(4.0f, j79Var.z, i4);
            if (i4 > i5) {
                i5 = i4;
            }
            i3++;
        }
        arrayList2.add(Integer.valueOf(i4));
        if (i2 == 5 && !arrayList.isEmpty()) {
            int i9 = ((j79) arrayList.get(0)).x;
            int i10 = 0;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if (((j79) arrayList.get(i11)).x != i9) {
                    int i12 = i11 - 1;
                    int i13 = i - (((j79) arrayList.get(i12)).w + ((j79) arrayList.get(i12)).z);
                    while (i10 < i11) {
                        ((j79) arrayList.get(i10)).w += i13;
                        i10++;
                    }
                    i10 = i11;
                }
            }
            int size = arrayList.size() - 1;
            int i14 = i - (((j79) arrayList.get(size)).w + ((j79) arrayList.get(size)).z);
            while (i10 <= size) {
                ((j79) arrayList.get(i10)).w += i14;
                i10++;
            }
        } else if (i2 == 1 && !arrayList.isEmpty()) {
            for (int i15 = 0; i15 < arrayList.size(); i15++) {
                j79 j79Var2 = (j79) arrayList.get(i15);
                int i16 = j79Var2.y;
                j79Var2.w = (int) bq1.z(i, (i16 < 0 || i16 >= arrayList2.size()) ? 0.0f : ((Integer) arrayList2.get(j79Var2.y)).intValue(), 2.0f, j79Var2.w);
            }
        }
        this.r = i4;
        if (i2 == 5 || i2 == 1) {
            this.o = i;
        } else {
            this.o = i5;
        }
        this.m = i6 + (arrayList.size() == 0 ? 0 : hm.L(26.0f));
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
            ((j79) arrayList.get(i)).b();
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
            hashMap.put(((j79) arrayList.get(i)).n, (j79) arrayList.get(i));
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
    public final void r(s67 s67Var, boolean z, wqb wqbVar) {
        int i;
        ?? r7;
        TLRPC.TL_messageReactions tL_messageReactions;
        boolean z2;
        int i2;
        TLRPC.ReactionCount reactionCount;
        j79 j79Var;
        boolean z3;
        int i3;
        int i4;
        int i5;
        boolean z4 = z;
        this.y = wqbVar;
        this.J = z4;
        this.x = s67Var;
        ArrayList arrayList = this.s;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ?? r5 = 0;
        r5 = 0;
        r5 = 0;
        this.H = false;
        this.I = false;
        arrayList.clear();
        if (s67Var != null) {
            long B0 = s67.B0(s67Var.k);
            i79 i79Var = X;
            i79Var.a = B0;
            TLRPC.TL_messageReactions tL_messageReactions2 = s67Var.k.reactions;
            if (tL_messageReactions2 != null && tL_messageReactions2.results != null) {
                int i6 = 0;
                for (int i7 = 0; i7 < s67Var.k.reactions.results.size(); i7++) {
                    i6 += s67Var.k.reactions.results.get(i7).count;
                }
                int i8 = this.l;
                TLRPC.ChatFull O0 = ye7.t1(i8).O0(-s67.B0(s67Var.k));
                if (!s67Var.k.reactions.results.isEmpty() && O0 != null && O0.paid_reactions_available) {
                    boolean z5 = false;
                    for (int i9 = 0; i9 < s67Var.k.reactions.results.size(); i9++) {
                        TLRPC.Reaction reaction = s67Var.k.reactions.results.get(i9).reaction;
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
                        while (i2 < s67Var.k.reactions.results.size()) {
                            if (i2 < 0) {
                                reactionCount = new TLRPC.TL_reactionCount();
                                reactionCount.reaction = (TLRPC.Reaction) arrayList3.get(arrayList3.size() + i2);
                                reactionCount.chosen = r5;
                                reactionCount.count = r5 == true ? 1 : 0;
                            } else {
                                reactionCount = s67Var.k.reactions.results.get(i2);
                            }
                            int i10 = r5 == true ? 1 : 0;
                            while (true) {
                                if (i10 >= arrayList2.size()) {
                                    j79Var = null;
                                    break;
                                }
                                j79Var = (j79) arrayList2.get(i10);
                                if (j79Var.q.equals(reactionCount.reaction)) {
                                    break;
                                } else {
                                    i10++;
                                }
                            }
                            k79 k79Var = new k79(this, j79Var, reactionCount, z4);
                            k79Var.Q = s67Var.z2();
                            arrayList.add(k79Var);
                            this.I = (this.I || k79Var.l) ? true : r5 == true ? 1 : 0;
                            if (!z4) {
                                TLRPC.Message message = s67Var.k;
                                if (message.reactions.recent_reactions != null) {
                                    long B02 = s67.B0(message);
                                    jz2 jz2Var = k79Var.E;
                                    if (B02 <= 0 || nec.A(s67.B0(s67Var.k))) {
                                        i3 = i8;
                                        if (reactionCount.count <= 3 && i6 <= 3) {
                                            int i11 = 0;
                                            ArrayList arrayList4 = null;
                                            while (i11 < s67Var.k.reactions.recent_reactions.size()) {
                                                TLRPC.MessagePeerReaction messagePeerReaction = s67Var.k.reactions.recent_reactions.get(i11);
                                                l79 d = l79.d(messagePeerReaction.reaction);
                                                l79 d2 = l79.d(reactionCount.reaction);
                                                int i12 = i11;
                                                int i13 = i6;
                                                int i14 = i2;
                                                TLObject c2 = ye7.t1(i3).c2(s67.B1(messagePeerReaction.peer_id));
                                                if (d.equals(d2) && c2 != null) {
                                                    if (arrayList4 == null) {
                                                        arrayList4 = new ArrayList();
                                                    }
                                                    arrayList4.add(c2);
                                                }
                                                i11 = i12 + 1;
                                                i6 = i13;
                                                i2 = i14;
                                            }
                                            i4 = i6;
                                            i5 = i2;
                                            k79Var.o(arrayList4);
                                            if (arrayList4 != null && !arrayList4.isEmpty()) {
                                                z3 = false;
                                                k79Var.v = 0;
                                                jz2Var.c(0, false);
                                                if (!this.D) {
                                                    k79Var.a();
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
                                        TLRPC.User f = aec.h(i8).f();
                                        TLRPC.User Y1 = ye7.t1(i8).Y1(Long.valueOf(s67.B0(s67Var.k)));
                                        i3 = i8;
                                        if (reactionCount.count == 2) {
                                            if (f != null) {
                                                arrayList5.add(f);
                                            }
                                            if (Y1 != null) {
                                                arrayList5.add(Y1);
                                            }
                                        } else if (reactionCount.chosen) {
                                            if (f != null) {
                                                arrayList5.add(f);
                                            }
                                        } else if (Y1 != null) {
                                            arrayList5.add(Y1);
                                        }
                                        k79Var.o(arrayList5);
                                        if (!arrayList5.isEmpty()) {
                                            k79Var.v = 0;
                                            jz2Var.c(0, false);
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
                while (i2 < s67Var.k.reactions.results.size()) {
                }
            }
            i = r5;
            if (!arrayList.isEmpty()) {
                Collections.sort(arrayList, i79Var);
                for (int i15 = i; i15 < arrayList.size(); i15++) {
                    TLRPC.ReactionCount reactionCount2 = ((j79) arrayList.get(i15)).a;
                    int i16 = Y;
                    Y = i16 + 1;
                    reactionCount2.lastDrawnPosition = i16;
                }
            }
            TLRPC.Message message2 = s67Var.k;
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
            ((j79) arrayList2.get(i18)).b();
        }
        this.p = arrayList.isEmpty();
    }
}
