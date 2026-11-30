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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class ee9 extends TextureView {
    public boolean E;
    public de9 a;
    public zcc b;
    public final r08 c;
    public ce9 d;
    public final es5 e;
    public final vga f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public w01 y;

    public ee9(Context context, r08 r08Var, Bitmap bitmap, Bitmap bitmap2, tl0 tl0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = r08Var;
        r08Var.f = this;
        setSurfaceTextureListener(new ae9(this, tl0Var));
        this.e = new es5(this);
        yd9 yd9Var = new yd9(this, (byte) 0);
        vga vgaVar = new vga();
        Paint paint = new Paint(1);
        vgaVar.c = paint;
        Paint paint2 = new Paint(1);
        vgaVar.d = paint2;
        Paint paint3 = new Paint(1);
        vgaVar.e = paint3;
        Paint paint4 = new Paint(1);
        vgaVar.f = paint4;
        Paint paint5 = new Paint(1);
        vgaVar.g = paint5;
        vgaVar.m = new ArrayList();
        vgaVar.n = new ArrayList();
        vgaVar.p = new float[2];
        vgaVar.a = this;
        vgaVar.b = yd9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(hl.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(hl.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(hl.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{hl.M(8.0f), hl.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, TLObject.FLAG_30);
        this.f = vgaVar;
        r08Var.a = new es8(this, (byte) 6);
    }

    public final void a() {
        yd9 yd9Var = new yd9(this, (byte) 2);
        es5 es5Var = this.e;
        es5Var.g = new fk8(es5Var.a.getPainting().g.a, 0.0d, 1.0d);
        es5Var.l = true;
        es5Var.a(new s01(), false, yd9Var);
    }

    public final void b() {
        ee9 ee9Var;
        vga vgaVar = this.f;
        if (vgaVar == null || (ee9Var = vgaVar.a) == null || ee9Var.getPainting() == null || vgaVar.h == null) {
            return;
        }
        r08 painting = ee9Var.getPainting();
        painting.f.f(new o08(painting, (byte) 0));
        vgaVar.m.clear();
        vgaVar.n.clear();
        vgaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof v01) {
            this.f.e();
        }
        ce9 ce9Var = this.d;
        if (ce9Var == null || !ce9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            ce9Var.postRunnable(new r07(ce9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            ed4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof v01) {
            vga vgaVar = this.f;
            Paint paint = vgaVar.c;
            ArrayList arrayList = vgaVar.m;
            ee9 ee9Var = vgaVar.a;
            if (ee9Var == null || ee9Var.getPainting() == null) {
                return;
            }
            jqa jqaVar = ee9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                uga ugaVar = (uga) arrayList.get(i);
                if (ugaVar.c && !ugaVar.b) {
                    vgaVar.b(canvas, jqaVar, ugaVar);
                }
            }
            mga mgaVar = vgaVar.h;
            if (mgaVar != null && mgaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (vgaVar.h.b / jqaVar.a) * canvas.getWidth(), (vgaVar.h.c / jqaVar.b) * canvas.getHeight());
            }
            mga mgaVar2 = vgaVar.h;
            if (mgaVar2 == null || mgaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (vgaVar.h.b / jqaVar.a), canvas.getHeight() * (vgaVar.h.c / jqaVar.b), canvas.getWidth() * (vgaVar.h.i / jqaVar.a), canvas.getHeight() * (vgaVar.h.j / jqaVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (vgaVar.h.d / jqaVar.a), canvas2.getHeight() * (vgaVar.h.e / jqaVar.b), canvas2.getWidth() * (vgaVar.h.i / jqaVar.a), canvas2.getHeight() * (vgaVar.h.j / jqaVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                uga ugaVar2 = (uga) arrayList.get(i2);
                if (ugaVar2.c && ugaVar2.b) {
                    vgaVar.b(canvas2, jqaVar, ugaVar2);
                }
            }
            mga mgaVar3 = vgaVar.h;
            if (mgaVar3 == null || mgaVar3.h == 0.0f) {
                return;
            }
            canvas2.restore();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x024e, code lost:
    
        if (((r7 - java.lang.Math.min(r0.d, r0.e)) - (r1.h.f / 2.0f)) >= hl.M(30.0f)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0212, code lost:
    
        if (r5 < hl.M(r34)) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:296:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v35, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v52 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(MotionEvent motionEvent) {
        ce9 ce9Var;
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
        if (motionEvent.getPointerCount() > 1 || (ce9Var = this.d) == null || !ce9Var.f || !ce9Var.h) {
            return;
        }
        uga ugaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b2 = 2;
        Object[] objArr3 = 0;
        if (this.y instanceof v01) {
            vga vgaVar = this.f;
            getScaleX();
            ArrayList arrayList = vgaVar.n;
            ArrayList arrayList2 = vgaVar.m;
            yd9 yd9Var = vgaVar.b;
            float[] fArr = vgaVar.p;
            ee9 ee9Var = vgaVar.a;
            if (ee9Var == null || ee9Var.getPainting() == null || vgaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = ee9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            vgaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            yd9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        vgaVar.k = null;
                        return;
                    }
                    return;
                }
                uga ugaVar2 = vgaVar.k;
                if (ugaVar2 == null) {
                    rga rgaVar = vgaVar.l;
                    if (rgaVar != null) {
                        if (rgaVar.b) {
                            vgaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + vgaVar.i;
                        rga rgaVar2 = vgaVar.l;
                        float f7 = f6 - rgaVar2.d;
                        float f8 = (fArr[1] + vgaVar.j) - rgaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            uga ugaVar3 = (uga) arrayList.get(i4);
                            ugaVar3.b(ugaVar3.d + f7, ugaVar3.e + f8);
                        }
                    }
                } else {
                    if (ugaVar2.b) {
                        vgaVar.d(false);
                    }
                    vgaVar.k.b(fArr[0] + vgaVar.i, fArr[1] + vgaVar.j);
                }
                ee9Var.getPainting().k(vgaVar.h);
                yd9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                uga ugaVar4 = (uga) arrayList2.get(i5);
                if (ugaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (ugaVar4.b) {
                        vgaVar.c(f4, f5, false);
                    }
                    double a = vxe.a(ugaVar4.d, ugaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < hl.M(40.0f) && (ugaVar == null || a < d)) {
                        ugaVar = ugaVar4;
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
            vgaVar.c(f4, f5, false);
            if (ugaVar == null) {
                mga mgaVar = vgaVar.h;
                if (mgaVar != null) {
                    if (mgaVar.a.n() == 0 || vgaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - vgaVar.h.c, 2.0d) + Math.pow(f - vgaVar.h.b, 2.0d));
                        mga mgaVar2 = vgaVar.h;
                    } else if (vgaVar.h.a.n() == i6 || vgaVar.h.a.n() == 3) {
                        mga mgaVar3 = vgaVar.h;
                        float f9 = mgaVar3.b;
                        float f10 = mgaVar3.d;
                        float f11 = mgaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = mgaVar3.c;
                        float f14 = mgaVar3.e;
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
                        if (vgaVar.h.a.n() == 3) {
                            mga mgaVar4 = vgaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, vga.a(f4, f5, mgaVar4.b, mgaVar4.c, mgaVar4.i, mgaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (vgaVar.h.a.n() == 4) {
                        jqa jqaVar = ee9Var.getPainting().g;
                        mga mgaVar5 = vgaVar.h;
                        float a2 = vga.a(f4, f5, mgaVar5.b, mgaVar5.c, mgaVar5.i, mgaVar5.j);
                        mga mgaVar6 = vgaVar.h;
                        if (Math.min(a2, vga.a(f4, f5, mgaVar6.d, mgaVar6.e, mgaVar6.i, mgaVar6.j)) - (vgaVar.h.f / 2.0f) < Math.min(jqaVar.a, jqaVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                vgaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            vgaVar.k = ugaVar;
            if (ugaVar != null) {
                if (ugaVar.b) {
                    vgaVar.c(f, f2, false);
                }
                uga ugaVar5 = vgaVar.k;
                vgaVar.i = ugaVar5.d - fArr[0];
                vgaVar.j = ugaVar5.e - fArr[1];
                return;
            }
            rga rgaVar3 = vgaVar.l;
            if (rgaVar3 != null) {
                if (rgaVar3.b) {
                    vgaVar.c(f, f2, false);
                }
                rga rgaVar4 = vgaVar.l;
                vgaVar.i = rgaVar4.d - fArr[0];
                vgaVar.j = rgaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final es5 es5Var = this.e;
        float scaleX = getScaleX();
        if (es5Var.x != null || es5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = es5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = es5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        es5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - es5Var.v;
        es5Var.w = xxe.a(es5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (es5Var.a.getCurrentBrush() != null && (es5Var.a.getCurrentBrush() instanceof p01)) {
            es5Var.w = 1.0f - es5Var.w;
        }
        es5Var.v = System.currentTimeMillis();
        float f18 = es5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, es5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (es5Var.a.getCurrentBrush() != null) {
                    f18 = (hl.S1(es5Var.a.getCurrentBrush().i(), 1.0f, xxe.a(es5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = es5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                fk8 fk8Var = new fk8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (es5Var.z) {
                            es5Var.z = false;
                            return;
                        }
                        es5Var.l = false;
                        es5Var.s.c();
                        hl.r(es5Var.y);
                        r08 painting = es5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!es5Var.e) {
                                de9 de9Var = es5Var.a.a;
                                if (de9Var == null || de9Var.u()) {
                                    fk8Var.d = true;
                                    o48 o48Var = new o48();
                                    Vector vector = new Vector();
                                    o48Var.b = vector;
                                    vector.add(fk8Var);
                                    es5Var.b(o48Var);
                                }
                                es5Var.n = 0;
                            } else if (es5Var.n > 0) {
                                es5Var.c(true, es5Var.a.getCurrentBrush().i());
                                if (es5Var.a.getCurrentBrush() instanceof p01) {
                                    final float f19 = es5Var.k;
                                    final fk8 fk8Var2 = es5Var.m[es5Var.n - 1];
                                    fk8 fk8Var3 = es5Var.h;
                                    double d9 = fk8Var3 == null ? d8 : fk8Var3.c;
                                    final float currentWeight = es5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = es5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    es5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: as5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            es5 es5Var2 = es5.this;
                                            es5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            fk8 fk8Var4 = fk8Var2;
                                            double d12 = fk8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = fk8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            es5Var2.b(new o48(new fk8[]{new fk8(d16, d19, d20), new fk8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = fk8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            es5Var2.b(new o48(new fk8[]{new fk8((d23 * d24) + d22, (d24 * d25) + d17, d20), new fk8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                yw0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    es5Var.r.addListener(new cf5(es5Var, b2));
                                    es5Var.r.setDuration(240L);
                                    es5Var.r.setInterpolator(v43.h);
                                    es5Var.r.start();
                                }
                            }
                            es5Var.a.getPainting().c(null, es5Var.a.getCurrentColor(), true, new bs5(es5Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b3 = 1;
                            ofFloat2.addUpdateListener(new m08(painting, b3));
                            painting.L.addListener(new q08(painting, b3));
                            painting.L.setInterpolator(v43.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            yw0.n.a();
                        }
                        es5Var.n = 0;
                        es5Var.o = 0;
                        es5Var.j = false;
                        es5Var.b = false;
                        es5Var.p = 0.0d;
                        es5Var.q = 0.0d;
                        de9 de9Var2 = es5Var.a.a;
                        if (de9Var2 != null) {
                            de9Var2.x();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (es5Var.z) {
                                es5Var.z = false;
                                return;
                            }
                            es5Var.l = false;
                            es5Var.s.c();
                            r08 painting2 = es5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new n08(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            hl.r(es5Var.y);
                            r08 painting3 = es5Var.a.getPainting();
                            painting3.f.f(new o08(painting3, b));
                            es5Var.n = 0;
                            es5Var.o = 0;
                            es5Var.j = false;
                            es5Var.b = false;
                            es5Var.p = 0.0d;
                            es5Var.q = 0.0d;
                            w01 w01Var = es5Var.A;
                            if (w01Var != null) {
                                es5Var.a.g(w01Var);
                                es5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (es5Var.z) {
                    if (!es5Var.b) {
                        es5Var.b = true;
                        es5Var.e = false;
                        es5Var.c = true;
                        es5Var.g = fk8Var;
                        es5Var.d = System.currentTimeMillis();
                        es5Var.m[0] = fk8Var;
                        es5Var.n = 1;
                        es5Var.o = 1;
                        es5Var.j = false;
                        es5Var.f = true;
                        es5Var.l = true;
                        hl.e3(es5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = fk8Var.a(es5Var.g);
                    if (a3 >= hl.M(5.0f) / scaleX) {
                        if (es5Var.l && (a3 > hl.M(6.0f) / scaleX || es5Var.n > 4)) {
                            es5Var.l = false;
                            hl.r(es5Var.y);
                        }
                        if (!es5Var.e) {
                            de9 de9Var3 = es5Var.a.a;
                            if (de9Var3 != null) {
                                de9Var3.B();
                            }
                            es5Var.e = true;
                            if (z && (es5Var.a.getCurrentBrush() instanceof u01)) {
                                es5Var.A = es5Var.a.getCurrentBrush();
                                es5Var.a.g((w01) dp1.m(1, w01.a));
                            }
                        }
                        es5Var.m[es5Var.n] = fk8Var;
                        if (es5Var.a.getPainting() == null || !es5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - es5Var.d > 3000) {
                                es5Var.s.c();
                                r08 painting4 = es5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new n08(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((es5Var.a.getCurrentBrush() instanceof u01) || (es5Var.a.getCurrentBrush() instanceof r01)) {
                                qga qgaVar = es5Var.s;
                                boolean z3 = a3 > ((float) hl.M(6.0f)) / scaleX;
                                synchronized (qgaVar) {
                                    qgaVar.b.add(new oga(d6, d7));
                                    z2 = qgaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    hp3 hp3Var = qga.m;
                                    nga ngaVar = qgaVar.l;
                                    AtomicBoolean atomicBoolean = qgaVar.k;
                                    if (!qgaVar.j.get()) {
                                        if (atomicBoolean.get() && !qgaVar.d && z3) {
                                            hp3Var.cancelRunnable(ngaVar);
                                            hp3Var.postRunnable(ngaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            hp3Var.postRunnable(ngaVar, 150L);
                                            i = es5Var.n + r5;
                                            es5Var.n = i;
                                            es5Var.o += r5;
                                            if (i == 3) {
                                                fk8[] fk8VarArr = es5Var.m;
                                                fk8 fk8Var4 = fk8VarArr[2];
                                                double d11 = fk8Var4.b;
                                                fk8 fk8Var5 = fk8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - fk8Var5.b, fk8Var4.a - fk8Var5.a);
                                                if (es5Var.j) {
                                                    float a4 = xxe.a(a3 / (hl.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = es5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        es5Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), tn8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    es5Var.k = atan2;
                                                    es5Var.j = r5;
                                                }
                                                es5Var.c(false, es5Var.a.getCurrentBrush().i());
                                            }
                                            es5Var.g = fk8Var;
                                            if (a3 > hl.M(8.0f) / scaleX) {
                                                es5Var.h = fk8Var;
                                            }
                                            es5Var.w = xxe.a((currentTimeMillis / 75.0f) + es5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = es5Var.n + r5;
                        es5Var.n = i;
                        es5Var.o += r5;
                        if (i == 3) {
                        }
                        es5Var.g = fk8Var;
                        if (a3 > hl.M(8.0f) / scaleX) {
                        }
                        es5Var.w = xxe.a((currentTimeMillis / 75.0f) + es5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (es5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = es5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        fk8 fk8Var6 = new fk8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (es5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        ce9 ce9Var = this.d;
        if (ce9Var == null) {
            return;
        }
        ce9Var.postRunnable(new c39(this, runnable, (byte) 13));
    }

    public w01 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public r08 getPainting() {
        return this.c;
    }

    public zcc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new yd9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        r08 r08Var = this.c;
        float width = r08Var != null ? getWidth() / r08Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        jqa jqaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-jqaVar.a) / 2.0f, (-jqaVar.b) / 2.0f);
        if (this.y instanceof v01) {
            vga vgaVar = this.f;
            vgaVar.getClass();
            Matrix matrix2 = new Matrix();
            vgaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            es5 es5Var = this.e;
            es5Var.getClass();
            Matrix matrix3 = new Matrix();
            es5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        ce9 ce9Var = this.d;
        r08Var.y = cse.c(cse.b(ce9Var.n, ce9Var.r), cse.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(w01 w01Var) {
        boolean z = this.y instanceof v01;
        vga vgaVar = this.f;
        if (z) {
            vgaVar.e();
        }
        this.y = w01Var;
        i();
        this.c.q(this.y);
        w01 w01Var2 = this.y;
        if (w01Var2 instanceof v01) {
            int n = ((v01) w01Var2).n();
            ArrayList arrayList = vgaVar.n;
            ArrayList arrayList2 = vgaVar.m;
            ee9 ee9Var = vgaVar.a;
            if (ee9Var == null || ee9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            vgaVar.h = new mga(v01.o(n));
            jqa jqaVar = ee9Var.getPainting().g;
            mga mgaVar = vgaVar.h;
            float f = jqaVar.a;
            mgaVar.b = f / 2.0f;
            float f2 = jqaVar.b;
            mgaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            mgaVar.e = min;
            mgaVar.d = min;
            vgaVar.h.f = ee9Var.getCurrentWeight();
            vgaVar.h.g = hl.M(32.0f);
            vgaVar.h.l = fa8.e(wec.t0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (vgaVar.h.a.n() == 4) {
                mga mgaVar2 = vgaVar.h;
                float f3 = jqaVar.a / 2.0f;
                mgaVar2.d = f3;
                mgaVar2.b = f3;
                mgaVar2.i = f3 + 1.0f;
                float f4 = jqaVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                mgaVar2.c = f6;
                float f7 = f4 / 2.0f;
                mgaVar2.j = f7;
                mgaVar2.e = f5 * 2.0f;
                mgaVar2.k = Math.abs(f6 - f7);
                rga rgaVar = new rga(vgaVar, b3);
                arrayList2.add(rgaVar);
                sga sgaVar = new sga(vgaVar, rgaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(sgaVar);
                arrayList.add(sgaVar);
                sga sgaVar2 = new sga(vgaVar, rgaVar, b2);
                arrayList2.add(sgaVar2);
                arrayList.add(sgaVar2);
            }
            if (vgaVar.h.a.n() == 0) {
                arrayList2.add(new rga(vgaVar, b2));
            }
            byte b4 = 2;
            if (vgaVar.h.a.n() == 2) {
                arrayList2.add(new rga(vgaVar, b4));
            }
            byte b5 = 3;
            if (vgaVar.h.a.n() == 1 || vgaVar.h.a.n() == 3) {
                arrayList2.add(new tga(vgaVar, vgaVar.h, false, false));
                arrayList2.add(new tga(vgaVar, vgaVar.h, true, false));
                arrayList2.add(new tga(vgaVar, vgaVar.h, false, true));
                arrayList2.add(new tga(vgaVar, vgaVar.h, true, true));
                arrayList2.add(new rga(vgaVar, b5, objArr == true ? 1 : 0));
            }
            if (vgaVar.h.a.n() == 3) {
                mga mgaVar3 = vgaVar.h;
                mgaVar3.i = (mgaVar3.d * 0.8f) + mgaVar3.b;
                mgaVar3.j = (mgaVar3.e * 1.2f) + mgaVar3.c + mgaVar3.f;
                rga rgaVar2 = new rga(vgaVar, b);
                arrayList2.add(rgaVar2);
                rgaVar2.b = false;
                arrayList.add(rgaVar2);
            }
            vgaVar.l = new rga(vgaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (vgaVar.h.a.n() != 4) {
                vgaVar.l.c = false;
            }
            rga rgaVar3 = vgaVar.l;
            rgaVar3.b = false;
            arrayList.add(rgaVar3);
            arrayList2.add(vgaVar.l);
            ee9Var.getPainting().k(vgaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = b00.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof v01) {
            vga vgaVar = this.f;
            ee9 ee9Var = vgaVar.a;
            mga mgaVar = vgaVar.h;
            if (mgaVar == null || mgaVar.f == ee9Var.getCurrentWeight()) {
                return;
            }
            vgaVar.h.f = ee9Var.getCurrentWeight();
            ee9Var.getPainting().k(vgaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof v01) {
            vga vgaVar = this.f;
            if (vgaVar.h != null) {
                vgaVar.a.getPainting().k(vgaVar.h);
            }
        }
    }

    public void setDelegate(de9 de9Var) {
        this.a = de9Var;
    }

    public void setUndoStore(zcc zccVar) {
        this.b = zccVar;
    }

    public void g(w01 w01Var) {
    }

    public void setQueue(hp3 hp3Var) {
    }
}
