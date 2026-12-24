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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class ml9 extends TextureView {
    public boolean E;
    public ll9 a;
    public ylc b;
    public final v78 c;
    public kl9 d;
    public final xw5 e;
    public final loa f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public b21 y;

    public ml9(Context context, v78 v78Var, Bitmap bitmap, Bitmap bitmap2, an0 an0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = v78Var;
        v78Var.f = this;
        setSurfaceTextureListener(new il9(this, an0Var));
        this.e = new xw5(this);
        gl9 gl9Var = new gl9(this, (byte) 0);
        loa loaVar = new loa();
        Paint paint = new Paint(1);
        loaVar.c = paint;
        Paint paint2 = new Paint(1);
        loaVar.d = paint2;
        Paint paint3 = new Paint(1);
        loaVar.e = paint3;
        Paint paint4 = new Paint(1);
        loaVar.f = paint4;
        Paint paint5 = new Paint(1);
        loaVar.g = paint5;
        loaVar.m = new ArrayList();
        loaVar.n = new ArrayList();
        loaVar.p = new float[2];
        loaVar.a = this;
        loaVar.b = gl9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(bm.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(bm.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(bm.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{bm.M(8.0f), bm.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, TLObject.FLAG_30);
        this.f = loaVar;
        v78Var.a = new hm8(this, (byte) 8);
    }

    public final void a() {
        gl9 gl9Var = new gl9(this, (byte) 2);
        xw5 xw5Var = this.e;
        xw5Var.g = new ir8(xw5Var.a.getPainting().g.a, 0.0d, 1.0d);
        xw5Var.l = true;
        xw5Var.a(new x11(), false, gl9Var);
    }

    public final void b() {
        ml9 ml9Var;
        loa loaVar = this.f;
        if (loaVar == null || (ml9Var = loaVar.a) == null || ml9Var.getPainting() == null || loaVar.h == null) {
            return;
        }
        v78 painting = ml9Var.getPainting();
        painting.f.f(new s78(painting, (byte) 0));
        loaVar.m.clear();
        loaVar.n.clear();
        loaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof a21) {
            this.f.e();
        }
        kl9 kl9Var = this.d;
        if (kl9Var == null || !kl9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            kl9Var.postRunnable(new w57(kl9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof a21) {
            loa loaVar = this.f;
            Paint paint = loaVar.c;
            ArrayList arrayList = loaVar.m;
            ml9 ml9Var = loaVar.a;
            if (ml9Var == null || ml9Var.getPainting() == null) {
                return;
            }
            jya jyaVar = ml9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                koa koaVar = (koa) arrayList.get(i);
                if (koaVar.c && !koaVar.b) {
                    loaVar.b(canvas, jyaVar, koaVar);
                }
            }
            coa coaVar = loaVar.h;
            if (coaVar != null && coaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (loaVar.h.b / jyaVar.a) * canvas.getWidth(), (loaVar.h.c / jyaVar.b) * canvas.getHeight());
            }
            coa coaVar2 = loaVar.h;
            if (coaVar2 == null || coaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (loaVar.h.b / jyaVar.a), canvas.getHeight() * (loaVar.h.c / jyaVar.b), canvas.getWidth() * (loaVar.h.i / jyaVar.a), canvas.getHeight() * (loaVar.h.j / jyaVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (loaVar.h.d / jyaVar.a), canvas2.getHeight() * (loaVar.h.e / jyaVar.b), canvas2.getWidth() * (loaVar.h.i / jyaVar.a), canvas2.getHeight() * (loaVar.h.j / jyaVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                koa koaVar2 = (koa) arrayList.get(i2);
                if (koaVar2.c && koaVar2.b) {
                    loaVar.b(canvas2, jyaVar, koaVar2);
                }
            }
            coa coaVar3 = loaVar.h;
            if (coaVar3 == null || coaVar3.h == 0.0f) {
                return;
            }
            canvas2.restore();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x024e, code lost:
    
        if (((r7 - java.lang.Math.min(r0.d, r0.e)) - (r1.h.f / 2.0f)) >= bm.M(30.0f)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0212, code lost:
    
        if (r5 < bm.M(r34)) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:296:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v35, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v52 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(MotionEvent motionEvent) {
        kl9 kl9Var;
        boolean z;
        boolean z2;
        ?? r5;
        int i;
        byte b;
        float f;
        float f2;
        float f3;
        float sqrt;
        int i2;
        int i3 = 1;
        if (motionEvent.getPointerCount() > 1 || (kl9Var = this.d) == null || !kl9Var.f || !kl9Var.h) {
            return;
        }
        koa koaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof a21) {
            loa loaVar = this.f;
            getScaleX();
            ArrayList arrayList = loaVar.n;
            ArrayList arrayList2 = loaVar.m;
            gl9 gl9Var = loaVar.b;
            float[] fArr = loaVar.p;
            ml9 ml9Var = loaVar.a;
            if (ml9Var == null || ml9Var.getPainting() == null || loaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = ml9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            loaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            gl9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        loaVar.k = null;
                        return;
                    }
                    return;
                }
                koa koaVar2 = loaVar.k;
                if (koaVar2 == null) {
                    hoa hoaVar = loaVar.l;
                    if (hoaVar != null) {
                        if (hoaVar.b) {
                            loaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + loaVar.i;
                        hoa hoaVar2 = loaVar.l;
                        float f7 = f6 - hoaVar2.d;
                        float f8 = (fArr[1] + loaVar.j) - hoaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            koa koaVar3 = (koa) arrayList.get(i4);
                            koaVar3.b(koaVar3.d + f7, koaVar3.e + f8);
                        }
                    }
                } else {
                    if (koaVar2.b) {
                        loaVar.d(false);
                    }
                    loaVar.k.b(fArr[0] + loaVar.i, fArr[1] + loaVar.j);
                }
                ml9Var.getPainting().k(loaVar.h);
                gl9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                koa koaVar4 = (koa) arrayList2.get(i5);
                if (koaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (koaVar4.b) {
                        loaVar.c(f4, f5, false);
                    }
                    double a = t7f.a(koaVar4.d, koaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < bm.M(40.0f) && (koaVar == null || a < d)) {
                        koaVar = koaVar4;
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
            loaVar.c(f4, f5, false);
            if (koaVar == null) {
                coa coaVar = loaVar.h;
                if (coaVar != null) {
                    if (coaVar.a.n() == 0 || loaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - loaVar.h.c, 2.0d) + Math.pow(f - loaVar.h.b, 2.0d));
                        coa coaVar2 = loaVar.h;
                    } else if (loaVar.h.a.n() == i6 || loaVar.h.a.n() == 3) {
                        coa coaVar3 = loaVar.h;
                        float f9 = coaVar3.b;
                        float f10 = coaVar3.d;
                        float f11 = coaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = coaVar3.c;
                        float f14 = coaVar3.e;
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
                        if (loaVar.h.a.n() == 3) {
                            coa coaVar4 = loaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, loa.a(f4, f5, coaVar4.b, coaVar4.c, coaVar4.i, coaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (loaVar.h.a.n() == 4) {
                        jya jyaVar = ml9Var.getPainting().g;
                        coa coaVar5 = loaVar.h;
                        float a2 = loa.a(f4, f5, coaVar5.b, coaVar5.c, coaVar5.i, coaVar5.j);
                        coa coaVar6 = loaVar.h;
                        if (Math.min(a2, loa.a(f4, f5, coaVar6.d, coaVar6.e, coaVar6.i, coaVar6.j)) - (loaVar.h.f / 2.0f) < Math.min(jyaVar.a, jyaVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                loaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            loaVar.k = koaVar;
            if (koaVar != null) {
                if (koaVar.b) {
                    loaVar.c(f, f2, false);
                }
                koa koaVar5 = loaVar.k;
                loaVar.i = koaVar5.d - fArr[0];
                loaVar.j = koaVar5.e - fArr[1];
                return;
            }
            hoa hoaVar3 = loaVar.l;
            if (hoaVar3 != null) {
                if (hoaVar3.b) {
                    loaVar.c(f, f2, false);
                }
                hoa hoaVar4 = loaVar.l;
                loaVar.i = hoaVar4.d - fArr[0];
                loaVar.j = hoaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final xw5 xw5Var = this.e;
        float scaleX = getScaleX();
        if (xw5Var.x != null || xw5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = xw5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = xw5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        xw5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - xw5Var.v;
        xw5Var.w = u7f.a(xw5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (xw5Var.a.getCurrentBrush() != null && (xw5Var.a.getCurrentBrush() instanceof u11)) {
            xw5Var.w = 1.0f - xw5Var.w;
        }
        xw5Var.v = System.currentTimeMillis();
        float f18 = xw5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, xw5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (xw5Var.a.getCurrentBrush() != null) {
                    f18 = (bm.V1(xw5Var.a.getCurrentBrush().i(), 1.0f, u7f.a(xw5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = xw5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                ir8 ir8Var = new ir8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (xw5Var.z) {
                            xw5Var.z = false;
                            return;
                        }
                        xw5Var.l = false;
                        xw5Var.s.c();
                        bm.r(xw5Var.y);
                        v78 painting = xw5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!xw5Var.e) {
                                ll9 ll9Var = xw5Var.a.a;
                                if (ll9Var == null || ll9Var.N()) {
                                    ir8Var.d = true;
                                    rb8 rb8Var = new rb8();
                                    Vector vector = new Vector();
                                    rb8Var.b = vector;
                                    vector.add(ir8Var);
                                    xw5Var.b(rb8Var);
                                }
                                xw5Var.n = 0;
                            } else if (xw5Var.n > 0) {
                                xw5Var.c(true, xw5Var.a.getCurrentBrush().i());
                                if (xw5Var.a.getCurrentBrush() instanceof u11) {
                                    final float f19 = xw5Var.k;
                                    final ir8 ir8Var2 = xw5Var.m[xw5Var.n - 1];
                                    ir8 ir8Var3 = xw5Var.h;
                                    double d9 = ir8Var3 == null ? d8 : ir8Var3.c;
                                    final float currentWeight = xw5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = xw5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    xw5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tw5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            xw5 xw5Var2 = xw5.this;
                                            xw5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            ir8 ir8Var4 = ir8Var2;
                                            double d12 = ir8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = ir8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            xw5Var2.b(new rb8(new ir8[]{new ir8(d16, d19, d20), new ir8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = ir8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            xw5Var2.b(new rb8(new ir8[]{new ir8((d23 * d24) + d22, (d24 * d25) + d17, d20), new ir8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                cy0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    xw5Var.r.addListener(new xx4((Object) xw5Var, (byte) 11));
                                    xw5Var.r.setDuration(240L);
                                    xw5Var.r.setInterpolator(a73.h);
                                    xw5Var.r.start();
                                }
                            }
                            xw5Var.a.getPainting().c(null, xw5Var.a.getCurrentColor(), true, new uw5(xw5Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new q78(painting, b2));
                            painting.L.addListener(new u78(painting, b2));
                            painting.L.setInterpolator(a73.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            cy0.n.a();
                        }
                        xw5Var.n = 0;
                        xw5Var.o = 0;
                        xw5Var.j = false;
                        xw5Var.b = false;
                        xw5Var.p = 0.0d;
                        xw5Var.q = 0.0d;
                        ll9 ll9Var2 = xw5Var.a.a;
                        if (ll9Var2 != null) {
                            ll9Var2.p0();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (xw5Var.z) {
                                xw5Var.z = false;
                                return;
                            }
                            xw5Var.l = false;
                            xw5Var.s.c();
                            v78 painting2 = xw5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new r78(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            bm.r(xw5Var.y);
                            v78 painting3 = xw5Var.a.getPainting();
                            painting3.f.f(new s78(painting3, b));
                            xw5Var.n = 0;
                            xw5Var.o = 0;
                            xw5Var.j = false;
                            xw5Var.b = false;
                            xw5Var.p = 0.0d;
                            xw5Var.q = 0.0d;
                            b21 b21Var = xw5Var.A;
                            if (b21Var != null) {
                                xw5Var.a.g(b21Var);
                                xw5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (xw5Var.z) {
                    if (!xw5Var.b) {
                        xw5Var.b = true;
                        xw5Var.e = false;
                        xw5Var.c = true;
                        xw5Var.g = ir8Var;
                        xw5Var.d = System.currentTimeMillis();
                        xw5Var.m[0] = ir8Var;
                        xw5Var.n = 1;
                        xw5Var.o = 1;
                        xw5Var.j = false;
                        xw5Var.f = true;
                        xw5Var.l = true;
                        bm.h3(xw5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = ir8Var.a(xw5Var.g);
                    if (a3 >= bm.M(5.0f) / scaleX) {
                        if (xw5Var.l && (a3 > bm.M(6.0f) / scaleX || xw5Var.n > 4)) {
                            xw5Var.l = false;
                            bm.r(xw5Var.y);
                        }
                        if (!xw5Var.e) {
                            ll9 ll9Var3 = xw5Var.a.a;
                            if (ll9Var3 != null) {
                                ll9Var3.v0();
                            }
                            xw5Var.e = true;
                            if (z && (xw5Var.a.getCurrentBrush() instanceof z11)) {
                                xw5Var.A = xw5Var.a.getCurrentBrush();
                                xw5Var.a.g((b21) xr1.p(1, b21.a));
                            }
                        }
                        xw5Var.m[xw5Var.n] = ir8Var;
                        if (xw5Var.a.getPainting() == null || !xw5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - xw5Var.d > 3000) {
                                xw5Var.s.c();
                                v78 painting4 = xw5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new r78(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((xw5Var.a.getCurrentBrush() instanceof z11) || (xw5Var.a.getCurrentBrush() instanceof w11)) {
                                goa goaVar = xw5Var.s;
                                boolean z3 = a3 > ((float) bm.M(6.0f)) / scaleX;
                                synchronized (goaVar) {
                                    goaVar.b.add(new eoa(d6, d7));
                                    z2 = goaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    xr3 xr3Var = goa.m;
                                    doa doaVar = goaVar.l;
                                    AtomicBoolean atomicBoolean = goaVar.k;
                                    if (!goaVar.j.get()) {
                                        if (atomicBoolean.get() && !goaVar.d && z3) {
                                            xr3Var.cancelRunnable(doaVar);
                                            xr3Var.postRunnable(doaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            xr3Var.postRunnable(doaVar, 150L);
                                            i = xw5Var.n + r5;
                                            xw5Var.n = i;
                                            xw5Var.o += r5;
                                            if (i == 3) {
                                                ir8[] ir8VarArr = xw5Var.m;
                                                ir8 ir8Var4 = ir8VarArr[2];
                                                double d11 = ir8Var4.b;
                                                ir8 ir8Var5 = ir8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - ir8Var5.b, ir8Var4.a - ir8Var5.a);
                                                if (xw5Var.j) {
                                                    float a4 = u7f.a(a3 / (bm.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = xw5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        xw5Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), vu8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    xw5Var.k = atan2;
                                                    xw5Var.j = r5;
                                                }
                                                xw5Var.c(false, xw5Var.a.getCurrentBrush().i());
                                            }
                                            xw5Var.g = ir8Var;
                                            if (a3 > bm.M(8.0f) / scaleX) {
                                                xw5Var.h = ir8Var;
                                            }
                                            xw5Var.w = u7f.a((currentTimeMillis / 75.0f) + xw5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = xw5Var.n + r5;
                        xw5Var.n = i;
                        xw5Var.o += r5;
                        if (i == 3) {
                        }
                        xw5Var.g = ir8Var;
                        if (a3 > bm.M(8.0f) / scaleX) {
                        }
                        xw5Var.w = u7f.a((currentTimeMillis / 75.0f) + xw5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (xw5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = xw5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        ir8 ir8Var6 = new ir8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (xw5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        kl9 kl9Var = this.d;
        if (kl9Var == null) {
            return;
        }
        kl9Var.postRunnable(new yc9(this, runnable, (byte) 3));
    }

    public b21 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public v78 getPainting() {
        return this.c;
    }

    public ylc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new gl9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        v78 v78Var = this.c;
        float width = v78Var != null ? getWidth() / v78Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        jya jyaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-jyaVar.a) / 2.0f, (-jyaVar.b) / 2.0f);
        if (this.y instanceof a21) {
            loa loaVar = this.f;
            loaVar.getClass();
            Matrix matrix2 = new Matrix();
            loaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            xw5 xw5Var = this.e;
            xw5Var.getClass();
            Matrix matrix3 = new Matrix();
            xw5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        kl9 kl9Var = this.d;
        v78Var.y = y1f.c(y1f.b(kl9Var.n, kl9Var.r), y1f.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(b21 b21Var) {
        boolean z = this.y instanceof a21;
        loa loaVar = this.f;
        if (z) {
            loaVar.e();
        }
        this.y = b21Var;
        i();
        this.c.q(this.y);
        b21 b21Var2 = this.y;
        if (b21Var2 instanceof a21) {
            int n = ((a21) b21Var2).n();
            ArrayList arrayList = loaVar.n;
            ArrayList arrayList2 = loaVar.m;
            ml9 ml9Var = loaVar.a;
            if (ml9Var == null || ml9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            loaVar.h = new coa(a21.o(n));
            jya jyaVar = ml9Var.getPainting().g;
            coa coaVar = loaVar.h;
            float f = jyaVar.a;
            coaVar.b = f / 2.0f;
            float f2 = jyaVar.b;
            coaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            coaVar.e = min;
            coaVar.d = min;
            loaVar.h.f = ml9Var.getCurrentWeight();
            loaVar.h.g = bm.M(32.0f);
            loaVar.h.l = hh8.e(znc.t0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (loaVar.h.a.n() == 4) {
                coa coaVar2 = loaVar.h;
                float f3 = jyaVar.a / 2.0f;
                coaVar2.d = f3;
                coaVar2.b = f3;
                coaVar2.i = f3 + 1.0f;
                float f4 = jyaVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                coaVar2.c = f6;
                float f7 = f4 / 2.0f;
                coaVar2.j = f7;
                coaVar2.e = f5 * 2.0f;
                coaVar2.k = Math.abs(f6 - f7);
                hoa hoaVar = new hoa(loaVar, b3);
                arrayList2.add(hoaVar);
                ioa ioaVar = new ioa(loaVar, hoaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(ioaVar);
                arrayList.add(ioaVar);
                ioa ioaVar2 = new ioa(loaVar, hoaVar, b2);
                arrayList2.add(ioaVar2);
                arrayList.add(ioaVar2);
            }
            if (loaVar.h.a.n() == 0) {
                arrayList2.add(new hoa(loaVar, b2));
            }
            byte b4 = 2;
            if (loaVar.h.a.n() == 2) {
                arrayList2.add(new hoa(loaVar, b4));
            }
            byte b5 = 3;
            if (loaVar.h.a.n() == 1 || loaVar.h.a.n() == 3) {
                arrayList2.add(new joa(loaVar, loaVar.h, false, false));
                arrayList2.add(new joa(loaVar, loaVar.h, true, false));
                arrayList2.add(new joa(loaVar, loaVar.h, false, true));
                arrayList2.add(new joa(loaVar, loaVar.h, true, true));
                arrayList2.add(new hoa(loaVar, b5, objArr == true ? 1 : 0));
            }
            if (loaVar.h.a.n() == 3) {
                coa coaVar3 = loaVar.h;
                coaVar3.i = (coaVar3.d * 0.8f) + coaVar3.b;
                coaVar3.j = (coaVar3.e * 1.2f) + coaVar3.c + coaVar3.f;
                hoa hoaVar2 = new hoa(loaVar, b);
                arrayList2.add(hoaVar2);
                hoaVar2.b = false;
                arrayList.add(hoaVar2);
            }
            loaVar.l = new hoa(loaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (loaVar.h.a.n() != 4) {
                loaVar.l.c = false;
            }
            hoa hoaVar3 = loaVar.l;
            hoaVar3.b = false;
            arrayList.add(hoaVar3);
            arrayList2.add(loaVar.l);
            ml9Var.getPainting().k(loaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = o40.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof a21) {
            loa loaVar = this.f;
            ml9 ml9Var = loaVar.a;
            coa coaVar = loaVar.h;
            if (coaVar == null || coaVar.f == ml9Var.getCurrentWeight()) {
                return;
            }
            loaVar.h.f = ml9Var.getCurrentWeight();
            ml9Var.getPainting().k(loaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof a21) {
            loa loaVar = this.f;
            if (loaVar.h != null) {
                loaVar.a.getPainting().k(loaVar.h);
            }
        }
    }

    public void setDelegate(ll9 ll9Var) {
        this.a = ll9Var;
    }

    public void setUndoStore(ylc ylcVar) {
        this.b = ylcVar;
    }

    public void g(b21 b21Var) {
    }

    public void setQueue(xr3 xr3Var) {
    }
}
