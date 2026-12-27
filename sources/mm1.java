// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mm1 {
    public boolean A;
    public float B;
    public VelocityTracker C;
    public final zca D;
    public lm1 E;
    public xk1 F;
    public final wf2 a;
    public int b;
    public long c;
    public vh7 d;
    public long e;
    public StaticLayout g;
    public float h;
    public float i;
    public int j;
    public float n;
    public float o;
    public wn6 r;
    public final go t;
    public eod u;
    public final p71 x;
    public boolean z;
    public final TextPaint f = new TextPaint(1);
    public final Paint k = new Paint(1);
    private final Path l = new Path();
    public int m = an.M(66.0f);
    public final ArrayList p = new ArrayList();
    private final Path q = new Path();
    public final RectF v = new RectF();
    public final RectF w = new RectF();
    public final Paint y = new Paint(1);
    public boolean s = true;

    public mm1(wf2 wf2Var) {
        this.a = wf2Var;
        this.D = new zca(wf2Var.getContext(), null);
        this.x = new p71(wf2Var);
        this.t = new go(350L, wf2Var, d93.h);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f0 A[LOOP:2: B:95:0x01ea->B:97:0x01f0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(MotionEvent motionEvent) {
        ArrayList arrayList;
        lm1 lm1Var;
        p71 p71Var;
        VelocityTracker velocityTracker;
        int i;
        VelocityTracker velocityTracker2;
        boolean z;
        VelocityTracker velocityTracker3;
        xk1 xk1Var;
        if (this.d != null) {
            int action = motionEvent.getAction();
            RectF rectF = this.v;
            float M = (rectF.left + an.M(7.0f)) - this.n;
            int i2 = 0;
            while (true) {
                arrayList = this.p;
                if (i2 >= arrayList.size()) {
                    lm1Var = null;
                    break;
                }
                lm1Var = (lm1) arrayList.get(i2);
                if (motionEvent.getX() >= M && motionEvent.getX() <= this.m + M && motionEvent.getY() >= rectF.bottom - an.M(99.0f) && motionEvent.getY() < rectF.bottom) {
                    break;
                }
                M += an.M(9.0f) + this.m;
                i2++;
            }
            boolean contains = this.w.contains(motionEvent.getX(), motionEvent.getY());
            byte b = 3;
            zca zcaVar = this.D;
            p71 p71Var2 = this.x;
            wf2 wf2Var = this.a;
            if (action == 0) {
                zcaVar.a();
                if (!this.s) {
                    float x = motionEvent.getX();
                    this.B = x;
                    if (rectF.contains(x, motionEvent.getY())) {
                        z = true;
                        this.z = z;
                        if (z && wf2Var.getParent() != null) {
                            wf2Var.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        this.A = false;
                        velocityTracker3 = this.C;
                        if (velocityTracker3 != null) {
                            velocityTracker3.recycle();
                            this.C = null;
                        }
                        this.C = VelocityTracker.obtain();
                        if (lm1Var != null) {
                            lm1Var.n.c(true);
                        }
                        if (contains) {
                            p71Var2.c(true);
                        }
                        xk1Var = this.F;
                        if (xk1Var != null) {
                            an.r(xk1Var);
                            this.F = null;
                        }
                        this.E = lm1Var;
                        if (lm1Var != null) {
                            xk1 xk1Var2 = new xk1(this, lm1Var, b);
                            this.F = xk1Var2;
                            an.i3(xk1Var2, ViewConfiguration.getLongPressTimeout());
                        }
                        return this.z;
                    }
                }
                z = false;
                this.z = z;
                if (z) {
                    wf2Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.A = false;
                velocityTracker3 = this.C;
                if (velocityTracker3 != null) {
                }
                this.C = VelocityTracker.obtain();
                if (lm1Var != null) {
                }
                if (contains) {
                }
                xk1Var = this.F;
                if (xk1Var != null) {
                }
                this.E = lm1Var;
                if (lm1Var != null) {
                }
                return this.z;
            }
            if (action == 2) {
                VelocityTracker velocityTracker4 = this.C;
                if (velocityTracker4 != null) {
                    velocityTracker4.addMovement(motionEvent);
                }
                if ((this.z && Math.abs(motionEvent.getX() - this.B) >= an.e) || this.A) {
                    xk1 xk1Var3 = this.F;
                    if (xk1Var3 != null) {
                        an.r(xk1Var3);
                        this.F = null;
                    }
                    this.A = true;
                    this.n = Utilities.i(this.n + (this.B - motionEvent.getX()), this.o - (rectF.width() - an.M(14.0f)), 0.0f);
                    wf2Var.z2();
                    this.B = motionEvent.getX();
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        ((lm1) arrayList.get(i3)).n.c(false);
                    }
                    return true;
                }
            } else if (action == 1 || action == 3) {
                xk1 xk1Var4 = this.F;
                if (xk1Var4 != null) {
                    an.r(xk1Var4);
                    this.F = null;
                }
                VelocityTracker velocityTracker5 = this.C;
                if (velocityTracker5 != null) {
                    velocityTracker5.addMovement(motionEvent);
                }
                boolean z2 = this.A;
                this.A = false;
                if (action == 1) {
                    if (z2 || lm1Var == null || !lm1Var.n.i) {
                        if (!z2 || (velocityTracker2 = this.C) == null) {
                            p71Var = p71Var2;
                            if (p71Var.i && wf2Var.getDelegate() != null) {
                                wf2Var.getDelegate().P1(wf2Var);
                            }
                        } else {
                            velocityTracker2.computeCurrentVelocity(500);
                            p71Var = p71Var2;
                            zcaVar.c((int) this.n, 0, (int) (-this.C.getXVelocity()), 0, -2147483647, ConnectionsManager.DEFAULT_DATACENTER_ID, 0, 0);
                        }
                        p71Var.c(false);
                        this.z = false;
                        velocityTracker = this.C;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                            this.C = null;
                        }
                        for (i = 0; i < arrayList.size(); i++) {
                            ((lm1) arrayList.get(i)).n.c(false);
                        }
                        return z2;
                    }
                    if (!lm1Var.g) {
                        TLObject tLObject = lm1Var.o;
                        if (wf2Var.getDelegate() != null) {
                            wf2Var.getDelegate().F1(wf2Var, tLObject, false);
                        }
                    } else if (wf2Var.getDelegate() != null) {
                        wf2Var.getDelegate().k2();
                    }
                }
                p71Var = p71Var2;
                p71Var.c(false);
                this.z = false;
                velocityTracker = this.C;
                if (velocityTracker != null) {
                }
                while (i < arrayList.size()) {
                }
                return z2;
            }
        }
        return false;
    }

    public final void b() {
        zca zcaVar = this.D;
        if (zcaVar.b()) {
            float f = zcaVar.j;
            this.n = f;
            this.n = Utilities.i(f, this.o - (this.v.width() - an.M(14.0f)), 0.0f);
            this.a.z2();
        }
    }

    public final void c(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        Canvas canvas2;
        float f5;
        ArrayList arrayList;
        float f6;
        float f7;
        RectF rectF;
        float f8;
        int i2;
        int i3;
        float f9;
        int i4;
        int i5;
        boolean z;
        float f10;
        boolean z2;
        float[] fArr;
        float f11;
        wf2 wf2Var = this.a;
        dg2 dg2Var = wf2Var.Hb;
        if (this.d != null) {
            b();
            int i6 = 1;
            float f12 = 0.0f;
            if (this.g != null) {
                canvas.save();
                float width = (wf2Var.getWidth() - this.g.getWidth()) / 2.0f;
                RectF rectF2 = an.P;
                rectF2.set((this.h + width) - an.M(8.66f), an.M(4.0f), this.i + width + an.M(8.66f), an.M(10.66f) + this.j);
                float M = an.M(11.0f);
                wf2Var.Q3();
                canvas.drawRoundRect(rectF2, M, M, wf2Var.e2(1.0f, wf2Var.c9 ? 2 : 1));
                canvas.translate(width, an.M(7.33f));
                this.f.setColor(ord.u0(ord.Tc, wf2Var.pc));
                this.g.draw(canvas);
                canvas.restore();
                f = an.M(10.66f) + this.j + 0.0f;
            } else {
                f = 0.0f;
            }
            float i7 = Utilities.i(((dg2Var.O2 ? d() ? dg2Var.N1 : 1.0f - dg2Var.N1 : d() ? 1.0f : 0.0f) - 0.3f) / 0.7f, 1.0f, 0.0f);
            if (i7 > 0.0f) {
                int width2 = wf2Var.getWidth() - an.M(18.0f);
                this.m = (int) (width2 > an.M(441.0f) ? an.M(66.0f) : Math.max((width2 / 4.5f) - an.M(9.0f), an.M(66.0f)));
                ArrayList arrayList2 = this.p;
                this.o = ((arrayList2.size() - 1) * an.M(9.0f)) + (arrayList2.size() * r4);
                int min = (int) Math.min(width2, this.m * 6.5f);
                RectF rectF3 = this.v;
                rectF3.set((wf2Var.getWidth() - min) / 2.0f, an.M(10.0f) + f, (wf2Var.getWidth() + min) / 2.0f, f + an.M(138.0f));
                this.n = Utilities.i(this.n, this.o - (rectF3.width() - an.M(14.0f)), 0.0f);
                if (Math.abs(i7 - (-1.0f)) < 0.001f) {
                    f4 = 2.0f;
                    f2 = 6.0f;
                    f3 = 8.0f;
                    i = 2;
                } else {
                    float M2 = an.M(16.66f) * 2.0f;
                    float f13 = rectF3.bottom;
                    f2 = 6.0f;
                    this.l.rewind();
                    RectF rectF4 = an.P;
                    f3 = 8.0f;
                    float f14 = rectF3.left;
                    f4 = 2.0f;
                    float f15 = rectF3.top;
                    i = 2;
                    rectF4.set(f14, f15, f14 + M2, f15 + M2);
                    this.l.arcTo(rectF4, -90.0f, -90.0f);
                    float f16 = rectF3.left;
                    float f17 = f13 - M2;
                    rectF4.set(f16, f17, f16 + M2, f13);
                    this.l.arcTo(rectF4, -180.0f, -90.0f);
                    float f18 = rectF3.right;
                    rectF4.set(f18 - M2, f17, f18, f13);
                    this.l.arcTo(rectF4, -270.0f, -90.0f);
                    float f19 = rectF3.right;
                    float f20 = rectF3.top;
                    rectF4.set(f19 - M2, f20, f19, M2 + f20);
                    this.l.arcTo(rectF4, 0.0f, -90.0f);
                    this.l.lineTo(rectF3.centerX() + an.M(8.0f), rectF3.top);
                    this.l.lineTo(rectF3.centerX(), rectF3.top - an.M(6.0f));
                    this.l.lineTo(rectF3.centerX() - an.M(8.0f), rectF3.top);
                    this.l.close();
                }
                canvas.save();
                float f21 = (i7 * 0.6f) + 0.4f;
                canvas.scale(f21, f21, rectF3.centerX(), rectF3.top - an.M(f2));
                int u0 = ord.u0(ord.la, wf2Var.pc);
                Paint paint = this.k;
                paint.setColor(u0);
                paint.setAlpha((int) (i7 * 255.0f));
                paint.setShadowLayer(an.O(1.0f), 0.0f, an.O(0.33f), gr2.p(-16777216, (int) (27.0f * i7)));
                canvas.drawPath(this.l, paint);
                canvas.clipPath(this.l);
                eod eodVar = this.u;
                if (eodVar != null) {
                    f5 = 20.0f;
                    arrayList = arrayList2;
                    eodVar.c(rectF3.left + an.M(17.0f), rectF3.top + an.M(20.0f), i7, ord.u0(ord.A6, wf2Var.pc), canvas);
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    f5 = 20.0f;
                    arrayList = arrayList2;
                }
                float e = this.t.e(this.s);
                float M3 = (rectF3.left + an.M(7.0f)) - this.n;
                float M4 = an.M(9.0f) + this.m;
                int floor = (int) Math.floor(((rectF3.left - min) - M3) / M4);
                int ceil = (int) Math.ceil((rectF3.right - M3) / M4);
                boolean z3 = false;
                if (e < 1.0f) {
                    int max = Math.max(0, floor);
                    float f22 = 0.1f;
                    while (max < Math.min(ceil + 1, arrayList.size())) {
                        lm1 lm1Var = (lm1) arrayList.get(max);
                        canvas2.save();
                        canvas2.translate((max * M4) + M3, rectF3.bottom - an.M(99.0f));
                        int i8 = this.m;
                        float f23 = (1.0f - e) * i7;
                        je0[] je0VarArr = lm1Var.b;
                        float f24 = f12;
                        boolean z4 = lm1Var.g;
                        boolean z5 = z3;
                        Drawable drawable = lm1Var.h;
                        int i9 = i6;
                        ImageReceiver[] imageReceiverArr = lm1Var.c;
                        float f25 = M4;
                        wf2 wf2Var2 = lm1Var.a;
                        int i10 = floor;
                        p71 p71Var = lm1Var.n;
                        int i11 = ceil;
                        eod eodVar2 = lm1Var.k;
                        int i12 = max;
                        Paint paint2 = lm1Var.j;
                        canvas2.save();
                        ArrayList arrayList3 = arrayList;
                        float a = p71Var.a(0.075f);
                        float f26 = i8;
                        float f27 = f26 / f4;
                        canvas2.scale(a, a, f27, an.M(99.0f) / f4);
                        Paint paint3 = lm1Var.i;
                        paint3.setStrokeWidth(an.M(2.66f));
                        paint3.setColor(ord.u0(ord.la, wf2Var2.pc));
                        int length = imageReceiverArr.length - 1;
                        while (length >= 0) {
                            int i13 = length;
                            float length2 = (f27 - (((imageReceiverArr.length - 1) * an.M(7.0f)) / f4)) + (an.M(7.0f) * i13);
                            float M5 = (an.M(54.0f) / f4) + an.M(10.0f);
                            boolean z6 = z4;
                            RectF rectF5 = rectF3;
                            if (imageReceiverArr.length > i9) {
                                canvas2.drawCircle(length2, M5, an.M(54.0f) / f4, paint3);
                            }
                            imageReceiverArr[i13].h0(length2 - (an.M(54.0f) / f4), M5 - (an.M(54.0f) / f4), an.M(54.0f), an.M(54.0f));
                            imageReceiverArr[i13].setAlpha(f23);
                            imageReceiverArr[i13].g(canvas2);
                            length = i13 - 1;
                            z4 = z6;
                            rectF3 = rectF5;
                            wf2Var = wf2Var;
                            i9 = 1;
                        }
                        wf2 wf2Var3 = wf2Var;
                        RectF rectF6 = rectF3;
                        boolean z7 = z4;
                        if (eodVar2 != null) {
                            eodVar2.p = i8 - an.M(32.0f);
                            float j = eodVar2.j() + an.M(drawable != null ? 17.0f : f3);
                            float M6 = an.M(1.0f) + an.M(54.0f) + an.M(10.0f);
                            f8 = 32.0f;
                            an.P.set((f26 - j) / f4, M6 - an.M(14.33f), (f26 + j) / f4, M6);
                            if (!lm1Var.m) {
                                if (z7) {
                                    paint2.setColor(ord.s(ord.u0(ord.la, wf2Var2.pc), ord.q1(0.85f, ord.u0(ord.s6, wf2Var2.pc))));
                                    lm1Var.m = true;
                                } else {
                                    Drawable drawable2 = imageReceiverArr[z5 ? 1 : 0].q0;
                                    if (drawable2 instanceof BitmapDrawable) {
                                        Bitmap bitmap = ((BitmapDrawable) drawable2).getBitmap();
                                        try {
                                            fArr = new float[3];
                                            gr2.j(bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() - 2), fArr);
                                            f11 = fArr[1];
                                        } catch (Exception e2) {
                                            z2 = true;
                                            mk4.g(e2, true);
                                        }
                                        if (f11 > 0.05f && f11 < 0.95f) {
                                            float f28 = fArr[i];
                                            if (f28 > 0.02f && f28 < 0.98f) {
                                                fArr[1] = 0.25f;
                                                fArr[i] = ord.I.o() ? 0.35f : 0.65f;
                                                paint2.setColor(gr2.a(fArr));
                                                z2 = true;
                                                lm1Var.m = z2;
                                            }
                                        }
                                        fArr[1] = f24;
                                        fArr[i] = ord.I.o() ? 0.38f : 0.7f;
                                        paint2.setColor(gr2.a(fArr));
                                        z2 = true;
                                        lm1Var.m = z2;
                                    } else if (!lm1Var.l) {
                                        try {
                                            int b = je0VarArr[z5 ? 1 : 0].b();
                                            je0 je0Var = je0VarArr[z5 ? 1 : 0];
                                            boolean z8 = je0Var.g;
                                            int i14 = je0Var.e;
                                            if (z8) {
                                                f10 = 0.95f;
                                                mrd i15 = ord.I.i(z5);
                                                i14 = ord.y(ord.I, i15 != null ? i15.c : 0, i14);
                                            } else {
                                                f10 = 0.95f;
                                            }
                                            int f29 = gr2.f(0.5f, b, i14);
                                            float[] fArr2 = new float[3];
                                            gr2.j(f29, fArr2);
                                            float f30 = fArr2[1];
                                            if (f30 <= 0.05f || f30 >= f10) {
                                                fArr2[i] = Utilities.i(fArr2[i] - f22, 0.6f, 0.3f);
                                            } else {
                                                fArr2[1] = Utilities.i(f30 - 0.06f, 0.4f, f24);
                                                fArr2[i] = Utilities.i(fArr2[i] - 0.08f, 0.5f, 0.2f);
                                            }
                                            paint2.setColor(gr2.a(fArr2));
                                            z = true;
                                        } catch (Exception e3) {
                                            z = true;
                                            mk4.g(e3, true);
                                        }
                                        lm1Var.l = z;
                                    }
                                }
                            }
                            RectF rectF7 = an.P;
                            canvas2.drawRoundRect(rectF7, an.M(f3), an.M(f3), paint2);
                            rectF7.inset((-an.M(1.0f)) / f4, (-an.M(1.0f)) / f4);
                            paint3.setStrokeWidth(an.M(1.0f));
                            canvas2.drawRoundRect(rectF7, an.M(f3), an.M(f3), paint3);
                        } else {
                            f8 = 32.0f;
                        }
                        canvas2.restore();
                        int i16 = this.m;
                        TextPaint textPaint = lm1Var.d;
                        canvas2.save();
                        float a2 = p71Var.a(0.075f);
                        float f31 = i16;
                        canvas2.scale(a2, a2, f31 / f4, an.M(99.0f) / f4);
                        StaticLayout staticLayout = lm1Var.f;
                        if (staticLayout == null || staticLayout.getWidth() != i16) {
                            CharSequence charSequence = lm1Var.e;
                            i2 = i;
                            lm1Var.f = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i16).setMaxLines(i2).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(0).setAlignment(Layout.Alignment.ALIGN_CENTER).build();
                        } else {
                            i2 = i;
                        }
                        if (lm1Var.f != null) {
                            canvas2.save();
                            canvas2.translate((i16 - lm1Var.f.getWidth()) / f4, an.M(66.33f));
                            i3 = 1;
                            if (imageReceiverArr.length <= 1) {
                                textPaint.setColor(ord.u0(ord.Pc, wf2Var2.pc));
                            } else {
                                textPaint.setColor(ord.u0(ord.s6, wf2Var2.pc));
                            }
                            textPaint.setAlpha((int) (textPaint.getAlpha() * f23));
                            lm1Var.f.draw(canvas2);
                            canvas2.restore();
                        } else {
                            i3 = 1;
                        }
                        if (eodVar2 != null) {
                            eodVar2.p = i16 - an.M(f8);
                            float j2 = (f31 - (eodVar2.j() + an.M(drawable != null ? 17.0f : f3))) / f4;
                            float M7 = an.M(54.0f) + an.M(4.165f);
                            if (drawable != null) {
                                drawable.setBounds((int) ((z7 ? eodVar2.j() + an.M(1.33f) : 0.0f) + j2 + an.M(3.0f)), (int) ayb.x(drawable.getIntrinsicHeight(), f4, 0.625f, M7), (int) ((drawable.getIntrinsicWidth() * 0.625f) + (z7 ? eodVar2.j() + an.M(1.33f) : 0.0f) + j2 + an.M(3.0f)), (int) w50.B(drawable.getIntrinsicHeight(), 2.0f, 0.625f, M7));
                                drawable.draw(canvas2);
                            }
                            eod eodVar3 = lm1Var.k;
                            float M8 = an.M(!z7 ? 12.66f : 4.0f) + j2;
                            Canvas canvas3 = canvas2;
                            f9 = f22;
                            i4 = i10;
                            i5 = i11;
                            eodVar3.c(M8, M7, f23, -1, canvas3);
                            canvas2 = canvas3;
                        } else {
                            f9 = f22;
                            i4 = i10;
                            i5 = i11;
                        }
                        canvas2.restore();
                        canvas2.restore();
                        max = i12 + 1;
                        floor = i4;
                        ceil = i5;
                        f22 = f9;
                        i = i2;
                        i6 = i3;
                        M4 = f25;
                        arrayList = arrayList3;
                        rectF3 = rectF6;
                        wf2Var = wf2Var3;
                        f12 = 0.0f;
                        z3 = false;
                        f4 = 2.0f;
                    }
                    f6 = f22;
                    f7 = 0.02f;
                } else {
                    f6 = 0.1f;
                    f7 = 0.02f;
                }
                float f32 = M4;
                int i17 = ceil;
                wf2 wf2Var4 = wf2Var;
                RectF rectF8 = rectF3;
                int i18 = floor;
                if (e > 0.0f) {
                    this.q.rewind();
                    for (int max2 = Math.max(0, i18); max2 < i17; max2++) {
                        Path path = this.q;
                        float f33 = (max2 * f32) + M3;
                        float f34 = this.m;
                        Path.Direction direction = Path.Direction.CW;
                        path.addCircle((f34 / 2.0f) + f33, (an.M(54.0f) / 2.0f) + an.M(10.0f), an.M(54.0f) / 2.0f, direction);
                        float f35 = f34 * 0.4f;
                        RectF rectF9 = an.P;
                        rectF9.set(xr1.x(f34, f35, 2.0f, f33), an.M(69.0f), kl4.x(f34, f35, 2.0f, f33), an.M(79.0f));
                        path.addRoundRect(rectF9, an.M(3.0f), an.M(3.0f), direction);
                        float f36 = f34 * 0.35f;
                        rectF9.set(xr1.x(f34, f36, 2.0f, f33), an.M(83.0f), kl4.x(f34, f36, 2.0f, f33), an.M(91.0f));
                        path.addRoundRect(rectF9, an.M(2.5f), an.M(2.5f), direction);
                    }
                    if (this.r == null) {
                        wn6 wn6Var = new wn6();
                        this.r = wn6Var;
                        wn6Var.m(this.q);
                        this.r.D = false;
                    }
                    int u02 = ord.u0(ord.A6, wf2Var4.pc);
                    this.r.h(ord.q1(0.05f, u02), ord.q1(0.15f, u02), ord.q1(f6, u02), ord.q1(0.3f, u02));
                    wn6 wn6Var2 = this.r;
                    wn6Var2.t = 1.5f;
                    wn6Var2.setAlpha((int) (e * 255.0f));
                    canvas2.save();
                    rectF = rectF8;
                    canvas2.translate(0.0f, rectF.bottom - an.M(99.0f));
                    this.r.draw(canvas2);
                    canvas2.restore();
                } else {
                    rectF = rectF8;
                }
                float a3 = this.x.a(f7);
                float M9 = rectF.right - an.M(f5);
                float M10 = rectF.top + an.M(f5);
                canvas2.save();
                canvas2.scale(a3, a3, M9, M10);
                float M11 = an.M(1.33f);
                Paint paint4 = this.y;
                paint4.setStrokeWidth(M11);
                canvas2.drawLine(M9 - an.M(4.0f), M10 - an.M(4.0f), M9 + an.M(4.0f), M10 + an.M(4.0f), paint4);
                canvas.drawLine(M9 - an.M(4.0f), M10 + an.M(4.0f), M9 + an.M(4.0f), M10 - an.M(4.0f), paint4);
                this.w.set(M9 - an.M(12.0f), M10 - an.M(12.0f), M9 + an.M(12.0f), M10 + an.M(12.0f));
                canvas.restore();
                canvas.restore();
            }
        }
    }

    public final boolean d() {
        return this.d.i1 && this.p.size() > 0;
    }

    public final void e(vh7 vh7Var) {
        ArrayList arrayList;
        int i;
        int i2;
        this.b = vh7Var.K1;
        this.d = vh7Var;
        this.c = vh7.E0(vh7Var.k);
        kq7.w1(this.b).O0(Long.valueOf(-this.c));
        this.e = -this.c;
        Typeface o = an.o();
        TextPaint textPaint = this.f;
        textPaint.setTypeface(o);
        textPaint.setTextSize(an.M(14.0f));
        int i3 = ord.Tc;
        wf2 wf2Var = this.a;
        textPaint.setColor(ord.u0(i3, wf2Var.pc));
        this.g = new StaticLayout(qo6.M0(2131752322, null), textPaint, this.d.p1(), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.h = r0.getWidth();
        this.i = 0.0f;
        for (int i4 = 0; i4 < this.g.getLineCount(); i4++) {
            this.h = Math.min(this.h, this.g.getLineLeft(i4));
            this.i = Math.max(this.i, this.g.getLineRight(i4));
        }
        this.j = this.g.getHeight();
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.y;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(ord.u0(ord.Q5, wf2Var.pc));
        wf2Var.y0 = an.M(14.66f) + this.j;
        int i5 = 0;
        while (true) {
            arrayList = this.p;
            if (i5 >= arrayList.size()) {
                break;
            }
            lm1 lm1Var = (lm1) arrayList.get(i5);
            int i6 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = lm1Var.c;
                if (i6 < imageReceiverArr.length) {
                    imageReceiverArr[i6].J();
                    i6++;
                }
            }
            i5++;
        }
        arrayList.clear();
        lp7 N0 = kq7.w1(this.b).N0(this.c);
        ArrayList arrayList2 = N0 != null ? new ArrayList(N0.b) : new ArrayList();
        int i7 = 0;
        while (i7 < arrayList2.size()) {
            TLObject tLObject = (TLObject) arrayList2.get(i7);
            if ((tLObject instanceof TLRPC.Chat) && !yg2.r0((TLRPC.Chat) tLObject)) {
                arrayList2.remove(i7);
                i7--;
            }
            i7++;
        }
        boolean z = arrayList2.isEmpty() || (!mfe.h(this.b).p() && arrayList2.size() == 1);
        this.s = z;
        if (!z) {
            int size = arrayList2.size();
            if (!mfe.h(this.b).p() && N0.c > 0) {
                size = Math.min(size - 1, kq7.w1(this.b).r4.h2.f());
            }
            int min = Math.min(size, 10);
            for (int i8 = 0; i8 < min; i8++) {
                arrayList.add(new lm1(wf2Var, (TLObject) arrayList2.get(i8)));
            }
            if (min < arrayList2.size()) {
                arrayList.add(new lm1(wf2Var, new TLObject[]{(min < 0 || min >= arrayList2.size()) ? null : (TLObject) arrayList2.get(min), (min < 0 || (i2 = min + 1) >= arrayList2.size()) ? null : (TLObject) arrayList2.get(i2), (min < 0 || (i = min + 2) >= arrayList2.size()) ? null : (TLObject) arrayList2.get(i)}, (arrayList2.size() + N0.c) - min));
            }
        }
        if (this.u == null) {
            eod eodVar = new eod(qo6.M0(this.c > 0 ? 2131744846 : 2131744844, null), 14.0f, an.o());
            eodVar.o = true;
            this.u = eodVar;
        }
        if (d()) {
            wf2Var.y0 = an.M(144.0f) + wf2Var.y0;
            this.k.setColor(ord.u0(ord.la, wf2Var.pc));
        }
        float size2 = ((arrayList.size() - 1) * an.M(9.0f)) + (arrayList.size() * this.m);
        this.o = size2;
        this.n = Utilities.i(this.n, size2, 0.0f);
    }
}
