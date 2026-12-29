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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class mk9 extends TextureView {
    public boolean H;
    public lk9 a;
    public u7f b;
    public final a88 c;
    public kk9 d;
    public final tw5 e;
    public final fna f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public o21 y;

    public mk9(Context context, a88 a88Var, Bitmap bitmap, Bitmap bitmap2, tn0 tn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = a88Var;
        a88Var.f = this;
        setSurfaceTextureListener(new ik9(this, tn0Var));
        this.e = new tw5(this);
        gk9 gk9Var = new gk9(this, (byte) 0);
        fna fnaVar = new fna();
        Paint paint = new Paint(1);
        fnaVar.c = paint;
        Paint paint2 = new Paint(1);
        fnaVar.d = paint2;
        Paint paint3 = new Paint(1);
        fnaVar.e = paint3;
        Paint paint4 = new Paint(1);
        fnaVar.f = paint4;
        Paint paint5 = new Paint(1);
        fnaVar.g = paint5;
        fnaVar.m = new ArrayList();
        fnaVar.n = new ArrayList();
        fnaVar.p = new float[2];
        fnaVar.a = this;
        fnaVar.b = gk9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(nm.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(nm.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(nm.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{nm.M(8.0f), nm.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, TLObject.FLAG_30);
        this.f = fnaVar;
        a88Var.a = new v87((Object) this, (byte) 16);
    }

    public final void a() {
        gk9 gk9Var = new gk9(this, (byte) 2);
        tw5 tw5Var = this.e;
        tw5Var.g = new zq8(tw5Var.a.getPainting().g.a, 0.0d, 1.0d);
        tw5Var.l = true;
        tw5Var.a(new k21(), false, gk9Var);
    }

    public final void b() {
        mk9 mk9Var;
        fna fnaVar = this.f;
        if (fnaVar == null || (mk9Var = fnaVar.a) == null || mk9Var.getPainting() == null || fnaVar.h == null) {
            return;
        }
        a88 painting = mk9Var.getPainting();
        painting.f.f(new x78(painting, (byte) 0));
        fnaVar.m.clear();
        fnaVar.n.clear();
        fnaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof n21) {
            this.f.e();
        }
        kk9 kk9Var = this.d;
        if (kk9Var == null || !kk9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            kk9Var.postRunnable(new a67(kk9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof n21) {
            fna fnaVar = this.f;
            Paint paint = fnaVar.c;
            ArrayList arrayList = fnaVar.m;
            mk9 mk9Var = fnaVar.a;
            if (mk9Var == null || mk9Var.getPainting() == null) {
                return;
            }
            owa owaVar = mk9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                ena enaVar = (ena) arrayList.get(i);
                if (enaVar.c && !enaVar.b) {
                    fnaVar.b(canvas, owaVar, enaVar);
                }
            }
            vma vmaVar = fnaVar.h;
            if (vmaVar != null && vmaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (fnaVar.h.b / owaVar.a) * canvas.getWidth(), (fnaVar.h.c / owaVar.b) * canvas.getHeight());
            }
            vma vmaVar2 = fnaVar.h;
            if (vmaVar2 == null || vmaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (fnaVar.h.b / owaVar.a), canvas.getHeight() * (fnaVar.h.c / owaVar.b), canvas.getWidth() * (fnaVar.h.i / owaVar.a), canvas.getHeight() * (fnaVar.h.j / owaVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (fnaVar.h.d / owaVar.a), canvas2.getHeight() * (fnaVar.h.e / owaVar.b), canvas2.getWidth() * (fnaVar.h.i / owaVar.a), canvas2.getHeight() * (fnaVar.h.j / owaVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ena enaVar2 = (ena) arrayList.get(i2);
                if (enaVar2.c && enaVar2.b) {
                    fnaVar.b(canvas2, owaVar, enaVar2);
                }
            }
            vma vmaVar3 = fnaVar.h;
            if (vmaVar3 == null || vmaVar3.h == 0.0f) {
                return;
            }
            canvas2.restore();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x024e, code lost:
    
        if (((r7 - java.lang.Math.min(r0.d, r0.e)) - (r1.h.f / 2.0f)) >= nm.M(30.0f)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0212, code lost:
    
        if (r5 < nm.M(r34)) goto L88;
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
        kk9 kk9Var;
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
        if (motionEvent.getPointerCount() > 1 || (kk9Var = this.d) == null || !kk9Var.f || !kk9Var.h) {
            return;
        }
        ena enaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof n21) {
            fna fnaVar = this.f;
            getScaleX();
            ArrayList arrayList = fnaVar.n;
            ArrayList arrayList2 = fnaVar.m;
            gk9 gk9Var = fnaVar.b;
            float[] fArr = fnaVar.p;
            mk9 mk9Var = fnaVar.a;
            if (mk9Var == null || mk9Var.getPainting() == null || fnaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = mk9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            fnaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            gk9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        fnaVar.k = null;
                        return;
                    }
                    return;
                }
                ena enaVar2 = fnaVar.k;
                if (enaVar2 == null) {
                    bna bnaVar = fnaVar.l;
                    if (bnaVar != null) {
                        if (bnaVar.b) {
                            fnaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + fnaVar.i;
                        bna bnaVar2 = fnaVar.l;
                        float f7 = f6 - bnaVar2.d;
                        float f8 = (fArr[1] + fnaVar.j) - bnaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            ena enaVar3 = (ena) arrayList.get(i4);
                            enaVar3.b(enaVar3.d + f7, enaVar3.e + f8);
                        }
                    }
                } else {
                    if (enaVar2.b) {
                        fnaVar.d(false);
                    }
                    fnaVar.k.b(fArr[0] + fnaVar.i, fArr[1] + fnaVar.j);
                }
                mk9Var.getPainting().k(fnaVar.h);
                gk9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                ena enaVar4 = (ena) arrayList2.get(i5);
                if (enaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (enaVar4.b) {
                        fnaVar.c(f4, f5, false);
                    }
                    double a = lvh.a(enaVar4.d, enaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < nm.M(40.0f) && (enaVar == null || a < d)) {
                        enaVar = enaVar4;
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
            fnaVar.c(f4, f5, false);
            if (enaVar == null) {
                vma vmaVar = fnaVar.h;
                if (vmaVar != null) {
                    if (vmaVar.a.n() == 0 || fnaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - fnaVar.h.c, 2.0d) + Math.pow(f - fnaVar.h.b, 2.0d));
                        vma vmaVar2 = fnaVar.h;
                    } else if (fnaVar.h.a.n() == i6 || fnaVar.h.a.n() == 3) {
                        vma vmaVar3 = fnaVar.h;
                        float f9 = vmaVar3.b;
                        float f10 = vmaVar3.d;
                        float f11 = vmaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = vmaVar3.c;
                        float f14 = vmaVar3.e;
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
                        if (fnaVar.h.a.n() == 3) {
                            vma vmaVar4 = fnaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, fna.a(f4, f5, vmaVar4.b, vmaVar4.c, vmaVar4.i, vmaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (fnaVar.h.a.n() == 4) {
                        owa owaVar = mk9Var.getPainting().g;
                        vma vmaVar5 = fnaVar.h;
                        float a2 = fna.a(f4, f5, vmaVar5.b, vmaVar5.c, vmaVar5.i, vmaVar5.j);
                        vma vmaVar6 = fnaVar.h;
                        if (Math.min(a2, fna.a(f4, f5, vmaVar6.d, vmaVar6.e, vmaVar6.i, vmaVar6.j)) - (fnaVar.h.f / 2.0f) < Math.min(owaVar.a, owaVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                fnaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            fnaVar.k = enaVar;
            if (enaVar != null) {
                if (enaVar.b) {
                    fnaVar.c(f, f2, false);
                }
                ena enaVar5 = fnaVar.k;
                fnaVar.i = enaVar5.d - fArr[0];
                fnaVar.j = enaVar5.e - fArr[1];
                return;
            }
            bna bnaVar3 = fnaVar.l;
            if (bnaVar3 != null) {
                if (bnaVar3.b) {
                    fnaVar.c(f, f2, false);
                }
                bna bnaVar4 = fnaVar.l;
                fnaVar.i = bnaVar4.d - fArr[0];
                fnaVar.j = bnaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final tw5 tw5Var = this.e;
        float scaleX = getScaleX();
        if (tw5Var.x != null || tw5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = tw5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = tw5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        tw5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - tw5Var.v;
        tw5Var.w = mvh.a(tw5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (tw5Var.a.getCurrentBrush() != null && (tw5Var.a.getCurrentBrush() instanceof h21)) {
            tw5Var.w = 1.0f - tw5Var.w;
        }
        tw5Var.v = System.currentTimeMillis();
        float f18 = tw5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, tw5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (tw5Var.a.getCurrentBrush() != null) {
                    f18 = (nm.V1(tw5Var.a.getCurrentBrush().i(), 1.0f, mvh.a(tw5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = tw5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                zq8 zq8Var = new zq8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (tw5Var.z) {
                            tw5Var.z = false;
                            return;
                        }
                        tw5Var.l = false;
                        tw5Var.s.c();
                        nm.r(tw5Var.y);
                        a88 painting = tw5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!tw5Var.e) {
                                lk9 lk9Var = tw5Var.a.a;
                                if (lk9Var == null || lk9Var.T()) {
                                    zq8Var.d = true;
                                    ub8 ub8Var = new ub8();
                                    Vector vector = new Vector();
                                    ub8Var.b = vector;
                                    vector.add(zq8Var);
                                    tw5Var.b(ub8Var);
                                }
                                tw5Var.n = 0;
                            } else if (tw5Var.n > 0) {
                                tw5Var.c(true, tw5Var.a.getCurrentBrush().i());
                                if (tw5Var.a.getCurrentBrush() instanceof h21) {
                                    final float f19 = tw5Var.k;
                                    final zq8 zq8Var2 = tw5Var.m[tw5Var.n - 1];
                                    zq8 zq8Var3 = tw5Var.h;
                                    double d9 = zq8Var3 == null ? d8 : zq8Var3.c;
                                    final float currentWeight = tw5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = tw5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    tw5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pw5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            tw5 tw5Var2 = tw5.this;
                                            tw5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            zq8 zq8Var4 = zq8Var2;
                                            double d12 = zq8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = zq8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            tw5Var2.b(new ub8(new zq8[]{new zq8(d16, d19, d20), new zq8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = zq8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            tw5Var2.b(new ub8(new zq8[]{new zq8((d23 * d24) + d22, (d24 * d25) + d17, d20), new zq8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                oy0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    tw5Var.r.addListener(new ui4((Object) tw5Var, (byte) 15));
                                    tw5Var.r.setDuration(240L);
                                    tw5Var.r.setInterpolator(i63.h);
                                    tw5Var.r.start();
                                }
                            }
                            tw5Var.a.getPainting().c(null, tw5Var.a.getCurrentColor(), true, new qw5(tw5Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new v78(painting, b2));
                            painting.L.addListener(new z78(painting, b2));
                            painting.L.setInterpolator(i63.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            oy0.n.a();
                        }
                        tw5Var.n = 0;
                        tw5Var.o = 0;
                        tw5Var.j = false;
                        tw5Var.b = false;
                        tw5Var.p = 0.0d;
                        tw5Var.q = 0.0d;
                        lk9 lk9Var2 = tw5Var.a.a;
                        if (lk9Var2 != null) {
                            lk9Var2.q0();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (tw5Var.z) {
                                tw5Var.z = false;
                                return;
                            }
                            tw5Var.l = false;
                            tw5Var.s.c();
                            a88 painting2 = tw5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new w78(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            nm.r(tw5Var.y);
                            a88 painting3 = tw5Var.a.getPainting();
                            painting3.f.f(new x78(painting3, b));
                            tw5Var.n = 0;
                            tw5Var.o = 0;
                            tw5Var.j = false;
                            tw5Var.b = false;
                            tw5Var.p = 0.0d;
                            tw5Var.q = 0.0d;
                            o21 o21Var = tw5Var.A;
                            if (o21Var != null) {
                                tw5Var.a.g(o21Var);
                                tw5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (tw5Var.z) {
                    if (!tw5Var.b) {
                        tw5Var.b = true;
                        tw5Var.e = false;
                        tw5Var.c = true;
                        tw5Var.g = zq8Var;
                        tw5Var.d = System.currentTimeMillis();
                        tw5Var.m[0] = zq8Var;
                        tw5Var.n = 1;
                        tw5Var.o = 1;
                        tw5Var.j = false;
                        tw5Var.f = true;
                        tw5Var.l = true;
                        nm.i3(tw5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = zq8Var.a(tw5Var.g);
                    if (a3 >= nm.M(5.0f) / scaleX) {
                        if (tw5Var.l && (a3 > nm.M(6.0f) / scaleX || tw5Var.n > 4)) {
                            tw5Var.l = false;
                            nm.r(tw5Var.y);
                        }
                        if (!tw5Var.e) {
                            lk9 lk9Var3 = tw5Var.a.a;
                            if (lk9Var3 != null) {
                                lk9Var3.N0();
                            }
                            tw5Var.e = true;
                            if (z && (tw5Var.a.getCurrentBrush() instanceof m21)) {
                                tw5Var.A = tw5Var.a.getCurrentBrush();
                                tw5Var.a.g((o21) oq1.n(1, o21.a));
                            }
                        }
                        tw5Var.m[tw5Var.n] = zq8Var;
                        if (tw5Var.a.getPainting() == null || !tw5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - tw5Var.d > 3000) {
                                tw5Var.s.c();
                                a88 painting4 = tw5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new w78(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((tw5Var.a.getCurrentBrush() instanceof m21) || (tw5Var.a.getCurrentBrush() instanceof j21)) {
                                ana anaVar = tw5Var.s;
                                boolean z3 = a3 > ((float) nm.M(6.0f)) / scaleX;
                                synchronized (anaVar) {
                                    anaVar.b.add(new yma(d6, d7));
                                    z2 = anaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    ks3 ks3Var = ana.m;
                                    wma wmaVar = anaVar.l;
                                    AtomicBoolean atomicBoolean = anaVar.k;
                                    if (!anaVar.j.get()) {
                                        if (atomicBoolean.get() && !anaVar.d && z3) {
                                            ks3Var.cancelRunnable(wmaVar);
                                            ks3Var.postRunnable(wmaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            ks3Var.postRunnable(wmaVar, 150L);
                                            i = tw5Var.n + r5;
                                            tw5Var.n = i;
                                            tw5Var.o += r5;
                                            if (i == 3) {
                                                zq8[] zq8VarArr = tw5Var.m;
                                                zq8 zq8Var4 = zq8VarArr[2];
                                                double d11 = zq8Var4.b;
                                                zq8 zq8Var5 = zq8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - zq8Var5.b, zq8Var4.a - zq8Var5.a);
                                                if (tw5Var.j) {
                                                    float a4 = mvh.a(a3 / (nm.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = tw5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        tw5Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), nu8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    tw5Var.k = atan2;
                                                    tw5Var.j = r5;
                                                }
                                                tw5Var.c(false, tw5Var.a.getCurrentBrush().i());
                                            }
                                            tw5Var.g = zq8Var;
                                            if (a3 > nm.M(8.0f) / scaleX) {
                                                tw5Var.h = zq8Var;
                                            }
                                            tw5Var.w = mvh.a((currentTimeMillis / 75.0f) + tw5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = tw5Var.n + r5;
                        tw5Var.n = i;
                        tw5Var.o += r5;
                        if (i == 3) {
                        }
                        tw5Var.g = zq8Var;
                        if (a3 > nm.M(8.0f) / scaleX) {
                        }
                        tw5Var.w = mvh.a((currentTimeMillis / 75.0f) + tw5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (tw5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = tw5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        zq8 zq8Var6 = new zq8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (tw5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        kk9 kk9Var = this.d;
        if (kk9Var == null) {
            return;
        }
        kk9Var.postRunnable(new n99(this, runnable, (byte) 17));
    }

    public o21 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public a88 getPainting() {
        return this.c;
    }

    public u7f getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.H = true;
        if (this.d != null) {
            f(new gk9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        a88 a88Var = this.c;
        float width = a88Var != null ? getWidth() / a88Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        owa owaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-owaVar.a) / 2.0f, (-owaVar.b) / 2.0f);
        if (this.y instanceof n21) {
            fna fnaVar = this.f;
            fnaVar.getClass();
            Matrix matrix2 = new Matrix();
            fnaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            tw5 tw5Var = this.e;
            tw5Var.getClass();
            Matrix matrix3 = new Matrix();
            tw5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        kk9 kk9Var = this.d;
        a88Var.y = vph.c(vph.b(kk9Var.n, kk9Var.r), vph.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(o21 o21Var) {
        boolean z = this.y instanceof n21;
        fna fnaVar = this.f;
        if (z) {
            fnaVar.e();
        }
        this.y = o21Var;
        i();
        this.c.q(this.y);
        o21 o21Var2 = this.y;
        if (o21Var2 instanceof n21) {
            int n = ((n21) o21Var2).n();
            ArrayList arrayList = fnaVar.n;
            ArrayList arrayList2 = fnaVar.m;
            mk9 mk9Var = fnaVar.a;
            if (mk9Var == null || mk9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            fnaVar.h = new vma(n21.o(n));
            owa owaVar = mk9Var.getPainting().g;
            vma vmaVar = fnaVar.h;
            float f = owaVar.a;
            vmaVar.b = f / 2.0f;
            float f2 = owaVar.b;
            vmaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            vmaVar.e = min;
            vmaVar.d = min;
            fnaVar.h.f = mk9Var.getCurrentWeight();
            fnaVar.h.g = nm.M(32.0f);
            fnaVar.h.l = fh8.e(t9f.w0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (fnaVar.h.a.n() == 4) {
                vma vmaVar2 = fnaVar.h;
                float f3 = owaVar.a / 2.0f;
                vmaVar2.d = f3;
                vmaVar2.b = f3;
                vmaVar2.i = f3 + 1.0f;
                float f4 = owaVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                vmaVar2.c = f6;
                float f7 = f4 / 2.0f;
                vmaVar2.j = f7;
                vmaVar2.e = f5 * 2.0f;
                vmaVar2.k = Math.abs(f6 - f7);
                bna bnaVar = new bna(fnaVar, b3);
                arrayList2.add(bnaVar);
                cna cnaVar = new cna(fnaVar, bnaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(cnaVar);
                arrayList.add(cnaVar);
                cna cnaVar2 = new cna(fnaVar, bnaVar, b2);
                arrayList2.add(cnaVar2);
                arrayList.add(cnaVar2);
            }
            if (fnaVar.h.a.n() == 0) {
                arrayList2.add(new bna(fnaVar, b2));
            }
            byte b4 = 2;
            if (fnaVar.h.a.n() == 2) {
                arrayList2.add(new bna(fnaVar, b4));
            }
            byte b5 = 3;
            if (fnaVar.h.a.n() == 1 || fnaVar.h.a.n() == 3) {
                arrayList2.add(new dna(fnaVar, fnaVar.h, false, false));
                arrayList2.add(new dna(fnaVar, fnaVar.h, true, false));
                arrayList2.add(new dna(fnaVar, fnaVar.h, false, true));
                arrayList2.add(new dna(fnaVar, fnaVar.h, true, true));
                arrayList2.add(new bna(fnaVar, b5, objArr == true ? 1 : 0));
            }
            if (fnaVar.h.a.n() == 3) {
                vma vmaVar3 = fnaVar.h;
                vmaVar3.i = (vmaVar3.d * 0.8f) + vmaVar3.b;
                vmaVar3.j = (vmaVar3.e * 1.2f) + vmaVar3.c + vmaVar3.f;
                bna bnaVar2 = new bna(fnaVar, b);
                arrayList2.add(bnaVar2);
                bnaVar2.b = false;
                arrayList.add(bnaVar2);
            }
            fnaVar.l = new bna(fnaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (fnaVar.h.a.n() != 4) {
                fnaVar.l.c = false;
            }
            bna bnaVar3 = fnaVar.l;
            bnaVar3.b = false;
            arrayList.add(bnaVar3);
            arrayList2.add(fnaVar.l);
            mk9Var.getPainting().k(fnaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = h50.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof n21) {
            fna fnaVar = this.f;
            mk9 mk9Var = fnaVar.a;
            vma vmaVar = fnaVar.h;
            if (vmaVar == null || vmaVar.f == mk9Var.getCurrentWeight()) {
                return;
            }
            fnaVar.h.f = mk9Var.getCurrentWeight();
            mk9Var.getPainting().k(fnaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof n21) {
            fna fnaVar = this.f;
            if (fnaVar.h != null) {
                fnaVar.a.getPainting().k(fnaVar.h);
            }
        }
    }

    public void setDelegate(lk9 lk9Var) {
        this.a = lk9Var;
    }

    public void setUndoStore(u7f u7fVar) {
        this.b = u7fVar;
    }

    public void g(o21 o21Var) {
    }

    public void setQueue(ks3 ks3Var) {
    }
}
