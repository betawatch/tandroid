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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class if9 extends TextureView {
    public boolean E;
    public hf9 a;
    public eec b;
    public final v18 c;
    public gf9 d;
    public final bt5 e;
    public final zha f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public h11 y;

    public if9(Context context, v18 v18Var, Bitmap bitmap, Bitmap bitmap2, em0 em0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = v18Var;
        v18Var.f = this;
        setSurfaceTextureListener(new ef9(this, em0Var));
        this.e = new bt5(this);
        cf9 cf9Var = new cf9(this, (byte) 0);
        zha zhaVar = new zha();
        Paint paint = new Paint(1);
        zhaVar.c = paint;
        Paint paint2 = new Paint(1);
        zhaVar.d = paint2;
        Paint paint3 = new Paint(1);
        zhaVar.e = paint3;
        Paint paint4 = new Paint(1);
        zhaVar.f = paint4;
        Paint paint5 = new Paint(1);
        zhaVar.g = paint5;
        zhaVar.m = new ArrayList();
        zhaVar.n = new ArrayList();
        zhaVar.p = new float[2];
        zhaVar.a = this;
        zhaVar.b = cf9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(gl.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(gl.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(gl.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{gl.M(8.0f), gl.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, TLObject.FLAG_30);
        this.f = zhaVar;
        v18Var.a = new ic9(this, (byte) 1);
    }

    public final void a() {
        cf9 cf9Var = new cf9(this, (byte) 2);
        bt5 bt5Var = this.e;
        bt5Var.g = new kl8(bt5Var.a.getPainting().g.a, 0.0d, 1.0d);
        bt5Var.l = true;
        bt5Var.a(new d11(), false, cf9Var);
    }

    public final void b() {
        if9 if9Var;
        zha zhaVar = this.f;
        if (zhaVar == null || (if9Var = zhaVar.a) == null || if9Var.getPainting() == null || zhaVar.h == null) {
            return;
        }
        v18 painting = if9Var.getPainting();
        painting.f.f(new s18(painting, (byte) 0));
        zhaVar.m.clear();
        zhaVar.n.clear();
        zhaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof g11) {
            this.f.e();
        }
        gf9 gf9Var = this.d;
        if (gf9Var == null || !gf9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            gf9Var.postRunnable(new q17(gf9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            ae4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof g11) {
            zha zhaVar = this.f;
            Paint paint = zhaVar.c;
            ArrayList arrayList = zhaVar.m;
            if9 if9Var = zhaVar.a;
            if (if9Var == null || if9Var.getPainting() == null) {
                return;
            }
            pra praVar = if9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                yha yhaVar = (yha) arrayList.get(i);
                if (yhaVar.c && !yhaVar.b) {
                    zhaVar.b(canvas, praVar, yhaVar);
                }
            }
            qha qhaVar = zhaVar.h;
            if (qhaVar != null && qhaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (zhaVar.h.b / praVar.a) * canvas.getWidth(), (zhaVar.h.c / praVar.b) * canvas.getHeight());
            }
            qha qhaVar2 = zhaVar.h;
            if (qhaVar2 == null || qhaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (zhaVar.h.b / praVar.a), canvas.getHeight() * (zhaVar.h.c / praVar.b), canvas.getWidth() * (zhaVar.h.i / praVar.a), canvas.getHeight() * (zhaVar.h.j / praVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (zhaVar.h.d / praVar.a), canvas2.getHeight() * (zhaVar.h.e / praVar.b), canvas2.getWidth() * (zhaVar.h.i / praVar.a), canvas2.getHeight() * (zhaVar.h.j / praVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                yha yhaVar2 = (yha) arrayList.get(i2);
                if (yhaVar2.c && yhaVar2.b) {
                    zhaVar.b(canvas2, praVar, yhaVar2);
                }
            }
            qha qhaVar3 = zhaVar.h;
            if (qhaVar3 == null || qhaVar3.h == 0.0f) {
                return;
            }
            canvas2.restore();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x024e, code lost:
    
        if (((r7 - java.lang.Math.min(r0.d, r0.e)) - (r1.h.f / 2.0f)) >= gl.M(30.0f)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0212, code lost:
    
        if (r5 < gl.M(r34)) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x073d  */
    /* JADX WARN: Removed duplicated region for block: B:296:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v35, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v52 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(MotionEvent motionEvent) {
        gf9 gf9Var;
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
        if (motionEvent.getPointerCount() > 1 || (gf9Var = this.d) == null || !gf9Var.f || !gf9Var.h) {
            return;
        }
        yha yhaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof g11) {
            zha zhaVar = this.f;
            getScaleX();
            ArrayList arrayList = zhaVar.n;
            ArrayList arrayList2 = zhaVar.m;
            cf9 cf9Var = zhaVar.b;
            float[] fArr = zhaVar.p;
            if9 if9Var = zhaVar.a;
            if (if9Var == null || if9Var.getPainting() == null || zhaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = if9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            zhaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            cf9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        zhaVar.k = null;
                        return;
                    }
                    return;
                }
                yha yhaVar2 = zhaVar.k;
                if (yhaVar2 == null) {
                    vha vhaVar = zhaVar.l;
                    if (vhaVar != null) {
                        if (vhaVar.b) {
                            zhaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + zhaVar.i;
                        vha vhaVar2 = zhaVar.l;
                        float f7 = f6 - vhaVar2.d;
                        float f8 = (fArr[1] + zhaVar.j) - vhaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            yha yhaVar3 = (yha) arrayList.get(i4);
                            yhaVar3.b(yhaVar3.d + f7, yhaVar3.e + f8);
                        }
                    }
                } else {
                    if (yhaVar2.b) {
                        zhaVar.d(false);
                    }
                    zhaVar.k.b(fArr[0] + zhaVar.i, fArr[1] + zhaVar.j);
                }
                if9Var.getPainting().k(zhaVar.h);
                cf9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                yha yhaVar4 = (yha) arrayList2.get(i5);
                if (yhaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (yhaVar4.b) {
                        zhaVar.c(f4, f5, false);
                    }
                    double a = zye.a(yhaVar4.d, yhaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < gl.M(40.0f) && (yhaVar == null || a < d)) {
                        yhaVar = yhaVar4;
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
            zhaVar.c(f4, f5, false);
            if (yhaVar == null) {
                qha qhaVar = zhaVar.h;
                if (qhaVar != null) {
                    if (qhaVar.a.n() == 0 || zhaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - zhaVar.h.c, 2.0d) + Math.pow(f - zhaVar.h.b, 2.0d));
                        qha qhaVar2 = zhaVar.h;
                    } else if (zhaVar.h.a.n() == i6 || zhaVar.h.a.n() == 3) {
                        qha qhaVar3 = zhaVar.h;
                        float f9 = qhaVar3.b;
                        float f10 = qhaVar3.d;
                        float f11 = qhaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = qhaVar3.c;
                        float f14 = qhaVar3.e;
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
                        if (zhaVar.h.a.n() == 3) {
                            qha qhaVar4 = zhaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, zha.a(f4, f5, qhaVar4.b, qhaVar4.c, qhaVar4.i, qhaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (zhaVar.h.a.n() == 4) {
                        pra praVar = if9Var.getPainting().g;
                        qha qhaVar5 = zhaVar.h;
                        float a2 = zha.a(f4, f5, qhaVar5.b, qhaVar5.c, qhaVar5.i, qhaVar5.j);
                        qha qhaVar6 = zhaVar.h;
                        if (Math.min(a2, zha.a(f4, f5, qhaVar6.d, qhaVar6.e, qhaVar6.i, qhaVar6.j)) - (zhaVar.h.f / 2.0f) < Math.min(praVar.a, praVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                zhaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            zhaVar.k = yhaVar;
            if (yhaVar != null) {
                if (yhaVar.b) {
                    zhaVar.c(f, f2, false);
                }
                yha yhaVar5 = zhaVar.k;
                zhaVar.i = yhaVar5.d - fArr[0];
                zhaVar.j = yhaVar5.e - fArr[1];
                return;
            }
            vha vhaVar3 = zhaVar.l;
            if (vhaVar3 != null) {
                if (vhaVar3.b) {
                    zhaVar.c(f, f2, false);
                }
                vha vhaVar4 = zhaVar.l;
                zhaVar.i = vhaVar4.d - fArr[0];
                zhaVar.j = vhaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final bt5 bt5Var = this.e;
        float scaleX = getScaleX();
        if (bt5Var.x != null || bt5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = bt5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = bt5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        bt5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - bt5Var.v;
        bt5Var.w = aze.a(bt5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (bt5Var.a.getCurrentBrush() != null && (bt5Var.a.getCurrentBrush() instanceof a11)) {
            bt5Var.w = 1.0f - bt5Var.w;
        }
        bt5Var.v = System.currentTimeMillis();
        float f18 = bt5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, bt5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (bt5Var.a.getCurrentBrush() != null) {
                    f18 = (gl.S1(bt5Var.a.getCurrentBrush().i(), 1.0f, aze.a(bt5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = bt5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                kl8 kl8Var = new kl8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (bt5Var.z) {
                            bt5Var.z = false;
                            return;
                        }
                        bt5Var.l = false;
                        bt5Var.s.c();
                        gl.r(bt5Var.y);
                        v18 painting = bt5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!bt5Var.e) {
                                hf9 hf9Var = bt5Var.a.a;
                                if (hf9Var == null || hf9Var.r()) {
                                    kl8Var.d = true;
                                    r58 r58Var = new r58();
                                    Vector vector = new Vector();
                                    r58Var.b = vector;
                                    vector.add(kl8Var);
                                    bt5Var.b(r58Var);
                                }
                                bt5Var.n = 0;
                            } else if (bt5Var.n > 0) {
                                bt5Var.c(true, bt5Var.a.getCurrentBrush().i());
                                if (bt5Var.a.getCurrentBrush() instanceof a11) {
                                    final float f19 = bt5Var.k;
                                    final kl8 kl8Var2 = bt5Var.m[bt5Var.n - 1];
                                    kl8 kl8Var3 = bt5Var.h;
                                    double d9 = kl8Var3 == null ? d8 : kl8Var3.c;
                                    final float currentWeight = bt5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = bt5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    bt5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xs5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            bt5 bt5Var2 = bt5.this;
                                            bt5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            kl8 kl8Var4 = kl8Var2;
                                            double d12 = kl8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = kl8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            bt5Var2.b(new r58(new kl8[]{new kl8(d16, d19, d20), new kl8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = kl8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            bt5Var2.b(new r58(new kl8[]{new kl8((d23 * d24) + d22, (d24 * d25) + d17, d20), new kl8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                jx0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    bt5Var.r.addListener(new gd5((Object) bt5Var, (byte) 4));
                                    bt5Var.r.setDuration(240L);
                                    bt5Var.r.setInterpolator(q53.h);
                                    bt5Var.r.start();
                                }
                            }
                            bt5Var.a.getPainting().c(null, bt5Var.a.getCurrentColor(), true, new ys5(bt5Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new q18(painting, b2));
                            painting.L.addListener(new u18(painting, b2));
                            painting.L.setInterpolator(q53.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            jx0.n.a();
                        }
                        bt5Var.n = 0;
                        bt5Var.o = 0;
                        bt5Var.j = false;
                        bt5Var.b = false;
                        bt5Var.p = 0.0d;
                        bt5Var.q = 0.0d;
                        hf9 hf9Var2 = bt5Var.a.a;
                        if (hf9Var2 != null) {
                            hf9Var2.v();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (bt5Var.z) {
                                bt5Var.z = false;
                                return;
                            }
                            bt5Var.l = false;
                            bt5Var.s.c();
                            v18 painting2 = bt5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new r18(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            gl.r(bt5Var.y);
                            v18 painting3 = bt5Var.a.getPainting();
                            painting3.f.f(new s18(painting3, b));
                            bt5Var.n = 0;
                            bt5Var.o = 0;
                            bt5Var.j = false;
                            bt5Var.b = false;
                            bt5Var.p = 0.0d;
                            bt5Var.q = 0.0d;
                            h11 h11Var = bt5Var.A;
                            if (h11Var != null) {
                                bt5Var.a.g(h11Var);
                                bt5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (bt5Var.z) {
                    if (!bt5Var.b) {
                        bt5Var.b = true;
                        bt5Var.e = false;
                        bt5Var.c = true;
                        bt5Var.g = kl8Var;
                        bt5Var.d = System.currentTimeMillis();
                        bt5Var.m[0] = kl8Var;
                        bt5Var.n = 1;
                        bt5Var.o = 1;
                        bt5Var.j = false;
                        bt5Var.f = true;
                        bt5Var.l = true;
                        gl.e3(bt5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = kl8Var.a(bt5Var.g);
                    if (a3 >= gl.M(5.0f) / scaleX) {
                        if (bt5Var.l && (a3 > gl.M(6.0f) / scaleX || bt5Var.n > 4)) {
                            bt5Var.l = false;
                            gl.r(bt5Var.y);
                        }
                        if (!bt5Var.e) {
                            hf9 hf9Var3 = bt5Var.a.a;
                            if (hf9Var3 != null) {
                                hf9Var3.w();
                            }
                            bt5Var.e = true;
                            if (z && (bt5Var.a.getCurrentBrush() instanceof f11)) {
                                bt5Var.A = bt5Var.a.getCurrentBrush();
                                bt5Var.a.g((h11) pp1.m(1, h11.a));
                            }
                        }
                        bt5Var.m[bt5Var.n] = kl8Var;
                        if (bt5Var.a.getPainting() == null || !bt5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - bt5Var.d > 3000) {
                                bt5Var.s.c();
                                v18 painting4 = bt5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new r18(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((bt5Var.a.getCurrentBrush() instanceof f11) || (bt5Var.a.getCurrentBrush() instanceof c11)) {
                                uha uhaVar = bt5Var.s;
                                boolean z3 = a3 > ((float) gl.M(6.0f)) / scaleX;
                                synchronized (uhaVar) {
                                    uhaVar.b.add(new sha(d6, d7));
                                    z2 = uhaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    bq3 bq3Var = uha.m;
                                    rha rhaVar = uhaVar.l;
                                    AtomicBoolean atomicBoolean = uhaVar.k;
                                    if (!uhaVar.j.get()) {
                                        if (atomicBoolean.get() && !uhaVar.d && z3) {
                                            bq3Var.cancelRunnable(rhaVar);
                                            bq3Var.postRunnable(rhaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            bq3Var.postRunnable(rhaVar, 150L);
                                            i = bt5Var.n + r5;
                                            bt5Var.n = i;
                                            bt5Var.o += r5;
                                            if (i == 3) {
                                                kl8[] kl8VarArr = bt5Var.m;
                                                kl8 kl8Var4 = kl8VarArr[2];
                                                double d11 = kl8Var4.b;
                                                kl8 kl8Var5 = kl8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - kl8Var5.b, kl8Var4.a - kl8Var5.a);
                                                if (bt5Var.j) {
                                                    float a4 = aze.a(a3 / (gl.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = bt5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        bt5Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), yo8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    bt5Var.k = atan2;
                                                    bt5Var.j = r5;
                                                }
                                                bt5Var.c(false, bt5Var.a.getCurrentBrush().i());
                                            }
                                            bt5Var.g = kl8Var;
                                            if (a3 > gl.M(8.0f) / scaleX) {
                                                bt5Var.h = kl8Var;
                                            }
                                            bt5Var.w = aze.a((currentTimeMillis / 75.0f) + bt5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = bt5Var.n + r5;
                        bt5Var.n = i;
                        bt5Var.o += r5;
                        if (i == 3) {
                        }
                        bt5Var.g = kl8Var;
                        if (a3 > gl.M(8.0f) / scaleX) {
                        }
                        bt5Var.w = aze.a((currentTimeMillis / 75.0f) + bt5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (bt5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = bt5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        kl8 kl8Var6 = new kl8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (bt5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        gf9 gf9Var = this.d;
        if (gf9Var == null) {
            return;
        }
        gf9Var.postRunnable(new f49(this, runnable, (byte) 13));
    }

    public h11 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public v18 getPainting() {
        return this.c;
    }

    public eec getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new cf9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        v18 v18Var = this.c;
        float width = v18Var != null ? getWidth() / v18Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        pra praVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-praVar.a) / 2.0f, (-praVar.b) / 2.0f);
        if (this.y instanceof g11) {
            zha zhaVar = this.f;
            zhaVar.getClass();
            Matrix matrix2 = new Matrix();
            zhaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            bt5 bt5Var = this.e;
            bt5Var.getClass();
            Matrix matrix3 = new Matrix();
            bt5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        gf9 gf9Var = this.d;
        v18Var.y = fte.c(fte.b(gf9Var.n, gf9Var.r), fte.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(h11 h11Var) {
        boolean z = this.y instanceof g11;
        zha zhaVar = this.f;
        if (z) {
            zhaVar.e();
        }
        this.y = h11Var;
        i();
        this.c.q(this.y);
        h11 h11Var2 = this.y;
        if (h11Var2 instanceof g11) {
            int n = ((g11) h11Var2).n();
            ArrayList arrayList = zhaVar.n;
            ArrayList arrayList2 = zhaVar.m;
            if9 if9Var = zhaVar.a;
            if (if9Var == null || if9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            zhaVar.h = new qha(g11.o(n));
            pra praVar = if9Var.getPainting().g;
            qha qhaVar = zhaVar.h;
            float f = praVar.a;
            qhaVar.b = f / 2.0f;
            float f2 = praVar.b;
            qhaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            qhaVar.e = min;
            qhaVar.d = min;
            zhaVar.h.f = if9Var.getCurrentWeight();
            zhaVar.h.g = gl.M(32.0f);
            zhaVar.h.l = jb8.e(bgc.t0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (zhaVar.h.a.n() == 4) {
                qha qhaVar2 = zhaVar.h;
                float f3 = praVar.a / 2.0f;
                qhaVar2.d = f3;
                qhaVar2.b = f3;
                qhaVar2.i = f3 + 1.0f;
                float f4 = praVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                qhaVar2.c = f6;
                float f7 = f4 / 2.0f;
                qhaVar2.j = f7;
                qhaVar2.e = f5 * 2.0f;
                qhaVar2.k = Math.abs(f6 - f7);
                vha vhaVar = new vha(zhaVar, b3);
                arrayList2.add(vhaVar);
                wha whaVar = new wha(zhaVar, vhaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(whaVar);
                arrayList.add(whaVar);
                wha whaVar2 = new wha(zhaVar, vhaVar, b2);
                arrayList2.add(whaVar2);
                arrayList.add(whaVar2);
            }
            if (zhaVar.h.a.n() == 0) {
                arrayList2.add(new vha(zhaVar, b2));
            }
            byte b4 = 2;
            if (zhaVar.h.a.n() == 2) {
                arrayList2.add(new vha(zhaVar, b4));
            }
            byte b5 = 3;
            if (zhaVar.h.a.n() == 1 || zhaVar.h.a.n() == 3) {
                arrayList2.add(new xha(zhaVar, zhaVar.h, false, false));
                arrayList2.add(new xha(zhaVar, zhaVar.h, true, false));
                arrayList2.add(new xha(zhaVar, zhaVar.h, false, true));
                arrayList2.add(new xha(zhaVar, zhaVar.h, true, true));
                arrayList2.add(new vha(zhaVar, b5, objArr == true ? 1 : 0));
            }
            if (zhaVar.h.a.n() == 3) {
                qha qhaVar3 = zhaVar.h;
                qhaVar3.i = (qhaVar3.d * 0.8f) + qhaVar3.b;
                qhaVar3.j = (qhaVar3.e * 1.2f) + qhaVar3.c + qhaVar3.f;
                vha vhaVar2 = new vha(zhaVar, b);
                arrayList2.add(vhaVar2);
                vhaVar2.b = false;
                arrayList.add(vhaVar2);
            }
            zhaVar.l = new vha(zhaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (zhaVar.h.a.n() != 4) {
                zhaVar.l.c = false;
            }
            vha vhaVar3 = zhaVar.l;
            vhaVar3.b = false;
            arrayList.add(vhaVar3);
            arrayList2.add(zhaVar.l);
            if9Var.getPainting().k(zhaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = m00.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof g11) {
            zha zhaVar = this.f;
            if9 if9Var = zhaVar.a;
            qha qhaVar = zhaVar.h;
            if (qhaVar == null || qhaVar.f == if9Var.getCurrentWeight()) {
                return;
            }
            zhaVar.h.f = if9Var.getCurrentWeight();
            if9Var.getPainting().k(zhaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof g11) {
            zha zhaVar = this.f;
            if (zhaVar.h != null) {
                zhaVar.a.getPainting().k(zhaVar.h);
            }
        }
    }

    public void setDelegate(hf9 hf9Var) {
        this.a = hf9Var;
    }

    public void setUndoStore(eec eecVar) {
        this.b = eecVar;
    }

    public void g(h11 h11Var) {
    }

    public void setQueue(bq3 bq3Var) {
    }
}
