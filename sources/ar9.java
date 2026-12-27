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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ar9 extends TextureView {
    public boolean H;
    public zq9 a;
    public zbe b;
    public final cd8 c;
    public yq9 d;
    public final f26 e;
    public final tua f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public o31 y;

    public ar9(Context context, cd8 cd8Var, Bitmap bitmap, Bitmap bitmap2, po0 po0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = cd8Var;
        cd8Var.f = this;
        setSurfaceTextureListener(new wq9(this, po0Var));
        this.e = new f26(this);
        uq9 uq9Var = new uq9(this, (byte) 0);
        tua tuaVar = new tua();
        Paint paint = new Paint(1);
        tuaVar.c = paint;
        Paint paint2 = new Paint(1);
        tuaVar.d = paint2;
        Paint paint3 = new Paint(1);
        tuaVar.e = paint3;
        Paint paint4 = new Paint(1);
        tuaVar.f = paint4;
        Paint paint5 = new Paint(1);
        tuaVar.g = paint5;
        tuaVar.m = new ArrayList();
        tuaVar.n = new ArrayList();
        tuaVar.p = new float[2];
        tuaVar.a = this;
        tuaVar.b = uq9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(an.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(an.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(an.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{an.M(8.0f), an.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, TLObject.FLAG_30);
        this.f = tuaVar;
        cd8Var.a = new d79(this, (byte) 5);
    }

    public final void a() {
        uq9 uq9Var = new uq9(this, (byte) 2);
        f26 f26Var = this.e;
        f26Var.g = new rw8(f26Var.a.getPainting().g.a, 0.0d, 1.0d);
        f26Var.l = true;
        f26Var.a(new k31(), false, uq9Var);
    }

    public final void b() {
        ar9 ar9Var;
        tua tuaVar = this.f;
        if (tuaVar == null || (ar9Var = tuaVar.a) == null || ar9Var.getPainting() == null || tuaVar.h == null) {
            return;
        }
        cd8 painting = ar9Var.getPainting();
        painting.f.f(new zc8(painting, (byte) 0));
        tuaVar.m.clear();
        tuaVar.n.clear();
        tuaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof n31) {
            this.f.e();
        }
        yq9 yq9Var = this.d;
        if (yq9Var == null || !yq9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            yq9Var.postRunnable(new ab7(yq9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            lk4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof n31) {
            tua tuaVar = this.f;
            Paint paint = tuaVar.c;
            ArrayList arrayList = tuaVar.m;
            ar9 ar9Var = tuaVar.a;
            if (ar9Var == null || ar9Var.getPainting() == null) {
                return;
            }
            w4b w4bVar = ar9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                sua suaVar = (sua) arrayList.get(i);
                if (suaVar.c && !suaVar.b) {
                    tuaVar.b(canvas, w4bVar, suaVar);
                }
            }
            kua kuaVar = tuaVar.h;
            if (kuaVar != null && kuaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (tuaVar.h.b / w4bVar.a) * canvas.getWidth(), (tuaVar.h.c / w4bVar.b) * canvas.getHeight());
            }
            kua kuaVar2 = tuaVar.h;
            if (kuaVar2 == null || kuaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (tuaVar.h.b / w4bVar.a), canvas.getHeight() * (tuaVar.h.c / w4bVar.b), canvas.getWidth() * (tuaVar.h.i / w4bVar.a), canvas.getHeight() * (tuaVar.h.j / w4bVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (tuaVar.h.d / w4bVar.a), canvas2.getHeight() * (tuaVar.h.e / w4bVar.b), canvas2.getWidth() * (tuaVar.h.i / w4bVar.a), canvas2.getHeight() * (tuaVar.h.j / w4bVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                sua suaVar2 = (sua) arrayList.get(i2);
                if (suaVar2.c && suaVar2.b) {
                    tuaVar.b(canvas2, w4bVar, suaVar2);
                }
            }
            kua kuaVar3 = tuaVar.h;
            if (kuaVar3 == null || kuaVar3.h == 0.0f) {
                return;
            }
            canvas2.restore();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x024e, code lost:
    
        if (((r7 - java.lang.Math.min(r0.d, r0.e)) - (r1.h.f / 2.0f)) >= an.M(30.0f)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0212, code lost:
    
        if (r5 < an.M(r34)) goto L88;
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
        yq9 yq9Var;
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
        if (motionEvent.getPointerCount() > 1 || (yq9Var = this.d) == null || !yq9Var.f || !yq9Var.h) {
            return;
        }
        sua suaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof n31) {
            tua tuaVar = this.f;
            getScaleX();
            ArrayList arrayList = tuaVar.n;
            ArrayList arrayList2 = tuaVar.m;
            uq9 uq9Var = tuaVar.b;
            float[] fArr = tuaVar.p;
            ar9 ar9Var = tuaVar.a;
            if (ar9Var == null || ar9Var.getPainting() == null || tuaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = ar9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            tuaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            uq9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        tuaVar.k = null;
                        return;
                    }
                    return;
                }
                sua suaVar2 = tuaVar.k;
                if (suaVar2 == null) {
                    pua puaVar = tuaVar.l;
                    if (puaVar != null) {
                        if (puaVar.b) {
                            tuaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + tuaVar.i;
                        pua puaVar2 = tuaVar.l;
                        float f7 = f6 - puaVar2.d;
                        float f8 = (fArr[1] + tuaVar.j) - puaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            sua suaVar3 = (sua) arrayList.get(i4);
                            suaVar3.b(suaVar3.d + f7, suaVar3.e + f8);
                        }
                    }
                } else {
                    if (suaVar2.b) {
                        tuaVar.d(false);
                    }
                    tuaVar.k.b(fArr[0] + tuaVar.i, fArr[1] + tuaVar.j);
                }
                ar9Var.getPainting().k(tuaVar.h);
                uq9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                sua suaVar4 = (sua) arrayList2.get(i5);
                if (suaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (suaVar4.b) {
                        tuaVar.c(f4, f5, false);
                    }
                    double a = izg.a(suaVar4.d, suaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < an.M(40.0f) && (suaVar == null || a < d)) {
                        suaVar = suaVar4;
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
            tuaVar.c(f4, f5, false);
            if (suaVar == null) {
                kua kuaVar = tuaVar.h;
                if (kuaVar != null) {
                    if (kuaVar.a.n() == 0 || tuaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - tuaVar.h.c, 2.0d) + Math.pow(f - tuaVar.h.b, 2.0d));
                        kua kuaVar2 = tuaVar.h;
                    } else if (tuaVar.h.a.n() == i6 || tuaVar.h.a.n() == 3) {
                        kua kuaVar3 = tuaVar.h;
                        float f9 = kuaVar3.b;
                        float f10 = kuaVar3.d;
                        float f11 = kuaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = kuaVar3.c;
                        float f14 = kuaVar3.e;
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
                        if (tuaVar.h.a.n() == 3) {
                            kua kuaVar4 = tuaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, tua.a(f4, f5, kuaVar4.b, kuaVar4.c, kuaVar4.i, kuaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (tuaVar.h.a.n() == 4) {
                        w4b w4bVar = ar9Var.getPainting().g;
                        kua kuaVar5 = tuaVar.h;
                        float a2 = tua.a(f4, f5, kuaVar5.b, kuaVar5.c, kuaVar5.i, kuaVar5.j);
                        kua kuaVar6 = tuaVar.h;
                        if (Math.min(a2, tua.a(f4, f5, kuaVar6.d, kuaVar6.e, kuaVar6.i, kuaVar6.j)) - (tuaVar.h.f / 2.0f) < Math.min(w4bVar.a, w4bVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                tuaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            tuaVar.k = suaVar;
            if (suaVar != null) {
                if (suaVar.b) {
                    tuaVar.c(f, f2, false);
                }
                sua suaVar5 = tuaVar.k;
                tuaVar.i = suaVar5.d - fArr[0];
                tuaVar.j = suaVar5.e - fArr[1];
                return;
            }
            pua puaVar3 = tuaVar.l;
            if (puaVar3 != null) {
                if (puaVar3.b) {
                    tuaVar.c(f, f2, false);
                }
                pua puaVar4 = tuaVar.l;
                tuaVar.i = puaVar4.d - fArr[0];
                tuaVar.j = puaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final f26 f26Var = this.e;
        float scaleX = getScaleX();
        if (f26Var.x != null || f26Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = f26Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = f26Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        f26Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - f26Var.v;
        f26Var.w = lzg.a(f26Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (f26Var.a.getCurrentBrush() != null && (f26Var.a.getCurrentBrush() instanceof h31)) {
            f26Var.w = 1.0f - f26Var.w;
        }
        f26Var.v = System.currentTimeMillis();
        float f18 = f26Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, f26.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (f26Var.a.getCurrentBrush() != null) {
                    f18 = (an.V1(f26Var.a.getCurrentBrush().i(), 1.0f, lzg.a(f26Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = f26Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                rw8 rw8Var = new rw8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (f26Var.z) {
                            f26Var.z = false;
                            return;
                        }
                        f26Var.l = false;
                        f26Var.s.c();
                        an.r(f26Var.y);
                        cd8 painting = f26Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!f26Var.e) {
                                zq9 zq9Var = f26Var.a.a;
                                if (zq9Var == null || zq9Var.T()) {
                                    rw8Var.d = true;
                                    ah8 ah8Var = new ah8();
                                    Vector vector = new Vector();
                                    ah8Var.b = vector;
                                    vector.add(rw8Var);
                                    f26Var.b(ah8Var);
                                }
                                f26Var.n = 0;
                            } else if (f26Var.n > 0) {
                                f26Var.c(true, f26Var.a.getCurrentBrush().i());
                                if (f26Var.a.getCurrentBrush() instanceof h31) {
                                    final float f19 = f26Var.k;
                                    final rw8 rw8Var2 = f26Var.m[f26Var.n - 1];
                                    rw8 rw8Var3 = f26Var.h;
                                    double d9 = rw8Var3 == null ? d8 : rw8Var3.c;
                                    final float currentWeight = f26Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = f26Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    f26Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: b26
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            f26 f26Var2 = f26.this;
                                            f26Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            rw8 rw8Var4 = rw8Var2;
                                            double d12 = rw8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = rw8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            f26Var2.b(new ah8(new rw8[]{new rw8(d16, d19, d20), new rw8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = rw8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            f26Var2.b(new ah8(new rw8[]{new rw8((d23 * d24) + d22, (d24 * d25) + d17, d20), new rw8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                oz0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    f26Var.r.addListener(new io4((Object) f26Var, (byte) 14));
                                    f26Var.r.setDuration(240L);
                                    f26Var.r.setInterpolator(c93.h);
                                    f26Var.r.start();
                                }
                            }
                            f26Var.a.getPainting().c(null, f26Var.a.getCurrentColor(), true, new c26(f26Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new xc8(painting, b2));
                            painting.L.addListener(new bd8(painting, b2));
                            painting.L.setInterpolator(c93.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            oz0.n.a();
                        }
                        f26Var.n = 0;
                        f26Var.o = 0;
                        f26Var.j = false;
                        f26Var.b = false;
                        f26Var.p = 0.0d;
                        f26Var.q = 0.0d;
                        zq9 zq9Var2 = f26Var.a.a;
                        if (zq9Var2 != null) {
                            zq9Var2.C0();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (f26Var.z) {
                                f26Var.z = false;
                                return;
                            }
                            f26Var.l = false;
                            f26Var.s.c();
                            cd8 painting2 = f26Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new yc8(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            an.r(f26Var.y);
                            cd8 painting3 = f26Var.a.getPainting();
                            painting3.f.f(new zc8(painting3, b));
                            f26Var.n = 0;
                            f26Var.o = 0;
                            f26Var.j = false;
                            f26Var.b = false;
                            f26Var.p = 0.0d;
                            f26Var.q = 0.0d;
                            o31 o31Var = f26Var.A;
                            if (o31Var != null) {
                                f26Var.a.g(o31Var);
                                f26Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (f26Var.z) {
                    if (!f26Var.b) {
                        f26Var.b = true;
                        f26Var.e = false;
                        f26Var.c = true;
                        f26Var.g = rw8Var;
                        f26Var.d = System.currentTimeMillis();
                        f26Var.m[0] = rw8Var;
                        f26Var.n = 1;
                        f26Var.o = 1;
                        f26Var.j = false;
                        f26Var.f = true;
                        f26Var.l = true;
                        an.i3(f26Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = rw8Var.a(f26Var.g);
                    if (a3 >= an.M(5.0f) / scaleX) {
                        if (f26Var.l && (a3 > an.M(6.0f) / scaleX || f26Var.n > 4)) {
                            f26Var.l = false;
                            an.r(f26Var.y);
                        }
                        if (!f26Var.e) {
                            zq9 zq9Var3 = f26Var.a.a;
                            if (zq9Var3 != null) {
                                zq9Var3.L0();
                            }
                            f26Var.e = true;
                            if (z && (f26Var.a.getCurrentBrush() instanceof m31)) {
                                f26Var.A = f26Var.a.getCurrentBrush();
                                f26Var.a.g((o31) wr1.n(1, o31.a));
                            }
                        }
                        f26Var.m[f26Var.n] = rw8Var;
                        if (f26Var.a.getPainting() == null || !f26Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - f26Var.d > 3000) {
                                f26Var.s.c();
                                cd8 painting4 = f26Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new yc8(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((f26Var.a.getCurrentBrush() instanceof m31) || (f26Var.a.getCurrentBrush() instanceof j31)) {
                                oua ouaVar = f26Var.s;
                                boolean z3 = a3 > ((float) an.M(6.0f)) / scaleX;
                                synchronized (ouaVar) {
                                    ouaVar.b.add(new mua(d6, d7));
                                    z2 = ouaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    jv3 jv3Var = oua.m;
                                    lua luaVar = ouaVar.l;
                                    AtomicBoolean atomicBoolean = ouaVar.k;
                                    if (!ouaVar.j.get()) {
                                        if (atomicBoolean.get() && !ouaVar.d && z3) {
                                            jv3Var.cancelRunnable(luaVar);
                                            jv3Var.postRunnable(luaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            jv3Var.postRunnable(luaVar, 150L);
                                            i = f26Var.n + r5;
                                            f26Var.n = i;
                                            f26Var.o += r5;
                                            if (i == 3) {
                                                rw8[] rw8VarArr = f26Var.m;
                                                rw8 rw8Var4 = rw8VarArr[2];
                                                double d11 = rw8Var4.b;
                                                rw8 rw8Var5 = rw8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - rw8Var5.b, rw8Var4.a - rw8Var5.a);
                                                if (f26Var.j) {
                                                    float a4 = lzg.a(a3 / (an.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = f26Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        f26Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), g09.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    f26Var.k = atan2;
                                                    f26Var.j = r5;
                                                }
                                                f26Var.c(false, f26Var.a.getCurrentBrush().i());
                                            }
                                            f26Var.g = rw8Var;
                                            if (a3 > an.M(8.0f) / scaleX) {
                                                f26Var.h = rw8Var;
                                            }
                                            f26Var.w = lzg.a((currentTimeMillis / 75.0f) + f26Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = f26Var.n + r5;
                        f26Var.n = i;
                        f26Var.o += r5;
                        if (i == 3) {
                        }
                        f26Var.g = rw8Var;
                        if (a3 > an.M(8.0f) / scaleX) {
                        }
                        f26Var.w = lzg.a((currentTimeMillis / 75.0f) + f26Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (f26Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = f26Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        rw8 rw8Var6 = new rw8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (f26Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        yq9 yq9Var = this.d;
        if (yq9Var == null) {
            return;
        }
        yq9Var.postRunnable(new eg9(this, runnable, (byte) 12));
    }

    public o31 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public cd8 getPainting() {
        return this.c;
    }

    public zbe getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.H = true;
        if (this.d != null) {
            f(new uq9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        cd8 cd8Var = this.c;
        float width = cd8Var != null ? getWidth() / cd8Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        w4b w4bVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-w4bVar.a) / 2.0f, (-w4bVar.b) / 2.0f);
        if (this.y instanceof n31) {
            tua tuaVar = this.f;
            tuaVar.getClass();
            Matrix matrix2 = new Matrix();
            tuaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            f26 f26Var = this.e;
            f26Var.getClass();
            Matrix matrix3 = new Matrix();
            f26Var.t = matrix3;
            matrix.invert(matrix3);
        }
        yq9 yq9Var = this.d;
        cd8Var.y = xtg.c(xtg.b(yq9Var.n, yq9Var.r), xtg.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(o31 o31Var) {
        boolean z = this.y instanceof n31;
        tua tuaVar = this.f;
        if (z) {
            tuaVar.e();
        }
        this.y = o31Var;
        i();
        this.c.q(this.y);
        o31 o31Var2 = this.y;
        if (o31Var2 instanceof n31) {
            int n = ((n31) o31Var2).n();
            ArrayList arrayList = tuaVar.n;
            ArrayList arrayList2 = tuaVar.m;
            ar9 ar9Var = tuaVar.a;
            if (ar9Var == null || ar9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            tuaVar.h = new kua(n31.o(n));
            w4b w4bVar = ar9Var.getPainting().g;
            kua kuaVar = tuaVar.h;
            float f = w4bVar.a;
            kuaVar.b = f / 2.0f;
            float f2 = w4bVar.b;
            kuaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            kuaVar.e = min;
            kuaVar.d = min;
            tuaVar.h.f = ar9Var.getCurrentWeight();
            tuaVar.h.g = an.M(32.0f);
            tuaVar.h.l = rm8.e(aee.w0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (tuaVar.h.a.n() == 4) {
                kua kuaVar2 = tuaVar.h;
                float f3 = w4bVar.a / 2.0f;
                kuaVar2.d = f3;
                kuaVar2.b = f3;
                kuaVar2.i = f3 + 1.0f;
                float f4 = w4bVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                kuaVar2.c = f6;
                float f7 = f4 / 2.0f;
                kuaVar2.j = f7;
                kuaVar2.e = f5 * 2.0f;
                kuaVar2.k = Math.abs(f6 - f7);
                pua puaVar = new pua(tuaVar, b3);
                arrayList2.add(puaVar);
                qua quaVar = new qua(tuaVar, puaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(quaVar);
                arrayList.add(quaVar);
                qua quaVar2 = new qua(tuaVar, puaVar, b2);
                arrayList2.add(quaVar2);
                arrayList.add(quaVar2);
            }
            if (tuaVar.h.a.n() == 0) {
                arrayList2.add(new pua(tuaVar, b2));
            }
            byte b4 = 2;
            if (tuaVar.h.a.n() == 2) {
                arrayList2.add(new pua(tuaVar, b4));
            }
            byte b5 = 3;
            if (tuaVar.h.a.n() == 1 || tuaVar.h.a.n() == 3) {
                arrayList2.add(new rua(tuaVar, tuaVar.h, false, false));
                arrayList2.add(new rua(tuaVar, tuaVar.h, true, false));
                arrayList2.add(new rua(tuaVar, tuaVar.h, false, true));
                arrayList2.add(new rua(tuaVar, tuaVar.h, true, true));
                arrayList2.add(new pua(tuaVar, b5, objArr == true ? 1 : 0));
            }
            if (tuaVar.h.a.n() == 3) {
                kua kuaVar3 = tuaVar.h;
                kuaVar3.i = (kuaVar3.d * 0.8f) + kuaVar3.b;
                kuaVar3.j = (kuaVar3.e * 1.2f) + kuaVar3.c + kuaVar3.f;
                pua puaVar2 = new pua(tuaVar, b);
                arrayList2.add(puaVar2);
                puaVar2.b = false;
                arrayList.add(puaVar2);
            }
            tuaVar.l = new pua(tuaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (tuaVar.h.a.n() != 4) {
                tuaVar.l.c = false;
            }
            pua puaVar3 = tuaVar.l;
            puaVar3.b = false;
            arrayList.add(puaVar3);
            arrayList2.add(tuaVar.l);
            ar9Var.getPainting().k(tuaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = w50.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof n31) {
            tua tuaVar = this.f;
            ar9 ar9Var = tuaVar.a;
            kua kuaVar = tuaVar.h;
            if (kuaVar == null || kuaVar.f == ar9Var.getCurrentWeight()) {
                return;
            }
            tuaVar.h.f = ar9Var.getCurrentWeight();
            ar9Var.getPainting().k(tuaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof n31) {
            tua tuaVar = this.f;
            if (tuaVar.h != null) {
                tuaVar.a.getPainting().k(tuaVar.h);
            }
        }
    }

    public void setDelegate(zq9 zq9Var) {
        this.a = zq9Var;
    }

    public void setUndoStore(zbe zbeVar) {
        this.b = zbeVar;
    }

    public void g(o31 o31Var) {
    }

    public void setQueue(jv3 jv3Var) {
    }
}
