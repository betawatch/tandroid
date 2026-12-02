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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class jf9 extends TextureView {
    public boolean E;
    public if9 a;
    public gec b;
    public final w18 c;
    public hf9 d;
    public final at5 e;
    public final aia f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public h11 y;

    public jf9(Context context, w18 w18Var, Bitmap bitmap, Bitmap bitmap2, em0 em0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = w18Var;
        w18Var.f = this;
        setSurfaceTextureListener(new ff9(this, em0Var));
        this.e = new at5(this);
        df9 df9Var = new df9(this, (byte) 0);
        aia aiaVar = new aia();
        Paint paint = new Paint(1);
        aiaVar.c = paint;
        Paint paint2 = new Paint(1);
        aiaVar.d = paint2;
        Paint paint3 = new Paint(1);
        aiaVar.e = paint3;
        Paint paint4 = new Paint(1);
        aiaVar.f = paint4;
        Paint paint5 = new Paint(1);
        aiaVar.g = paint5;
        aiaVar.m = new ArrayList();
        aiaVar.n = new ArrayList();
        aiaVar.p = new float[2];
        aiaVar.a = this;
        aiaVar.b = df9Var;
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
        this.f = aiaVar;
        w18Var.a = new jc9(this, (byte) 1);
    }

    public final void a() {
        df9 df9Var = new df9(this, (byte) 2);
        at5 at5Var = this.e;
        at5Var.g = new ll8(at5Var.a.getPainting().g.a, 0.0d, 1.0d);
        at5Var.l = true;
        at5Var.a(new d11(), false, df9Var);
    }

    public final void b() {
        jf9 jf9Var;
        aia aiaVar = this.f;
        if (aiaVar == null || (jf9Var = aiaVar.a) == null || jf9Var.getPainting() == null || aiaVar.h == null) {
            return;
        }
        w18 painting = jf9Var.getPainting();
        painting.f.f(new t18(painting, (byte) 0));
        aiaVar.m.clear();
        aiaVar.n.clear();
        aiaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof g11) {
            this.f.e();
        }
        hf9 hf9Var = this.d;
        if (hf9Var == null || !hf9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            hf9Var.postRunnable(new p17(hf9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            zd4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof g11) {
            aia aiaVar = this.f;
            Paint paint = aiaVar.c;
            ArrayList arrayList = aiaVar.m;
            jf9 jf9Var = aiaVar.a;
            if (jf9Var == null || jf9Var.getPainting() == null) {
                return;
            }
            qra qraVar = jf9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                zha zhaVar = (zha) arrayList.get(i);
                if (zhaVar.c && !zhaVar.b) {
                    aiaVar.b(canvas, qraVar, zhaVar);
                }
            }
            rha rhaVar = aiaVar.h;
            if (rhaVar != null && rhaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (aiaVar.h.b / qraVar.a) * canvas.getWidth(), (aiaVar.h.c / qraVar.b) * canvas.getHeight());
            }
            rha rhaVar2 = aiaVar.h;
            if (rhaVar2 == null || rhaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (aiaVar.h.b / qraVar.a), canvas.getHeight() * (aiaVar.h.c / qraVar.b), canvas.getWidth() * (aiaVar.h.i / qraVar.a), canvas.getHeight() * (aiaVar.h.j / qraVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (aiaVar.h.d / qraVar.a), canvas2.getHeight() * (aiaVar.h.e / qraVar.b), canvas2.getWidth() * (aiaVar.h.i / qraVar.a), canvas2.getHeight() * (aiaVar.h.j / qraVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                zha zhaVar2 = (zha) arrayList.get(i2);
                if (zhaVar2.c && zhaVar2.b) {
                    aiaVar.b(canvas2, qraVar, zhaVar2);
                }
            }
            rha rhaVar3 = aiaVar.h;
            if (rhaVar3 == null || rhaVar3.h == 0.0f) {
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
        hf9 hf9Var;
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
        if (motionEvent.getPointerCount() > 1 || (hf9Var = this.d) == null || !hf9Var.f || !hf9Var.h) {
            return;
        }
        zha zhaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof g11) {
            aia aiaVar = this.f;
            getScaleX();
            ArrayList arrayList = aiaVar.n;
            ArrayList arrayList2 = aiaVar.m;
            df9 df9Var = aiaVar.b;
            float[] fArr = aiaVar.p;
            jf9 jf9Var = aiaVar.a;
            if (jf9Var == null || jf9Var.getPainting() == null || aiaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = jf9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            aiaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            df9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        aiaVar.k = null;
                        return;
                    }
                    return;
                }
                zha zhaVar2 = aiaVar.k;
                if (zhaVar2 == null) {
                    wha whaVar = aiaVar.l;
                    if (whaVar != null) {
                        if (whaVar.b) {
                            aiaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + aiaVar.i;
                        wha whaVar2 = aiaVar.l;
                        float f7 = f6 - whaVar2.d;
                        float f8 = (fArr[1] + aiaVar.j) - whaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            zha zhaVar3 = (zha) arrayList.get(i4);
                            zhaVar3.b(zhaVar3.d + f7, zhaVar3.e + f8);
                        }
                    }
                } else {
                    if (zhaVar2.b) {
                        aiaVar.d(false);
                    }
                    aiaVar.k.b(fArr[0] + aiaVar.i, fArr[1] + aiaVar.j);
                }
                jf9Var.getPainting().k(aiaVar.h);
                df9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                zha zhaVar4 = (zha) arrayList2.get(i5);
                if (zhaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (zhaVar4.b) {
                        aiaVar.c(f4, f5, false);
                    }
                    double a = aze.a(zhaVar4.d, zhaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < gl.M(40.0f) && (zhaVar == null || a < d)) {
                        zhaVar = zhaVar4;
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
            aiaVar.c(f4, f5, false);
            if (zhaVar == null) {
                rha rhaVar = aiaVar.h;
                if (rhaVar != null) {
                    if (rhaVar.a.n() == 0 || aiaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - aiaVar.h.c, 2.0d) + Math.pow(f - aiaVar.h.b, 2.0d));
                        rha rhaVar2 = aiaVar.h;
                    } else if (aiaVar.h.a.n() == i6 || aiaVar.h.a.n() == 3) {
                        rha rhaVar3 = aiaVar.h;
                        float f9 = rhaVar3.b;
                        float f10 = rhaVar3.d;
                        float f11 = rhaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = rhaVar3.c;
                        float f14 = rhaVar3.e;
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
                        if (aiaVar.h.a.n() == 3) {
                            rha rhaVar4 = aiaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, aia.a(f4, f5, rhaVar4.b, rhaVar4.c, rhaVar4.i, rhaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (aiaVar.h.a.n() == 4) {
                        qra qraVar = jf9Var.getPainting().g;
                        rha rhaVar5 = aiaVar.h;
                        float a2 = aia.a(f4, f5, rhaVar5.b, rhaVar5.c, rhaVar5.i, rhaVar5.j);
                        rha rhaVar6 = aiaVar.h;
                        if (Math.min(a2, aia.a(f4, f5, rhaVar6.d, rhaVar6.e, rhaVar6.i, rhaVar6.j)) - (aiaVar.h.f / 2.0f) < Math.min(qraVar.a, qraVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                aiaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            aiaVar.k = zhaVar;
            if (zhaVar != null) {
                if (zhaVar.b) {
                    aiaVar.c(f, f2, false);
                }
                zha zhaVar5 = aiaVar.k;
                aiaVar.i = zhaVar5.d - fArr[0];
                aiaVar.j = zhaVar5.e - fArr[1];
                return;
            }
            wha whaVar3 = aiaVar.l;
            if (whaVar3 != null) {
                if (whaVar3.b) {
                    aiaVar.c(f, f2, false);
                }
                wha whaVar4 = aiaVar.l;
                aiaVar.i = whaVar4.d - fArr[0];
                aiaVar.j = whaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final at5 at5Var = this.e;
        float scaleX = getScaleX();
        if (at5Var.x != null || at5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = at5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = at5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        at5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - at5Var.v;
        at5Var.w = bze.a(at5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (at5Var.a.getCurrentBrush() != null && (at5Var.a.getCurrentBrush() instanceof a11)) {
            at5Var.w = 1.0f - at5Var.w;
        }
        at5Var.v = System.currentTimeMillis();
        float f18 = at5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, at5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (at5Var.a.getCurrentBrush() != null) {
                    f18 = (gl.S1(at5Var.a.getCurrentBrush().i(), 1.0f, bze.a(at5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = at5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                ll8 ll8Var = new ll8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (at5Var.z) {
                            at5Var.z = false;
                            return;
                        }
                        at5Var.l = false;
                        at5Var.s.c();
                        gl.r(at5Var.y);
                        w18 painting = at5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!at5Var.e) {
                                if9 if9Var = at5Var.a.a;
                                if (if9Var == null || if9Var.r()) {
                                    ll8Var.d = true;
                                    t58 t58Var = new t58();
                                    Vector vector = new Vector();
                                    t58Var.b = vector;
                                    vector.add(ll8Var);
                                    at5Var.b(t58Var);
                                }
                                at5Var.n = 0;
                            } else if (at5Var.n > 0) {
                                at5Var.c(true, at5Var.a.getCurrentBrush().i());
                                if (at5Var.a.getCurrentBrush() instanceof a11) {
                                    final float f19 = at5Var.k;
                                    final ll8 ll8Var2 = at5Var.m[at5Var.n - 1];
                                    ll8 ll8Var3 = at5Var.h;
                                    double d9 = ll8Var3 == null ? d8 : ll8Var3.c;
                                    final float currentWeight = at5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = at5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    at5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ws5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            at5 at5Var2 = at5.this;
                                            at5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            ll8 ll8Var4 = ll8Var2;
                                            double d12 = ll8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = ll8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            at5Var2.b(new t58(new ll8[]{new ll8(d16, d19, d20), new ll8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = ll8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            at5Var2.b(new t58(new ll8[]{new ll8((d23 * d24) + d22, (d24 * d25) + d17, d20), new ll8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                jx0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    at5Var.r.addListener(new fd5((Object) at5Var, (byte) 4));
                                    at5Var.r.setDuration(240L);
                                    at5Var.r.setInterpolator(q53.h);
                                    at5Var.r.start();
                                }
                            }
                            at5Var.a.getPainting().c(null, at5Var.a.getCurrentColor(), true, new xs5(at5Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new r18(painting, b2));
                            painting.L.addListener(new v18(painting, b2));
                            painting.L.setInterpolator(q53.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            jx0.n.a();
                        }
                        at5Var.n = 0;
                        at5Var.o = 0;
                        at5Var.j = false;
                        at5Var.b = false;
                        at5Var.p = 0.0d;
                        at5Var.q = 0.0d;
                        if9 if9Var2 = at5Var.a.a;
                        if (if9Var2 != null) {
                            if9Var2.v();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (at5Var.z) {
                                at5Var.z = false;
                                return;
                            }
                            at5Var.l = false;
                            at5Var.s.c();
                            w18 painting2 = at5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new s18(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            gl.r(at5Var.y);
                            w18 painting3 = at5Var.a.getPainting();
                            painting3.f.f(new t18(painting3, b));
                            at5Var.n = 0;
                            at5Var.o = 0;
                            at5Var.j = false;
                            at5Var.b = false;
                            at5Var.p = 0.0d;
                            at5Var.q = 0.0d;
                            h11 h11Var = at5Var.A;
                            if (h11Var != null) {
                                at5Var.a.g(h11Var);
                                at5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (at5Var.z) {
                    if (!at5Var.b) {
                        at5Var.b = true;
                        at5Var.e = false;
                        at5Var.c = true;
                        at5Var.g = ll8Var;
                        at5Var.d = System.currentTimeMillis();
                        at5Var.m[0] = ll8Var;
                        at5Var.n = 1;
                        at5Var.o = 1;
                        at5Var.j = false;
                        at5Var.f = true;
                        at5Var.l = true;
                        gl.e3(at5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = ll8Var.a(at5Var.g);
                    if (a3 >= gl.M(5.0f) / scaleX) {
                        if (at5Var.l && (a3 > gl.M(6.0f) / scaleX || at5Var.n > 4)) {
                            at5Var.l = false;
                            gl.r(at5Var.y);
                        }
                        if (!at5Var.e) {
                            if9 if9Var3 = at5Var.a.a;
                            if (if9Var3 != null) {
                                if9Var3.w();
                            }
                            at5Var.e = true;
                            if (z && (at5Var.a.getCurrentBrush() instanceof f11)) {
                                at5Var.A = at5Var.a.getCurrentBrush();
                                at5Var.a.g((h11) pp1.m(1, h11.a));
                            }
                        }
                        at5Var.m[at5Var.n] = ll8Var;
                        if (at5Var.a.getPainting() == null || !at5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - at5Var.d > 3000) {
                                at5Var.s.c();
                                w18 painting4 = at5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new s18(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((at5Var.a.getCurrentBrush() instanceof f11) || (at5Var.a.getCurrentBrush() instanceof c11)) {
                                vha vhaVar = at5Var.s;
                                boolean z3 = a3 > ((float) gl.M(6.0f)) / scaleX;
                                synchronized (vhaVar) {
                                    vhaVar.b.add(new tha(d6, d7));
                                    z2 = vhaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    aq3 aq3Var = vha.m;
                                    sha shaVar = vhaVar.l;
                                    AtomicBoolean atomicBoolean = vhaVar.k;
                                    if (!vhaVar.j.get()) {
                                        if (atomicBoolean.get() && !vhaVar.d && z3) {
                                            aq3Var.cancelRunnable(shaVar);
                                            aq3Var.postRunnable(shaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            aq3Var.postRunnable(shaVar, 150L);
                                            i = at5Var.n + r5;
                                            at5Var.n = i;
                                            at5Var.o += r5;
                                            if (i == 3) {
                                                ll8[] ll8VarArr = at5Var.m;
                                                ll8 ll8Var4 = ll8VarArr[2];
                                                double d11 = ll8Var4.b;
                                                ll8 ll8Var5 = ll8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - ll8Var5.b, ll8Var4.a - ll8Var5.a);
                                                if (at5Var.j) {
                                                    float a4 = bze.a(a3 / (gl.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = at5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        at5Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), zo8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    at5Var.k = atan2;
                                                    at5Var.j = r5;
                                                }
                                                at5Var.c(false, at5Var.a.getCurrentBrush().i());
                                            }
                                            at5Var.g = ll8Var;
                                            if (a3 > gl.M(8.0f) / scaleX) {
                                                at5Var.h = ll8Var;
                                            }
                                            at5Var.w = bze.a((currentTimeMillis / 75.0f) + at5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = at5Var.n + r5;
                        at5Var.n = i;
                        at5Var.o += r5;
                        if (i == 3) {
                        }
                        at5Var.g = ll8Var;
                        if (a3 > gl.M(8.0f) / scaleX) {
                        }
                        at5Var.w = bze.a((currentTimeMillis / 75.0f) + at5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (at5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = at5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        ll8 ll8Var6 = new ll8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (at5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        hf9 hf9Var = this.d;
        if (hf9Var == null) {
            return;
        }
        hf9Var.postRunnable(new b49(this, runnable, (byte) 14));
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

    public w18 getPainting() {
        return this.c;
    }

    public gec getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new df9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        w18 w18Var = this.c;
        float width = w18Var != null ? getWidth() / w18Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        qra qraVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-qraVar.a) / 2.0f, (-qraVar.b) / 2.0f);
        if (this.y instanceof g11) {
            aia aiaVar = this.f;
            aiaVar.getClass();
            Matrix matrix2 = new Matrix();
            aiaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            at5 at5Var = this.e;
            at5Var.getClass();
            Matrix matrix3 = new Matrix();
            at5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        hf9 hf9Var = this.d;
        w18Var.y = gte.c(gte.b(hf9Var.n, hf9Var.r), gte.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(h11 h11Var) {
        boolean z = this.y instanceof g11;
        aia aiaVar = this.f;
        if (z) {
            aiaVar.e();
        }
        this.y = h11Var;
        i();
        this.c.q(this.y);
        h11 h11Var2 = this.y;
        if (h11Var2 instanceof g11) {
            int n = ((g11) h11Var2).n();
            ArrayList arrayList = aiaVar.n;
            ArrayList arrayList2 = aiaVar.m;
            jf9 jf9Var = aiaVar.a;
            if (jf9Var == null || jf9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            aiaVar.h = new rha(g11.o(n));
            qra qraVar = jf9Var.getPainting().g;
            rha rhaVar = aiaVar.h;
            float f = qraVar.a;
            rhaVar.b = f / 2.0f;
            float f2 = qraVar.b;
            rhaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            rhaVar.e = min;
            rhaVar.d = min;
            aiaVar.h.f = jf9Var.getCurrentWeight();
            aiaVar.h.g = gl.M(32.0f);
            aiaVar.h.l = kb8.e(dgc.t0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (aiaVar.h.a.n() == 4) {
                rha rhaVar2 = aiaVar.h;
                float f3 = qraVar.a / 2.0f;
                rhaVar2.d = f3;
                rhaVar2.b = f3;
                rhaVar2.i = f3 + 1.0f;
                float f4 = qraVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                rhaVar2.c = f6;
                float f7 = f4 / 2.0f;
                rhaVar2.j = f7;
                rhaVar2.e = f5 * 2.0f;
                rhaVar2.k = Math.abs(f6 - f7);
                wha whaVar = new wha(aiaVar, b3);
                arrayList2.add(whaVar);
                xha xhaVar = new xha(aiaVar, whaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(xhaVar);
                arrayList.add(xhaVar);
                xha xhaVar2 = new xha(aiaVar, whaVar, b2);
                arrayList2.add(xhaVar2);
                arrayList.add(xhaVar2);
            }
            if (aiaVar.h.a.n() == 0) {
                arrayList2.add(new wha(aiaVar, b2));
            }
            byte b4 = 2;
            if (aiaVar.h.a.n() == 2) {
                arrayList2.add(new wha(aiaVar, b4));
            }
            byte b5 = 3;
            if (aiaVar.h.a.n() == 1 || aiaVar.h.a.n() == 3) {
                arrayList2.add(new yha(aiaVar, aiaVar.h, false, false));
                arrayList2.add(new yha(aiaVar, aiaVar.h, true, false));
                arrayList2.add(new yha(aiaVar, aiaVar.h, false, true));
                arrayList2.add(new yha(aiaVar, aiaVar.h, true, true));
                arrayList2.add(new wha(aiaVar, b5, objArr == true ? 1 : 0));
            }
            if (aiaVar.h.a.n() == 3) {
                rha rhaVar3 = aiaVar.h;
                rhaVar3.i = (rhaVar3.d * 0.8f) + rhaVar3.b;
                rhaVar3.j = (rhaVar3.e * 1.2f) + rhaVar3.c + rhaVar3.f;
                wha whaVar2 = new wha(aiaVar, b);
                arrayList2.add(whaVar2);
                whaVar2.b = false;
                arrayList.add(whaVar2);
            }
            aiaVar.l = new wha(aiaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (aiaVar.h.a.n() != 4) {
                aiaVar.l.c = false;
            }
            wha whaVar3 = aiaVar.l;
            whaVar3.b = false;
            arrayList.add(whaVar3);
            arrayList2.add(aiaVar.l);
            jf9Var.getPainting().k(aiaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = m00.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof g11) {
            aia aiaVar = this.f;
            jf9 jf9Var = aiaVar.a;
            rha rhaVar = aiaVar.h;
            if (rhaVar == null || rhaVar.f == jf9Var.getCurrentWeight()) {
                return;
            }
            aiaVar.h.f = jf9Var.getCurrentWeight();
            jf9Var.getPainting().k(aiaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof g11) {
            aia aiaVar = this.f;
            if (aiaVar.h != null) {
                aiaVar.a.getPainting().k(aiaVar.h);
            }
        }
    }

    public void setDelegate(if9 if9Var) {
        this.a = if9Var;
    }

    public void setUndoStore(gec gecVar) {
        this.b = gecVar;
    }

    public void g(h11 h11Var) {
    }

    public void setQueue(aq3 aq3Var) {
    }
}
