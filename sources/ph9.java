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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class ph9 extends TextureView {
    public boolean E;
    public oh9 a;
    public xgc b;
    public final a48 c;
    public nh9 d;
    public final ku5 e;
    public final ika f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public z11 y;

    public ph9(Context context, a48 a48Var, Bitmap bitmap, Bitmap bitmap2, wm0 wm0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = a48Var;
        a48Var.f = this;
        setSurfaceTextureListener(new lh9(this, wm0Var));
        this.e = new ku5(this);
        jh9 jh9Var = new jh9(this, (byte) 0);
        ika ikaVar = new ika();
        Paint paint = new Paint(1);
        ikaVar.c = paint;
        Paint paint2 = new Paint(1);
        ikaVar.d = paint2;
        Paint paint3 = new Paint(1);
        ikaVar.e = paint3;
        Paint paint4 = new Paint(1);
        ikaVar.f = paint4;
        Paint paint5 = new Paint(1);
        ikaVar.g = paint5;
        ikaVar.m = new ArrayList();
        ikaVar.n = new ArrayList();
        ikaVar.p = new float[2];
        ikaVar.a = this;
        ikaVar.b = jh9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(ul.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(ul.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(ul.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{ul.M(8.0f), ul.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, TLObject.FLAG_30);
        this.f = ikaVar;
        a48Var.a = new cp8(this, (byte) 6);
    }

    public final void a() {
        jh9 jh9Var = new jh9(this, (byte) 2);
        ku5 ku5Var = this.e;
        ku5Var.g = new pn8(ku5Var.a.getPainting().g.a, 0.0d, 1.0d);
        ku5Var.l = true;
        ku5Var.a(new v11(), false, jh9Var);
    }

    public final void b() {
        ph9 ph9Var;
        ika ikaVar = this.f;
        if (ikaVar == null || (ph9Var = ikaVar.a) == null || ph9Var.getPainting() == null || ikaVar.h == null) {
            return;
        }
        a48 painting = ph9Var.getPainting();
        painting.f.f(new x38(painting, (byte) 0));
        ikaVar.m.clear();
        ikaVar.n.clear();
        ikaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof y11) {
            this.f.e();
        }
        nh9 nh9Var = this.d;
        if (nh9Var == null || !nh9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            nh9Var.postRunnable(new a37(nh9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            if4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof y11) {
            ika ikaVar = this.f;
            Paint paint = ikaVar.c;
            ArrayList arrayList = ikaVar.m;
            ph9 ph9Var = ikaVar.a;
            if (ph9Var == null || ph9Var.getPainting() == null) {
                return;
            }
            fua fuaVar = ph9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                hka hkaVar = (hka) arrayList.get(i);
                if (hkaVar.c && !hkaVar.b) {
                    ikaVar.b(canvas, fuaVar, hkaVar);
                }
            }
            zja zjaVar = ikaVar.h;
            if (zjaVar != null && zjaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (ikaVar.h.b / fuaVar.a) * canvas.getWidth(), (ikaVar.h.c / fuaVar.b) * canvas.getHeight());
            }
            zja zjaVar2 = ikaVar.h;
            if (zjaVar2 == null || zjaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (ikaVar.h.b / fuaVar.a), canvas.getHeight() * (ikaVar.h.c / fuaVar.b), canvas.getWidth() * (ikaVar.h.i / fuaVar.a), canvas.getHeight() * (ikaVar.h.j / fuaVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (ikaVar.h.d / fuaVar.a), canvas2.getHeight() * (ikaVar.h.e / fuaVar.b), canvas2.getWidth() * (ikaVar.h.i / fuaVar.a), canvas2.getHeight() * (ikaVar.h.j / fuaVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                hka hkaVar2 = (hka) arrayList.get(i2);
                if (hkaVar2.c && hkaVar2.b) {
                    ikaVar.b(canvas2, fuaVar, hkaVar2);
                }
            }
            zja zjaVar3 = ikaVar.h;
            if (zjaVar3 == null || zjaVar3.h == 0.0f) {
                return;
            }
            canvas2.restore();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x024e, code lost:
    
        if (((r7 - java.lang.Math.min(r0.d, r0.e)) - (r1.h.f / 2.0f)) >= ul.M(30.0f)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0212, code lost:
    
        if (r5 < ul.M(r34)) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:297:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(MotionEvent motionEvent) {
        nh9 nh9Var;
        boolean z;
        char c;
        boolean z2;
        ?? r6;
        char c2;
        int i;
        byte b;
        float f;
        float f2;
        float f3;
        float sqrt;
        int i2;
        int i3 = 1;
        if (motionEvent.getPointerCount() > 1 || (nh9Var = this.d) == null || !nh9Var.f || !nh9Var.h) {
            return;
        }
        hka hkaVar = null;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        if (this.y instanceof y11) {
            ika ikaVar = this.f;
            getScaleX();
            ArrayList arrayList = ikaVar.n;
            ArrayList arrayList2 = ikaVar.m;
            jh9 jh9Var = ikaVar.b;
            float[] fArr = ikaVar.p;
            ph9 ph9Var = ikaVar.a;
            if (ph9Var == null || ph9Var.getPainting() == null || ikaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = ph9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            ikaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            jh9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        ikaVar.k = null;
                        return;
                    }
                    return;
                }
                hka hkaVar2 = ikaVar.k;
                if (hkaVar2 == null) {
                    eka ekaVar = ikaVar.l;
                    if (ekaVar != null) {
                        if (ekaVar.b) {
                            ikaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + ikaVar.i;
                        eka ekaVar2 = ikaVar.l;
                        float f7 = f6 - ekaVar2.d;
                        float f8 = (fArr[1] + ikaVar.j) - ekaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            hka hkaVar3 = (hka) arrayList.get(i4);
                            hkaVar3.b(hkaVar3.d + f7, hkaVar3.e + f8);
                        }
                    }
                } else {
                    if (hkaVar2.b) {
                        ikaVar.d(false);
                    }
                    ikaVar.k.b(fArr[0] + ikaVar.i, fArr[1] + ikaVar.j);
                }
                ph9Var.getPainting().k(ikaVar.h);
                jh9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                hka hkaVar4 = (hka) arrayList2.get(i5);
                if (hkaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (hkaVar4.b) {
                        ikaVar.c(f4, f5, false);
                    }
                    double a = s1f.a(hkaVar4.d, hkaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < ul.M(40.0f) && (hkaVar == null || a < d)) {
                        hkaVar = hkaVar4;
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
            ikaVar.c(f4, f5, false);
            if (hkaVar == null) {
                zja zjaVar = ikaVar.h;
                if (zjaVar != null) {
                    if (zjaVar.a.n() == 0 || ikaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - ikaVar.h.c, 2.0d) + Math.pow(f - ikaVar.h.b, 2.0d));
                        zja zjaVar2 = ikaVar.h;
                    } else if (ikaVar.h.a.n() == i6 || ikaVar.h.a.n() == 3) {
                        zja zjaVar3 = ikaVar.h;
                        float f9 = zjaVar3.b;
                        float f10 = zjaVar3.d;
                        float f11 = zjaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = zjaVar3.c;
                        float f14 = zjaVar3.e;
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
                        if (ikaVar.h.a.n() == 3) {
                            zja zjaVar4 = ikaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, ika.a(f4, f5, zjaVar4.b, zjaVar4.c, zjaVar4.i, zjaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (ikaVar.h.a.n() == 4) {
                        fua fuaVar = ph9Var.getPainting().g;
                        zja zjaVar5 = ikaVar.h;
                        float a2 = ika.a(f4, f5, zjaVar5.b, zjaVar5.c, zjaVar5.i, zjaVar5.j);
                        zja zjaVar6 = ikaVar.h;
                        if (Math.min(a2, ika.a(f4, f5, zjaVar6.d, zjaVar6.e, zjaVar6.i, zjaVar6.j)) - (ikaVar.h.f / 2.0f) < Math.min(fuaVar.a, fuaVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                ikaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            ikaVar.k = hkaVar;
            if (hkaVar != null) {
                if (hkaVar.b) {
                    ikaVar.c(f, f2, false);
                }
                hka hkaVar5 = ikaVar.k;
                ikaVar.i = hkaVar5.d - fArr[0];
                ikaVar.j = hkaVar5.e - fArr[1];
                return;
            }
            eka ekaVar3 = ikaVar.l;
            if (ekaVar3 != null) {
                if (ekaVar3.b) {
                    ikaVar.c(f, f2, false);
                }
                eka ekaVar4 = ikaVar.l;
                ikaVar.i = ekaVar4.d - fArr[0];
                ikaVar.j = ekaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final ku5 ku5Var = this.e;
        float scaleX = getScaleX();
        if (ku5Var.x != null || ku5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = ku5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = ku5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        ku5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - ku5Var.v;
        ku5Var.w = t1f.a(ku5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (ku5Var.a.getCurrentBrush() != null && (ku5Var.a.getCurrentBrush() instanceof s11)) {
            ku5Var.w = 1.0f - ku5Var.w;
        }
        ku5Var.v = System.currentTimeMillis();
        float f18 = ku5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, ku5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (ku5Var.a.getCurrentBrush() != null) {
                    f18 = (ul.T1(ku5Var.a.getCurrentBrush().i(), 1.0f, t1f.a(ku5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = ku5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                pn8 pn8Var = new pn8(d6, d7, d8);
                byte b2 = 8;
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (ku5Var.z) {
                            ku5Var.z = false;
                            return;
                        }
                        ku5Var.l = false;
                        ku5Var.s.c();
                        ul.r(ku5Var.y);
                        a48 painting = ku5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!ku5Var.e) {
                                oh9 oh9Var = ku5Var.a.a;
                                if (oh9Var == null || oh9Var.v()) {
                                    pn8Var.d = true;
                                    z78 z78Var = new z78();
                                    Vector vector = new Vector();
                                    z78Var.b = vector;
                                    vector.add(pn8Var);
                                    ku5Var.b(z78Var);
                                }
                                ku5Var.n = 0;
                            } else if (ku5Var.n > 0) {
                                ku5Var.c(true, ku5Var.a.getCurrentBrush().i());
                                if (ku5Var.a.getCurrentBrush() instanceof s11) {
                                    final float f19 = ku5Var.k;
                                    final pn8 pn8Var2 = ku5Var.m[ku5Var.n - 1];
                                    pn8 pn8Var3 = ku5Var.h;
                                    double d9 = pn8Var3 == null ? d8 : pn8Var3.c;
                                    final float currentWeight = ku5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = ku5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ku5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: gu5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            ku5 ku5Var2 = ku5.this;
                                            ku5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            pn8 pn8Var4 = pn8Var2;
                                            double d12 = pn8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = pn8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            ku5Var2.b(new z78(new pn8[]{new pn8(d16, d19, d20), new pn8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = pn8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            ku5Var2.b(new z78(new pn8[]{new pn8((d23 * d24) + d22, (d24 * d25) + d17, d20), new pn8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                by0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    ku5Var.r.addListener(new xw4(ku5Var, b2));
                                    ku5Var.r.setDuration(240L);
                                    ku5Var.r.setInterpolator(n63.h);
                                    ku5Var.r.start();
                                }
                            }
                            ku5Var.a.getPainting().c(null, ku5Var.a.getCurrentColor(), true, new hu5(ku5Var, z5 ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b3 = 1;
                            ofFloat2.addUpdateListener(new v38(painting, b3));
                            painting.L.addListener(new z38(painting, b3));
                            painting.L.setInterpolator(n63.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            by0.n.a();
                        }
                        ku5Var.n = 0;
                        ku5Var.o = 0;
                        ku5Var.j = false;
                        ku5Var.b = false;
                        ku5Var.p = 0.0d;
                        ku5Var.q = 0.0d;
                        oh9 oh9Var2 = ku5Var.a.a;
                        if (oh9Var2 != null) {
                            oh9Var2.J();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (ku5Var.z) {
                                ku5Var.z = false;
                                return;
                            }
                            ku5Var.l = false;
                            ku5Var.s.c();
                            a48 painting2 = ku5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new w38(painting2, z4 ? 1 : 0, b));
                            }
                            ul.r(ku5Var.y);
                            a48 painting3 = ku5Var.a.getPainting();
                            painting3.f.f(new x38(painting3, b));
                            ku5Var.n = 0;
                            ku5Var.o = 0;
                            ku5Var.j = false;
                            ku5Var.b = false;
                            ku5Var.p = 0.0d;
                            ku5Var.q = 0.0d;
                            z11 z11Var = ku5Var.A;
                            if (z11Var != null) {
                                ku5Var.a.g(z11Var);
                                ku5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (ku5Var.z) {
                    if (!ku5Var.b) {
                        ku5Var.b = true;
                        ku5Var.e = false;
                        ku5Var.c = true;
                        ku5Var.g = pn8Var;
                        ku5Var.d = System.currentTimeMillis();
                        ku5Var.m[0] = pn8Var;
                        ku5Var.n = 1;
                        ku5Var.o = 1;
                        ku5Var.j = false;
                        ku5Var.f = true;
                        ku5Var.l = true;
                        ul.f3(ku5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = pn8Var.a(ku5Var.g);
                    if (a3 >= ul.M(5.0f) / scaleX) {
                        if (ku5Var.l && (a3 > ul.M(6.0f) / scaleX || ku5Var.n > 4)) {
                            ku5Var.l = false;
                            ul.r(ku5Var.y);
                        }
                        if (!ku5Var.e) {
                            oh9 oh9Var3 = ku5Var.a.a;
                            if (oh9Var3 != null) {
                                oh9Var3.K();
                            }
                            ku5Var.e = true;
                            if (z && (ku5Var.a.getCurrentBrush() instanceof x11)) {
                                ku5Var.A = ku5Var.a.getCurrentBrush();
                                ku5Var.a.g((z11) iq1.o(1, z11.a));
                            }
                        }
                        ku5Var.m[ku5Var.n] = pn8Var;
                        if (ku5Var.a.getPainting() == null || !ku5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - ku5Var.d > 3000) {
                                ku5Var.s.c();
                                a48 painting4 = ku5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new w38(painting4, z3 ? 1 : 0, (byte) 1));
                                }
                            } else if ((ku5Var.a.getCurrentBrush() instanceof x11) || (ku5Var.a.getCurrentBrush() instanceof u11)) {
                                dka dkaVar = ku5Var.s;
                                boolean z6 = a3 > ((float) ul.M(6.0f)) / scaleX;
                                synchronized (dkaVar) {
                                    c = 2;
                                    dkaVar.b.add(new bka(d6, d7));
                                    z2 = dkaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    br3 br3Var = dka.m;
                                    aka akaVar = dkaVar.l;
                                    AtomicBoolean atomicBoolean = dkaVar.k;
                                    if (!dkaVar.j.get()) {
                                        if (atomicBoolean.get() && !dkaVar.d && z6) {
                                            br3Var.cancelRunnable(akaVar);
                                            br3Var.postRunnable(akaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r6 = 1;
                                            atomicBoolean.set(true);
                                            br3Var.postRunnable(akaVar, 150L);
                                            c2 = c;
                                            i = ku5Var.n + r6;
                                            ku5Var.n = i;
                                            ku5Var.o += r6;
                                            if (i == 3) {
                                                pn8[] pn8VarArr = ku5Var.m;
                                                pn8 pn8Var4 = pn8VarArr[c2];
                                                double d11 = pn8Var4.b;
                                                pn8 pn8Var5 = pn8VarArr[r6];
                                                float atan2 = (float) Math.atan2(d11 - pn8Var5.b, pn8Var4.a - pn8Var5.a);
                                                if (ku5Var.j) {
                                                    float a4 = t1f.a(a3 / (ul.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = ku5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        ku5Var.k = (float) Math.atan2((Math.sin(d13) * d12) + (Math.sin(d15) * d14), er8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    ku5Var.k = atan2;
                                                    ku5Var.j = r6;
                                                }
                                                ku5Var.c(false, ku5Var.a.getCurrentBrush().i());
                                            }
                                            ku5Var.g = pn8Var;
                                            if (a3 > ul.M(8.0f) / scaleX) {
                                                ku5Var.h = pn8Var;
                                            }
                                            ku5Var.w = t1f.a((currentTimeMillis / 75.0f) + ku5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                                r6 = 1;
                                c2 = c;
                                i = ku5Var.n + r6;
                                ku5Var.n = i;
                                ku5Var.o += r6;
                                if (i == 3) {
                                }
                                ku5Var.g = pn8Var;
                                if (a3 > ul.M(8.0f) / scaleX) {
                                }
                                ku5Var.w = t1f.a((currentTimeMillis / 75.0f) + ku5Var.w, 0.6f, 1.0f);
                                return;
                            }
                        }
                        c = 2;
                        r6 = 1;
                        c2 = c;
                        i = ku5Var.n + r6;
                        ku5Var.n = i;
                        ku5Var.o += r6;
                        if (i == 3) {
                        }
                        ku5Var.g = pn8Var;
                        if (a3 > ul.M(8.0f) / scaleX) {
                        }
                        ku5Var.w = t1f.a((currentTimeMillis / 75.0f) + ku5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (ku5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = ku5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        pn8 pn8Var6 = new pn8(d62, d72, d82);
        byte b22 = 8;
        if (actionMasked2 != 0) {
        }
        if (ku5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        nh9 nh9Var = this.d;
        if (nh9Var == null) {
            return;
        }
        nh9Var.postRunnable(new zy8(this, runnable, (byte) 24));
    }

    public z11 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public a48 getPainting() {
        return this.c;
    }

    public xgc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new jh9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        a48 a48Var = this.c;
        float width = a48Var != null ? getWidth() / a48Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        fua fuaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-fuaVar.a) / 2.0f, (-fuaVar.b) / 2.0f);
        if (this.y instanceof y11) {
            ika ikaVar = this.f;
            ikaVar.getClass();
            Matrix matrix2 = new Matrix();
            ikaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            ku5 ku5Var = this.e;
            ku5Var.getClass();
            Matrix matrix3 = new Matrix();
            ku5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        nh9 nh9Var = this.d;
        a48Var.y = zve.c(zve.b(nh9Var.n, nh9Var.r), zve.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(z11 z11Var) {
        boolean z = this.y instanceof y11;
        ika ikaVar = this.f;
        if (z) {
            ikaVar.e();
        }
        this.y = z11Var;
        i();
        this.c.q(this.y);
        z11 z11Var2 = this.y;
        if (z11Var2 instanceof y11) {
            int n = ((y11) z11Var2).n();
            ArrayList arrayList = ikaVar.n;
            ArrayList arrayList2 = ikaVar.m;
            ph9 ph9Var = ikaVar.a;
            if (ph9Var == null || ph9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            ikaVar.h = new zja(y11.o(n));
            fua fuaVar = ph9Var.getPainting().g;
            zja zjaVar = ikaVar.h;
            float f = fuaVar.a;
            zjaVar.b = f / 2.0f;
            float f2 = fuaVar.b;
            zjaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            zjaVar.e = min;
            zjaVar.d = min;
            ikaVar.h.f = ph9Var.getCurrentWeight();
            ikaVar.h.g = ul.M(32.0f);
            ikaVar.h.l = pd8.e(uic.t0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (ikaVar.h.a.n() == 4) {
                zja zjaVar2 = ikaVar.h;
                float f3 = fuaVar.a / 2.0f;
                zjaVar2.d = f3;
                zjaVar2.b = f3;
                zjaVar2.i = f3 + 1.0f;
                float f4 = fuaVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                zjaVar2.c = f6;
                float f7 = f4 / 2.0f;
                zjaVar2.j = f7;
                zjaVar2.e = f5 * 2.0f;
                zjaVar2.k = Math.abs(f6 - f7);
                eka ekaVar = new eka(ikaVar, b3);
                arrayList2.add(ekaVar);
                fka fkaVar = new fka(ikaVar, ekaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(fkaVar);
                arrayList.add(fkaVar);
                fka fkaVar2 = new fka(ikaVar, ekaVar, b2);
                arrayList2.add(fkaVar2);
                arrayList.add(fkaVar2);
            }
            if (ikaVar.h.a.n() == 0) {
                arrayList2.add(new eka(ikaVar, b2));
            }
            byte b4 = 2;
            if (ikaVar.h.a.n() == 2) {
                arrayList2.add(new eka(ikaVar, b4));
            }
            byte b5 = 3;
            if (ikaVar.h.a.n() == 1 || ikaVar.h.a.n() == 3) {
                arrayList2.add(new gka(ikaVar, ikaVar.h, false, false));
                arrayList2.add(new gka(ikaVar, ikaVar.h, true, false));
                arrayList2.add(new gka(ikaVar, ikaVar.h, false, true));
                arrayList2.add(new gka(ikaVar, ikaVar.h, true, true));
                arrayList2.add(new eka(ikaVar, b5, objArr == true ? 1 : 0));
            }
            if (ikaVar.h.a.n() == 3) {
                zja zjaVar3 = ikaVar.h;
                zjaVar3.i = (zjaVar3.d * 0.8f) + zjaVar3.b;
                zjaVar3.j = (zjaVar3.e * 1.2f) + zjaVar3.c + zjaVar3.f;
                eka ekaVar2 = new eka(ikaVar, b);
                arrayList2.add(ekaVar2);
                ekaVar2.b = false;
                arrayList.add(ekaVar2);
            }
            ikaVar.l = new eka(ikaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (ikaVar.h.a.n() != 4) {
                ikaVar.l.c = false;
            }
            eka ekaVar3 = ikaVar.l;
            ekaVar3.b = false;
            arrayList.add(ekaVar3);
            arrayList2.add(ikaVar.l);
            ph9Var.getPainting().k(ikaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = f10.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof y11) {
            ika ikaVar = this.f;
            ph9 ph9Var = ikaVar.a;
            zja zjaVar = ikaVar.h;
            if (zjaVar == null || zjaVar.f == ph9Var.getCurrentWeight()) {
                return;
            }
            ikaVar.h.f = ph9Var.getCurrentWeight();
            ph9Var.getPainting().k(ikaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof y11) {
            ika ikaVar = this.f;
            if (ikaVar.h != null) {
                ikaVar.a.getPainting().k(ikaVar.h);
            }
        }
    }

    public void setDelegate(oh9 oh9Var) {
        this.a = oh9Var;
    }

    public void setUndoStore(xgc xgcVar) {
        this.b = xgcVar;
    }

    public void g(z11 z11Var) {
    }

    public void setQueue(br3 br3Var) {
    }
}
