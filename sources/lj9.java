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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class lj9 extends TextureView {
    public boolean E;
    public kj9 a;
    public zic b;
    public final y58 c;
    public jj9 d;
    public final iw5 e;
    public final hma f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public e21 y;

    public lj9(Context context, y58 y58Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = y58Var;
        y58Var.f = this;
        setSurfaceTextureListener(new hj9(this, cn0Var));
        this.e = new iw5(this);
        fj9 fj9Var = new fj9(this, (byte) 0);
        hma hmaVar = new hma();
        Paint paint = new Paint(1);
        hmaVar.c = paint;
        Paint paint2 = new Paint(1);
        hmaVar.d = paint2;
        Paint paint3 = new Paint(1);
        hmaVar.e = paint3;
        Paint paint4 = new Paint(1);
        hmaVar.f = paint4;
        Paint paint5 = new Paint(1);
        hmaVar.g = paint5;
        hmaVar.m = new ArrayList();
        hmaVar.n = new ArrayList();
        hmaVar.p = new float[2];
        hmaVar.a = this;
        hmaVar.b = fj9Var;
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
        this.f = hmaVar;
        y58Var.a = new fv8(this, (byte) 5);
    }

    public final void a() {
        fj9 fj9Var = new fj9(this, (byte) 2);
        iw5 iw5Var = this.e;
        iw5Var.g = new mp8(iw5Var.a.getPainting().g.a, 0.0d, 1.0d);
        iw5Var.l = true;
        iw5Var.a(new a21(), false, fj9Var);
    }

    public final void b() {
        lj9 lj9Var;
        hma hmaVar = this.f;
        if (hmaVar == null || (lj9Var = hmaVar.a) == null || lj9Var.getPainting() == null || hmaVar.h == null) {
            return;
        }
        y58 painting = lj9Var.getPainting();
        painting.f.f(new v58(painting, (byte) 0));
        hmaVar.m.clear();
        hmaVar.n.clear();
        hmaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof d21) {
            this.f.e();
        }
        jj9 jj9Var = this.d;
        if (jj9Var == null || !jj9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            jj9Var.postRunnable(new o47(jj9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof d21) {
            hma hmaVar = this.f;
            Paint paint = hmaVar.c;
            ArrayList arrayList = hmaVar.m;
            lj9 lj9Var = hmaVar.a;
            if (lj9Var == null || lj9Var.getPainting() == null) {
                return;
            }
            ewa ewaVar = lj9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                gma gmaVar = (gma) arrayList.get(i);
                if (gmaVar.c && !gmaVar.b) {
                    hmaVar.b(canvas, ewaVar, gmaVar);
                }
            }
            yla ylaVar = hmaVar.h;
            if (ylaVar != null && ylaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (hmaVar.h.b / ewaVar.a) * canvas.getWidth(), (hmaVar.h.c / ewaVar.b) * canvas.getHeight());
            }
            yla ylaVar2 = hmaVar.h;
            if (ylaVar2 == null || ylaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (hmaVar.h.b / ewaVar.a), canvas.getHeight() * (hmaVar.h.c / ewaVar.b), canvas.getWidth() * (hmaVar.h.i / ewaVar.a), canvas.getHeight() * (hmaVar.h.j / ewaVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (hmaVar.h.d / ewaVar.a), canvas2.getHeight() * (hmaVar.h.e / ewaVar.b), canvas2.getWidth() * (hmaVar.h.i / ewaVar.a), canvas2.getHeight() * (hmaVar.h.j / ewaVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                gma gmaVar2 = (gma) arrayList.get(i2);
                if (gmaVar2.c && gmaVar2.b) {
                    hmaVar.b(canvas2, ewaVar, gmaVar2);
                }
            }
            yla ylaVar3 = hmaVar.h;
            if (ylaVar3 == null || ylaVar3.h == 0.0f) {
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
        jj9 jj9Var;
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
        if (motionEvent.getPointerCount() > 1 || (jj9Var = this.d) == null || !jj9Var.f || !jj9Var.h) {
            return;
        }
        gma gmaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof d21) {
            hma hmaVar = this.f;
            getScaleX();
            ArrayList arrayList = hmaVar.n;
            ArrayList arrayList2 = hmaVar.m;
            fj9 fj9Var = hmaVar.b;
            float[] fArr = hmaVar.p;
            lj9 lj9Var = hmaVar.a;
            if (lj9Var == null || lj9Var.getPainting() == null || hmaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = lj9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            hmaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            fj9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        hmaVar.k = null;
                        return;
                    }
                    return;
                }
                gma gmaVar2 = hmaVar.k;
                if (gmaVar2 == null) {
                    dma dmaVar = hmaVar.l;
                    if (dmaVar != null) {
                        if (dmaVar.b) {
                            hmaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + hmaVar.i;
                        dma dmaVar2 = hmaVar.l;
                        float f7 = f6 - dmaVar2.d;
                        float f8 = (fArr[1] + hmaVar.j) - dmaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            gma gmaVar3 = (gma) arrayList.get(i4);
                            gmaVar3.b(gmaVar3.d + f7, gmaVar3.e + f8);
                        }
                    }
                } else {
                    if (gmaVar2.b) {
                        hmaVar.d(false);
                    }
                    hmaVar.k.b(fArr[0] + hmaVar.i, fArr[1] + hmaVar.j);
                }
                lj9Var.getPainting().k(hmaVar.h);
                fj9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                gma gmaVar4 = (gma) arrayList2.get(i5);
                if (gmaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (gmaVar4.b) {
                        hmaVar.c(f4, f5, false);
                    }
                    double a = b4f.a(gmaVar4.d, gmaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < bm.M(40.0f) && (gmaVar == null || a < d)) {
                        gmaVar = gmaVar4;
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
            hmaVar.c(f4, f5, false);
            if (gmaVar == null) {
                yla ylaVar = hmaVar.h;
                if (ylaVar != null) {
                    if (ylaVar.a.n() == 0 || hmaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - hmaVar.h.c, 2.0d) + Math.pow(f - hmaVar.h.b, 2.0d));
                        yla ylaVar2 = hmaVar.h;
                    } else if (hmaVar.h.a.n() == i6 || hmaVar.h.a.n() == 3) {
                        yla ylaVar3 = hmaVar.h;
                        float f9 = ylaVar3.b;
                        float f10 = ylaVar3.d;
                        float f11 = ylaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = ylaVar3.c;
                        float f14 = ylaVar3.e;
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
                        if (hmaVar.h.a.n() == 3) {
                            yla ylaVar4 = hmaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, hma.a(f4, f5, ylaVar4.b, ylaVar4.c, ylaVar4.i, ylaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (hmaVar.h.a.n() == 4) {
                        ewa ewaVar = lj9Var.getPainting().g;
                        yla ylaVar5 = hmaVar.h;
                        float a2 = hma.a(f4, f5, ylaVar5.b, ylaVar5.c, ylaVar5.i, ylaVar5.j);
                        yla ylaVar6 = hmaVar.h;
                        if (Math.min(a2, hma.a(f4, f5, ylaVar6.d, ylaVar6.e, ylaVar6.i, ylaVar6.j)) - (hmaVar.h.f / 2.0f) < Math.min(ewaVar.a, ewaVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                hmaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            hmaVar.k = gmaVar;
            if (gmaVar != null) {
                if (gmaVar.b) {
                    hmaVar.c(f, f2, false);
                }
                gma gmaVar5 = hmaVar.k;
                hmaVar.i = gmaVar5.d - fArr[0];
                hmaVar.j = gmaVar5.e - fArr[1];
                return;
            }
            dma dmaVar3 = hmaVar.l;
            if (dmaVar3 != null) {
                if (dmaVar3.b) {
                    hmaVar.c(f, f2, false);
                }
                dma dmaVar4 = hmaVar.l;
                hmaVar.i = dmaVar4.d - fArr[0];
                hmaVar.j = dmaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final iw5 iw5Var = this.e;
        float scaleX = getScaleX();
        if (iw5Var.x != null || iw5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = iw5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = iw5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        iw5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - iw5Var.v;
        iw5Var.w = c4f.a(iw5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (iw5Var.a.getCurrentBrush() != null && (iw5Var.a.getCurrentBrush() instanceof x11)) {
            iw5Var.w = 1.0f - iw5Var.w;
        }
        iw5Var.v = System.currentTimeMillis();
        float f18 = iw5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, iw5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (iw5Var.a.getCurrentBrush() != null) {
                    f18 = (bm.U1(iw5Var.a.getCurrentBrush().i(), 1.0f, c4f.a(iw5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = iw5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                mp8 mp8Var = new mp8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (iw5Var.z) {
                            iw5Var.z = false;
                            return;
                        }
                        iw5Var.l = false;
                        iw5Var.s.c();
                        bm.r(iw5Var.y);
                        y58 painting = iw5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!iw5Var.e) {
                                kj9 kj9Var = iw5Var.a.a;
                                if (kj9Var == null || kj9Var.E()) {
                                    mp8Var.d = true;
                                    w98 w98Var = new w98();
                                    Vector vector = new Vector();
                                    w98Var.b = vector;
                                    vector.add(mp8Var);
                                    iw5Var.b(w98Var);
                                }
                                iw5Var.n = 0;
                            } else if (iw5Var.n > 0) {
                                iw5Var.c(true, iw5Var.a.getCurrentBrush().i());
                                if (iw5Var.a.getCurrentBrush() instanceof x11) {
                                    final float f19 = iw5Var.k;
                                    final mp8 mp8Var2 = iw5Var.m[iw5Var.n - 1];
                                    mp8 mp8Var3 = iw5Var.h;
                                    double d9 = mp8Var3 == null ? d8 : mp8Var3.c;
                                    final float currentWeight = iw5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = iw5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    iw5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ew5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            iw5 iw5Var2 = iw5.this;
                                            iw5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            mp8 mp8Var4 = mp8Var2;
                                            double d12 = mp8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = mp8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            iw5Var2.b(new w98(new mp8[]{new mp8(d16, d19, d20), new mp8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = mp8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            iw5Var2.b(new w98(new mp8[]{new mp8((d23 * d24) + d22, (d24 * d25) + d17, d20), new mp8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                gy0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    iw5Var.r.addListener(new nx4((Object) iw5Var, (byte) 11));
                                    iw5Var.r.setDuration(240L);
                                    iw5Var.r.setInterpolator(f73.h);
                                    iw5Var.r.start();
                                }
                            }
                            iw5Var.a.getPainting().c(null, iw5Var.a.getCurrentColor(), true, new fw5(iw5Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new t58(painting, b2));
                            painting.L.addListener(new x58(painting, b2));
                            painting.L.setInterpolator(f73.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            gy0.n.a();
                        }
                        iw5Var.n = 0;
                        iw5Var.o = 0;
                        iw5Var.j = false;
                        iw5Var.b = false;
                        iw5Var.p = 0.0d;
                        iw5Var.q = 0.0d;
                        kj9 kj9Var2 = iw5Var.a.a;
                        if (kj9Var2 != null) {
                            kj9Var2.Y();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (iw5Var.z) {
                                iw5Var.z = false;
                                return;
                            }
                            iw5Var.l = false;
                            iw5Var.s.c();
                            y58 painting2 = iw5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new u58(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            bm.r(iw5Var.y);
                            y58 painting3 = iw5Var.a.getPainting();
                            painting3.f.f(new v58(painting3, b));
                            iw5Var.n = 0;
                            iw5Var.o = 0;
                            iw5Var.j = false;
                            iw5Var.b = false;
                            iw5Var.p = 0.0d;
                            iw5Var.q = 0.0d;
                            e21 e21Var = iw5Var.A;
                            if (e21Var != null) {
                                iw5Var.a.g(e21Var);
                                iw5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (iw5Var.z) {
                    if (!iw5Var.b) {
                        iw5Var.b = true;
                        iw5Var.e = false;
                        iw5Var.c = true;
                        iw5Var.g = mp8Var;
                        iw5Var.d = System.currentTimeMillis();
                        iw5Var.m[0] = mp8Var;
                        iw5Var.n = 1;
                        iw5Var.o = 1;
                        iw5Var.j = false;
                        iw5Var.f = true;
                        iw5Var.l = true;
                        bm.g3(iw5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = mp8Var.a(iw5Var.g);
                    if (a3 >= bm.M(5.0f) / scaleX) {
                        if (iw5Var.l && (a3 > bm.M(6.0f) / scaleX || iw5Var.n > 4)) {
                            iw5Var.l = false;
                            bm.r(iw5Var.y);
                        }
                        if (!iw5Var.e) {
                            kj9 kj9Var3 = iw5Var.a.a;
                            if (kj9Var3 != null) {
                                kj9Var3.h0();
                            }
                            iw5Var.e = true;
                            if (z && (iw5Var.a.getCurrentBrush() instanceof c21)) {
                                iw5Var.A = iw5Var.a.getCurrentBrush();
                                iw5Var.a.g((e21) ds1.p(1, e21.a));
                            }
                        }
                        iw5Var.m[iw5Var.n] = mp8Var;
                        if (iw5Var.a.getPainting() == null || !iw5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - iw5Var.d > 3000) {
                                iw5Var.s.c();
                                y58 painting4 = iw5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new u58(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((iw5Var.a.getCurrentBrush() instanceof c21) || (iw5Var.a.getCurrentBrush() instanceof z11)) {
                                cma cmaVar = iw5Var.s;
                                boolean z3 = a3 > ((float) bm.M(6.0f)) / scaleX;
                                synchronized (cmaVar) {
                                    cmaVar.b.add(new ama(d6, d7));
                                    z2 = cmaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    rr3 rr3Var = cma.m;
                                    zla zlaVar = cmaVar.l;
                                    AtomicBoolean atomicBoolean = cmaVar.k;
                                    if (!cmaVar.j.get()) {
                                        if (atomicBoolean.get() && !cmaVar.d && z3) {
                                            rr3Var.cancelRunnable(zlaVar);
                                            rr3Var.postRunnable(zlaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            rr3Var.postRunnable(zlaVar, 150L);
                                            i = iw5Var.n + r5;
                                            iw5Var.n = i;
                                            iw5Var.o += r5;
                                            if (i == 3) {
                                                mp8[] mp8VarArr = iw5Var.m;
                                                mp8 mp8Var4 = mp8VarArr[2];
                                                double d11 = mp8Var4.b;
                                                mp8 mp8Var5 = mp8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - mp8Var5.b, mp8Var4.a - mp8Var5.a);
                                                if (iw5Var.j) {
                                                    float a4 = c4f.a(a3 / (bm.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = iw5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        iw5Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), zs8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    iw5Var.k = atan2;
                                                    iw5Var.j = r5;
                                                }
                                                iw5Var.c(false, iw5Var.a.getCurrentBrush().i());
                                            }
                                            iw5Var.g = mp8Var;
                                            if (a3 > bm.M(8.0f) / scaleX) {
                                                iw5Var.h = mp8Var;
                                            }
                                            iw5Var.w = c4f.a((currentTimeMillis / 75.0f) + iw5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = iw5Var.n + r5;
                        iw5Var.n = i;
                        iw5Var.o += r5;
                        if (i == 3) {
                        }
                        iw5Var.g = mp8Var;
                        if (a3 > bm.M(8.0f) / scaleX) {
                        }
                        iw5Var.w = c4f.a((currentTimeMillis / 75.0f) + iw5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (iw5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = iw5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        mp8 mp8Var6 = new mp8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (iw5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        jj9 jj9Var = this.d;
        if (jj9Var == null) {
            return;
        }
        jj9Var.postRunnable(new j09(this, runnable, (byte) 27));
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

    public y58 getPainting() {
        return this.c;
    }

    public zic getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new fj9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        y58 y58Var = this.c;
        float width = y58Var != null ? getWidth() / y58Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        ewa ewaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-ewaVar.a) / 2.0f, (-ewaVar.b) / 2.0f);
        if (this.y instanceof d21) {
            hma hmaVar = this.f;
            hmaVar.getClass();
            Matrix matrix2 = new Matrix();
            hmaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            iw5 iw5Var = this.e;
            iw5Var.getClass();
            Matrix matrix3 = new Matrix();
            iw5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        jj9 jj9Var = this.d;
        y58Var.y = gye.c(gye.b(jj9Var.n, jj9Var.r), gye.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(e21 e21Var) {
        boolean z = this.y instanceof d21;
        hma hmaVar = this.f;
        if (z) {
            hmaVar.e();
        }
        this.y = e21Var;
        i();
        this.c.q(this.y);
        e21 e21Var2 = this.y;
        if (e21Var2 instanceof d21) {
            int n = ((d21) e21Var2).n();
            ArrayList arrayList = hmaVar.n;
            ArrayList arrayList2 = hmaVar.m;
            lj9 lj9Var = hmaVar.a;
            if (lj9Var == null || lj9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            hmaVar.h = new yla(d21.o(n));
            ewa ewaVar = lj9Var.getPainting().g;
            yla ylaVar = hmaVar.h;
            float f = ewaVar.a;
            ylaVar.b = f / 2.0f;
            float f2 = ewaVar.b;
            ylaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            ylaVar.e = min;
            ylaVar.d = min;
            hmaVar.h.f = lj9Var.getCurrentWeight();
            hmaVar.h.g = bm.M(32.0f);
            hmaVar.h.l = nf8.e(wkc.t0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (hmaVar.h.a.n() == 4) {
                yla ylaVar2 = hmaVar.h;
                float f3 = ewaVar.a / 2.0f;
                ylaVar2.d = f3;
                ylaVar2.b = f3;
                ylaVar2.i = f3 + 1.0f;
                float f4 = ewaVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                ylaVar2.c = f6;
                float f7 = f4 / 2.0f;
                ylaVar2.j = f7;
                ylaVar2.e = f5 * 2.0f;
                ylaVar2.k = Math.abs(f6 - f7);
                dma dmaVar = new dma(hmaVar, b3);
                arrayList2.add(dmaVar);
                ema emaVar = new ema(hmaVar, dmaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(emaVar);
                arrayList.add(emaVar);
                ema emaVar2 = new ema(hmaVar, dmaVar, b2);
                arrayList2.add(emaVar2);
                arrayList.add(emaVar2);
            }
            if (hmaVar.h.a.n() == 0) {
                arrayList2.add(new dma(hmaVar, b2));
            }
            byte b4 = 2;
            if (hmaVar.h.a.n() == 2) {
                arrayList2.add(new dma(hmaVar, b4));
            }
            byte b5 = 3;
            if (hmaVar.h.a.n() == 1 || hmaVar.h.a.n() == 3) {
                arrayList2.add(new fma(hmaVar, hmaVar.h, false, false));
                arrayList2.add(new fma(hmaVar, hmaVar.h, true, false));
                arrayList2.add(new fma(hmaVar, hmaVar.h, false, true));
                arrayList2.add(new fma(hmaVar, hmaVar.h, true, true));
                arrayList2.add(new dma(hmaVar, b5, objArr == true ? 1 : 0));
            }
            if (hmaVar.h.a.n() == 3) {
                yla ylaVar3 = hmaVar.h;
                ylaVar3.i = (ylaVar3.d * 0.8f) + ylaVar3.b;
                ylaVar3.j = (ylaVar3.e * 1.2f) + ylaVar3.c + ylaVar3.f;
                dma dmaVar2 = new dma(hmaVar, b);
                arrayList2.add(dmaVar2);
                dmaVar2.b = false;
                arrayList.add(dmaVar2);
            }
            hmaVar.l = new dma(hmaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (hmaVar.h.a.n() != 4) {
                hmaVar.l.c = false;
            }
            dma dmaVar3 = hmaVar.l;
            dmaVar3.b = false;
            arrayList.add(dmaVar3);
            arrayList2.add(hmaVar.l);
            lj9Var.getPainting().k(hmaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = o40.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof d21) {
            hma hmaVar = this.f;
            lj9 lj9Var = hmaVar.a;
            yla ylaVar = hmaVar.h;
            if (ylaVar == null || ylaVar.f == lj9Var.getCurrentWeight()) {
                return;
            }
            hmaVar.h.f = lj9Var.getCurrentWeight();
            lj9Var.getPainting().k(hmaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof d21) {
            hma hmaVar = this.f;
            if (hmaVar.h != null) {
                hmaVar.a.getPainting().k(hmaVar.h);
            }
        }
    }

    public void setDelegate(kj9 kj9Var) {
        this.a = kj9Var;
    }

    public void setUndoStore(zic zicVar) {
        this.b = zicVar;
    }

    public void g(e21 e21Var) {
    }

    public void setQueue(rr3 rr3Var) {
    }
}
