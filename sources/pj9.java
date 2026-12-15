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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class pj9 extends TextureView {
    public boolean E;
    public oj9 a;
    public ijc b;
    public final c68 c;
    public nj9 d;
    public final lw5 e;
    public final lma f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public e21 y;

    public pj9(Context context, c68 c68Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = c68Var;
        c68Var.f = this;
        setSurfaceTextureListener(new lj9(this, cn0Var));
        this.e = new lw5(this);
        jj9 jj9Var = new jj9(this, (byte) 0);
        lma lmaVar = new lma();
        Paint paint = new Paint(1);
        lmaVar.c = paint;
        Paint paint2 = new Paint(1);
        lmaVar.d = paint2;
        Paint paint3 = new Paint(1);
        lmaVar.e = paint3;
        Paint paint4 = new Paint(1);
        lmaVar.f = paint4;
        Paint paint5 = new Paint(1);
        lmaVar.g = paint5;
        lmaVar.m = new ArrayList();
        lmaVar.n = new ArrayList();
        lmaVar.p = new float[2];
        lmaVar.a = this;
        lmaVar.b = jj9Var;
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
        this.f = lmaVar;
        c68Var.a = new jv8(this, (byte) 5);
    }

    public final void a() {
        jj9 jj9Var = new jj9(this, (byte) 2);
        lw5 lw5Var = this.e;
        lw5Var.g = new qp8(lw5Var.a.getPainting().g.a, 0.0d, 1.0d);
        lw5Var.l = true;
        lw5Var.a(new a21(), false, jj9Var);
    }

    public final void b() {
        pj9 pj9Var;
        lma lmaVar = this.f;
        if (lmaVar == null || (pj9Var = lmaVar.a) == null || pj9Var.getPainting() == null || lmaVar.h == null) {
            return;
        }
        c68 painting = pj9Var.getPainting();
        painting.f.f(new z58(painting, (byte) 0));
        lmaVar.m.clear();
        lmaVar.n.clear();
        lmaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof d21) {
            this.f.e();
        }
        nj9 nj9Var = this.d;
        if (nj9Var == null || !nj9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            nj9Var.postRunnable(new s47(nj9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            cg4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof d21) {
            lma lmaVar = this.f;
            Paint paint = lmaVar.c;
            ArrayList arrayList = lmaVar.m;
            pj9 pj9Var = lmaVar.a;
            if (pj9Var == null || pj9Var.getPainting() == null) {
                return;
            }
            iwa iwaVar = pj9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                kma kmaVar = (kma) arrayList.get(i);
                if (kmaVar.c && !kmaVar.b) {
                    lmaVar.b(canvas, iwaVar, kmaVar);
                }
            }
            cma cmaVar = lmaVar.h;
            if (cmaVar != null && cmaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (lmaVar.h.b / iwaVar.a) * canvas.getWidth(), (lmaVar.h.c / iwaVar.b) * canvas.getHeight());
            }
            cma cmaVar2 = lmaVar.h;
            if (cmaVar2 == null || cmaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (lmaVar.h.b / iwaVar.a), canvas.getHeight() * (lmaVar.h.c / iwaVar.b), canvas.getWidth() * (lmaVar.h.i / iwaVar.a), canvas.getHeight() * (lmaVar.h.j / iwaVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (lmaVar.h.d / iwaVar.a), canvas2.getHeight() * (lmaVar.h.e / iwaVar.b), canvas2.getWidth() * (lmaVar.h.i / iwaVar.a), canvas2.getHeight() * (lmaVar.h.j / iwaVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                kma kmaVar2 = (kma) arrayList.get(i2);
                if (kmaVar2.c && kmaVar2.b) {
                    lmaVar.b(canvas2, iwaVar, kmaVar2);
                }
            }
            cma cmaVar3 = lmaVar.h;
            if (cmaVar3 == null || cmaVar3.h == 0.0f) {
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
        nj9 nj9Var;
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
        if (motionEvent.getPointerCount() > 1 || (nj9Var = this.d) == null || !nj9Var.f || !nj9Var.h) {
            return;
        }
        kma kmaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof d21) {
            lma lmaVar = this.f;
            getScaleX();
            ArrayList arrayList = lmaVar.n;
            ArrayList arrayList2 = lmaVar.m;
            jj9 jj9Var = lmaVar.b;
            float[] fArr = lmaVar.p;
            pj9 pj9Var = lmaVar.a;
            if (pj9Var == null || pj9Var.getPainting() == null || lmaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = pj9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            lmaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            jj9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        lmaVar.k = null;
                        return;
                    }
                    return;
                }
                kma kmaVar2 = lmaVar.k;
                if (kmaVar2 == null) {
                    hma hmaVar = lmaVar.l;
                    if (hmaVar != null) {
                        if (hmaVar.b) {
                            lmaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + lmaVar.i;
                        hma hmaVar2 = lmaVar.l;
                        float f7 = f6 - hmaVar2.d;
                        float f8 = (fArr[1] + lmaVar.j) - hmaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            kma kmaVar3 = (kma) arrayList.get(i4);
                            kmaVar3.b(kmaVar3.d + f7, kmaVar3.e + f8);
                        }
                    }
                } else {
                    if (kmaVar2.b) {
                        lmaVar.d(false);
                    }
                    lmaVar.k.b(fArr[0] + lmaVar.i, fArr[1] + lmaVar.j);
                }
                pj9Var.getPainting().k(lmaVar.h);
                jj9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                kma kmaVar4 = (kma) arrayList2.get(i5);
                if (kmaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (kmaVar4.b) {
                        lmaVar.c(f4, f5, false);
                    }
                    double a = n4f.a(kmaVar4.d, kmaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < bm.M(40.0f) && (kmaVar == null || a < d)) {
                        kmaVar = kmaVar4;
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
            lmaVar.c(f4, f5, false);
            if (kmaVar == null) {
                cma cmaVar = lmaVar.h;
                if (cmaVar != null) {
                    if (cmaVar.a.n() == 0 || lmaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - lmaVar.h.c, 2.0d) + Math.pow(f - lmaVar.h.b, 2.0d));
                        cma cmaVar2 = lmaVar.h;
                    } else if (lmaVar.h.a.n() == i6 || lmaVar.h.a.n() == 3) {
                        cma cmaVar3 = lmaVar.h;
                        float f9 = cmaVar3.b;
                        float f10 = cmaVar3.d;
                        float f11 = cmaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = cmaVar3.c;
                        float f14 = cmaVar3.e;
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
                        if (lmaVar.h.a.n() == 3) {
                            cma cmaVar4 = lmaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, lma.a(f4, f5, cmaVar4.b, cmaVar4.c, cmaVar4.i, cmaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (lmaVar.h.a.n() == 4) {
                        iwa iwaVar = pj9Var.getPainting().g;
                        cma cmaVar5 = lmaVar.h;
                        float a2 = lma.a(f4, f5, cmaVar5.b, cmaVar5.c, cmaVar5.i, cmaVar5.j);
                        cma cmaVar6 = lmaVar.h;
                        if (Math.min(a2, lma.a(f4, f5, cmaVar6.d, cmaVar6.e, cmaVar6.i, cmaVar6.j)) - (lmaVar.h.f / 2.0f) < Math.min(iwaVar.a, iwaVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                lmaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            lmaVar.k = kmaVar;
            if (kmaVar != null) {
                if (kmaVar.b) {
                    lmaVar.c(f, f2, false);
                }
                kma kmaVar5 = lmaVar.k;
                lmaVar.i = kmaVar5.d - fArr[0];
                lmaVar.j = kmaVar5.e - fArr[1];
                return;
            }
            hma hmaVar3 = lmaVar.l;
            if (hmaVar3 != null) {
                if (hmaVar3.b) {
                    lmaVar.c(f, f2, false);
                }
                hma hmaVar4 = lmaVar.l;
                lmaVar.i = hmaVar4.d - fArr[0];
                lmaVar.j = hmaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final lw5 lw5Var = this.e;
        float scaleX = getScaleX();
        if (lw5Var.x != null || lw5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = lw5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = lw5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        lw5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - lw5Var.v;
        lw5Var.w = o4f.a(lw5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (lw5Var.a.getCurrentBrush() != null && (lw5Var.a.getCurrentBrush() instanceof x11)) {
            lw5Var.w = 1.0f - lw5Var.w;
        }
        lw5Var.v = System.currentTimeMillis();
        float f18 = lw5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, lw5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (lw5Var.a.getCurrentBrush() != null) {
                    f18 = (bm.U1(lw5Var.a.getCurrentBrush().i(), 1.0f, o4f.a(lw5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = lw5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                qp8 qp8Var = new qp8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (lw5Var.z) {
                            lw5Var.z = false;
                            return;
                        }
                        lw5Var.l = false;
                        lw5Var.s.c();
                        bm.r(lw5Var.y);
                        c68 painting = lw5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!lw5Var.e) {
                                oj9 oj9Var = lw5Var.a.a;
                                if (oj9Var == null || oj9Var.E()) {
                                    qp8Var.d = true;
                                    aa8 aa8Var = new aa8();
                                    Vector vector = new Vector();
                                    aa8Var.b = vector;
                                    vector.add(qp8Var);
                                    lw5Var.b(aa8Var);
                                }
                                lw5Var.n = 0;
                            } else if (lw5Var.n > 0) {
                                lw5Var.c(true, lw5Var.a.getCurrentBrush().i());
                                if (lw5Var.a.getCurrentBrush() instanceof x11) {
                                    final float f19 = lw5Var.k;
                                    final qp8 qp8Var2 = lw5Var.m[lw5Var.n - 1];
                                    qp8 qp8Var3 = lw5Var.h;
                                    double d9 = qp8Var3 == null ? d8 : qp8Var3.c;
                                    final float currentWeight = lw5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = lw5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    lw5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hw5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            lw5 lw5Var2 = lw5.this;
                                            lw5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            qp8 qp8Var4 = qp8Var2;
                                            double d12 = qp8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = qp8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            lw5Var2.b(new aa8(new qp8[]{new qp8(d16, d19, d20), new qp8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = qp8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            lw5Var2.b(new aa8(new qp8[]{new qp8((d23 * d24) + d22, (d24 * d25) + d17, d20), new qp8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                gy0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    lw5Var.r.addListener(new qx4((Object) lw5Var, (byte) 11));
                                    lw5Var.r.setDuration(240L);
                                    lw5Var.r.setInterpolator(f73.h);
                                    lw5Var.r.start();
                                }
                            }
                            lw5Var.a.getPainting().c(null, lw5Var.a.getCurrentColor(), true, new iw5(lw5Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new x58(painting, b2));
                            painting.L.addListener(new b68(painting, b2));
                            painting.L.setInterpolator(f73.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            gy0.n.a();
                        }
                        lw5Var.n = 0;
                        lw5Var.o = 0;
                        lw5Var.j = false;
                        lw5Var.b = false;
                        lw5Var.p = 0.0d;
                        lw5Var.q = 0.0d;
                        oj9 oj9Var2 = lw5Var.a.a;
                        if (oj9Var2 != null) {
                            oj9Var2.Y();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (lw5Var.z) {
                                lw5Var.z = false;
                                return;
                            }
                            lw5Var.l = false;
                            lw5Var.s.c();
                            c68 painting2 = lw5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new y58(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            bm.r(lw5Var.y);
                            c68 painting3 = lw5Var.a.getPainting();
                            painting3.f.f(new z58(painting3, b));
                            lw5Var.n = 0;
                            lw5Var.o = 0;
                            lw5Var.j = false;
                            lw5Var.b = false;
                            lw5Var.p = 0.0d;
                            lw5Var.q = 0.0d;
                            e21 e21Var = lw5Var.A;
                            if (e21Var != null) {
                                lw5Var.a.g(e21Var);
                                lw5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (lw5Var.z) {
                    if (!lw5Var.b) {
                        lw5Var.b = true;
                        lw5Var.e = false;
                        lw5Var.c = true;
                        lw5Var.g = qp8Var;
                        lw5Var.d = System.currentTimeMillis();
                        lw5Var.m[0] = qp8Var;
                        lw5Var.n = 1;
                        lw5Var.o = 1;
                        lw5Var.j = false;
                        lw5Var.f = true;
                        lw5Var.l = true;
                        bm.g3(lw5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = qp8Var.a(lw5Var.g);
                    if (a3 >= bm.M(5.0f) / scaleX) {
                        if (lw5Var.l && (a3 > bm.M(6.0f) / scaleX || lw5Var.n > 4)) {
                            lw5Var.l = false;
                            bm.r(lw5Var.y);
                        }
                        if (!lw5Var.e) {
                            oj9 oj9Var3 = lw5Var.a.a;
                            if (oj9Var3 != null) {
                                oj9Var3.h0();
                            }
                            lw5Var.e = true;
                            if (z && (lw5Var.a.getCurrentBrush() instanceof c21)) {
                                lw5Var.A = lw5Var.a.getCurrentBrush();
                                lw5Var.a.g((e21) ds1.p(1, e21.a));
                            }
                        }
                        lw5Var.m[lw5Var.n] = qp8Var;
                        if (lw5Var.a.getPainting() == null || !lw5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - lw5Var.d > 3000) {
                                lw5Var.s.c();
                                c68 painting4 = lw5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new y58(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((lw5Var.a.getCurrentBrush() instanceof c21) || (lw5Var.a.getCurrentBrush() instanceof z11)) {
                                gma gmaVar = lw5Var.s;
                                boolean z3 = a3 > ((float) bm.M(6.0f)) / scaleX;
                                synchronized (gmaVar) {
                                    gmaVar.b.add(new ema(d6, d7));
                                    z2 = gmaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    ur3 ur3Var = gma.m;
                                    dma dmaVar = gmaVar.l;
                                    AtomicBoolean atomicBoolean = gmaVar.k;
                                    if (!gmaVar.j.get()) {
                                        if (atomicBoolean.get() && !gmaVar.d && z3) {
                                            ur3Var.cancelRunnable(dmaVar);
                                            ur3Var.postRunnable(dmaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            ur3Var.postRunnable(dmaVar, 150L);
                                            i = lw5Var.n + r5;
                                            lw5Var.n = i;
                                            lw5Var.o += r5;
                                            if (i == 3) {
                                                qp8[] qp8VarArr = lw5Var.m;
                                                qp8 qp8Var4 = qp8VarArr[2];
                                                double d11 = qp8Var4.b;
                                                qp8 qp8Var5 = qp8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - qp8Var5.b, qp8Var4.a - qp8Var5.a);
                                                if (lw5Var.j) {
                                                    float a4 = o4f.a(a3 / (bm.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = lw5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        lw5Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), dt8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    lw5Var.k = atan2;
                                                    lw5Var.j = r5;
                                                }
                                                lw5Var.c(false, lw5Var.a.getCurrentBrush().i());
                                            }
                                            lw5Var.g = qp8Var;
                                            if (a3 > bm.M(8.0f) / scaleX) {
                                                lw5Var.h = qp8Var;
                                            }
                                            lw5Var.w = o4f.a((currentTimeMillis / 75.0f) + lw5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = lw5Var.n + r5;
                        lw5Var.n = i;
                        lw5Var.o += r5;
                        if (i == 3) {
                        }
                        lw5Var.g = qp8Var;
                        if (a3 > bm.M(8.0f) / scaleX) {
                        }
                        lw5Var.w = o4f.a((currentTimeMillis / 75.0f) + lw5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (lw5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = lw5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        qp8 qp8Var6 = new qp8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (lw5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        nj9 nj9Var = this.d;
        if (nj9Var == null) {
            return;
        }
        nj9Var.postRunnable(new xz8((Object) this, (Object) runnable, (byte) 28));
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

    public c68 getPainting() {
        return this.c;
    }

    public ijc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new jj9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        c68 c68Var = this.c;
        float width = c68Var != null ? getWidth() / c68Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        iwa iwaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-iwaVar.a) / 2.0f, (-iwaVar.b) / 2.0f);
        if (this.y instanceof d21) {
            lma lmaVar = this.f;
            lmaVar.getClass();
            Matrix matrix2 = new Matrix();
            lmaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            lw5 lw5Var = this.e;
            lw5Var.getClass();
            Matrix matrix3 = new Matrix();
            lw5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        nj9 nj9Var = this.d;
        c68Var.y = sye.c(sye.b(nj9Var.n, nj9Var.r), sye.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(e21 e21Var) {
        boolean z = this.y instanceof d21;
        lma lmaVar = this.f;
        if (z) {
            lmaVar.e();
        }
        this.y = e21Var;
        i();
        this.c.q(this.y);
        e21 e21Var2 = this.y;
        if (e21Var2 instanceof d21) {
            int n = ((d21) e21Var2).n();
            ArrayList arrayList = lmaVar.n;
            ArrayList arrayList2 = lmaVar.m;
            pj9 pj9Var = lmaVar.a;
            if (pj9Var == null || pj9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            lmaVar.h = new cma(d21.o(n));
            iwa iwaVar = pj9Var.getPainting().g;
            cma cmaVar = lmaVar.h;
            float f = iwaVar.a;
            cmaVar.b = f / 2.0f;
            float f2 = iwaVar.b;
            cmaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            cmaVar.e = min;
            cmaVar.d = min;
            lmaVar.h.f = pj9Var.getCurrentWeight();
            lmaVar.h.g = bm.M(32.0f);
            lmaVar.h.l = rf8.e(glc.t0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (lmaVar.h.a.n() == 4) {
                cma cmaVar2 = lmaVar.h;
                float f3 = iwaVar.a / 2.0f;
                cmaVar2.d = f3;
                cmaVar2.b = f3;
                cmaVar2.i = f3 + 1.0f;
                float f4 = iwaVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                cmaVar2.c = f6;
                float f7 = f4 / 2.0f;
                cmaVar2.j = f7;
                cmaVar2.e = f5 * 2.0f;
                cmaVar2.k = Math.abs(f6 - f7);
                hma hmaVar = new hma(lmaVar, b3);
                arrayList2.add(hmaVar);
                ima imaVar = new ima(lmaVar, hmaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(imaVar);
                arrayList.add(imaVar);
                ima imaVar2 = new ima(lmaVar, hmaVar, b2);
                arrayList2.add(imaVar2);
                arrayList.add(imaVar2);
            }
            if (lmaVar.h.a.n() == 0) {
                arrayList2.add(new hma(lmaVar, b2));
            }
            byte b4 = 2;
            if (lmaVar.h.a.n() == 2) {
                arrayList2.add(new hma(lmaVar, b4));
            }
            byte b5 = 3;
            if (lmaVar.h.a.n() == 1 || lmaVar.h.a.n() == 3) {
                arrayList2.add(new jma(lmaVar, lmaVar.h, false, false));
                arrayList2.add(new jma(lmaVar, lmaVar.h, true, false));
                arrayList2.add(new jma(lmaVar, lmaVar.h, false, true));
                arrayList2.add(new jma(lmaVar, lmaVar.h, true, true));
                arrayList2.add(new hma(lmaVar, b5, objArr == true ? 1 : 0));
            }
            if (lmaVar.h.a.n() == 3) {
                cma cmaVar3 = lmaVar.h;
                cmaVar3.i = (cmaVar3.d * 0.8f) + cmaVar3.b;
                cmaVar3.j = (cmaVar3.e * 1.2f) + cmaVar3.c + cmaVar3.f;
                hma hmaVar2 = new hma(lmaVar, b);
                arrayList2.add(hmaVar2);
                hmaVar2.b = false;
                arrayList.add(hmaVar2);
            }
            lmaVar.l = new hma(lmaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (lmaVar.h.a.n() != 4) {
                lmaVar.l.c = false;
            }
            hma hmaVar3 = lmaVar.l;
            hmaVar3.b = false;
            arrayList.add(hmaVar3);
            arrayList2.add(lmaVar.l);
            pj9Var.getPainting().k(lmaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = o40.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof d21) {
            lma lmaVar = this.f;
            pj9 pj9Var = lmaVar.a;
            cma cmaVar = lmaVar.h;
            if (cmaVar == null || cmaVar.f == pj9Var.getCurrentWeight()) {
                return;
            }
            lmaVar.h.f = pj9Var.getCurrentWeight();
            pj9Var.getPainting().k(lmaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof d21) {
            lma lmaVar = this.f;
            if (lmaVar.h != null) {
                lmaVar.a.getPainting().k(lmaVar.h);
            }
        }
    }

    public void setDelegate(oj9 oj9Var) {
        this.a = oj9Var;
    }

    public void setUndoStore(ijc ijcVar) {
        this.b = ijcVar;
    }

    public void g(e21 e21Var) {
    }

    public void setQueue(ur3 ur3Var) {
    }
}
