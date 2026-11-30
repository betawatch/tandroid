// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class oj1 {
    public boolean A;
    public float B;
    public VelocityTracker C;
    public final uy9 D;
    public nj1 E;
    public lj1 F;
    public final fc2 a;
    public int b;
    public long c;
    public a77 d;
    public long e;
    public StaticLayout g;
    public float h;
    public float i;
    public int j;
    public float n;
    public float o;
    public dd6 r;
    public final mm t;
    public mob u;
    public final w41 x;
    public boolean z;
    public final TextPaint f = new TextPaint(1);
    public final Paint k = new Paint(1);
    private final Path l = new Path();
    public int m = hl.M(66.0f);
    public final ArrayList p = new ArrayList();
    private final Path q = new Path();
    public final RectF v = new RectF();
    public final RectF w = new RectF();
    public final Paint y = new Paint(1);
    public boolean s = true;

    public oj1(fc2 fc2Var) {
        this.a = fc2Var;
        this.D = new uy9(fc2Var.getContext(), null);
        this.x = new w41(fc2Var);
        this.t = new mm(350L, fc2Var, v43.h);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(MotionEvent motionEvent) {
        ArrayList arrayList;
        nj1 nj1Var;
        VelocityTracker velocityTracker;
        boolean z;
        VelocityTracker velocityTracker2;
        lj1 lj1Var;
        byte b = 0;
        if (this.d != null) {
            int action = motionEvent.getAction();
            RectF rectF = this.v;
            float M = (rectF.left + hl.M(7.0f)) - this.n;
            int i = 0;
            while (true) {
                arrayList = this.p;
                if (i >= arrayList.size()) {
                    nj1Var = null;
                    break;
                }
                nj1Var = (nj1) arrayList.get(i);
                if (motionEvent.getX() >= M && motionEvent.getX() <= this.m + M && motionEvent.getY() >= rectF.bottom - hl.M(99.0f) && motionEvent.getY() < rectF.bottom) {
                    break;
                }
                M += hl.M(9.0f) + this.m;
                i++;
            }
            boolean contains = this.w.contains(motionEvent.getX(), motionEvent.getY());
            uy9 uy9Var = this.D;
            w41 w41Var = this.x;
            fc2 fc2Var = this.a;
            if (action == 0) {
                uy9Var.a();
                if (!this.s) {
                    float x = motionEvent.getX();
                    this.B = x;
                    if (rectF.contains(x, motionEvent.getY())) {
                        z = true;
                        this.z = z;
                        if (z && fc2Var.getParent() != null) {
                            fc2Var.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        this.A = false;
                        velocityTracker2 = this.C;
                        if (velocityTracker2 != null) {
                            velocityTracker2.recycle();
                            this.C = null;
                        }
                        this.C = VelocityTracker.obtain();
                        if (nj1Var != null) {
                            nj1Var.n.c(true);
                        }
                        if (contains) {
                            w41Var.c(true);
                        }
                        lj1Var = this.F;
                        if (lj1Var != null) {
                            hl.r(lj1Var);
                            this.F = null;
                        }
                        this.E = nj1Var;
                        if (nj1Var != null) {
                            lj1 lj1Var2 = new lj1(this, nj1Var, b);
                            this.F = lj1Var2;
                            hl.e3(lj1Var2, ViewConfiguration.getLongPressTimeout());
                        }
                        return this.z;
                    }
                }
                z = false;
                this.z = z;
                if (z) {
                    fc2Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.A = false;
                velocityTracker2 = this.C;
                if (velocityTracker2 != null) {
                }
                this.C = VelocityTracker.obtain();
                if (nj1Var != null) {
                }
                if (contains) {
                }
                lj1Var = this.F;
                if (lj1Var != null) {
                }
                this.E = nj1Var;
                if (nj1Var != null) {
                }
                return this.z;
            }
            if (action == 2) {
                VelocityTracker velocityTracker3 = this.C;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                }
                if ((this.z && Math.abs(motionEvent.getX() - this.B) >= hl.e) || this.A) {
                    lj1 lj1Var3 = this.F;
                    if (lj1Var3 != null) {
                        hl.r(lj1Var3);
                        this.F = null;
                    }
                    this.A = true;
                    this.n = Utilities.i(this.n + (this.B - motionEvent.getX()), this.o - (rectF.width() - hl.M(14.0f)), 0.0f);
                    fc2Var.r2();
                    this.B = motionEvent.getX();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        ((nj1) arrayList.get(i2)).n.c(false);
                    }
                    return true;
                }
            } else if (action == 1 || action == 3) {
                lj1 lj1Var4 = this.F;
                if (lj1Var4 != null) {
                    hl.r(lj1Var4);
                    this.F = null;
                }
                VelocityTracker velocityTracker4 = this.C;
                if (velocityTracker4 != null) {
                    velocityTracker4.addMovement(motionEvent);
                }
                boolean z2 = this.A;
                this.A = false;
                if (action == 1) {
                    if (z2 || nj1Var == null || !nj1Var.n.i) {
                        if (z2 && (velocityTracker = this.C) != null) {
                            velocityTracker.computeCurrentVelocity(500);
                            uy9Var.c((int) this.n, 0, (int) (-this.C.getXVelocity()), 0, -2147483647, ConnectionsManager.DEFAULT_DATACENTER_ID, 0, 0);
                        } else if (w41Var.i && fc2Var.getDelegate() != null) {
                            fc2Var.getDelegate().N1(fc2Var);
                        }
                    } else if (!nj1Var.g) {
                        TLObject tLObject = nj1Var.o;
                        if (fc2Var.getDelegate() != null) {
                            fc2Var.getDelegate().F1(fc2Var, tLObject, false);
                        }
                    } else if (fc2Var.getDelegate() != null) {
                        fc2Var.getDelegate().k2();
                    }
                }
                w41Var.c(false);
                this.z = false;
                VelocityTracker velocityTracker5 = this.C;
                if (velocityTracker5 != null) {
                    velocityTracker5.recycle();
                    this.C = null;
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((nj1) arrayList.get(i3)).n.c(false);
                }
                return z2;
            }
        }
        return false;
    }

    public final void b() {
        uy9 uy9Var = this.D;
        if (uy9Var.b()) {
            float f = uy9Var.j;
            this.n = f;
            this.n = Utilities.i(f, this.o - (this.v.width() - hl.M(14.0f)), 0.0f);
            this.a.r2();
        }
    }

    public final void c(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        Canvas canvas2;
        float f6;
        ArrayList arrayList;
        float f7;
        float f8;
        RectF rectF;
        float f9;
        int i;
        int i2;
        float f10;
        int i3;
        int i4;
        boolean z;
        float f11;
        boolean z2;
        float[] fArr;
        float f12;
        fc2 fc2Var = this.a;
        mc2 mc2Var = fc2Var.vb;
        if (this.d != null) {
            b();
            float f13 = 0.0f;
            if (this.g != null) {
                canvas.save();
                float width = (fc2Var.getWidth() - this.g.getWidth()) / 2.0f;
                RectF rectF2 = hl.P;
                rectF2.set((this.h + width) - hl.M(8.66f), hl.M(4.0f), this.i + width + hl.M(8.66f), hl.M(10.66f) + this.j);
                fc2Var.w1(canvas, rectF2, hl.M(11.0f));
                canvas.translate(width, hl.M(7.33f));
                this.f.setColor(xrb.v0(xrb.Zc, fc2Var.dc));
                this.g.draw(canvas);
                canvas.restore();
                f = hl.M(10.66f) + this.j + 0.0f;
            } else {
                f = 0.0f;
            }
            float i5 = Utilities.i(((mc2Var.M2 ? d() ? mc2Var.L1 : 1.0f - mc2Var.L1 : d() ? 1.0f : 0.0f) - 0.3f) / 0.7f, 1.0f, 0.0f);
            if (i5 > 0.0f) {
                int width2 = fc2Var.getWidth() - hl.M(18.0f);
                this.m = (int) (width2 > hl.M(441.0f) ? hl.M(66.0f) : Math.max((width2 / 4.5f) - hl.M(9.0f), hl.M(66.0f)));
                ArrayList arrayList2 = this.p;
                int i6 = 1;
                this.o = ((arrayList2.size() - 1) * hl.M(9.0f)) + (arrayList2.size() * r4);
                int min = (int) Math.min(width2, this.m * 6.5f);
                RectF rectF3 = this.v;
                rectF3.set((fc2Var.getWidth() - min) / 2.0f, hl.M(10.0f) + f, (fc2Var.getWidth() + min) / 2.0f, f + hl.M(138.0f));
                this.n = Utilities.i(this.n, this.o - (rectF3.width() - hl.M(14.0f)), 0.0f);
                if (Math.abs(i5 - (-1.0f)) < 0.001f) {
                    f5 = 2.0f;
                    f4 = 9.0f;
                    f2 = 6.0f;
                    f3 = 8.0f;
                } else {
                    float M = hl.M(16.66f) * 2.0f;
                    float f14 = rectF3.bottom;
                    f2 = 6.0f;
                    this.l.rewind();
                    RectF rectF4 = hl.P;
                    f3 = 8.0f;
                    float f15 = rectF3.left;
                    f4 = 9.0f;
                    float f16 = rectF3.top;
                    f5 = 2.0f;
                    rectF4.set(f15, f16, f15 + M, f16 + M);
                    this.l.arcTo(rectF4, -90.0f, -90.0f);
                    float f17 = rectF3.left;
                    float f18 = f14 - M;
                    rectF4.set(f17, f18, f17 + M, f14);
                    this.l.arcTo(rectF4, -180.0f, -90.0f);
                    float f19 = rectF3.right;
                    rectF4.set(f19 - M, f18, f19, f14);
                    this.l.arcTo(rectF4, -270.0f, -90.0f);
                    float f20 = rectF3.right;
                    float f21 = rectF3.top;
                    rectF4.set(f20 - M, f21, f20, M + f21);
                    this.l.arcTo(rectF4, 0.0f, -90.0f);
                    this.l.lineTo(rectF3.centerX() + hl.M(8.0f), rectF3.top);
                    this.l.lineTo(rectF3.centerX(), rectF3.top - hl.M(6.0f));
                    this.l.lineTo(rectF3.centerX() - hl.M(8.0f), rectF3.top);
                    this.l.close();
                }
                canvas.save();
                float f22 = (i5 * 0.6f) + 0.4f;
                canvas.scale(f22, f22, rectF3.centerX(), rectF3.top - hl.M(f2));
                int v0 = xrb.v0(xrb.ra, fc2Var.dc);
                Paint paint = this.k;
                paint.setColor(v0);
                paint.setAlpha((int) (i5 * 255.0f));
                paint.setShadowLayer(hl.O(1.0f), 0.0f, hl.O(0.33f), fn2.o(-16777216, (int) (27.0f * i5)));
                canvas.drawPath(this.l, paint);
                canvas.clipPath(this.l);
                mob mobVar = this.u;
                if (mobVar != null) {
                    f6 = 20.0f;
                    arrayList = arrayList2;
                    mobVar.c(rectF3.left + hl.M(17.0f), rectF3.top + hl.M(20.0f), i5, xrb.v0(xrb.G6, fc2Var.dc), canvas);
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    f6 = 20.0f;
                    arrayList = arrayList2;
                }
                float d = this.t.d(this.s);
                float M2 = (rectF3.left + hl.M(7.0f)) - this.n;
                float M3 = hl.M(f4) + this.m;
                int floor = (int) Math.floor(((rectF3.left - min) - M2) / M3);
                int ceil = (int) Math.ceil((rectF3.right - M2) / M3);
                boolean z3 = false;
                if (d < 1.0f) {
                    int max = Math.max(0, floor);
                    float f23 = 0.1f;
                    while (max < Math.min(ceil + 1, arrayList.size())) {
                        nj1 nj1Var = (nj1) arrayList.get(max);
                        canvas2.save();
                        float f24 = f13;
                        canvas2.translate((max * M3) + M2, rectF3.bottom - hl.M(99.0f));
                        int i7 = this.m;
                        float f25 = (1.0f - d) * i5;
                        rb0[] rb0VarArr = nj1Var.b;
                        boolean z4 = nj1Var.g;
                        boolean z5 = z3;
                        Drawable drawable = nj1Var.h;
                        int i8 = i6;
                        ImageReceiver[] imageReceiverArr = nj1Var.c;
                        float f26 = M3;
                        fc2 fc2Var2 = nj1Var.a;
                        int i9 = floor;
                        w41 w41Var = nj1Var.n;
                        int i10 = ceil;
                        mob mobVar2 = nj1Var.k;
                        int i11 = max;
                        Paint paint2 = nj1Var.j;
                        canvas2.save();
                        float a = w41Var.a(0.075f);
                        float f27 = i7;
                        float f28 = f27 / f5;
                        canvas2.scale(a, a, f28, hl.M(99.0f) / f5);
                        Paint paint3 = nj1Var.i;
                        paint3.setStrokeWidth(hl.M(2.66f));
                        paint3.setColor(xrb.v0(xrb.ra, fc2Var2.dc));
                        int length = imageReceiverArr.length - 1;
                        while (length >= 0) {
                            int i12 = length;
                            float length2 = (f28 - (((imageReceiverArr.length - 1) * hl.M(7.0f)) / f5)) + (hl.M(7.0f) * i12);
                            float M4 = (hl.M(54.0f) / f5) + hl.M(10.0f);
                            ArrayList arrayList3 = arrayList;
                            RectF rectF5 = rectF3;
                            if (imageReceiverArr.length > i8) {
                                canvas2.drawCircle(length2, M4, hl.M(54.0f) / f5, paint3);
                            }
                            imageReceiverArr[i12].i0(length2 - (hl.M(54.0f) / f5), M4 - (hl.M(54.0f) / f5), hl.M(54.0f), hl.M(54.0f));
                            imageReceiverArr[i12].setAlpha(f25);
                            imageReceiverArr[i12].h(canvas2, null);
                            length = i12 - 1;
                            arrayList = arrayList3;
                            rectF3 = rectF5;
                            fc2Var = fc2Var;
                            i8 = 1;
                        }
                        fc2 fc2Var3 = fc2Var;
                        ArrayList arrayList4 = arrayList;
                        RectF rectF6 = rectF3;
                        if (mobVar2 != null) {
                            mobVar2.p = i7 - hl.M(32.0f);
                            float j = mobVar2.j() + hl.M(drawable != null ? 17.0f : f3);
                            float M5 = hl.M(1.0f) + hl.M(54.0f) + hl.M(10.0f);
                            f9 = 32.0f;
                            i = 2;
                            hl.P.set((f27 - j) / f5, M5 - hl.M(14.33f), (f27 + j) / f5, M5);
                            if (!nj1Var.m) {
                                if (z4) {
                                    paint2.setColor(xrb.v(xrb.v0(xrb.ra, fc2Var2.dc), xrb.p1(0.85f, xrb.v0(xrb.y6, fc2Var2.dc))));
                                    nj1Var.m = true;
                                } else {
                                    Drawable drawable2 = imageReceiverArr[z5 ? 1 : 0].n0;
                                    if (drawable2 instanceof BitmapDrawable) {
                                        Bitmap bitmap = ((BitmapDrawable) drawable2).getBitmap();
                                        try {
                                            int pixel = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() - 2);
                                            fArr = new float[3];
                                            fn2.c(Color.red(pixel), Color.green(pixel), Color.blue(pixel), fArr);
                                            f12 = fArr[1];
                                        } catch (Exception e) {
                                            z2 = true;
                                            ed4.g(e, true);
                                        }
                                        if (f12 > 0.05f && f12 < 0.95f) {
                                            float f29 = fArr[2];
                                            if (f29 > 0.02f && f29 < 0.98f) {
                                                fArr[1] = 0.25f;
                                                fArr[2] = xrb.I.o() ? 0.35f : 0.65f;
                                                paint2.setColor(fn2.a(fArr));
                                                z2 = true;
                                                nj1Var.m = z2;
                                            }
                                        }
                                        fArr[1] = f24;
                                        fArr[2] = xrb.I.o() ? 0.38f : 0.7f;
                                        paint2.setColor(fn2.a(fArr));
                                        z2 = true;
                                        nj1Var.m = z2;
                                    } else if (!nj1Var.l) {
                                        try {
                                            int b = rb0VarArr[z5 ? 1 : 0].b();
                                            rb0 rb0Var = rb0VarArr[z5 ? 1 : 0];
                                            boolean z6 = rb0Var.g;
                                            int i13 = rb0Var.e;
                                            if (z6) {
                                                f11 = 0.95f;
                                                vrb i14 = xrb.I.i(z5);
                                                i13 = xrb.B(xrb.I, i14 != null ? i14.c : 0, i13);
                                            } else {
                                                f11 = 0.95f;
                                            }
                                            int f30 = fn2.f(0.5f, b, i13);
                                            float[] fArr2 = new float[3];
                                            fn2.c(Color.red(f30), Color.green(f30), Color.blue(f30), fArr2);
                                            float f31 = fArr2[1];
                                            if (f31 <= 0.05f || f31 >= f11) {
                                                fArr2[2] = Utilities.i(fArr2[2] - f23, 0.6f, 0.3f);
                                            } else {
                                                fArr2[1] = Utilities.i(f31 - 0.06f, 0.4f, f24);
                                                fArr2[2] = Utilities.i(fArr2[2] - 0.08f, 0.5f, 0.2f);
                                            }
                                            paint2.setColor(fn2.a(fArr2));
                                            z = true;
                                        } catch (Exception e2) {
                                            z = true;
                                            ed4.g(e2, true);
                                        }
                                        nj1Var.l = z;
                                    }
                                }
                            }
                            RectF rectF7 = hl.P;
                            canvas2.drawRoundRect(rectF7, hl.M(f3), hl.M(f3), paint2);
                            rectF7.inset((-hl.M(1.0f)) / f5, (-hl.M(1.0f)) / f5);
                            paint3.setStrokeWidth(hl.M(1.0f));
                            canvas2.drawRoundRect(rectF7, hl.M(f3), hl.M(f3), paint3);
                        } else {
                            f9 = 32.0f;
                            i = 2;
                        }
                        canvas2.restore();
                        int i15 = this.m;
                        TextPaint textPaint = nj1Var.d;
                        canvas2.save();
                        float a2 = w41Var.a(0.075f);
                        float f32 = i15;
                        canvas2.scale(a2, a2, f32 / f5, hl.M(99.0f) / f5);
                        StaticLayout staticLayout = nj1Var.f;
                        if (staticLayout == null || staticLayout.getWidth() != i15) {
                            CharSequence charSequence = nj1Var.e;
                            nj1Var.f = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i15).setMaxLines(i).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(0).setAlignment(Layout.Alignment.ALIGN_CENTER).build();
                        }
                        if (nj1Var.f != null) {
                            canvas2.save();
                            canvas2.translate((i15 - nj1Var.f.getWidth()) / f5, hl.M(66.33f));
                            i2 = 1;
                            if (imageReceiverArr.length <= 1) {
                                textPaint.setColor(xrb.v0(xrb.Vc, fc2Var2.dc));
                            } else {
                                textPaint.setColor(xrb.v0(xrb.y6, fc2Var2.dc));
                            }
                            textPaint.setAlpha((int) (textPaint.getAlpha() * f25));
                            nj1Var.f.draw(canvas2);
                            canvas2.restore();
                        } else {
                            i2 = 1;
                        }
                        if (mobVar2 != null) {
                            mobVar2.p = i15 - hl.M(f9);
                            float j2 = (f32 - (mobVar2.j() + hl.M(drawable != null ? 17.0f : f3))) / f5;
                            float M6 = hl.M(54.0f) + hl.M(4.165f);
                            if (drawable != null) {
                                drawable.setBounds((int) ((z4 ? mobVar2.j() + hl.M(1.33f) : 0.0f) + j2 + hl.M(3.0f)), (int) jl9.x(drawable.getIntrinsicHeight(), f5, 0.625f, M6), (int) ((drawable.getIntrinsicWidth() * 0.625f) + (z4 ? mobVar2.j() + hl.M(1.33f) : 0.0f) + j2 + hl.M(3.0f)), (int) b00.B(drawable.getIntrinsicHeight(), 2.0f, 0.625f, M6));
                                drawable.draw(canvas2);
                            }
                            mob mobVar3 = nj1Var.k;
                            float M7 = hl.M(!z4 ? 12.66f : 4.0f) + j2;
                            Canvas canvas3 = canvas2;
                            f10 = f23;
                            i3 = i9;
                            i4 = i10;
                            mobVar3.c(M7, M6, f25, -1, canvas3);
                            canvas2 = canvas3;
                        } else {
                            f10 = f23;
                            i3 = i9;
                            i4 = i10;
                        }
                        canvas2.restore();
                        canvas2.restore();
                        max = i11 + 1;
                        floor = i3;
                        ceil = i4;
                        f23 = f10;
                        i6 = i2;
                        M3 = f26;
                        arrayList = arrayList4;
                        rectF3 = rectF6;
                        fc2Var = fc2Var3;
                        f13 = 0.0f;
                        z3 = false;
                        f5 = 2.0f;
                    }
                    f7 = f23;
                    f8 = 0.02f;
                } else {
                    f7 = 0.1f;
                    f8 = 0.02f;
                }
                float f33 = M3;
                int i16 = ceil;
                fc2 fc2Var4 = fc2Var;
                RectF rectF8 = rectF3;
                int i17 = floor;
                if (d > 0.0f) {
                    this.q.rewind();
                    for (int max2 = Math.max(0, i17); max2 < i16; max2++) {
                        Path path = this.q;
                        float f34 = (max2 * f33) + M2;
                        float f35 = this.m;
                        Path.Direction direction = Path.Direction.CW;
                        path.addCircle((f35 / 2.0f) + f34, (hl.M(54.0f) / 2.0f) + hl.M(10.0f), hl.M(54.0f) / 2.0f, direction);
                        float f36 = f35 * 0.4f;
                        RectF rectF9 = hl.P;
                        rectF9.set(dp1.z(f35, f36, 2.0f, f34), hl.M(69.0f), se4.e(f35, f36, 2.0f, f34), hl.M(79.0f));
                        path.addRoundRect(rectF9, hl.M(3.0f), hl.M(3.0f), direction);
                        float f37 = f35 * 0.35f;
                        rectF9.set(dp1.z(f35, f37, 2.0f, f34), hl.M(83.0f), se4.e(f35, f37, 2.0f, f34), hl.M(91.0f));
                        path.addRoundRect(rectF9, hl.M(2.5f), hl.M(2.5f), direction);
                    }
                    if (this.r == null) {
                        dd6 dd6Var = new dd6();
                        this.r = dd6Var;
                        dd6Var.l(this.q);
                        this.r.D = false;
                    }
                    int v02 = xrb.v0(xrb.G6, fc2Var4.dc);
                    this.r.g(xrb.p1(0.05f, v02), xrb.p1(0.15f, v02), xrb.p1(f7, v02), xrb.p1(0.3f, v02));
                    dd6 dd6Var2 = this.r;
                    dd6Var2.t = 1.5f;
                    dd6Var2.setAlpha((int) (d * 255.0f));
                    canvas2.save();
                    rectF = rectF8;
                    canvas2.translate(0.0f, rectF.bottom - hl.M(99.0f));
                    this.r.draw(canvas2);
                    canvas2.restore();
                } else {
                    rectF = rectF8;
                }
                float a3 = this.x.a(f8);
                float M8 = rectF.right - hl.M(f6);
                float M9 = rectF.top + hl.M(f6);
                canvas2.save();
                canvas2.scale(a3, a3, M8, M9);
                float M10 = hl.M(1.33f);
                Paint paint4 = this.y;
                paint4.setStrokeWidth(M10);
                canvas2.drawLine(M8 - hl.M(4.0f), M9 - hl.M(4.0f), M8 + hl.M(4.0f), M9 + hl.M(4.0f), paint4);
                canvas.drawLine(M8 - hl.M(4.0f), M9 + hl.M(4.0f), M8 + hl.M(4.0f), M9 - hl.M(4.0f), paint4);
                this.w.set(M8 - hl.M(12.0f), M9 - hl.M(12.0f), M8 + hl.M(12.0f), M9 + hl.M(12.0f));
                canvas.restore();
                canvas.restore();
            }
        }
    }

    public final boolean d() {
        return this.d.i1 && this.p.size() > 0;
    }

    public final void e(a77 a77Var) {
        ArrayList arrayList;
        int i;
        int i2;
        this.b = a77Var.K1;
        this.d = a77Var;
        this.c = a77.B0(a77Var.k);
        ef7.s1(this.b).M0(Long.valueOf(-this.c));
        this.e = -this.c;
        Typeface o = hl.o();
        TextPaint textPaint = this.f;
        textPaint.setTypeface(o);
        textPaint.setTextSize(hl.M(14.0f));
        int i3 = xrb.Zc;
        fc2 fc2Var = this.a;
        textPaint.setColor(xrb.v0(i3, fc2Var.dc));
        this.g = new StaticLayout(xd6.M0(2131752355, null), textPaint, this.d.l1(), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
        paint.setColor(xrb.v0(xrb.W5, fc2Var.dc));
        fc2Var.v0 = hl.M(14.66f) + this.j;
        int i5 = 0;
        while (true) {
            arrayList = this.p;
            if (i5 >= arrayList.size()) {
                break;
            }
            nj1 nj1Var = (nj1) arrayList.get(i5);
            int i6 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = nj1Var.c;
                if (i6 < imageReceiverArr.length) {
                    imageReceiverArr[i6].K();
                    i6++;
                }
            }
            i5++;
        }
        arrayList.clear();
        ge7 L0 = ef7.s1(this.b).L0(this.c);
        ArrayList arrayList2 = L0 != null ? new ArrayList(L0.b) : new ArrayList();
        int i7 = 0;
        while (i7 < arrayList2.size()) {
            TLObject tLObject = (TLObject) arrayList2.get(i7);
            if ((tLObject instanceof TLRPC.Chat) && !gd2.r0((TLRPC.Chat) tLObject)) {
                arrayList2.remove(i7);
                i7--;
            }
            i7++;
        }
        boolean z = arrayList2.isEmpty() || (!wec.h(this.b).p() && arrayList2.size() == 1);
        this.s = z;
        if (!z) {
            int size = arrayList2.size();
            if (!wec.h(this.b).p() && L0.c > 0) {
                size = Math.min(size - 1, ef7.s1(this.b).l4.Z1.f());
            }
            int min = Math.min(size, 10);
            for (int i8 = 0; i8 < min; i8++) {
                arrayList.add(new nj1(fc2Var, (TLObject) arrayList2.get(i8)));
            }
            if (min < arrayList2.size()) {
                arrayList.add(new nj1(fc2Var, new TLObject[]{(min < 0 || min >= arrayList2.size()) ? null : (TLObject) arrayList2.get(min), (min < 0 || (i2 = min + 1) >= arrayList2.size()) ? null : (TLObject) arrayList2.get(i2), (min < 0 || (i = min + 2) >= arrayList2.size()) ? null : (TLObject) arrayList2.get(i)}, (arrayList2.size() + L0.c) - min));
            }
        }
        if (this.u == null) {
            mob mobVar = new mob(xd6.M0(this.c > 0 ? 2131745039 : 2131745037, null), 14.0f, hl.o());
            mobVar.o = true;
            this.u = mobVar;
        }
        if (d()) {
            fc2Var.v0 = hl.M(144.0f) + fc2Var.v0;
            this.k.setColor(xrb.v0(xrb.ra, fc2Var.dc));
        }
        float size2 = ((arrayList.size() - 1) * hl.M(9.0f)) + (arrayList.size() * this.m);
        this.o = size2;
        this.n = Utilities.i(this.n, size2, 0.0f);
    }
}
