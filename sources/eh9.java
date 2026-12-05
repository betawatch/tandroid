// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class eh9 extends TextureView {
    public boolean E;
    public dh9 a;
    public qgc b;
    public final u38 c;
    public ch9 d;
    public final du5 e;
    public final xja f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public u11 y;

    public eh9(Context context, u38 u38Var, Bitmap bitmap, Bitmap bitmap2, rm0 rm0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = u38Var;
        u38Var.f = this;
        setSurfaceTextureListener(new ah9(this, rm0Var));
        this.e = new du5(this);
        yg9 yg9Var = new yg9(this, (byte) 0);
        xja xjaVar = new xja();
        Paint paint = new Paint(1);
        xjaVar.c = paint;
        Paint paint2 = new Paint(1);
        xjaVar.d = paint2;
        Paint paint3 = new Paint(1);
        xjaVar.e = paint3;
        Paint paint4 = new Paint(1);
        xjaVar.f = paint4;
        Paint paint5 = new Paint(1);
        xjaVar.g = paint5;
        xjaVar.m = new ArrayList();
        xjaVar.n = new ArrayList();
        xjaVar.p = new float[2];
        xjaVar.a = this;
        xjaVar.b = yg9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(pl.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(pl.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(pl.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{pl.M(8.0f), pl.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, TLObject.FLAG_30);
        this.f = xjaVar;
        u38Var.a = new vp8(this, (byte) 7);
    }

    public final void a() {
        yg9 yg9Var = new yg9(this, (byte) 2);
        du5 du5Var = this.e;
        du5Var.g = new in8(du5Var.a.getPainting().g.a, 0.0d, 1.0d);
        du5Var.l = true;
        du5Var.a(new q11(), false, yg9Var);
    }

    public final void b() {
        eh9 eh9Var;
        xja xjaVar = this.f;
        if (xjaVar == null || (eh9Var = xjaVar.a) == null || eh9Var.getPainting() == null || xjaVar.h == null) {
            return;
        }
        u38 painting = eh9Var.getPainting();
        painting.f.f(new q38(painting, (byte) 0));
        xjaVar.m.clear();
        xjaVar.n.clear();
        xjaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof t11) {
            this.f.e();
        }
        ch9 ch9Var = this.d;
        if (ch9Var == null || !ch9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            ch9Var.postRunnable(new u27(ch9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            ef4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof t11) {
            xja xjaVar = this.f;
            Paint paint = xjaVar.c;
            ArrayList arrayList = xjaVar.m;
            eh9 eh9Var = xjaVar.a;
            if (eh9Var == null || eh9Var.getPainting() == null) {
                return;
            }
            sta staVar = eh9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                wja wjaVar = (wja) arrayList.get(i);
                if (wjaVar.c && !wjaVar.b) {
                    xjaVar.b(canvas, staVar, wjaVar);
                }
            }
            oja ojaVar = xjaVar.h;
            if (ojaVar != null && ojaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (xjaVar.h.b / staVar.a) * canvas.getWidth(), (xjaVar.h.c / staVar.b) * canvas.getHeight());
            }
            oja ojaVar2 = xjaVar.h;
            if (ojaVar2 == null || ojaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (xjaVar.h.b / staVar.a), canvas.getHeight() * (xjaVar.h.c / staVar.b), canvas.getWidth() * (xjaVar.h.i / staVar.a), canvas.getHeight() * (xjaVar.h.j / staVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (xjaVar.h.d / staVar.a), canvas2.getHeight() * (xjaVar.h.e / staVar.b), canvas2.getWidth() * (xjaVar.h.i / staVar.a), canvas2.getHeight() * (xjaVar.h.j / staVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                wja wjaVar2 = (wja) arrayList.get(i2);
                if (wjaVar2.c && wjaVar2.b) {
                    xjaVar.b(canvas2, staVar, wjaVar2);
                }
            }
            oja ojaVar3 = xjaVar.h;
            if (ojaVar3 == null || ojaVar3.h == 0.0f) {
                return;
            }
            canvas2.restore();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x024e, code lost:
    
        if (((r7 - java.lang.Math.min(r0.d, r0.e)) - (r1.h.f / 2.0f)) >= pl.M(30.0f)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0212, code lost:
    
        if (r5 < pl.M(r34)) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:297:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(MotionEvent motionEvent) {
        ch9 ch9Var;
        boolean z;
        char c;
        boolean z2;
        ?? r6;
        char c2;
        int i;
        byte b;
        float f;
        float f2;
        float f3;
        float sqrt;
        int i2;
        int i3 = 1;
        if (motionEvent.getPointerCount() > 1 || (ch9Var = this.d) == null || !ch9Var.f || !ch9Var.h) {
            return;
        }
        wja wjaVar = null;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        if (this.y instanceof t11) {
            xja xjaVar = this.f;
            getScaleX();
            ArrayList arrayList = xjaVar.n;
            ArrayList arrayList2 = xjaVar.m;
            yg9 yg9Var = xjaVar.b;
            float[] fArr = xjaVar.p;
            eh9 eh9Var = xjaVar.a;
            if (eh9Var == null || eh9Var.getPainting() == null || xjaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = eh9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            xjaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            yg9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        xjaVar.k = null;
                        return;
                    }
                    return;
                }
                wja wjaVar2 = xjaVar.k;
                if (wjaVar2 == null) {
                    tja tjaVar = xjaVar.l;
                    if (tjaVar != null) {
                        if (tjaVar.b) {
                            xjaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + xjaVar.i;
                        tja tjaVar2 = xjaVar.l;
                        float f7 = f6 - tjaVar2.d;
                        float f8 = (fArr[1] + xjaVar.j) - tjaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            wja wjaVar3 = (wja) arrayList.get(i4);
                            wjaVar3.b(wjaVar3.d + f7, wjaVar3.e + f8);
                        }
                    }
                } else {
                    if (wjaVar2.b) {
                        xjaVar.d(false);
                    }
                    xjaVar.k.b(fArr[0] + xjaVar.i, fArr[1] + xjaVar.j);
                }
                eh9Var.getPainting().k(xjaVar.h);
                yg9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                wja wjaVar4 = (wja) arrayList2.get(i5);
                if (wjaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (wjaVar4.b) {
                        xjaVar.c(f4, f5, false);
                    }
                    double a = o1f.a(wjaVar4.d, wjaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < pl.M(40.0f) && (wjaVar == null || a < d)) {
                        wjaVar = wjaVar4;
                        d = a;
                    }
                } else {
                    i2 = i3;
                }
                i5++;
                i3 = i2;
            }
            int i6 = i3;
            fArr[0] = f4;
            fArr[i6] = f5;
            xjaVar.c(f4, f5, false);
            if (wjaVar == null) {
                oja ojaVar = xjaVar.h;
                if (ojaVar != null) {
                    if (ojaVar.a.n() == 0 || xjaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - xjaVar.h.c, 2.0d) + Math.pow(f - xjaVar.h.b, 2.0d));
                        oja ojaVar2 = xjaVar.h;
                    } else if (xjaVar.h.a.n() == i6 || xjaVar.h.a.n() == 3) {
                        oja ojaVar3 = xjaVar.h;
                        float f9 = ojaVar3.b;
                        float f10 = ojaVar3.d;
                        float f11 = ojaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = ojaVar3.c;
                        float f14 = ojaVar3.e;
                        float f15 = (f13 - f14) - f11;
                        float f16 = f9 + f10 + f11;
                        float f17 = f13 + f14 + f11;
                        if (f5 > f15 && f5 < f17) {
                            if (f4 < f12) {
                                sqrt = f12 - f4;
                            } else {
                                if (f4 > f16) {
                                    sqrt = f4 - f16;
                                }
                                f3 = 30.0f;
                                sqrt = 0.0f;
                            }
                            f3 = 30.0f;
                        } else if (f4 >= f12 || f4 <= f16) {
                            double d2 = f4 - f12;
                            f3 = 30.0f;
                            double d3 = f5 - f15;
                            double d4 = f4 - f16;
                            double d5 = f5 - f17;
                            sqrt = (float) Math.sqrt(Math.min(Math.min(Math.pow(d3, 2.0d) + Math.pow(d2, 2.0d), Math.pow(d3, 2.0d) + Math.pow(d4, 2.0d)), Math.min(Math.pow(d2, 2.0d) + Math.pow(d5, 2.0d), Math.pow(d5, 2.0d) + Math.pow(d4, 2.0d))));
                        } else {
                            if (f5 < f15) {
                                sqrt = f15 - f5;
                            } else {
                                if (f5 > f17) {
                                    sqrt = f5 - f17;
                                }
                                f3 = 30.0f;
                                sqrt = 0.0f;
                            }
                            f3 = 30.0f;
                        }
                        if (xjaVar.h.a.n() == 3) {
                            oja ojaVar4 = xjaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, xja.a(f4, f5, ojaVar4.b, ojaVar4.c, ojaVar4.i, ojaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (xjaVar.h.a.n() == 4) {
                        sta staVar = eh9Var.getPainting().g;
                        oja ojaVar5 = xjaVar.h;
                        float a2 = xja.a(f4, f5, ojaVar5.b, ojaVar5.c, ojaVar5.i, ojaVar5.j);
                        oja ojaVar6 = xjaVar.h;
                        if (Math.min(a2, xja.a(f4, f5, ojaVar6.d, ojaVar6.e, ojaVar6.i, ojaVar6.j)) - (xjaVar.h.f / 2.0f) < Math.min(staVar.a, staVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                xjaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            xjaVar.k = wjaVar;
            if (wjaVar != null) {
                if (wjaVar.b) {
                    xjaVar.c(f, f2, false);
                }
                wja wjaVar5 = xjaVar.k;
                xjaVar.i = wjaVar5.d - fArr[0];
                xjaVar.j = wjaVar5.e - fArr[1];
                return;
            }
            tja tjaVar3 = xjaVar.l;
            if (tjaVar3 != null) {
                if (tjaVar3.b) {
                    xjaVar.c(f, f2, false);
                }
                tja tjaVar4 = xjaVar.l;
                xjaVar.i = tjaVar4.d - fArr[0];
                xjaVar.j = tjaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final du5 du5Var = this.e;
        float scaleX = getScaleX();
        if (du5Var.x != null || du5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = du5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = du5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        du5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - du5Var.v;
        du5Var.w = p1f.a(du5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (du5Var.a.getCurrentBrush() != null && (du5Var.a.getCurrentBrush() instanceof n11)) {
            du5Var.w = 1.0f - du5Var.w;
        }
        du5Var.v = System.currentTimeMillis();
        float f18 = du5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, du5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (du5Var.a.getCurrentBrush() != null) {
                    f18 = (pl.T1(du5Var.a.getCurrentBrush().i(), 1.0f, p1f.a(du5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = du5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                in8 in8Var = new in8(d6, d7, d8);
                byte b2 = 8;
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (du5Var.z) {
                            du5Var.z = false;
                            return;
                        }
                        du5Var.l = false;
                        du5Var.s.c();
                        pl.r(du5Var.y);
                        u38 painting = du5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!du5Var.e) {
                                dh9 dh9Var = du5Var.a.a;
                                if (dh9Var == null || dh9Var.A()) {
                                    in8Var.d = true;
                                    s78 s78Var = new s78();
                                    Vector vector = new Vector();
                                    s78Var.b = vector;
                                    vector.add(in8Var);
                                    du5Var.b(s78Var);
                                }
                                du5Var.n = 0;
                            } else if (du5Var.n > 0) {
                                du5Var.c(true, du5Var.a.getCurrentBrush().i());
                                if (du5Var.a.getCurrentBrush() instanceof n11) {
                                    final float f19 = du5Var.k;
                                    final in8 in8Var2 = du5Var.m[du5Var.n - 1];
                                    in8 in8Var3 = du5Var.h;
                                    double d9 = in8Var3 == null ? d8 : in8Var3.c;
                                    final float currentWeight = du5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = du5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    du5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zt5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            du5 du5Var2 = du5.this;
                                            du5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            in8 in8Var4 = in8Var2;
                                            double d12 = in8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = in8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            du5Var2.b(new s78(new in8[]{new in8(d16, d19, d20), new in8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = in8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            du5Var2.b(new s78(new in8[]{new in8((d23 * d24) + d22, (d24 * d25) + d17, d20), new in8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                wx0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    du5Var.r.addListener(new sw4(du5Var, b2));
                                    du5Var.r.setDuration(240L);
                                    du5Var.r.setInterpolator(j63.h);
                                    du5Var.r.start();
                                }
                            }
                            du5Var.a.getPainting().c(null, du5Var.a.getCurrentColor(), true, new au5(du5Var, z5 ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b3 = 1;
                            ofFloat2.addUpdateListener(new o38(painting, b3));
                            painting.L.addListener(new t38(painting, b3));
                            painting.L.setInterpolator(j63.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            wx0.n.a();
                        }
                        du5Var.n = 0;
                        du5Var.o = 0;
                        du5Var.j = false;
                        du5Var.b = false;
                        du5Var.p = 0.0d;
                        du5Var.q = 0.0d;
                        dh9 dh9Var2 = du5Var.a.a;
                        if (dh9Var2 != null) {
                            dh9Var2.K();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (du5Var.z) {
                                du5Var.z = false;
                                return;
                            }
                            du5Var.l = false;
                            du5Var.s.c();
                            u38 painting2 = du5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new p38(painting2, z4 ? 1 : 0, b));
                            }
                            pl.r(du5Var.y);
                            u38 painting3 = du5Var.a.getPainting();
                            painting3.f.f(new q38(painting3, b));
                            du5Var.n = 0;
                            du5Var.o = 0;
                            du5Var.j = false;
                            du5Var.b = false;
                            du5Var.p = 0.0d;
                            du5Var.q = 0.0d;
                            u11 u11Var = du5Var.A;
                            if (u11Var != null) {
                                du5Var.a.g(u11Var);
                                du5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (du5Var.z) {
                    if (!du5Var.b) {
                        du5Var.b = true;
                        du5Var.e = false;
                        du5Var.c = true;
                        du5Var.g = in8Var;
                        du5Var.d = System.currentTimeMillis();
                        du5Var.m[0] = in8Var;
                        du5Var.n = 1;
                        du5Var.o = 1;
                        du5Var.j = false;
                        du5Var.f = true;
                        du5Var.l = true;
                        pl.f3(du5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = in8Var.a(du5Var.g);
                    if (a3 >= pl.M(5.0f) / scaleX) {
                        if (du5Var.l && (a3 > pl.M(6.0f) / scaleX || du5Var.n > 4)) {
                            du5Var.l = false;
                            pl.r(du5Var.y);
                        }
                        if (!du5Var.e) {
                            dh9 dh9Var3 = du5Var.a.a;
                            if (dh9Var3 != null) {
                                dh9Var3.Q();
                            }
                            du5Var.e = true;
                            if (z && (du5Var.a.getCurrentBrush() instanceof s11)) {
                                du5Var.A = du5Var.a.getCurrentBrush();
                                du5Var.a.g((u11) cq1.n(1, u11.a));
                            }
                        }
                        du5Var.m[du5Var.n] = in8Var;
                        if (du5Var.a.getPainting() == null || !du5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - du5Var.d > 3000) {
                                du5Var.s.c();
                                u38 painting4 = du5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new p38(painting4, z3 ? 1 : 0, (byte) 1));
                                }
                            } else if ((du5Var.a.getCurrentBrush() instanceof s11) || (du5Var.a.getCurrentBrush() instanceof p11)) {
                                sja sjaVar = du5Var.s;
                                boolean z6 = a3 > ((float) pl.M(6.0f)) / scaleX;
                                synchronized (sjaVar) {
                                    c = 2;
                                    sjaVar.b.add(new qja(d6, d7));
                                    z2 = sjaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    wq3 wq3Var = sja.m;
                                    pja pjaVar = sjaVar.l;
                                    AtomicBoolean atomicBoolean = sjaVar.k;
                                    if (!sjaVar.j.get()) {
                                        if (atomicBoolean.get() && !sjaVar.d && z6) {
                                            wq3Var.cancelRunnable(pjaVar);
                                            wq3Var.postRunnable(pjaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r6 = 1;
                                            atomicBoolean.set(true);
                                            wq3Var.postRunnable(pjaVar, 150L);
                                            c2 = c;
                                            i = du5Var.n + r6;
                                            du5Var.n = i;
                                            du5Var.o += r6;
                                            if (i == 3) {
                                                in8[] in8VarArr = du5Var.m;
                                                in8 in8Var4 = in8VarArr[c2];
                                                double d11 = in8Var4.b;
                                                in8 in8Var5 = in8VarArr[r6];
                                                float atan2 = (float) Math.atan2(d11 - in8Var5.b, in8Var4.a - in8Var5.a);
                                                if (du5Var.j) {
                                                    float a4 = p1f.a(a3 / (pl.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = du5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        du5Var.k = (float) Math.atan2((Math.sin(d13) * d12) + (Math.sin(d15) * d14), xq8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    du5Var.k = atan2;
                                                    du5Var.j = r6;
                                                }
                                                du5Var.c(false, du5Var.a.getCurrentBrush().i());
                                            }
                                            du5Var.g = in8Var;
                                            if (a3 > pl.M(8.0f) / scaleX) {
                                                du5Var.h = in8Var;
                                            }
                                            du5Var.w = p1f.a((currentTimeMillis / 75.0f) + du5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                                r6 = 1;
                                c2 = c;
                                i = du5Var.n + r6;
                                du5Var.n = i;
                                du5Var.o += r6;
                                if (i == 3) {
                                }
                                du5Var.g = in8Var;
                                if (a3 > pl.M(8.0f) / scaleX) {
                                }
                                du5Var.w = p1f.a((currentTimeMillis / 75.0f) + du5Var.w, 0.6f, 1.0f);
                                return;
                            }
                        }
                        c = 2;
                        r6 = 1;
                        c2 = c;
                        i = du5Var.n + r6;
                        du5Var.n = i;
                        du5Var.o += r6;
                        if (i == 3) {
                        }
                        du5Var.g = in8Var;
                        if (a3 > pl.M(8.0f) / scaleX) {
                        }
                        du5Var.w = p1f.a((currentTimeMillis / 75.0f) + du5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (du5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = du5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        in8 in8Var6 = new in8(d62, d72, d82);
        byte b22 = 8;
        if (actionMasked2 != 0) {
        }
        if (du5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        ch9 ch9Var = this.d;
        if (ch9Var == null) {
            return;
        }
        ch9Var.postRunnable(new qy8(this, runnable, (byte) 24));
    }

    public u11 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public u38 getPainting() {
        return this.c;
    }

    public qgc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new yg9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        u38 u38Var = this.c;
        float width = u38Var != null ? getWidth() / u38Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        sta staVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-staVar.a) / 2.0f, (-staVar.b) / 2.0f);
        if (this.y instanceof t11) {
            xja xjaVar = this.f;
            xjaVar.getClass();
            Matrix matrix2 = new Matrix();
            xjaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            du5 du5Var = this.e;
            du5Var.getClass();
            Matrix matrix3 = new Matrix();
            du5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        ch9 ch9Var = this.d;
        u38Var.y = uve.c(uve.b(ch9Var.n, ch9Var.r), uve.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(u11 u11Var) {
        boolean z = this.y instanceof t11;
        xja xjaVar = this.f;
        if (z) {
            xjaVar.e();
        }
        this.y = u11Var;
        i();
        this.c.q(this.y);
        u11 u11Var2 = this.y;
        if (u11Var2 instanceof t11) {
            int n = ((t11) u11Var2).n();
            ArrayList arrayList = xjaVar.n;
            ArrayList arrayList2 = xjaVar.m;
            eh9 eh9Var = xjaVar.a;
            if (eh9Var == null || eh9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            xjaVar.h = new oja(t11.o(n));
            sta staVar = eh9Var.getPainting().g;
            oja ojaVar = xjaVar.h;
            float f = staVar.a;
            ojaVar.b = f / 2.0f;
            float f2 = staVar.b;
            ojaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            ojaVar.e = min;
            ojaVar.d = min;
            xjaVar.h.f = eh9Var.getCurrentWeight();
            xjaVar.h.g = pl.M(32.0f);
            xjaVar.h.l = id8.e(nic.t0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (xjaVar.h.a.n() == 4) {
                oja ojaVar2 = xjaVar.h;
                float f3 = staVar.a / 2.0f;
                ojaVar2.d = f3;
                ojaVar2.b = f3;
                ojaVar2.i = f3 + 1.0f;
                float f4 = staVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                ojaVar2.c = f6;
                float f7 = f4 / 2.0f;
                ojaVar2.j = f7;
                ojaVar2.e = f5 * 2.0f;
                ojaVar2.k = Math.abs(f6 - f7);
                tja tjaVar = new tja(xjaVar, b3);
                arrayList2.add(tjaVar);
                uja ujaVar = new uja(xjaVar, tjaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(ujaVar);
                arrayList.add(ujaVar);
                uja ujaVar2 = new uja(xjaVar, tjaVar, b2);
                arrayList2.add(ujaVar2);
                arrayList.add(ujaVar2);
            }
            if (xjaVar.h.a.n() == 0) {
                arrayList2.add(new tja(xjaVar, b2));
            }
            byte b4 = 2;
            if (xjaVar.h.a.n() == 2) {
                arrayList2.add(new tja(xjaVar, b4));
            }
            byte b5 = 3;
            if (xjaVar.h.a.n() == 1 || xjaVar.h.a.n() == 3) {
                arrayList2.add(new vja(xjaVar, xjaVar.h, false, false));
                arrayList2.add(new vja(xjaVar, xjaVar.h, true, false));
                arrayList2.add(new vja(xjaVar, xjaVar.h, false, true));
                arrayList2.add(new vja(xjaVar, xjaVar.h, true, true));
                arrayList2.add(new tja(xjaVar, b5, objArr == true ? 1 : 0));
            }
            if (xjaVar.h.a.n() == 3) {
                oja ojaVar3 = xjaVar.h;
                ojaVar3.i = (ojaVar3.d * 0.8f) + ojaVar3.b;
                ojaVar3.j = (ojaVar3.e * 1.2f) + ojaVar3.c + ojaVar3.f;
                tja tjaVar2 = new tja(xjaVar, b);
                arrayList2.add(tjaVar2);
                tjaVar2.b = false;
                arrayList.add(tjaVar2);
            }
            xjaVar.l = new tja(xjaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (xjaVar.h.a.n() != 4) {
                xjaVar.l.c = false;
            }
            tja tjaVar3 = xjaVar.l;
            tjaVar3.b = false;
            arrayList.add(tjaVar3);
            arrayList2.add(xjaVar.l);
            eh9Var.getPainting().k(xjaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = a10.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof t11) {
            xja xjaVar = this.f;
            eh9 eh9Var = xjaVar.a;
            oja ojaVar = xjaVar.h;
            if (ojaVar == null || ojaVar.f == eh9Var.getCurrentWeight()) {
                return;
            }
            xjaVar.h.f = eh9Var.getCurrentWeight();
            eh9Var.getPainting().k(xjaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof t11) {
            xja xjaVar = this.f;
            if (xjaVar.h != null) {
                xjaVar.a.getPainting().k(xjaVar.h);
            }
        }
    }

    public void setDelegate(dh9 dh9Var) {
        this.a = dh9Var;
    }

    public void setUndoStore(qgc qgcVar) {
        this.b = qgcVar;
    }

    public void g(u11 u11Var) {
    }

    public void setQueue(wq3 wq3Var) {
    }
}
