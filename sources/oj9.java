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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class oj9 extends TextureView {
    public boolean E;
    public nj9 a;
    public gjc b;
    public final b68 c;
    public mj9 d;
    public final kw5 e;
    public final kma f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public e21 y;

    public oj9(Context context, b68 b68Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = b68Var;
        b68Var.f = this;
        setSurfaceTextureListener(new kj9(this, cn0Var));
        this.e = new kw5(this);
        ij9 ij9Var = new ij9(this, (byte) 0);
        kma kmaVar = new kma();
        Paint paint = new Paint(1);
        kmaVar.c = paint;
        Paint paint2 = new Paint(1);
        kmaVar.d = paint2;
        Paint paint3 = new Paint(1);
        kmaVar.e = paint3;
        Paint paint4 = new Paint(1);
        kmaVar.f = paint4;
        Paint paint5 = new Paint(1);
        kmaVar.g = paint5;
        kmaVar.m = new ArrayList();
        kmaVar.n = new ArrayList();
        kmaVar.p = new float[2];
        kmaVar.a = this;
        kmaVar.b = ij9Var;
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
        this.f = kmaVar;
        b68Var.a = new iv8(this, (byte) 5);
    }

    public final void a() {
        ij9 ij9Var = new ij9(this, (byte) 2);
        kw5 kw5Var = this.e;
        kw5Var.g = new pp8(kw5Var.a.getPainting().g.a, 0.0d, 1.0d);
        kw5Var.l = true;
        kw5Var.a(new a21(), false, ij9Var);
    }

    public final void b() {
        oj9 oj9Var;
        kma kmaVar = this.f;
        if (kmaVar == null || (oj9Var = kmaVar.a) == null || oj9Var.getPainting() == null || kmaVar.h == null) {
            return;
        }
        b68 painting = oj9Var.getPainting();
        painting.f.f(new y58(painting, (byte) 0));
        kmaVar.m.clear();
        kmaVar.n.clear();
        kmaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof d21) {
            this.f.e();
        }
        mj9 mj9Var = this.d;
        if (mj9Var == null || !mj9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            mj9Var.postRunnable(new r47(mj9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            bg4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof d21) {
            kma kmaVar = this.f;
            Paint paint = kmaVar.c;
            ArrayList arrayList = kmaVar.m;
            oj9 oj9Var = kmaVar.a;
            if (oj9Var == null || oj9Var.getPainting() == null) {
                return;
            }
            hwa hwaVar = oj9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                jma jmaVar = (jma) arrayList.get(i);
                if (jmaVar.c && !jmaVar.b) {
                    kmaVar.b(canvas, hwaVar, jmaVar);
                }
            }
            bma bmaVar = kmaVar.h;
            if (bmaVar != null && bmaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (kmaVar.h.b / hwaVar.a) * canvas.getWidth(), (kmaVar.h.c / hwaVar.b) * canvas.getHeight());
            }
            bma bmaVar2 = kmaVar.h;
            if (bmaVar2 == null || bmaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (kmaVar.h.b / hwaVar.a), canvas.getHeight() * (kmaVar.h.c / hwaVar.b), canvas.getWidth() * (kmaVar.h.i / hwaVar.a), canvas.getHeight() * (kmaVar.h.j / hwaVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (kmaVar.h.d / hwaVar.a), canvas2.getHeight() * (kmaVar.h.e / hwaVar.b), canvas2.getWidth() * (kmaVar.h.i / hwaVar.a), canvas2.getHeight() * (kmaVar.h.j / hwaVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                jma jmaVar2 = (jma) arrayList.get(i2);
                if (jmaVar2.c && jmaVar2.b) {
                    kmaVar.b(canvas2, hwaVar, jmaVar2);
                }
            }
            bma bmaVar3 = kmaVar.h;
            if (bmaVar3 == null || bmaVar3.h == 0.0f) {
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
        mj9 mj9Var;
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
        if (motionEvent.getPointerCount() > 1 || (mj9Var = this.d) == null || !mj9Var.f || !mj9Var.h) {
            return;
        }
        jma jmaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof d21) {
            kma kmaVar = this.f;
            getScaleX();
            ArrayList arrayList = kmaVar.n;
            ArrayList arrayList2 = kmaVar.m;
            ij9 ij9Var = kmaVar.b;
            float[] fArr = kmaVar.p;
            oj9 oj9Var = kmaVar.a;
            if (oj9Var == null || oj9Var.getPainting() == null || kmaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = oj9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            kmaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            ij9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        kmaVar.k = null;
                        return;
                    }
                    return;
                }
                jma jmaVar2 = kmaVar.k;
                if (jmaVar2 == null) {
                    gma gmaVar = kmaVar.l;
                    if (gmaVar != null) {
                        if (gmaVar.b) {
                            kmaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + kmaVar.i;
                        gma gmaVar2 = kmaVar.l;
                        float f7 = f6 - gmaVar2.d;
                        float f8 = (fArr[1] + kmaVar.j) - gmaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            jma jmaVar3 = (jma) arrayList.get(i4);
                            jmaVar3.b(jmaVar3.d + f7, jmaVar3.e + f8);
                        }
                    }
                } else {
                    if (jmaVar2.b) {
                        kmaVar.d(false);
                    }
                    kmaVar.k.b(fArr[0] + kmaVar.i, fArr[1] + kmaVar.j);
                }
                oj9Var.getPainting().k(kmaVar.h);
                ij9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                jma jmaVar4 = (jma) arrayList2.get(i5);
                if (jmaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (jmaVar4.b) {
                        kmaVar.c(f4, f5, false);
                    }
                    double a = l4f.a(jmaVar4.d, jmaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < bm.M(40.0f) && (jmaVar == null || a < d)) {
                        jmaVar = jmaVar4;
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
            kmaVar.c(f4, f5, false);
            if (jmaVar == null) {
                bma bmaVar = kmaVar.h;
                if (bmaVar != null) {
                    if (bmaVar.a.n() == 0 || kmaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - kmaVar.h.c, 2.0d) + Math.pow(f - kmaVar.h.b, 2.0d));
                        bma bmaVar2 = kmaVar.h;
                    } else if (kmaVar.h.a.n() == i6 || kmaVar.h.a.n() == 3) {
                        bma bmaVar3 = kmaVar.h;
                        float f9 = bmaVar3.b;
                        float f10 = bmaVar3.d;
                        float f11 = bmaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = bmaVar3.c;
                        float f14 = bmaVar3.e;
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
                        if (kmaVar.h.a.n() == 3) {
                            bma bmaVar4 = kmaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, kma.a(f4, f5, bmaVar4.b, bmaVar4.c, bmaVar4.i, bmaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (kmaVar.h.a.n() == 4) {
                        hwa hwaVar = oj9Var.getPainting().g;
                        bma bmaVar5 = kmaVar.h;
                        float a2 = kma.a(f4, f5, bmaVar5.b, bmaVar5.c, bmaVar5.i, bmaVar5.j);
                        bma bmaVar6 = kmaVar.h;
                        if (Math.min(a2, kma.a(f4, f5, bmaVar6.d, bmaVar6.e, bmaVar6.i, bmaVar6.j)) - (kmaVar.h.f / 2.0f) < Math.min(hwaVar.a, hwaVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                kmaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            kmaVar.k = jmaVar;
            if (jmaVar != null) {
                if (jmaVar.b) {
                    kmaVar.c(f, f2, false);
                }
                jma jmaVar5 = kmaVar.k;
                kmaVar.i = jmaVar5.d - fArr[0];
                kmaVar.j = jmaVar5.e - fArr[1];
                return;
            }
            gma gmaVar3 = kmaVar.l;
            if (gmaVar3 != null) {
                if (gmaVar3.b) {
                    kmaVar.c(f, f2, false);
                }
                gma gmaVar4 = kmaVar.l;
                kmaVar.i = gmaVar4.d - fArr[0];
                kmaVar.j = gmaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final kw5 kw5Var = this.e;
        float scaleX = getScaleX();
        if (kw5Var.x != null || kw5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = kw5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = kw5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        kw5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - kw5Var.v;
        kw5Var.w = m4f.a(kw5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (kw5Var.a.getCurrentBrush() != null && (kw5Var.a.getCurrentBrush() instanceof x11)) {
            kw5Var.w = 1.0f - kw5Var.w;
        }
        kw5Var.v = System.currentTimeMillis();
        float f18 = kw5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, kw5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (kw5Var.a.getCurrentBrush() != null) {
                    f18 = (bm.U1(kw5Var.a.getCurrentBrush().i(), 1.0f, m4f.a(kw5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = kw5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                pp8 pp8Var = new pp8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (kw5Var.z) {
                            kw5Var.z = false;
                            return;
                        }
                        kw5Var.l = false;
                        kw5Var.s.c();
                        bm.r(kw5Var.y);
                        b68 painting = kw5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!kw5Var.e) {
                                nj9 nj9Var = kw5Var.a.a;
                                if (nj9Var == null || nj9Var.E()) {
                                    pp8Var.d = true;
                                    z98 z98Var = new z98();
                                    Vector vector = new Vector();
                                    z98Var.b = vector;
                                    vector.add(pp8Var);
                                    kw5Var.b(z98Var);
                                }
                                kw5Var.n = 0;
                            } else if (kw5Var.n > 0) {
                                kw5Var.c(true, kw5Var.a.getCurrentBrush().i());
                                if (kw5Var.a.getCurrentBrush() instanceof x11) {
                                    final float f19 = kw5Var.k;
                                    final pp8 pp8Var2 = kw5Var.m[kw5Var.n - 1];
                                    pp8 pp8Var3 = kw5Var.h;
                                    double d9 = pp8Var3 == null ? d8 : pp8Var3.c;
                                    final float currentWeight = kw5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = kw5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    kw5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: gw5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            kw5 kw5Var2 = kw5.this;
                                            kw5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            pp8 pp8Var4 = pp8Var2;
                                            double d12 = pp8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = pp8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            kw5Var2.b(new z98(new pp8[]{new pp8(d16, d19, d20), new pp8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = pp8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            kw5Var2.b(new z98(new pp8[]{new pp8((d23 * d24) + d22, (d24 * d25) + d17, d20), new pp8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                gy0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    kw5Var.r.addListener(new px4((Object) kw5Var, (byte) 11));
                                    kw5Var.r.setDuration(240L);
                                    kw5Var.r.setInterpolator(f73.h);
                                    kw5Var.r.start();
                                }
                            }
                            kw5Var.a.getPainting().c(null, kw5Var.a.getCurrentColor(), true, new hw5(kw5Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new w58(painting, b2));
                            painting.L.addListener(new a68(painting, b2));
                            painting.L.setInterpolator(f73.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            gy0.n.a();
                        }
                        kw5Var.n = 0;
                        kw5Var.o = 0;
                        kw5Var.j = false;
                        kw5Var.b = false;
                        kw5Var.p = 0.0d;
                        kw5Var.q = 0.0d;
                        nj9 nj9Var2 = kw5Var.a.a;
                        if (nj9Var2 != null) {
                            nj9Var2.Y();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (kw5Var.z) {
                                kw5Var.z = false;
                                return;
                            }
                            kw5Var.l = false;
                            kw5Var.s.c();
                            b68 painting2 = kw5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new x58(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            bm.r(kw5Var.y);
                            b68 painting3 = kw5Var.a.getPainting();
                            painting3.f.f(new y58(painting3, b));
                            kw5Var.n = 0;
                            kw5Var.o = 0;
                            kw5Var.j = false;
                            kw5Var.b = false;
                            kw5Var.p = 0.0d;
                            kw5Var.q = 0.0d;
                            e21 e21Var = kw5Var.A;
                            if (e21Var != null) {
                                kw5Var.a.g(e21Var);
                                kw5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (kw5Var.z) {
                    if (!kw5Var.b) {
                        kw5Var.b = true;
                        kw5Var.e = false;
                        kw5Var.c = true;
                        kw5Var.g = pp8Var;
                        kw5Var.d = System.currentTimeMillis();
                        kw5Var.m[0] = pp8Var;
                        kw5Var.n = 1;
                        kw5Var.o = 1;
                        kw5Var.j = false;
                        kw5Var.f = true;
                        kw5Var.l = true;
                        bm.g3(kw5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = pp8Var.a(kw5Var.g);
                    if (a3 >= bm.M(5.0f) / scaleX) {
                        if (kw5Var.l && (a3 > bm.M(6.0f) / scaleX || kw5Var.n > 4)) {
                            kw5Var.l = false;
                            bm.r(kw5Var.y);
                        }
                        if (!kw5Var.e) {
                            nj9 nj9Var3 = kw5Var.a.a;
                            if (nj9Var3 != null) {
                                nj9Var3.h0();
                            }
                            kw5Var.e = true;
                            if (z && (kw5Var.a.getCurrentBrush() instanceof c21)) {
                                kw5Var.A = kw5Var.a.getCurrentBrush();
                                kw5Var.a.g((e21) ds1.p(1, e21.a));
                            }
                        }
                        kw5Var.m[kw5Var.n] = pp8Var;
                        if (kw5Var.a.getPainting() == null || !kw5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - kw5Var.d > 3000) {
                                kw5Var.s.c();
                                b68 painting4 = kw5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new x58(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((kw5Var.a.getCurrentBrush() instanceof c21) || (kw5Var.a.getCurrentBrush() instanceof z11)) {
                                fma fmaVar = kw5Var.s;
                                boolean z3 = a3 > ((float) bm.M(6.0f)) / scaleX;
                                synchronized (fmaVar) {
                                    fmaVar.b.add(new dma(d6, d7));
                                    z2 = fmaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    tr3 tr3Var = fma.m;
                                    cma cmaVar = fmaVar.l;
                                    AtomicBoolean atomicBoolean = fmaVar.k;
                                    if (!fmaVar.j.get()) {
                                        if (atomicBoolean.get() && !fmaVar.d && z3) {
                                            tr3Var.cancelRunnable(cmaVar);
                                            tr3Var.postRunnable(cmaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            tr3Var.postRunnable(cmaVar, 150L);
                                            i = kw5Var.n + r5;
                                            kw5Var.n = i;
                                            kw5Var.o += r5;
                                            if (i == 3) {
                                                pp8[] pp8VarArr = kw5Var.m;
                                                pp8 pp8Var4 = pp8VarArr[2];
                                                double d11 = pp8Var4.b;
                                                pp8 pp8Var5 = pp8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - pp8Var5.b, pp8Var4.a - pp8Var5.a);
                                                if (kw5Var.j) {
                                                    float a4 = m4f.a(a3 / (bm.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = kw5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        kw5Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), ct8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    kw5Var.k = atan2;
                                                    kw5Var.j = r5;
                                                }
                                                kw5Var.c(false, kw5Var.a.getCurrentBrush().i());
                                            }
                                            kw5Var.g = pp8Var;
                                            if (a3 > bm.M(8.0f) / scaleX) {
                                                kw5Var.h = pp8Var;
                                            }
                                            kw5Var.w = m4f.a((currentTimeMillis / 75.0f) + kw5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = kw5Var.n + r5;
                        kw5Var.n = i;
                        kw5Var.o += r5;
                        if (i == 3) {
                        }
                        kw5Var.g = pp8Var;
                        if (a3 > bm.M(8.0f) / scaleX) {
                        }
                        kw5Var.w = m4f.a((currentTimeMillis / 75.0f) + kw5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (kw5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = kw5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        pp8 pp8Var6 = new pp8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (kw5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        mj9 mj9Var = this.d;
        if (mj9Var == null) {
            return;
        }
        mj9Var.postRunnable(new wz8((Object) this, (Object) runnable, (byte) 28));
    }

    public e21 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public b68 getPainting() {
        return this.c;
    }

    public gjc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new ij9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        b68 b68Var = this.c;
        float width = b68Var != null ? getWidth() / b68Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        hwa hwaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-hwaVar.a) / 2.0f, (-hwaVar.b) / 2.0f);
        if (this.y instanceof d21) {
            kma kmaVar = this.f;
            kmaVar.getClass();
            Matrix matrix2 = new Matrix();
            kmaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            kw5 kw5Var = this.e;
            kw5Var.getClass();
            Matrix matrix3 = new Matrix();
            kw5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        mj9 mj9Var = this.d;
        b68Var.y = qye.c(qye.b(mj9Var.n, mj9Var.r), qye.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(e21 e21Var) {
        boolean z = this.y instanceof d21;
        kma kmaVar = this.f;
        if (z) {
            kmaVar.e();
        }
        this.y = e21Var;
        i();
        this.c.q(this.y);
        e21 e21Var2 = this.y;
        if (e21Var2 instanceof d21) {
            int n = ((d21) e21Var2).n();
            ArrayList arrayList = kmaVar.n;
            ArrayList arrayList2 = kmaVar.m;
            oj9 oj9Var = kmaVar.a;
            if (oj9Var == null || oj9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            kmaVar.h = new bma(d21.o(n));
            hwa hwaVar = oj9Var.getPainting().g;
            bma bmaVar = kmaVar.h;
            float f = hwaVar.a;
            bmaVar.b = f / 2.0f;
            float f2 = hwaVar.b;
            bmaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            bmaVar.e = min;
            bmaVar.d = min;
            kmaVar.h.f = oj9Var.getCurrentWeight();
            kmaVar.h.g = bm.M(32.0f);
            kmaVar.h.l = qf8.e(dlc.t0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (kmaVar.h.a.n() == 4) {
                bma bmaVar2 = kmaVar.h;
                float f3 = hwaVar.a / 2.0f;
                bmaVar2.d = f3;
                bmaVar2.b = f3;
                bmaVar2.i = f3 + 1.0f;
                float f4 = hwaVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                bmaVar2.c = f6;
                float f7 = f4 / 2.0f;
                bmaVar2.j = f7;
                bmaVar2.e = f5 * 2.0f;
                bmaVar2.k = Math.abs(f6 - f7);
                gma gmaVar = new gma(kmaVar, b3);
                arrayList2.add(gmaVar);
                hma hmaVar = new hma(kmaVar, gmaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(hmaVar);
                arrayList.add(hmaVar);
                hma hmaVar2 = new hma(kmaVar, gmaVar, b2);
                arrayList2.add(hmaVar2);
                arrayList.add(hmaVar2);
            }
            if (kmaVar.h.a.n() == 0) {
                arrayList2.add(new gma(kmaVar, b2));
            }
            byte b4 = 2;
            if (kmaVar.h.a.n() == 2) {
                arrayList2.add(new gma(kmaVar, b4));
            }
            byte b5 = 3;
            if (kmaVar.h.a.n() == 1 || kmaVar.h.a.n() == 3) {
                arrayList2.add(new ima(kmaVar, kmaVar.h, false, false));
                arrayList2.add(new ima(kmaVar, kmaVar.h, true, false));
                arrayList2.add(new ima(kmaVar, kmaVar.h, false, true));
                arrayList2.add(new ima(kmaVar, kmaVar.h, true, true));
                arrayList2.add(new gma(kmaVar, b5, objArr == true ? 1 : 0));
            }
            if (kmaVar.h.a.n() == 3) {
                bma bmaVar3 = kmaVar.h;
                bmaVar3.i = (bmaVar3.d * 0.8f) + bmaVar3.b;
                bmaVar3.j = (bmaVar3.e * 1.2f) + bmaVar3.c + bmaVar3.f;
                gma gmaVar2 = new gma(kmaVar, b);
                arrayList2.add(gmaVar2);
                gmaVar2.b = false;
                arrayList.add(gmaVar2);
            }
            kmaVar.l = new gma(kmaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (kmaVar.h.a.n() != 4) {
                kmaVar.l.c = false;
            }
            gma gmaVar3 = kmaVar.l;
            gmaVar3.b = false;
            arrayList.add(gmaVar3);
            arrayList2.add(kmaVar.l);
            oj9Var.getPainting().k(kmaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = o40.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof d21) {
            kma kmaVar = this.f;
            oj9 oj9Var = kmaVar.a;
            bma bmaVar = kmaVar.h;
            if (bmaVar == null || bmaVar.f == oj9Var.getCurrentWeight()) {
                return;
            }
            kmaVar.h.f = oj9Var.getCurrentWeight();
            oj9Var.getPainting().k(kmaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof d21) {
            kma kmaVar = this.f;
            if (kmaVar.h != null) {
                kmaVar.a.getPainting().k(kmaVar.h);
            }
        }
    }

    public void setDelegate(nj9 nj9Var) {
        this.a = nj9Var;
    }

    public void setUndoStore(gjc gjcVar) {
        this.b = gjcVar;
    }

    public void g(e21 e21Var) {
    }

    public void setQueue(tr3 tr3Var) {
    }
}
