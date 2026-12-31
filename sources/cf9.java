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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class cf9 extends TextureView {
    public boolean H;
    public bf9 a;
    public zff b;
    public final q38 c;
    public af9 d;
    public final jt5 e;
    public final uga f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public c21 y;

    public cf9(Context context, q38 q38Var, Bitmap bitmap, Bitmap bitmap2, nn0 nn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = q38Var;
        q38Var.f = this;
        setSurfaceTextureListener(new ye9(this, nn0Var));
        this.e = new jt5(this);
        we9 we9Var = new we9(this, (byte) 0);
        uga ugaVar = new uga();
        Paint paint = new Paint(1);
        ugaVar.c = paint;
        Paint paint2 = new Paint(1);
        ugaVar.d = paint2;
        Paint paint3 = new Paint(1);
        ugaVar.e = paint3;
        Paint paint4 = new Paint(1);
        ugaVar.f = paint4;
        Paint paint5 = new Paint(1);
        ugaVar.g = paint5;
        ugaVar.m = new ArrayList();
        ugaVar.n = new ArrayList();
        ugaVar.p = new float[2];
        ugaVar.a = this;
        ugaVar.b = we9Var;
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
        this.f = ugaVar;
        q38Var.a = new g88(this, (byte) 13);
    }

    public final void a() {
        we9 we9Var = new we9(this, (byte) 2);
        jt5 jt5Var = this.e;
        jt5Var.g = new fm8(jt5Var.a.getPainting().g.a, 0.0d, 1.0d);
        jt5Var.l = true;
        jt5Var.a(new y11(), false, we9Var);
    }

    public final void b() {
        cf9 cf9Var;
        uga ugaVar = this.f;
        if (ugaVar == null || (cf9Var = ugaVar.a) == null || cf9Var.getPainting() == null || ugaVar.h == null) {
            return;
        }
        q38 painting = cf9Var.getPainting();
        painting.f.f(new n38(painting, (byte) 0));
        ugaVar.m.clear();
        ugaVar.n.clear();
        ugaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof b21) {
            this.f.e();
        }
        af9 af9Var = this.d;
        if (af9Var == null || !af9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            af9Var.postRunnable(new d27(af9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof b21) {
            uga ugaVar = this.f;
            Paint paint = ugaVar.c;
            ArrayList arrayList = ugaVar.m;
            cf9 cf9Var = ugaVar.a;
            if (cf9Var == null || cf9Var.getPainting() == null) {
                return;
            }
            xpa xpaVar = cf9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                tga tgaVar = (tga) arrayList.get(i);
                if (tgaVar.c && !tgaVar.b) {
                    ugaVar.b(canvas, xpaVar, tgaVar);
                }
            }
            kga kgaVar = ugaVar.h;
            if (kgaVar != null && kgaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (ugaVar.h.b / xpaVar.a) * canvas.getWidth(), (ugaVar.h.c / xpaVar.b) * canvas.getHeight());
            }
            kga kgaVar2 = ugaVar.h;
            if (kgaVar2 == null || kgaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (ugaVar.h.b / xpaVar.a), canvas.getHeight() * (ugaVar.h.c / xpaVar.b), canvas.getWidth() * (ugaVar.h.i / xpaVar.a), canvas.getHeight() * (ugaVar.h.j / xpaVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (ugaVar.h.d / xpaVar.a), canvas2.getHeight() * (ugaVar.h.e / xpaVar.b), canvas2.getWidth() * (ugaVar.h.i / xpaVar.a), canvas2.getHeight() * (ugaVar.h.j / xpaVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                tga tgaVar2 = (tga) arrayList.get(i2);
                if (tgaVar2.c && tgaVar2.b) {
                    ugaVar.b(canvas2, xpaVar, tgaVar2);
                }
            }
            kga kgaVar3 = ugaVar.h;
            if (kgaVar3 == null || kgaVar3.h == 0.0f) {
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
        af9 af9Var;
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
        if (motionEvent.getPointerCount() > 1 || (af9Var = this.d) == null || !af9Var.f || !af9Var.h) {
            return;
        }
        tga tgaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof b21) {
            uga ugaVar = this.f;
            getScaleX();
            ArrayList arrayList = ugaVar.n;
            ArrayList arrayList2 = ugaVar.m;
            we9 we9Var = ugaVar.b;
            float[] fArr = ugaVar.p;
            cf9 cf9Var = ugaVar.a;
            if (cf9Var == null || cf9Var.getPainting() == null || ugaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = cf9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            ugaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            we9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        ugaVar.k = null;
                        return;
                    }
                    return;
                }
                tga tgaVar2 = ugaVar.k;
                if (tgaVar2 == null) {
                    qga qgaVar = ugaVar.l;
                    if (qgaVar != null) {
                        if (qgaVar.b) {
                            ugaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + ugaVar.i;
                        qga qgaVar2 = ugaVar.l;
                        float f7 = f6 - qgaVar2.d;
                        float f8 = (fArr[1] + ugaVar.j) - qgaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            tga tgaVar3 = (tga) arrayList.get(i4);
                            tgaVar3.b(tgaVar3.d + f7, tgaVar3.e + f8);
                        }
                    }
                } else {
                    if (tgaVar2.b) {
                        ugaVar.d(false);
                    }
                    ugaVar.k.b(fArr[0] + ugaVar.i, fArr[1] + ugaVar.j);
                }
                cf9Var.getPainting().k(ugaVar.h);
                we9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                tga tgaVar4 = (tga) arrayList2.get(i5);
                if (tgaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (tgaVar4.b) {
                        ugaVar.c(f4, f5, false);
                    }
                    double a = n3i.a(tgaVar4.d, tgaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < pm.M(40.0f) && (tgaVar == null || a < d)) {
                        tgaVar = tgaVar4;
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
            ugaVar.c(f4, f5, false);
            if (tgaVar == null) {
                kga kgaVar = ugaVar.h;
                if (kgaVar != null) {
                    if (kgaVar.a.n() == 0 || ugaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - ugaVar.h.c, 2.0d) + Math.pow(f - ugaVar.h.b, 2.0d));
                        kga kgaVar2 = ugaVar.h;
                    } else if (ugaVar.h.a.n() == i6 || ugaVar.h.a.n() == 3) {
                        kga kgaVar3 = ugaVar.h;
                        float f9 = kgaVar3.b;
                        float f10 = kgaVar3.d;
                        float f11 = kgaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = kgaVar3.c;
                        float f14 = kgaVar3.e;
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
                        if (ugaVar.h.a.n() == 3) {
                            kga kgaVar4 = ugaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, uga.a(f4, f5, kgaVar4.b, kgaVar4.c, kgaVar4.i, kgaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (ugaVar.h.a.n() == 4) {
                        xpa xpaVar = cf9Var.getPainting().g;
                        kga kgaVar5 = ugaVar.h;
                        float a2 = uga.a(f4, f5, kgaVar5.b, kgaVar5.c, kgaVar5.i, kgaVar5.j);
                        kga kgaVar6 = ugaVar.h;
                        if (Math.min(a2, uga.a(f4, f5, kgaVar6.d, kgaVar6.e, kgaVar6.i, kgaVar6.j)) - (ugaVar.h.f / 2.0f) < Math.min(xpaVar.a, xpaVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                ugaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            ugaVar.k = tgaVar;
            if (tgaVar != null) {
                if (tgaVar.b) {
                    ugaVar.c(f, f2, false);
                }
                tga tgaVar5 = ugaVar.k;
                ugaVar.i = tgaVar5.d - fArr[0];
                ugaVar.j = tgaVar5.e - fArr[1];
                return;
            }
            qga qgaVar3 = ugaVar.l;
            if (qgaVar3 != null) {
                if (qgaVar3.b) {
                    ugaVar.c(f, f2, false);
                }
                qga qgaVar4 = ugaVar.l;
                ugaVar.i = qgaVar4.d - fArr[0];
                ugaVar.j = qgaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final jt5 jt5Var = this.e;
        float scaleX = getScaleX();
        if (jt5Var.x != null || jt5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = jt5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = jt5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        jt5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - jt5Var.v;
        jt5Var.w = o3i.a(jt5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (jt5Var.a.getCurrentBrush() != null && (jt5Var.a.getCurrentBrush() instanceof v11)) {
            jt5Var.w = 1.0f - jt5Var.w;
        }
        jt5Var.v = System.currentTimeMillis();
        float f18 = jt5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, jt5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (jt5Var.a.getCurrentBrush() != null) {
                    f18 = (pm.V1(jt5Var.a.getCurrentBrush().i(), 1.0f, o3i.a(jt5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = jt5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                fm8 fm8Var = new fm8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (jt5Var.z) {
                            jt5Var.z = false;
                            return;
                        }
                        jt5Var.l = false;
                        jt5Var.s.c();
                        pm.r(jt5Var.y);
                        q38 painting = jt5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!jt5Var.e) {
                                bf9 bf9Var = jt5Var.a.a;
                                if (bf9Var == null || bf9Var.g0()) {
                                    fm8Var.d = true;
                                    e78 e78Var = new e78();
                                    Vector vector = new Vector();
                                    e78Var.b = vector;
                                    vector.add(fm8Var);
                                    jt5Var.b(e78Var);
                                }
                                jt5Var.n = 0;
                            } else if (jt5Var.n > 0) {
                                jt5Var.c(true, jt5Var.a.getCurrentBrush().i());
                                if (jt5Var.a.getCurrentBrush() instanceof v11) {
                                    final float f19 = jt5Var.k;
                                    final fm8 fm8Var2 = jt5Var.m[jt5Var.n - 1];
                                    fm8 fm8Var3 = jt5Var.h;
                                    double d9 = fm8Var3 == null ? d8 : fm8Var3.c;
                                    final float currentWeight = jt5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = jt5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    jt5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ft5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            jt5 jt5Var2 = jt5.this;
                                            jt5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            fm8 fm8Var4 = fm8Var2;
                                            double d12 = fm8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = fm8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            jt5Var2.b(new e78(new fm8[]{new fm8(d16, d19, d20), new fm8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = fm8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            jt5Var2.b(new e78(new fm8[]{new fm8((d23 * d24) + d22, (d24 * d25) + d17, d20), new fm8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                dy0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    jt5Var.r.addListener(new qg4((Object) jt5Var, (byte) 15));
                                    jt5Var.r.setDuration(240L);
                                    jt5Var.r.setInterpolator(t43.h);
                                    jt5Var.r.start();
                                }
                            }
                            jt5Var.a.getPainting().c(null, jt5Var.a.getCurrentColor(), true, new gt5(jt5Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new l38(painting, b2));
                            painting.L.addListener(new p38(painting, b2));
                            painting.L.setInterpolator(t43.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            dy0.n.a();
                        }
                        jt5Var.n = 0;
                        jt5Var.o = 0;
                        jt5Var.j = false;
                        jt5Var.b = false;
                        jt5Var.p = 0.0d;
                        jt5Var.q = 0.0d;
                        bf9 bf9Var2 = jt5Var.a.a;
                        if (bf9Var2 != null) {
                            bf9Var2.B1();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (jt5Var.z) {
                                jt5Var.z = false;
                                return;
                            }
                            jt5Var.l = false;
                            jt5Var.s.c();
                            q38 painting2 = jt5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new m38(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            pm.r(jt5Var.y);
                            q38 painting3 = jt5Var.a.getPainting();
                            painting3.f.f(new n38(painting3, b));
                            jt5Var.n = 0;
                            jt5Var.o = 0;
                            jt5Var.j = false;
                            jt5Var.b = false;
                            jt5Var.p = 0.0d;
                            jt5Var.q = 0.0d;
                            c21 c21Var = jt5Var.A;
                            if (c21Var != null) {
                                jt5Var.a.g(c21Var);
                                jt5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (jt5Var.z) {
                    if (!jt5Var.b) {
                        jt5Var.b = true;
                        jt5Var.e = false;
                        jt5Var.c = true;
                        jt5Var.g = fm8Var;
                        jt5Var.d = System.currentTimeMillis();
                        jt5Var.m[0] = fm8Var;
                        jt5Var.n = 1;
                        jt5Var.o = 1;
                        jt5Var.j = false;
                        jt5Var.f = true;
                        jt5Var.l = true;
                        pm.i3(jt5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = fm8Var.a(jt5Var.g);
                    if (a3 >= pm.M(5.0f) / scaleX) {
                        if (jt5Var.l && (a3 > pm.M(6.0f) / scaleX || jt5Var.n > 4)) {
                            jt5Var.l = false;
                            pm.r(jt5Var.y);
                        }
                        if (!jt5Var.e) {
                            bf9 bf9Var3 = jt5Var.a.a;
                            if (bf9Var3 != null) {
                                bf9Var3.C1();
                            }
                            jt5Var.e = true;
                            if (z && (jt5Var.a.getCurrentBrush() instanceof a21)) {
                                jt5Var.A = jt5Var.a.getCurrentBrush();
                                jt5Var.a.g((c21) vp1.n(1, c21.a));
                            }
                        }
                        jt5Var.m[jt5Var.n] = fm8Var;
                        if (jt5Var.a.getPainting() == null || !jt5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - jt5Var.d > 3000) {
                                jt5Var.s.c();
                                q38 painting4 = jt5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new m38(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((jt5Var.a.getCurrentBrush() instanceof a21) || (jt5Var.a.getCurrentBrush() instanceof x11)) {
                                pga pgaVar = jt5Var.s;
                                boolean z3 = a3 > ((float) pm.M(6.0f)) / scaleX;
                                synchronized (pgaVar) {
                                    pgaVar.b.add(new nga(d6, d7));
                                    z2 = pgaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    uq3 uq3Var = pga.m;
                                    lga lgaVar = pgaVar.l;
                                    AtomicBoolean atomicBoolean = pgaVar.k;
                                    if (!pgaVar.j.get()) {
                                        if (atomicBoolean.get() && !pgaVar.d && z3) {
                                            uq3Var.cancelRunnable(lgaVar);
                                            uq3Var.postRunnable(lgaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            uq3Var.postRunnable(lgaVar, 150L);
                                            i = jt5Var.n + r5;
                                            jt5Var.n = i;
                                            jt5Var.o += r5;
                                            if (i == 3) {
                                                fm8[] fm8VarArr = jt5Var.m;
                                                fm8 fm8Var4 = fm8VarArr[2];
                                                double d11 = fm8Var4.b;
                                                fm8 fm8Var5 = fm8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - fm8Var5.b, fm8Var4.a - fm8Var5.a);
                                                if (jt5Var.j) {
                                                    float a4 = o3i.a(a3 / (pm.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = jt5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        jt5Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), qp8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    jt5Var.k = atan2;
                                                    jt5Var.j = r5;
                                                }
                                                jt5Var.c(false, jt5Var.a.getCurrentBrush().i());
                                            }
                                            jt5Var.g = fm8Var;
                                            if (a3 > pm.M(8.0f) / scaleX) {
                                                jt5Var.h = fm8Var;
                                            }
                                            jt5Var.w = o3i.a((currentTimeMillis / 75.0f) + jt5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = jt5Var.n + r5;
                        jt5Var.n = i;
                        jt5Var.o += r5;
                        if (i == 3) {
                        }
                        jt5Var.g = fm8Var;
                        if (a3 > pm.M(8.0f) / scaleX) {
                        }
                        jt5Var.w = o3i.a((currentTimeMillis / 75.0f) + jt5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (jt5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = jt5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        fm8 fm8Var6 = new fm8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (jt5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        af9 af9Var = this.d;
        if (af9Var == null) {
            return;
        }
        af9Var.postRunnable(new e49(this, runnable, (byte) 17));
    }

    public c21 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public q38 getPainting() {
        return this.c;
    }

    public zff getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.H = true;
        if (this.d != null) {
            f(new we9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        q38 q38Var = this.c;
        float width = q38Var != null ? getWidth() / q38Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        xpa xpaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-xpaVar.a) / 2.0f, (-xpaVar.b) / 2.0f);
        if (this.y instanceof b21) {
            uga ugaVar = this.f;
            ugaVar.getClass();
            Matrix matrix2 = new Matrix();
            ugaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            jt5 jt5Var = this.e;
            jt5Var.getClass();
            Matrix matrix3 = new Matrix();
            jt5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        af9 af9Var = this.d;
        q38Var.y = kyh.c(kyh.b(af9Var.n, af9Var.r), kyh.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(c21 c21Var) {
        boolean z = this.y instanceof b21;
        uga ugaVar = this.f;
        if (z) {
            ugaVar.e();
        }
        this.y = c21Var;
        i();
        this.c.q(this.y);
        c21 c21Var2 = this.y;
        if (c21Var2 instanceof b21) {
            int n = ((b21) c21Var2).n();
            ArrayList arrayList = ugaVar.n;
            ArrayList arrayList2 = ugaVar.m;
            cf9 cf9Var = ugaVar.a;
            if (cf9Var == null || cf9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            ugaVar.h = new kga(b21.o(n));
            xpa xpaVar = cf9Var.getPainting().g;
            kga kgaVar = ugaVar.h;
            float f = xpaVar.a;
            kgaVar.b = f / 2.0f;
            float f2 = xpaVar.b;
            kgaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            kgaVar.e = min;
            kgaVar.d = min;
            ugaVar.h.f = cf9Var.getCurrentWeight();
            ugaVar.h.g = pm.M(32.0f);
            ugaVar.h.l = jc8.e(zhf.w0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (ugaVar.h.a.n() == 4) {
                kga kgaVar2 = ugaVar.h;
                float f3 = xpaVar.a / 2.0f;
                kgaVar2.d = f3;
                kgaVar2.b = f3;
                kgaVar2.i = f3 + 1.0f;
                float f4 = xpaVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                kgaVar2.c = f6;
                float f7 = f4 / 2.0f;
                kgaVar2.j = f7;
                kgaVar2.e = f5 * 2.0f;
                kgaVar2.k = Math.abs(f6 - f7);
                qga qgaVar = new qga(ugaVar, b3);
                arrayList2.add(qgaVar);
                rga rgaVar = new rga(ugaVar, qgaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(rgaVar);
                arrayList.add(rgaVar);
                rga rgaVar2 = new rga(ugaVar, qgaVar, b2);
                arrayList2.add(rgaVar2);
                arrayList.add(rgaVar2);
            }
            if (ugaVar.h.a.n() == 0) {
                arrayList2.add(new qga(ugaVar, b2));
            }
            byte b4 = 2;
            if (ugaVar.h.a.n() == 2) {
                arrayList2.add(new qga(ugaVar, b4));
            }
            byte b5 = 3;
            if (ugaVar.h.a.n() == 1 || ugaVar.h.a.n() == 3) {
                arrayList2.add(new sga(ugaVar, ugaVar.h, false, false));
                arrayList2.add(new sga(ugaVar, ugaVar.h, true, false));
                arrayList2.add(new sga(ugaVar, ugaVar.h, false, true));
                arrayList2.add(new sga(ugaVar, ugaVar.h, true, true));
                arrayList2.add(new qga(ugaVar, b5, objArr == true ? 1 : 0));
            }
            if (ugaVar.h.a.n() == 3) {
                kga kgaVar3 = ugaVar.h;
                kgaVar3.i = (kgaVar3.d * 0.8f) + kgaVar3.b;
                kgaVar3.j = (kgaVar3.e * 1.2f) + kgaVar3.c + kgaVar3.f;
                qga qgaVar2 = new qga(ugaVar, b);
                arrayList2.add(qgaVar2);
                qgaVar2.b = false;
                arrayList.add(qgaVar2);
            }
            ugaVar.l = new qga(ugaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (ugaVar.h.a.n() != 4) {
                ugaVar.l.c = false;
            }
            qga qgaVar3 = ugaVar.l;
            qgaVar3.b = false;
            arrayList.add(qgaVar3);
            arrayList2.add(ugaVar.l);
            cf9Var.getPainting().k(ugaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = c50.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof b21) {
            uga ugaVar = this.f;
            cf9 cf9Var = ugaVar.a;
            kga kgaVar = ugaVar.h;
            if (kgaVar == null || kgaVar.f == cf9Var.getCurrentWeight()) {
                return;
            }
            ugaVar.h.f = cf9Var.getCurrentWeight();
            cf9Var.getPainting().k(ugaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof b21) {
            uga ugaVar = this.f;
            if (ugaVar.h != null) {
                ugaVar.a.getPainting().k(ugaVar.h);
            }
        }
    }

    public void setDelegate(bf9 bf9Var) {
        this.a = bf9Var;
    }

    public void setUndoStore(zff zffVar) {
        this.b = zffVar;
    }

    public void g(c21 c21Var) {
    }

    public void setQueue(uq3 uq3Var) {
    }
}
