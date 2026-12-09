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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class si9 extends TextureView {
    public boolean E;
    public ri9 a;
    public rhc b;
    public final i58 c;
    public qi9 d;
    public final ov5 e;
    public final ela f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public e21 y;

    public si9(Context context, i58 i58Var, Bitmap bitmap, Bitmap bitmap2, bn0 bn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = i58Var;
        i58Var.f = this;
        setSurfaceTextureListener(new oi9(this, bn0Var));
        this.e = new ov5(this);
        mi9 mi9Var = new mi9(this, (byte) 0);
        ela elaVar = new ela();
        Paint paint = new Paint(1);
        elaVar.c = paint;
        Paint paint2 = new Paint(1);
        elaVar.d = paint2;
        Paint paint3 = new Paint(1);
        elaVar.e = paint3;
        Paint paint4 = new Paint(1);
        elaVar.f = paint4;
        Paint paint5 = new Paint(1);
        elaVar.g = paint5;
        elaVar.m = new ArrayList();
        elaVar.n = new ArrayList();
        elaVar.p = new float[2];
        elaVar.a = this;
        elaVar.b = mi9Var;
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
        this.f = elaVar;
        i58Var.a = new tm4((Object) this, (byte) 29);
    }

    public final void a() {
        mi9 mi9Var = new mi9(this, (byte) 2);
        ov5 ov5Var = this.e;
        ov5Var.g = new wo8(ov5Var.a.getPainting().g.a, 0.0d, 1.0d);
        ov5Var.l = true;
        ov5Var.a(new a21(), false, mi9Var);
    }

    public final void b() {
        si9 si9Var;
        ela elaVar = this.f;
        if (elaVar == null || (si9Var = elaVar.a) == null || si9Var.getPainting() == null || elaVar.h == null) {
            return;
        }
        i58 painting = si9Var.getPainting();
        painting.f.f(new f58(painting, (byte) 0));
        elaVar.m.clear();
        elaVar.n.clear();
        elaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof d21) {
            this.f.e();
        }
        qi9 qi9Var = this.d;
        if (qi9Var == null || !qi9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            qi9Var.postRunnable(new e47(qi9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            mf4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof d21) {
            ela elaVar = this.f;
            Paint paint = elaVar.c;
            ArrayList arrayList = elaVar.m;
            si9 si9Var = elaVar.a;
            if (si9Var == null || si9Var.getPainting() == null) {
                return;
            }
            cva cvaVar = si9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                dla dlaVar = (dla) arrayList.get(i);
                if (dlaVar.c && !dlaVar.b) {
                    elaVar.b(canvas, cvaVar, dlaVar);
                }
            }
            uka ukaVar = elaVar.h;
            if (ukaVar != null && ukaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (elaVar.h.b / cvaVar.a) * canvas.getWidth(), (elaVar.h.c / cvaVar.b) * canvas.getHeight());
            }
            uka ukaVar2 = elaVar.h;
            if (ukaVar2 == null || ukaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (elaVar.h.b / cvaVar.a), canvas.getHeight() * (elaVar.h.c / cvaVar.b), canvas.getWidth() * (elaVar.h.i / cvaVar.a), canvas.getHeight() * (elaVar.h.j / cvaVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (elaVar.h.d / cvaVar.a), canvas2.getHeight() * (elaVar.h.e / cvaVar.b), canvas2.getWidth() * (elaVar.h.i / cvaVar.a), canvas2.getHeight() * (elaVar.h.j / cvaVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                dla dlaVar2 = (dla) arrayList.get(i2);
                if (dlaVar2.c && dlaVar2.b) {
                    elaVar.b(canvas2, cvaVar, dlaVar2);
                }
            }
            uka ukaVar3 = elaVar.h;
            if (ukaVar3 == null || ukaVar3.h == 0.0f) {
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
        qi9 qi9Var;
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
        if (motionEvent.getPointerCount() > 1 || (qi9Var = this.d) == null || !qi9Var.f || !qi9Var.h) {
            return;
        }
        dla dlaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof d21) {
            ela elaVar = this.f;
            getScaleX();
            ArrayList arrayList = elaVar.n;
            ArrayList arrayList2 = elaVar.m;
            mi9 mi9Var = elaVar.b;
            float[] fArr = elaVar.p;
            si9 si9Var = elaVar.a;
            if (si9Var == null || si9Var.getPainting() == null || elaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = si9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            elaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            mi9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        elaVar.k = null;
                        return;
                    }
                    return;
                }
                dla dlaVar2 = elaVar.k;
                if (dlaVar2 == null) {
                    ala alaVar = elaVar.l;
                    if (alaVar != null) {
                        if (alaVar.b) {
                            elaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + elaVar.i;
                        ala alaVar2 = elaVar.l;
                        float f7 = f6 - alaVar2.d;
                        float f8 = (fArr[1] + elaVar.j) - alaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            dla dlaVar3 = (dla) arrayList.get(i4);
                            dlaVar3.b(dlaVar3.d + f7, dlaVar3.e + f8);
                        }
                    }
                } else {
                    if (dlaVar2.b) {
                        elaVar.d(false);
                    }
                    elaVar.k.b(fArr[0] + elaVar.i, fArr[1] + elaVar.j);
                }
                si9Var.getPainting().k(elaVar.h);
                mi9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                dla dlaVar4 = (dla) arrayList2.get(i5);
                if (dlaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (dlaVar4.b) {
                        elaVar.c(f4, f5, false);
                    }
                    double a = n2f.a(dlaVar4.d, dlaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < bm.M(40.0f) && (dlaVar == null || a < d)) {
                        dlaVar = dlaVar4;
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
            elaVar.c(f4, f5, false);
            if (dlaVar == null) {
                uka ukaVar = elaVar.h;
                if (ukaVar != null) {
                    if (ukaVar.a.n() == 0 || elaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - elaVar.h.c, 2.0d) + Math.pow(f - elaVar.h.b, 2.0d));
                        uka ukaVar2 = elaVar.h;
                    } else if (elaVar.h.a.n() == i6 || elaVar.h.a.n() == 3) {
                        uka ukaVar3 = elaVar.h;
                        float f9 = ukaVar3.b;
                        float f10 = ukaVar3.d;
                        float f11 = ukaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = ukaVar3.c;
                        float f14 = ukaVar3.e;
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
                        if (elaVar.h.a.n() == 3) {
                            uka ukaVar4 = elaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, ela.a(f4, f5, ukaVar4.b, ukaVar4.c, ukaVar4.i, ukaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (elaVar.h.a.n() == 4) {
                        cva cvaVar = si9Var.getPainting().g;
                        uka ukaVar5 = elaVar.h;
                        float a2 = ela.a(f4, f5, ukaVar5.b, ukaVar5.c, ukaVar5.i, ukaVar5.j);
                        uka ukaVar6 = elaVar.h;
                        if (Math.min(a2, ela.a(f4, f5, ukaVar6.d, ukaVar6.e, ukaVar6.i, ukaVar6.j)) - (elaVar.h.f / 2.0f) < Math.min(cvaVar.a, cvaVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                elaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            elaVar.k = dlaVar;
            if (dlaVar != null) {
                if (dlaVar.b) {
                    elaVar.c(f, f2, false);
                }
                dla dlaVar5 = elaVar.k;
                elaVar.i = dlaVar5.d - fArr[0];
                elaVar.j = dlaVar5.e - fArr[1];
                return;
            }
            ala alaVar3 = elaVar.l;
            if (alaVar3 != null) {
                if (alaVar3.b) {
                    elaVar.c(f, f2, false);
                }
                ala alaVar4 = elaVar.l;
                elaVar.i = alaVar4.d - fArr[0];
                elaVar.j = alaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final ov5 ov5Var = this.e;
        float scaleX = getScaleX();
        if (ov5Var.x != null || ov5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = ov5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = ov5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        ov5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - ov5Var.v;
        ov5Var.w = r2f.a(ov5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (ov5Var.a.getCurrentBrush() != null && (ov5Var.a.getCurrentBrush() instanceof x11)) {
            ov5Var.w = 1.0f - ov5Var.w;
        }
        ov5Var.v = System.currentTimeMillis();
        float f18 = ov5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, ov5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (ov5Var.a.getCurrentBrush() != null) {
                    f18 = (bm.U1(ov5Var.a.getCurrentBrush().i(), 1.0f, r2f.a(ov5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = ov5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                wo8 wo8Var = new wo8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (ov5Var.z) {
                            ov5Var.z = false;
                            return;
                        }
                        ov5Var.l = false;
                        ov5Var.s.c();
                        bm.r(ov5Var.y);
                        i58 painting = ov5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!ov5Var.e) {
                                ri9 ri9Var = ov5Var.a.a;
                                if (ri9Var == null || ri9Var.y()) {
                                    wo8Var.d = true;
                                    e98 e98Var = new e98();
                                    Vector vector = new Vector();
                                    e98Var.b = vector;
                                    vector.add(wo8Var);
                                    ov5Var.b(e98Var);
                                }
                                ov5Var.n = 0;
                            } else if (ov5Var.n > 0) {
                                ov5Var.c(true, ov5Var.a.getCurrentBrush().i());
                                if (ov5Var.a.getCurrentBrush() instanceof x11) {
                                    final float f19 = ov5Var.k;
                                    final wo8 wo8Var2 = ov5Var.m[ov5Var.n - 1];
                                    wo8 wo8Var3 = ov5Var.h;
                                    double d9 = wo8Var3 == null ? d8 : wo8Var3.c;
                                    final float currentWeight = ov5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = ov5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ov5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kv5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            ov5 ov5Var2 = ov5.this;
                                            ov5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            wo8 wo8Var4 = wo8Var2;
                                            double d12 = wo8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = wo8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            ov5Var2.b(new e98(new wo8[]{new wo8(d16, d19, d20), new wo8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = wo8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            ov5Var2.b(new e98(new wo8[]{new wo8((d23 * d24) + d22, (d24 * d25) + d17, d20), new wo8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                gy0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    ov5Var.r.addListener(new cx4((Object) ov5Var, (byte) 10));
                                    ov5Var.r.setDuration(240L);
                                    ov5Var.r.setInterpolator(t63.h);
                                    ov5Var.r.start();
                                }
                            }
                            ov5Var.a.getPainting().c(null, ov5Var.a.getCurrentColor(), true, new lv5(ov5Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new d58(painting, b2));
                            painting.L.addListener(new h58(painting, b2));
                            painting.L.setInterpolator(t63.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            gy0.n.a();
                        }
                        ov5Var.n = 0;
                        ov5Var.o = 0;
                        ov5Var.j = false;
                        ov5Var.b = false;
                        ov5Var.p = 0.0d;
                        ov5Var.q = 0.0d;
                        ri9 ri9Var2 = ov5Var.a.a;
                        if (ri9Var2 != null) {
                            ri9Var2.R();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (ov5Var.z) {
                                ov5Var.z = false;
                                return;
                            }
                            ov5Var.l = false;
                            ov5Var.s.c();
                            i58 painting2 = ov5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new e58(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            bm.r(ov5Var.y);
                            i58 painting3 = ov5Var.a.getPainting();
                            painting3.f.f(new f58(painting3, b));
                            ov5Var.n = 0;
                            ov5Var.o = 0;
                            ov5Var.j = false;
                            ov5Var.b = false;
                            ov5Var.p = 0.0d;
                            ov5Var.q = 0.0d;
                            e21 e21Var = ov5Var.A;
                            if (e21Var != null) {
                                ov5Var.a.g(e21Var);
                                ov5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (ov5Var.z) {
                    if (!ov5Var.b) {
                        ov5Var.b = true;
                        ov5Var.e = false;
                        ov5Var.c = true;
                        ov5Var.g = wo8Var;
                        ov5Var.d = System.currentTimeMillis();
                        ov5Var.m[0] = wo8Var;
                        ov5Var.n = 1;
                        ov5Var.o = 1;
                        ov5Var.j = false;
                        ov5Var.f = true;
                        ov5Var.l = true;
                        bm.g3(ov5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = wo8Var.a(ov5Var.g);
                    if (a3 >= bm.M(5.0f) / scaleX) {
                        if (ov5Var.l && (a3 > bm.M(6.0f) / scaleX || ov5Var.n > 4)) {
                            ov5Var.l = false;
                            bm.r(ov5Var.y);
                        }
                        if (!ov5Var.e) {
                            ri9 ri9Var3 = ov5Var.a.a;
                            if (ri9Var3 != null) {
                                ri9Var3.X();
                            }
                            ov5Var.e = true;
                            if (z && (ov5Var.a.getCurrentBrush() instanceof c21)) {
                                ov5Var.A = ov5Var.a.getCurrentBrush();
                                ov5Var.a.g((e21) nq1.o(1, e21.a));
                            }
                        }
                        ov5Var.m[ov5Var.n] = wo8Var;
                        if (ov5Var.a.getPainting() == null || !ov5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - ov5Var.d > 3000) {
                                ov5Var.s.c();
                                i58 painting4 = ov5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new e58(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((ov5Var.a.getCurrentBrush() instanceof c21) || (ov5Var.a.getCurrentBrush() instanceof z11)) {
                                zka zkaVar = ov5Var.s;
                                boolean z3 = a3 > ((float) bm.M(6.0f)) / scaleX;
                                synchronized (zkaVar) {
                                    zkaVar.b.add(new xka(d6, d7));
                                    z2 = zkaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    er3 er3Var = zka.m;
                                    vka vkaVar = zkaVar.l;
                                    AtomicBoolean atomicBoolean = zkaVar.k;
                                    if (!zkaVar.j.get()) {
                                        if (atomicBoolean.get() && !zkaVar.d && z3) {
                                            er3Var.cancelRunnable(vkaVar);
                                            er3Var.postRunnable(vkaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            er3Var.postRunnable(vkaVar, 150L);
                                            i = ov5Var.n + r5;
                                            ov5Var.n = i;
                                            ov5Var.o += r5;
                                            if (i == 3) {
                                                wo8[] wo8VarArr = ov5Var.m;
                                                wo8 wo8Var4 = wo8VarArr[2];
                                                double d11 = wo8Var4.b;
                                                wo8 wo8Var5 = wo8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - wo8Var5.b, wo8Var4.a - wo8Var5.a);
                                                if (ov5Var.j) {
                                                    float a4 = r2f.a(a3 / (bm.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = ov5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        ov5Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), js8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    ov5Var.k = atan2;
                                                    ov5Var.j = r5;
                                                }
                                                ov5Var.c(false, ov5Var.a.getCurrentBrush().i());
                                            }
                                            ov5Var.g = wo8Var;
                                            if (a3 > bm.M(8.0f) / scaleX) {
                                                ov5Var.h = wo8Var;
                                            }
                                            ov5Var.w = r2f.a((currentTimeMillis / 75.0f) + ov5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = ov5Var.n + r5;
                        ov5Var.n = i;
                        ov5Var.o += r5;
                        if (i == 3) {
                        }
                        ov5Var.g = wo8Var;
                        if (a3 > bm.M(8.0f) / scaleX) {
                        }
                        ov5Var.w = r2f.a((currentTimeMillis / 75.0f) + ov5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (ov5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = ov5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        wo8 wo8Var6 = new wo8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (ov5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        qi9 qi9Var = this.d;
        if (qi9Var == null) {
            return;
        }
        qi9Var.postRunnable(new rz8(this, runnable, (byte) 27));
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

    public i58 getPainting() {
        return this.c;
    }

    public rhc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new mi9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        i58 i58Var = this.c;
        float width = i58Var != null ? getWidth() / i58Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        cva cvaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-cvaVar.a) / 2.0f, (-cvaVar.b) / 2.0f);
        if (this.y instanceof d21) {
            ela elaVar = this.f;
            elaVar.getClass();
            Matrix matrix2 = new Matrix();
            elaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            ov5 ov5Var = this.e;
            ov5Var.getClass();
            Matrix matrix3 = new Matrix();
            ov5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        qi9 qi9Var = this.d;
        i58Var.y = swe.c(swe.b(qi9Var.n, qi9Var.r), swe.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(e21 e21Var) {
        boolean z = this.y instanceof d21;
        ela elaVar = this.f;
        if (z) {
            elaVar.e();
        }
        this.y = e21Var;
        i();
        this.c.q(this.y);
        e21 e21Var2 = this.y;
        if (e21Var2 instanceof d21) {
            int n = ((d21) e21Var2).n();
            ArrayList arrayList = elaVar.n;
            ArrayList arrayList2 = elaVar.m;
            si9 si9Var = elaVar.a;
            if (si9Var == null || si9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            elaVar.h = new uka(d21.o(n));
            cva cvaVar = si9Var.getPainting().g;
            uka ukaVar = elaVar.h;
            float f = cvaVar.a;
            ukaVar.b = f / 2.0f;
            float f2 = cvaVar.b;
            ukaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            ukaVar.e = min;
            ukaVar.d = min;
            elaVar.h.f = si9Var.getCurrentWeight();
            elaVar.h.g = bm.M(32.0f);
            elaVar.h.l = ue8.e(njc.t0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (elaVar.h.a.n() == 4) {
                uka ukaVar2 = elaVar.h;
                float f3 = cvaVar.a / 2.0f;
                ukaVar2.d = f3;
                ukaVar2.b = f3;
                ukaVar2.i = f3 + 1.0f;
                float f4 = cvaVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                ukaVar2.c = f6;
                float f7 = f4 / 2.0f;
                ukaVar2.j = f7;
                ukaVar2.e = f5 * 2.0f;
                ukaVar2.k = Math.abs(f6 - f7);
                ala alaVar = new ala(elaVar, b3);
                arrayList2.add(alaVar);
                bla blaVar = new bla(elaVar, alaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(blaVar);
                arrayList.add(blaVar);
                bla blaVar2 = new bla(elaVar, alaVar, b2);
                arrayList2.add(blaVar2);
                arrayList.add(blaVar2);
            }
            if (elaVar.h.a.n() == 0) {
                arrayList2.add(new ala(elaVar, b2));
            }
            byte b4 = 2;
            if (elaVar.h.a.n() == 2) {
                arrayList2.add(new ala(elaVar, b4));
            }
            byte b5 = 3;
            if (elaVar.h.a.n() == 1 || elaVar.h.a.n() == 3) {
                arrayList2.add(new cla(elaVar, elaVar.h, false, false));
                arrayList2.add(new cla(elaVar, elaVar.h, true, false));
                arrayList2.add(new cla(elaVar, elaVar.h, false, true));
                arrayList2.add(new cla(elaVar, elaVar.h, true, true));
                arrayList2.add(new ala(elaVar, b5, objArr == true ? 1 : 0));
            }
            if (elaVar.h.a.n() == 3) {
                uka ukaVar3 = elaVar.h;
                ukaVar3.i = (ukaVar3.d * 0.8f) + ukaVar3.b;
                ukaVar3.j = (ukaVar3.e * 1.2f) + ukaVar3.c + ukaVar3.f;
                ala alaVar2 = new ala(elaVar, b);
                arrayList2.add(alaVar2);
                alaVar2.b = false;
                arrayList.add(alaVar2);
            }
            elaVar.l = new ala(elaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (elaVar.h.a.n() != 4) {
                elaVar.l.c = false;
            }
            ala alaVar3 = elaVar.l;
            alaVar3.b = false;
            arrayList.add(alaVar3);
            arrayList2.add(elaVar.l);
            si9Var.getPainting().k(elaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = k10.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof d21) {
            ela elaVar = this.f;
            si9 si9Var = elaVar.a;
            uka ukaVar = elaVar.h;
            if (ukaVar == null || ukaVar.f == si9Var.getCurrentWeight()) {
                return;
            }
            elaVar.h.f = si9Var.getCurrentWeight();
            si9Var.getPainting().k(elaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof d21) {
            ela elaVar = this.f;
            if (elaVar.h != null) {
                elaVar.a.getPainting().k(elaVar.h);
            }
        }
    }

    public void setDelegate(ri9 ri9Var) {
        this.a = ri9Var;
    }

    public void setUndoStore(rhc rhcVar) {
        this.b = rhcVar;
    }

    public void g(e21 e21Var) {
    }

    public void setQueue(er3 er3Var) {
    }
}
