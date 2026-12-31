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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jk1 {
    public boolean A;
    public float B;
    public VelocityTracker C;
    public final ez9 D;
    public ik1 E;
    public xi1 F;
    public final hc2 a;
    public int b;
    public long c;
    public z77 d;
    public long e;
    public StaticLayout g;
    public float h;
    public float i;
    public int j;
    public float n;
    public float o;
    public ge6 r;
    public final un t;
    public ore u;
    public final a61 x;
    public boolean z;
    public final TextPaint f = new TextPaint(1);
    public final Paint k = new Paint(1);
    private final Path l = new Path();
    public int m = pm.M(66.0f);
    public final ArrayList p = new ArrayList();
    private final Path q = new Path();
    public final RectF v = new RectF();
    public final RectF w = new RectF();
    public final Paint y = new Paint(1);
    public boolean s = true;

    public jk1(hc2 hc2Var) {
        this.a = hc2Var;
        this.D = new ez9(hc2Var.getContext(), null);
        this.x = new a61(hc2Var);
        this.t = new un(350L, hc2Var, t43.h);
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
        ik1 ik1Var;
        a61 a61Var;
        VelocityTracker velocityTracker;
        int i;
        VelocityTracker velocityTracker2;
        boolean z;
        VelocityTracker velocityTracker3;
        xi1 xi1Var;
        if (this.d != null) {
            int action = motionEvent.getAction();
            RectF rectF = this.v;
            float M = (rectF.left + pm.M(7.0f)) - this.n;
            int i2 = 0;
            while (true) {
                arrayList = this.p;
                if (i2 >= arrayList.size()) {
                    ik1Var = null;
                    break;
                }
                ik1Var = (ik1) arrayList.get(i2);
                if (motionEvent.getX() >= M && motionEvent.getX() <= this.m + M && motionEvent.getY() >= rectF.bottom - pm.M(99.0f) && motionEvent.getY() < rectF.bottom) {
                    break;
                }
                M += pm.M(9.0f) + this.m;
                i2++;
            }
            boolean contains = this.w.contains(motionEvent.getX(), motionEvent.getY());
            byte b = 3;
            ez9 ez9Var = this.D;
            a61 a61Var2 = this.x;
            hc2 hc2Var = this.a;
            if (action == 0) {
                ez9Var.a();
                if (!this.s) {
                    float x = motionEvent.getX();
                    this.B = x;
                    if (rectF.contains(x, motionEvent.getY())) {
                        z = true;
                        this.z = z;
                        if (z && hc2Var.getParent() != null) {
                            hc2Var.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        this.A = false;
                        velocityTracker3 = this.C;
                        if (velocityTracker3 != null) {
                            velocityTracker3.recycle();
                            this.C = null;
                        }
                        this.C = VelocityTracker.obtain();
                        if (ik1Var != null) {
                            ik1Var.n.c(true);
                        }
                        if (contains) {
                            a61Var2.c(true);
                        }
                        xi1Var = this.F;
                        if (xi1Var != null) {
                            pm.r(xi1Var);
                            this.F = null;
                        }
                        this.E = ik1Var;
                        if (ik1Var != null) {
                            xi1 xi1Var2 = new xi1(this, ik1Var, b);
                            this.F = xi1Var2;
                            pm.i3(xi1Var2, ViewConfiguration.getLongPressTimeout());
                        }
                        return this.z;
                    }
                }
                z = false;
                this.z = z;
                if (z) {
                    hc2Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.A = false;
                velocityTracker3 = this.C;
                if (velocityTracker3 != null) {
                }
                this.C = VelocityTracker.obtain();
                if (ik1Var != null) {
                }
                if (contains) {
                }
                xi1Var = this.F;
                if (xi1Var != null) {
                }
                this.E = ik1Var;
                if (ik1Var != null) {
                }
                return this.z;
            }
            if (action == 2) {
                VelocityTracker velocityTracker4 = this.C;
                if (velocityTracker4 != null) {
                    velocityTracker4.addMovement(motionEvent);
                }
                if ((this.z && Math.abs(motionEvent.getX() - this.B) >= pm.e) || this.A) {
                    xi1 xi1Var3 = this.F;
                    if (xi1Var3 != null) {
                        pm.r(xi1Var3);
                        this.F = null;
                    }
                    this.A = true;
                    this.n = Utilities.i(this.n + (this.B - motionEvent.getX()), this.o - (rectF.width() - pm.M(14.0f)), 0.0f);
                    hc2Var.B2();
                    this.B = motionEvent.getX();
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        ((ik1) arrayList.get(i3)).n.c(false);
                    }
                    return true;
                }
            } else if (action == 1 || action == 3) {
                xi1 xi1Var4 = this.F;
                if (xi1Var4 != null) {
                    pm.r(xi1Var4);
                    this.F = null;
                }
                VelocityTracker velocityTracker5 = this.C;
                if (velocityTracker5 != null) {
                    velocityTracker5.addMovement(motionEvent);
                }
                boolean z2 = this.A;
                this.A = false;
                if (action == 1) {
                    if (z2 || ik1Var == null || !ik1Var.n.i) {
                        if (!z2 || (velocityTracker2 = this.C) == null) {
                            a61Var = a61Var2;
                            if (a61Var.i && hc2Var.getDelegate() != null) {
                                hc2Var.getDelegate().P1(hc2Var);
                            }
                        } else {
                            velocityTracker2.computeCurrentVelocity(500);
                            a61Var = a61Var2;
                            ez9Var.c((int) this.n, 0, (int) (-this.C.getXVelocity()), 0, -2147483647, ConnectionsManager.DEFAULT_DATACENTER_ID, 0, 0);
                        }
                        a61Var.c(false);
                        this.z = false;
                        velocityTracker = this.C;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                            this.C = null;
                        }
                        for (i = 0; i < arrayList.size(); i++) {
                            ((ik1) arrayList.get(i)).n.c(false);
                        }
                        return z2;
                    }
                    if (!ik1Var.g) {
                        TLObject tLObject = ik1Var.o;
                        if (hc2Var.getDelegate() != null) {
                            hc2Var.getDelegate().I1(hc2Var, tLObject, false);
                        }
                    } else if (hc2Var.getDelegate() != null) {
                        hc2Var.getDelegate().i2();
                    }
                }
                a61Var = a61Var2;
                a61Var.c(false);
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
        ez9 ez9Var = this.D;
        if (ez9Var.b()) {
            float f = ez9Var.j;
            this.n = f;
            this.n = Utilities.i(f, this.o - (this.v.width() - pm.M(14.0f)), 0.0f);
            this.a.B2();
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
        hc2 hc2Var = this.a;
        nc2 nc2Var = hc2Var.Vb;
        if (this.d != null) {
            b();
            int i6 = 1;
            float f12 = 0.0f;
            if (this.g != null) {
                canvas.save();
                float width = (hc2Var.getWidth() - this.g.getWidth()) / 2.0f;
                RectF rectF2 = pm.P;
                rectF2.set((this.h + width) - pm.M(8.66f), pm.M(4.0f), this.i + width + pm.M(8.66f), pm.M(10.66f) + this.j);
                float M = pm.M(11.0f);
                hc2Var.T3();
                canvas.drawRoundRect(rectF2, M, M, hc2Var.g2(1.0f, hc2Var.p9 ? 2 : 1));
                canvas.translate(width, pm.M(7.33f));
                this.f.setColor(ave.u0(ave.Tc, hc2Var.Dc));
                this.g.draw(canvas);
                canvas.restore();
                f = pm.M(10.66f) + this.j + 0.0f;
            } else {
                f = 0.0f;
            }
            float i7 = Utilities.i(((nc2Var.O2 ? d() ? nc2Var.N1 : 1.0f - nc2Var.N1 : d() ? 1.0f : 0.0f) - 0.3f) / 0.7f, 1.0f, 0.0f);
            if (i7 > 0.0f) {
                int width2 = hc2Var.getWidth() - pm.M(18.0f);
                this.m = (int) (width2 > pm.M(441.0f) ? pm.M(66.0f) : Math.max((width2 / 4.5f) - pm.M(9.0f), pm.M(66.0f)));
                ArrayList arrayList2 = this.p;
                this.o = ((arrayList2.size() - 1) * pm.M(9.0f)) + (arrayList2.size() * r4);
                int min = (int) Math.min(width2, this.m * 6.5f);
                RectF rectF3 = this.v;
                rectF3.set((hc2Var.getWidth() - min) / 2.0f, pm.M(10.0f) + f, (hc2Var.getWidth() + min) / 2.0f, f + pm.M(138.0f));
                this.n = Utilities.i(this.n, this.o - (rectF3.width() - pm.M(14.0f)), 0.0f);
                if (Math.abs(i7 - (-1.0f)) < 0.001f) {
                    f4 = 2.0f;
                    f2 = 6.0f;
                    f3 = 8.0f;
                    i = 2;
                } else {
                    float M2 = pm.M(16.66f) * 2.0f;
                    float f13 = rectF3.bottom;
                    f2 = 6.0f;
                    this.l.rewind();
                    RectF rectF4 = pm.P;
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
                    this.l.lineTo(rectF3.centerX() + pm.M(8.0f), rectF3.top);
                    this.l.lineTo(rectF3.centerX(), rectF3.top - pm.M(6.0f));
                    this.l.lineTo(rectF3.centerX() - pm.M(8.0f), rectF3.top);
                    this.l.close();
                }
                canvas.save();
                float f21 = (i7 * 0.6f) + 0.4f;
                canvas.scale(f21, f21, rectF3.centerX(), rectF3.top - pm.M(f2));
                int u0 = ave.u0(ave.la, hc2Var.Dc);
                Paint paint = this.k;
                paint.setColor(u0);
                paint.setAlpha((int) (i7 * 255.0f));
                paint.setShadowLayer(pm.O(1.0f), 0.0f, pm.O(0.33f), en2.p(-16777216, (int) (27.0f * i7)));
                canvas.drawPath(this.l, paint);
                canvas.clipPath(this.l);
                ore oreVar = this.u;
                if (oreVar != null) {
                    f5 = 20.0f;
                    arrayList = arrayList2;
                    oreVar.c(rectF3.left + pm.M(17.0f), rectF3.top + pm.M(20.0f), i7, ave.u0(ave.A6, hc2Var.Dc), canvas);
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    f5 = 20.0f;
                    arrayList = arrayList2;
                }
                float e = this.t.e(this.s);
                float M3 = (rectF3.left + pm.M(7.0f)) - this.n;
                float M4 = pm.M(9.0f) + this.m;
                int floor = (int) Math.floor(((rectF3.left - min) - M3) / M4);
                int ceil = (int) Math.ceil((rectF3.right - M3) / M4);
                boolean z3 = false;
                if (e < 1.0f) {
                    int max = Math.max(0, floor);
                    float f22 = 0.1f;
                    while (max < Math.min(ceil + 1, arrayList.size())) {
                        ik1 ik1Var = (ik1) arrayList.get(max);
                        canvas2.save();
                        canvas2.translate((max * M4) + M3, rectF3.bottom - pm.M(99.0f));
                        int i8 = this.m;
                        float f23 = (1.0f - e) * i7;
                        nd0[] nd0VarArr = ik1Var.b;
                        float f24 = f12;
                        boolean z4 = ik1Var.g;
                        boolean z5 = z3;
                        Drawable drawable = ik1Var.h;
                        int i9 = i6;
                        ImageReceiver[] imageReceiverArr = ik1Var.c;
                        float f25 = M4;
                        hc2 hc2Var2 = ik1Var.a;
                        int i10 = floor;
                        a61 a61Var = ik1Var.n;
                        int i11 = ceil;
                        ore oreVar2 = ik1Var.k;
                        int i12 = max;
                        Paint paint2 = ik1Var.j;
                        canvas2.save();
                        ArrayList arrayList3 = arrayList;
                        float a = a61Var.a(0.075f);
                        float f26 = i8;
                        float f27 = f26 / f4;
                        canvas2.scale(a, a, f27, pm.M(99.0f) / f4);
                        Paint paint3 = ik1Var.i;
                        paint3.setStrokeWidth(pm.M(2.66f));
                        paint3.setColor(ave.u0(ave.la, hc2Var2.Dc));
                        int length = imageReceiverArr.length - 1;
                        while (length >= 0) {
                            int i13 = length;
                            float length2 = (f27 - (((imageReceiverArr.length - 1) * pm.M(7.0f)) / f4)) + (pm.M(7.0f) * i13);
                            float M5 = (pm.M(54.0f) / f4) + pm.M(10.0f);
                            boolean z6 = z4;
                            RectF rectF5 = rectF3;
                            if (imageReceiverArr.length > i9) {
                                canvas2.drawCircle(length2, M5, pm.M(54.0f) / f4, paint3);
                            }
                            imageReceiverArr[i13].g0(length2 - (pm.M(54.0f) / f4), M5 - (pm.M(54.0f) / f4), pm.M(54.0f), pm.M(54.0f));
                            imageReceiverArr[i13].setAlpha(f23);
                            imageReceiverArr[i13].g(canvas2);
                            length = i13 - 1;
                            z4 = z6;
                            rectF3 = rectF5;
                            hc2Var = hc2Var;
                            i9 = 1;
                        }
                        hc2 hc2Var3 = hc2Var;
                        RectF rectF6 = rectF3;
                        boolean z7 = z4;
                        if (oreVar2 != null) {
                            oreVar2.p = i8 - pm.M(32.0f);
                            float j = oreVar2.j() + pm.M(drawable != null ? 17.0f : f3);
                            float M6 = pm.M(1.0f) + pm.M(54.0f) + pm.M(10.0f);
                            f8 = 32.0f;
                            pm.P.set((f26 - j) / f4, M6 - pm.M(14.33f), (f26 + j) / f4, M6);
                            if (!ik1Var.m) {
                                if (z7) {
                                    paint2.setColor(ave.s(ave.u0(ave.la, hc2Var2.Dc), ave.q1(0.85f, ave.u0(ave.s6, hc2Var2.Dc))));
                                    ik1Var.m = true;
                                } else {
                                    Drawable drawable2 = imageReceiverArr[z5 ? 1 : 0].q0;
                                    if (drawable2 instanceof BitmapDrawable) {
                                        Bitmap bitmap = ((BitmapDrawable) drawable2).getBitmap();
                                        try {
                                            fArr = new float[3];
                                            en2.j(bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() - 2), fArr);
                                            f11 = fArr[1];
                                        } catch (Exception e2) {
                                            z2 = true;
                                            qe4.g(e2, true);
                                        }
                                        if (f11 > 0.05f && f11 < 0.95f) {
                                            float f28 = fArr[i];
                                            if (f28 > 0.02f && f28 < 0.98f) {
                                                fArr[1] = 0.25f;
                                                fArr[i] = ave.I.o() ? 0.35f : 0.65f;
                                                paint2.setColor(en2.a(fArr));
                                                z2 = true;
                                                ik1Var.m = z2;
                                            }
                                        }
                                        fArr[1] = f24;
                                        fArr[i] = ave.I.o() ? 0.38f : 0.7f;
                                        paint2.setColor(en2.a(fArr));
                                        z2 = true;
                                        ik1Var.m = z2;
                                    } else if (!ik1Var.l) {
                                        try {
                                            int b = nd0VarArr[z5 ? 1 : 0].b();
                                            nd0 nd0Var = nd0VarArr[z5 ? 1 : 0];
                                            boolean z8 = nd0Var.g;
                                            int i14 = nd0Var.e;
                                            if (z8) {
                                                f10 = 0.95f;
                                                yue i15 = ave.I.i(z5);
                                                i14 = ave.y(ave.I, i15 != null ? i15.c : 0, i14);
                                            } else {
                                                f10 = 0.95f;
                                            }
                                            int f29 = en2.f(0.5f, b, i14);
                                            float[] fArr2 = new float[3];
                                            en2.j(f29, fArr2);
                                            float f30 = fArr2[1];
                                            if (f30 <= 0.05f || f30 >= f10) {
                                                fArr2[i] = Utilities.i(fArr2[i] - f22, 0.6f, 0.3f);
                                            } else {
                                                fArr2[1] = Utilities.i(f30 - 0.06f, 0.4f, f24);
                                                fArr2[i] = Utilities.i(fArr2[i] - 0.08f, 0.5f, 0.2f);
                                            }
                                            paint2.setColor(en2.a(fArr2));
                                            z = true;
                                        } catch (Exception e3) {
                                            z = true;
                                            qe4.g(e3, true);
                                        }
                                        ik1Var.l = z;
                                    }
                                }
                            }
                            RectF rectF7 = pm.P;
                            canvas2.drawRoundRect(rectF7, pm.M(f3), pm.M(f3), paint2);
                            rectF7.inset((-pm.M(1.0f)) / f4, (-pm.M(1.0f)) / f4);
                            paint3.setStrokeWidth(pm.M(1.0f));
                            canvas2.drawRoundRect(rectF7, pm.M(f3), pm.M(f3), paint3);
                        } else {
                            f8 = 32.0f;
                        }
                        canvas2.restore();
                        int i16 = this.m;
                        TextPaint textPaint = ik1Var.d;
                        canvas2.save();
                        float a2 = a61Var.a(0.075f);
                        float f31 = i16;
                        canvas2.scale(a2, a2, f31 / f4, pm.M(99.0f) / f4);
                        StaticLayout staticLayout = ik1Var.f;
                        if (staticLayout == null || staticLayout.getWidth() != i16) {
                            CharSequence charSequence = ik1Var.e;
                            i2 = i;
                            ik1Var.f = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i16).setMaxLines(i2).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(0).setAlignment(Layout.Alignment.ALIGN_CENTER).build();
                        } else {
                            i2 = i;
                        }
                        if (ik1Var.f != null) {
                            canvas2.save();
                            canvas2.translate((i16 - ik1Var.f.getWidth()) / f4, pm.M(66.33f));
                            i3 = 1;
                            if (imageReceiverArr.length <= 1) {
                                textPaint.setColor(ave.u0(ave.Pc, hc2Var2.Dc));
                            } else {
                                textPaint.setColor(ave.u0(ave.s6, hc2Var2.Dc));
                            }
                            textPaint.setAlpha((int) (textPaint.getAlpha() * f23));
                            ik1Var.f.draw(canvas2);
                            canvas2.restore();
                        } else {
                            i3 = 1;
                        }
                        if (oreVar2 != null) {
                            oreVar2.p = i16 - pm.M(f8);
                            float j2 = (f31 - (oreVar2.j() + pm.M(drawable != null ? 17.0f : f3))) / f4;
                            float M7 = pm.M(54.0f) + pm.M(4.165f);
                            if (drawable != null) {
                                drawable.setBounds((int) ((z7 ? oreVar2.j() + pm.M(1.33f) : 0.0f) + j2 + pm.M(3.0f)), (int) loa.x(drawable.getIntrinsicHeight(), f4, 0.625f, M7), (int) ((drawable.getIntrinsicWidth() * 0.625f) + (z7 ? oreVar2.j() + pm.M(1.33f) : 0.0f) + j2 + pm.M(3.0f)), (int) c50.B(drawable.getIntrinsicHeight(), 2.0f, 0.625f, M7));
                                drawable.draw(canvas2);
                            }
                            ore oreVar3 = ik1Var.k;
                            float M8 = pm.M(!z7 ? 12.66f : 4.0f) + j2;
                            Canvas canvas3 = canvas2;
                            f9 = f22;
                            i4 = i10;
                            i5 = i11;
                            oreVar3.c(M8, M7, f23, -1, canvas3);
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
                        hc2Var = hc2Var3;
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
                hc2 hc2Var4 = hc2Var;
                RectF rectF8 = rectF3;
                int i18 = floor;
                if (e > 0.0f) {
                    this.q.rewind();
                    for (int max2 = Math.max(0, i18); max2 < i17; max2++) {
                        Path path = this.q;
                        float f33 = (max2 * f32) + M3;
                        float f34 = this.m;
                        Path.Direction direction = Path.Direction.CW;
                        path.addCircle((f34 / 2.0f) + f33, (pm.M(54.0f) / 2.0f) + pm.M(10.0f), pm.M(54.0f) / 2.0f, direction);
                        float f35 = f34 * 0.4f;
                        RectF rectF9 = pm.P;
                        rectF9.set(vp1.x(f34, f35, 2.0f, f33), pm.M(69.0f), of4.y(f34, f35, 2.0f, f33), pm.M(79.0f));
                        path.addRoundRect(rectF9, pm.M(3.0f), pm.M(3.0f), direction);
                        float f36 = f34 * 0.35f;
                        rectF9.set(vp1.x(f34, f36, 2.0f, f33), pm.M(83.0f), of4.y(f34, f36, 2.0f, f33), pm.M(91.0f));
                        path.addRoundRect(rectF9, pm.M(2.5f), pm.M(2.5f), direction);
                    }
                    if (this.r == null) {
                        ge6 ge6Var = new ge6();
                        this.r = ge6Var;
                        ge6Var.l(this.q);
                        this.r.D = false;
                    }
                    int u02 = ave.u0(ave.A6, hc2Var4.Dc);
                    this.r.g(ave.q1(0.05f, u02), ave.q1(0.15f, u02), ave.q1(f6, u02), ave.q1(0.3f, u02));
                    ge6 ge6Var2 = this.r;
                    ge6Var2.t = 1.5f;
                    ge6Var2.setAlpha((int) (e * 255.0f));
                    canvas2.save();
                    rectF = rectF8;
                    canvas2.translate(0.0f, rectF.bottom - pm.M(99.0f));
                    this.r.draw(canvas2);
                    canvas2.restore();
                } else {
                    rectF = rectF8;
                }
                float a3 = this.x.a(f7);
                float M9 = rectF.right - pm.M(f5);
                float M10 = rectF.top + pm.M(f5);
                canvas2.save();
                canvas2.scale(a3, a3, M9, M10);
                float M11 = pm.M(1.33f);
                Paint paint4 = this.y;
                paint4.setStrokeWidth(M11);
                canvas2.drawLine(M9 - pm.M(4.0f), M10 - pm.M(4.0f), M9 + pm.M(4.0f), M10 + pm.M(4.0f), paint4);
                canvas.drawLine(M9 - pm.M(4.0f), M10 + pm.M(4.0f), M9 + pm.M(4.0f), M10 - pm.M(4.0f), paint4);
                this.w.set(M9 - pm.M(12.0f), M10 - pm.M(12.0f), M9 + pm.M(12.0f), M10 + pm.M(12.0f));
                canvas.restore();
                canvas.restore();
            }
        }
    }

    public final boolean d() {
        return this.d.i1 && this.p.size() > 0;
    }

    public final void e(z77 z77Var) {
        ArrayList arrayList;
        int i;
        int i2;
        this.b = z77Var.K1;
        this.d = z77Var;
        this.c = z77.E0(z77Var.k);
        gg7.w1(this.b).O0(Long.valueOf(-this.c));
        this.e = -this.c;
        Typeface o = pm.o();
        TextPaint textPaint = this.f;
        textPaint.setTypeface(o);
        textPaint.setTextSize(pm.M(14.0f));
        int i3 = ave.Tc;
        hc2 hc2Var = this.a;
        textPaint.setColor(ave.u0(i3, hc2Var.Dc));
        this.g = new StaticLayout(rf6.M0(2131752322, null), textPaint, this.d.q1(), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
        paint.setColor(ave.u0(ave.Q5, hc2Var.Dc));
        hc2Var.y0 = pm.M(14.66f) + this.j;
        int i5 = 0;
        while (true) {
            arrayList = this.p;
            if (i5 >= arrayList.size()) {
                break;
            }
            ik1 ik1Var = (ik1) arrayList.get(i5);
            int i6 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = ik1Var.c;
                if (i6 < imageReceiverArr.length) {
                    imageReceiverArr[i6].J();
                    i6++;
                }
            }
            i5++;
        }
        arrayList.clear();
        hf7 N0 = gg7.w1(this.b).N0(this.c);
        ArrayList arrayList2 = N0 != null ? new ArrayList(N0.b) : new ArrayList();
        int i7 = 0;
        while (i7 < arrayList2.size()) {
            TLObject tLObject = (TLObject) arrayList2.get(i7);
            if ((tLObject instanceof iqb) && !gd2.r0((iqb) tLObject)) {
                arrayList2.remove(i7);
                i7--;
            }
            i7++;
        }
        boolean z = arrayList2.isEmpty() || (!zhf.h(this.b).p() && arrayList2.size() == 1);
        this.s = z;
        if (!z) {
            int size = arrayList2.size();
            if (!zhf.h(this.b).p() && N0.c > 0) {
                size = Math.min(size - 1, gg7.w1(this.b).r4.i2.f());
            }
            int min = Math.min(size, 10);
            for (int i8 = 0; i8 < min; i8++) {
                arrayList.add(new ik1(hc2Var, (TLObject) arrayList2.get(i8)));
            }
            if (min < arrayList2.size()) {
                arrayList.add(new ik1(hc2Var, new TLObject[]{(min < 0 || min >= arrayList2.size()) ? null : (TLObject) arrayList2.get(min), (min < 0 || (i2 = min + 1) >= arrayList2.size()) ? null : (TLObject) arrayList2.get(i2), (min < 0 || (i = min + 2) >= arrayList2.size()) ? null : (TLObject) arrayList2.get(i)}, (arrayList2.size() + N0.c) - min));
            }
        }
        if (this.u == null) {
            ore oreVar = new ore(rf6.M0(this.c > 0 ? 2131744811 : 2131744809, null), 14.0f, pm.o());
            oreVar.o = true;
            this.u = oreVar;
        }
        if (d()) {
            hc2Var.y0 = pm.M(144.0f) + hc2Var.y0;
            this.k.setColor(ave.u0(ave.la, hc2Var.Dc));
        }
        float size2 = ((arrayList.size() - 1) * pm.M(9.0f)) + (arrayList.size() * this.m);
        this.o = size2;
        this.n = Utilities.i(this.n, size2, 0.0f);
    }
}
