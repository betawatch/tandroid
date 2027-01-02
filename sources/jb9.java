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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class jb9 extends TextureView {
    public boolean H;
    public ib9 a;
    public yff b;
    public final a18 c;
    public hb9 d;
    public final lr5 e;
    public final gca f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public x11 y;

    public jb9(Context context, a18 a18Var, Bitmap bitmap, Bitmap bitmap2, kn0 kn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = a18Var;
        a18Var.f = this;
        setSurfaceTextureListener(new fb9(this, kn0Var));
        this.e = new lr5(this);
        db9 db9Var = new db9(this, (byte) 0);
        gca gcaVar = new gca();
        Paint paint = new Paint(1);
        gcaVar.c = paint;
        Paint paint2 = new Paint(1);
        gcaVar.d = paint2;
        Paint paint3 = new Paint(1);
        gcaVar.e = paint3;
        Paint paint4 = new Paint(1);
        gcaVar.f = paint4;
        Paint paint5 = new Paint(1);
        gcaVar.g = paint5;
        gcaVar.m = new ArrayList();
        gcaVar.n = new ArrayList();
        gcaVar.p = new float[2];
        gcaVar.a = this;
        gcaVar.b = db9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(pm.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(pm.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(pm.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{pm.M(8.0f), pm.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, TLObject.FLAG_30);
        this.f = gcaVar;
        a18Var.a = new i88(this, (byte) 13);
    }

    public final void a() {
        db9 db9Var = new db9(this, (byte) 2);
        lr5 lr5Var = this.e;
        lr5Var.g = new lj8(lr5Var.a.getPainting().g.a, 0.0d, 1.0d);
        lr5Var.l = true;
        lr5Var.a(new t11(), false, db9Var);
    }

    public final void b() {
        jb9 jb9Var;
        gca gcaVar = this.f;
        if (gcaVar == null || (jb9Var = gcaVar.a) == null || jb9Var.getPainting() == null || gcaVar.h == null) {
            return;
        }
        a18 painting = jb9Var.getPainting();
        painting.f.f(new x08(painting, (byte) 0));
        gcaVar.m.clear();
        gcaVar.n.clear();
        gcaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof w11) {
            this.f.e();
        }
        hb9 hb9Var = this.d;
        if (hb9Var == null || !hb9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            hb9Var.postRunnable(new vz6(hb9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof w11) {
            gca gcaVar = this.f;
            Paint paint = gcaVar.c;
            ArrayList arrayList = gcaVar.m;
            jb9 jb9Var = gcaVar.a;
            if (jb9Var == null || jb9Var.getPainting() == null) {
                return;
            }
            ala alaVar = jb9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                fca fcaVar = (fca) arrayList.get(i);
                if (fcaVar.c && !fcaVar.b) {
                    gcaVar.b(canvas, alaVar, fcaVar);
                }
            }
            wba wbaVar = gcaVar.h;
            if (wbaVar != null && wbaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (gcaVar.h.b / alaVar.a) * canvas.getWidth(), (gcaVar.h.c / alaVar.b) * canvas.getHeight());
            }
            wba wbaVar2 = gcaVar.h;
            if (wbaVar2 == null || wbaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (gcaVar.h.b / alaVar.a), canvas.getHeight() * (gcaVar.h.c / alaVar.b), canvas.getWidth() * (gcaVar.h.i / alaVar.a), canvas.getHeight() * (gcaVar.h.j / alaVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (gcaVar.h.d / alaVar.a), canvas2.getHeight() * (gcaVar.h.e / alaVar.b), canvas2.getWidth() * (gcaVar.h.i / alaVar.a), canvas2.getHeight() * (gcaVar.h.j / alaVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                fca fcaVar2 = (fca) arrayList.get(i2);
                if (fcaVar2.c && fcaVar2.b) {
                    gcaVar.b(canvas2, alaVar, fcaVar2);
                }
            }
            wba wbaVar3 = gcaVar.h;
            if (wbaVar3 == null || wbaVar3.h == 0.0f) {
                return;
            }
            canvas2.restore();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x024e, code lost:
    
        if (((r7 - java.lang.Math.min(r0.d, r0.e)) - (r1.h.f / 2.0f)) >= pm.M(30.0f)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0212, code lost:
    
        if (r5 < pm.M(r34)) goto L88;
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
        hb9 hb9Var;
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
        if (motionEvent.getPointerCount() > 1 || (hb9Var = this.d) == null || !hb9Var.f || !hb9Var.h) {
            return;
        }
        fca fcaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof w11) {
            gca gcaVar = this.f;
            getScaleX();
            ArrayList arrayList = gcaVar.n;
            ArrayList arrayList2 = gcaVar.m;
            db9 db9Var = gcaVar.b;
            float[] fArr = gcaVar.p;
            jb9 jb9Var = gcaVar.a;
            if (jb9Var == null || jb9Var.getPainting() == null || gcaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = jb9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            gcaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            db9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        gcaVar.k = null;
                        return;
                    }
                    return;
                }
                fca fcaVar2 = gcaVar.k;
                if (fcaVar2 == null) {
                    cca ccaVar = gcaVar.l;
                    if (ccaVar != null) {
                        if (ccaVar.b) {
                            gcaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + gcaVar.i;
                        cca ccaVar2 = gcaVar.l;
                        float f7 = f6 - ccaVar2.d;
                        float f8 = (fArr[1] + gcaVar.j) - ccaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            fca fcaVar3 = (fca) arrayList.get(i4);
                            fcaVar3.b(fcaVar3.d + f7, fcaVar3.e + f8);
                        }
                    }
                } else {
                    if (fcaVar2.b) {
                        gcaVar.d(false);
                    }
                    gcaVar.k.b(fArr[0] + gcaVar.i, fArr[1] + gcaVar.j);
                }
                jb9Var.getPainting().k(gcaVar.h);
                db9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                fca fcaVar4 = (fca) arrayList2.get(i5);
                if (fcaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (fcaVar4.b) {
                        gcaVar.c(f4, f5, false);
                    }
                    double a = o3i.a(fcaVar4.d, fcaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < pm.M(40.0f) && (fcaVar == null || a < d)) {
                        fcaVar = fcaVar4;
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
            gcaVar.c(f4, f5, false);
            if (fcaVar == null) {
                wba wbaVar = gcaVar.h;
                if (wbaVar != null) {
                    if (wbaVar.a.n() == 0 || gcaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - gcaVar.h.c, 2.0d) + Math.pow(f - gcaVar.h.b, 2.0d));
                        wba wbaVar2 = gcaVar.h;
                    } else if (gcaVar.h.a.n() == i6 || gcaVar.h.a.n() == 3) {
                        wba wbaVar3 = gcaVar.h;
                        float f9 = wbaVar3.b;
                        float f10 = wbaVar3.d;
                        float f11 = wbaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = wbaVar3.c;
                        float f14 = wbaVar3.e;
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
                        if (gcaVar.h.a.n() == 3) {
                            wba wbaVar4 = gcaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, gca.a(f4, f5, wbaVar4.b, wbaVar4.c, wbaVar4.i, wbaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (gcaVar.h.a.n() == 4) {
                        ala alaVar = jb9Var.getPainting().g;
                        wba wbaVar5 = gcaVar.h;
                        float a2 = gca.a(f4, f5, wbaVar5.b, wbaVar5.c, wbaVar5.i, wbaVar5.j);
                        wba wbaVar6 = gcaVar.h;
                        if (Math.min(a2, gca.a(f4, f5, wbaVar6.d, wbaVar6.e, wbaVar6.i, wbaVar6.j)) - (gcaVar.h.f / 2.0f) < Math.min(alaVar.a, alaVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                gcaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            gcaVar.k = fcaVar;
            if (fcaVar != null) {
                if (fcaVar.b) {
                    gcaVar.c(f, f2, false);
                }
                fca fcaVar5 = gcaVar.k;
                gcaVar.i = fcaVar5.d - fArr[0];
                gcaVar.j = fcaVar5.e - fArr[1];
                return;
            }
            cca ccaVar3 = gcaVar.l;
            if (ccaVar3 != null) {
                if (ccaVar3.b) {
                    gcaVar.c(f, f2, false);
                }
                cca ccaVar4 = gcaVar.l;
                gcaVar.i = ccaVar4.d - fArr[0];
                gcaVar.j = ccaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final lr5 lr5Var = this.e;
        float scaleX = getScaleX();
        if (lr5Var.x != null || lr5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = lr5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = lr5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        lr5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - lr5Var.v;
        lr5Var.w = s3i.a(lr5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (lr5Var.a.getCurrentBrush() != null && (lr5Var.a.getCurrentBrush() instanceof q11)) {
            lr5Var.w = 1.0f - lr5Var.w;
        }
        lr5Var.v = System.currentTimeMillis();
        float f18 = lr5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, lr5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (lr5Var.a.getCurrentBrush() != null) {
                    f18 = (pm.V1(lr5Var.a.getCurrentBrush().i(), 1.0f, s3i.a(lr5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = lr5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                lj8 lj8Var = new lj8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (lr5Var.z) {
                            lr5Var.z = false;
                            return;
                        }
                        lr5Var.l = false;
                        lr5Var.s.c();
                        pm.r(lr5Var.y);
                        a18 painting = lr5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!lr5Var.e) {
                                ib9 ib9Var = lr5Var.a.a;
                                if (ib9Var == null || ib9Var.h0()) {
                                    lj8Var.d = true;
                                    p48 p48Var = new p48();
                                    Vector vector = new Vector();
                                    p48Var.b = vector;
                                    vector.add(lj8Var);
                                    lr5Var.b(p48Var);
                                }
                                lr5Var.n = 0;
                            } else if (lr5Var.n > 0) {
                                lr5Var.c(true, lr5Var.a.getCurrentBrush().i());
                                if (lr5Var.a.getCurrentBrush() instanceof q11) {
                                    final float f19 = lr5Var.k;
                                    final lj8 lj8Var2 = lr5Var.m[lr5Var.n - 1];
                                    lj8 lj8Var3 = lr5Var.h;
                                    double d9 = lj8Var3 == null ? d8 : lj8Var3.c;
                                    final float currentWeight = lr5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = lr5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    lr5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hr5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            lr5 lr5Var2 = lr5.this;
                                            lr5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            lj8 lj8Var4 = lj8Var2;
                                            double d12 = lj8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = lj8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            lr5Var2.b(new p48(new lj8[]{new lj8(d16, d19, d20), new lj8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = lj8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            lr5Var2.b(new p48(new lj8[]{new lj8((d23 * d24) + d22, (d24 * d25) + d17, d20), new lj8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                yx0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    lr5Var.r.addListener(new xe4((Object) lr5Var, (byte) 15));
                                    lr5Var.r.setDuration(240L);
                                    lr5Var.r.setInterpolator(q33.h);
                                    lr5Var.r.start();
                                }
                            }
                            lr5Var.a.getPainting().c(null, lr5Var.a.getCurrentColor(), true, new ir5(lr5Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new v08(painting, b2));
                            painting.L.addListener(new z08(painting, b2));
                            painting.L.setInterpolator(q33.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            yx0.n.a();
                        }
                        lr5Var.n = 0;
                        lr5Var.o = 0;
                        lr5Var.j = false;
                        lr5Var.b = false;
                        lr5Var.p = 0.0d;
                        lr5Var.q = 0.0d;
                        ib9 ib9Var2 = lr5Var.a.a;
                        if (ib9Var2 != null) {
                            ib9Var2.a1();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (lr5Var.z) {
                                lr5Var.z = false;
                                return;
                            }
                            lr5Var.l = false;
                            lr5Var.s.c();
                            a18 painting2 = lr5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new w08(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            pm.r(lr5Var.y);
                            a18 painting3 = lr5Var.a.getPainting();
                            painting3.f.f(new x08(painting3, b));
                            lr5Var.n = 0;
                            lr5Var.o = 0;
                            lr5Var.j = false;
                            lr5Var.b = false;
                            lr5Var.p = 0.0d;
                            lr5Var.q = 0.0d;
                            x11 x11Var = lr5Var.A;
                            if (x11Var != null) {
                                lr5Var.a.g(x11Var);
                                lr5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (lr5Var.z) {
                    if (!lr5Var.b) {
                        lr5Var.b = true;
                        lr5Var.e = false;
                        lr5Var.c = true;
                        lr5Var.g = lj8Var;
                        lr5Var.d = System.currentTimeMillis();
                        lr5Var.m[0] = lj8Var;
                        lr5Var.n = 1;
                        lr5Var.o = 1;
                        lr5Var.j = false;
                        lr5Var.f = true;
                        lr5Var.l = true;
                        pm.i3(lr5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = lj8Var.a(lr5Var.g);
                    if (a3 >= pm.M(5.0f) / scaleX) {
                        if (lr5Var.l && (a3 > pm.M(6.0f) / scaleX || lr5Var.n > 4)) {
                            lr5Var.l = false;
                            pm.r(lr5Var.y);
                        }
                        if (!lr5Var.e) {
                            ib9 ib9Var3 = lr5Var.a.a;
                            if (ib9Var3 != null) {
                                ib9Var3.u1();
                            }
                            lr5Var.e = true;
                            if (z && (lr5Var.a.getCurrentBrush() instanceof v11)) {
                                lr5Var.A = lr5Var.a.getCurrentBrush();
                                lr5Var.a.g((x11) op1.n(1, x11.a));
                            }
                        }
                        lr5Var.m[lr5Var.n] = lj8Var;
                        if (lr5Var.a.getPainting() == null || !lr5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - lr5Var.d > 3000) {
                                lr5Var.s.c();
                                a18 painting4 = lr5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new w08(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((lr5Var.a.getCurrentBrush() instanceof v11) || (lr5Var.a.getCurrentBrush() instanceof s11)) {
                                bca bcaVar = lr5Var.s;
                                boolean z3 = a3 > ((float) pm.M(6.0f)) / scaleX;
                                synchronized (bcaVar) {
                                    bcaVar.b.add(new zba(d6, d7));
                                    z2 = bcaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    lp3 lp3Var = bca.m;
                                    xba xbaVar = bcaVar.l;
                                    AtomicBoolean atomicBoolean = bcaVar.k;
                                    if (!bcaVar.j.get()) {
                                        if (atomicBoolean.get() && !bcaVar.d && z3) {
                                            lp3Var.cancelRunnable(xbaVar);
                                            lp3Var.postRunnable(xbaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            lp3Var.postRunnable(xbaVar, 150L);
                                            i = lr5Var.n + r5;
                                            lr5Var.n = i;
                                            lr5Var.o += r5;
                                            if (i == 3) {
                                                lj8[] lj8VarArr = lr5Var.m;
                                                lj8 lj8Var4 = lj8VarArr[2];
                                                double d11 = lj8Var4.b;
                                                lj8 lj8Var5 = lj8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - lj8Var5.b, lj8Var4.a - lj8Var5.a);
                                                if (lr5Var.j) {
                                                    float a4 = s3i.a(a3 / (pm.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = lr5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        lr5Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), qm8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    lr5Var.k = atan2;
                                                    lr5Var.j = r5;
                                                }
                                                lr5Var.c(false, lr5Var.a.getCurrentBrush().i());
                                            }
                                            lr5Var.g = lj8Var;
                                            if (a3 > pm.M(8.0f) / scaleX) {
                                                lr5Var.h = lj8Var;
                                            }
                                            lr5Var.w = s3i.a((currentTimeMillis / 75.0f) + lr5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = lr5Var.n + r5;
                        lr5Var.n = i;
                        lr5Var.o += r5;
                        if (i == 3) {
                        }
                        lr5Var.g = lj8Var;
                        if (a3 > pm.M(8.0f) / scaleX) {
                        }
                        lr5Var.w = s3i.a((currentTimeMillis / 75.0f) + lr5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (lr5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = lr5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        lj8 lj8Var6 = new lj8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (lr5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        hb9 hb9Var = this.d;
        if (hb9Var == null) {
            return;
        }
        hb9Var.postRunnable(new u09(this, runnable, (byte) 17));
    }

    public x11 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public a18 getPainting() {
        return this.c;
    }

    public yff getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.H = true;
        if (this.d != null) {
            f(new db9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        a18 a18Var = this.c;
        float width = a18Var != null ? getWidth() / a18Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        ala alaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-alaVar.a) / 2.0f, (-alaVar.b) / 2.0f);
        if (this.y instanceof w11) {
            gca gcaVar = this.f;
            gcaVar.getClass();
            Matrix matrix2 = new Matrix();
            gcaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            lr5 lr5Var = this.e;
            lr5Var.getClass();
            Matrix matrix3 = new Matrix();
            lr5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        hb9 hb9Var = this.d;
        a18Var.y = iyh.c(iyh.b(hb9Var.n, hb9Var.r), iyh.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(x11 x11Var) {
        boolean z = this.y instanceof w11;
        gca gcaVar = this.f;
        if (z) {
            gcaVar.e();
        }
        this.y = x11Var;
        i();
        this.c.q(this.y);
        x11 x11Var2 = this.y;
        if (x11Var2 instanceof w11) {
            int n = ((w11) x11Var2).n();
            ArrayList arrayList = gcaVar.n;
            ArrayList arrayList2 = gcaVar.m;
            jb9 jb9Var = gcaVar.a;
            if (jb9Var == null || jb9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            gcaVar.h = new wba(w11.o(n));
            ala alaVar = jb9Var.getPainting().g;
            wba wbaVar = gcaVar.h;
            float f = alaVar.a;
            wbaVar.b = f / 2.0f;
            float f2 = alaVar.b;
            wbaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            wbaVar.e = min;
            wbaVar.d = min;
            gcaVar.h.f = jb9Var.getCurrentWeight();
            gcaVar.h.g = pm.M(32.0f);
            gcaVar.h.l = r98.e(yhf.w0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (gcaVar.h.a.n() == 4) {
                wba wbaVar2 = gcaVar.h;
                float f3 = alaVar.a / 2.0f;
                wbaVar2.d = f3;
                wbaVar2.b = f3;
                wbaVar2.i = f3 + 1.0f;
                float f4 = alaVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                wbaVar2.c = f6;
                float f7 = f4 / 2.0f;
                wbaVar2.j = f7;
                wbaVar2.e = f5 * 2.0f;
                wbaVar2.k = Math.abs(f6 - f7);
                cca ccaVar = new cca(gcaVar, b3);
                arrayList2.add(ccaVar);
                dca dcaVar = new dca(gcaVar, ccaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(dcaVar);
                arrayList.add(dcaVar);
                dca dcaVar2 = new dca(gcaVar, ccaVar, b2);
                arrayList2.add(dcaVar2);
                arrayList.add(dcaVar2);
            }
            if (gcaVar.h.a.n() == 0) {
                arrayList2.add(new cca(gcaVar, b2));
            }
            byte b4 = 2;
            if (gcaVar.h.a.n() == 2) {
                arrayList2.add(new cca(gcaVar, b4));
            }
            byte b5 = 3;
            if (gcaVar.h.a.n() == 1 || gcaVar.h.a.n() == 3) {
                arrayList2.add(new eca(gcaVar, gcaVar.h, false, false));
                arrayList2.add(new eca(gcaVar, gcaVar.h, true, false));
                arrayList2.add(new eca(gcaVar, gcaVar.h, false, true));
                arrayList2.add(new eca(gcaVar, gcaVar.h, true, true));
                arrayList2.add(new cca(gcaVar, b5, objArr == true ? 1 : 0));
            }
            if (gcaVar.h.a.n() == 3) {
                wba wbaVar3 = gcaVar.h;
                wbaVar3.i = (wbaVar3.d * 0.8f) + wbaVar3.b;
                wbaVar3.j = (wbaVar3.e * 1.2f) + wbaVar3.c + wbaVar3.f;
                cca ccaVar2 = new cca(gcaVar, b);
                arrayList2.add(ccaVar2);
                ccaVar2.b = false;
                arrayList.add(ccaVar2);
            }
            gcaVar.l = new cca(gcaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (gcaVar.h.a.n() != 4) {
                gcaVar.l.c = false;
            }
            cca ccaVar3 = gcaVar.l;
            ccaVar3.b = false;
            arrayList.add(ccaVar3);
            arrayList2.add(gcaVar.l);
            jb9Var.getPainting().k(gcaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = b50.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof w11) {
            gca gcaVar = this.f;
            jb9 jb9Var = gcaVar.a;
            wba wbaVar = gcaVar.h;
            if (wbaVar == null || wbaVar.f == jb9Var.getCurrentWeight()) {
                return;
            }
            gcaVar.h.f = jb9Var.getCurrentWeight();
            jb9Var.getPainting().k(gcaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof w11) {
            gca gcaVar = this.f;
            if (gcaVar.h != null) {
                gcaVar.a.getPainting().k(gcaVar.h);
            }
        }
    }

    public void setDelegate(ib9 ib9Var) {
        this.a = ib9Var;
    }

    public void setUndoStore(yff yffVar) {
        this.b = yffVar;
    }

    public void g(x11 x11Var) {
    }

    public void setQueue(lp3 lp3Var) {
    }
}
