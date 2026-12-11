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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class ji9 extends TextureView {
    public boolean E;
    public ii9 a;
    public ghc b;
    public final x48 c;
    public hi9 d;
    public final nv5 e;
    public final xka f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public e21 y;

    public ji9(Context context, x48 x48Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = x48Var;
        x48Var.f = this;
        setSurfaceTextureListener(new fi9(this, cn0Var));
        this.e = new nv5(this);
        di9 di9Var = new di9(this, (byte) 0);
        xka xkaVar = new xka();
        Paint paint = new Paint(1);
        xkaVar.c = paint;
        Paint paint2 = new Paint(1);
        xkaVar.d = paint2;
        Paint paint3 = new Paint(1);
        xkaVar.e = paint3;
        Paint paint4 = new Paint(1);
        xkaVar.f = paint4;
        Paint paint5 = new Paint(1);
        xkaVar.g = paint5;
        xkaVar.m = new ArrayList();
        xkaVar.n = new ArrayList();
        xkaVar.p = new float[2];
        xkaVar.a = this;
        xkaVar.b = di9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(am.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(am.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(am.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{am.M(8.0f), am.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, TLObject.FLAG_30);
        this.f = xkaVar;
        x48Var.a = new q79(this, (byte) 3);
    }

    public final void a() {
        di9 di9Var = new di9(this, (byte) 2);
        nv5 nv5Var = this.e;
        nv5Var.g = new mo8(nv5Var.a.getPainting().g.a, 0.0d, 1.0d);
        nv5Var.l = true;
        nv5Var.a(new a21(), false, di9Var);
    }

    public final void b() {
        ji9 ji9Var;
        xka xkaVar = this.f;
        if (xkaVar == null || (ji9Var = xkaVar.a) == null || ji9Var.getPainting() == null || xkaVar.h == null) {
            return;
        }
        x48 painting = ji9Var.getPainting();
        painting.f.f(new t48(painting, (byte) 0));
        xkaVar.m.clear();
        xkaVar.n.clear();
        xkaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof d21) {
            this.f.e();
        }
        hi9 hi9Var = this.d;
        if (hi9Var == null || !hi9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            hi9Var.postRunnable(new s37(hi9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof d21) {
            xka xkaVar = this.f;
            Paint paint = xkaVar.c;
            ArrayList arrayList = xkaVar.m;
            ji9 ji9Var = xkaVar.a;
            if (ji9Var == null || ji9Var.getPainting() == null) {
                return;
            }
            wua wuaVar = ji9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                wka wkaVar = (wka) arrayList.get(i);
                if (wkaVar.c && !wkaVar.b) {
                    xkaVar.b(canvas, wuaVar, wkaVar);
                }
            }
            oka okaVar = xkaVar.h;
            if (okaVar != null && okaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (xkaVar.h.b / wuaVar.a) * canvas.getWidth(), (xkaVar.h.c / wuaVar.b) * canvas.getHeight());
            }
            oka okaVar2 = xkaVar.h;
            if (okaVar2 == null || okaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (xkaVar.h.b / wuaVar.a), canvas.getHeight() * (xkaVar.h.c / wuaVar.b), canvas.getWidth() * (xkaVar.h.i / wuaVar.a), canvas.getHeight() * (xkaVar.h.j / wuaVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (xkaVar.h.d / wuaVar.a), canvas2.getHeight() * (xkaVar.h.e / wuaVar.b), canvas2.getWidth() * (xkaVar.h.i / wuaVar.a), canvas2.getHeight() * (xkaVar.h.j / wuaVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                wka wkaVar2 = (wka) arrayList.get(i2);
                if (wkaVar2.c && wkaVar2.b) {
                    xkaVar.b(canvas2, wuaVar, wkaVar2);
                }
            }
            oka okaVar3 = xkaVar.h;
            if (okaVar3 == null || okaVar3.h == 0.0f) {
                return;
            }
            canvas2.restore();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x024e, code lost:
    
        if (((r7 - java.lang.Math.min(r0.d, r0.e)) - (r1.h.f / 2.0f)) >= am.M(30.0f)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0212, code lost:
    
        if (r5 < am.M(r34)) goto L88;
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
        hi9 hi9Var;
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
        if (motionEvent.getPointerCount() > 1 || (hi9Var = this.d) == null || !hi9Var.f || !hi9Var.h) {
            return;
        }
        wka wkaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof d21) {
            xka xkaVar = this.f;
            getScaleX();
            ArrayList arrayList = xkaVar.n;
            ArrayList arrayList2 = xkaVar.m;
            di9 di9Var = xkaVar.b;
            float[] fArr = xkaVar.p;
            ji9 ji9Var = xkaVar.a;
            if (ji9Var == null || ji9Var.getPainting() == null || xkaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = ji9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            xkaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            di9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        xkaVar.k = null;
                        return;
                    }
                    return;
                }
                wka wkaVar2 = xkaVar.k;
                if (wkaVar2 == null) {
                    tka tkaVar = xkaVar.l;
                    if (tkaVar != null) {
                        if (tkaVar.b) {
                            xkaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + xkaVar.i;
                        tka tkaVar2 = xkaVar.l;
                        float f7 = f6 - tkaVar2.d;
                        float f8 = (fArr[1] + xkaVar.j) - tkaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            wka wkaVar3 = (wka) arrayList.get(i4);
                            wkaVar3.b(wkaVar3.d + f7, wkaVar3.e + f8);
                        }
                    }
                } else {
                    if (wkaVar2.b) {
                        xkaVar.d(false);
                    }
                    xkaVar.k.b(fArr[0] + xkaVar.i, fArr[1] + xkaVar.j);
                }
                ji9Var.getPainting().k(xkaVar.h);
                di9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                wka wkaVar4 = (wka) arrayList2.get(i5);
                if (wkaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (wkaVar4.b) {
                        xkaVar.c(f4, f5, false);
                    }
                    double a = e2f.a(wkaVar4.d, wkaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < am.M(40.0f) && (wkaVar == null || a < d)) {
                        wkaVar = wkaVar4;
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
            xkaVar.c(f4, f5, false);
            if (wkaVar == null) {
                oka okaVar = xkaVar.h;
                if (okaVar != null) {
                    if (okaVar.a.n() == 0 || xkaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - xkaVar.h.c, 2.0d) + Math.pow(f - xkaVar.h.b, 2.0d));
                        oka okaVar2 = xkaVar.h;
                    } else if (xkaVar.h.a.n() == i6 || xkaVar.h.a.n() == 3) {
                        oka okaVar3 = xkaVar.h;
                        float f9 = okaVar3.b;
                        float f10 = okaVar3.d;
                        float f11 = okaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = okaVar3.c;
                        float f14 = okaVar3.e;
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
                        if (xkaVar.h.a.n() == 3) {
                            oka okaVar4 = xkaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, xka.a(f4, f5, okaVar4.b, okaVar4.c, okaVar4.i, okaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (xkaVar.h.a.n() == 4) {
                        wua wuaVar = ji9Var.getPainting().g;
                        oka okaVar5 = xkaVar.h;
                        float a2 = xka.a(f4, f5, okaVar5.b, okaVar5.c, okaVar5.i, okaVar5.j);
                        oka okaVar6 = xkaVar.h;
                        if (Math.min(a2, xka.a(f4, f5, okaVar6.d, okaVar6.e, okaVar6.i, okaVar6.j)) - (xkaVar.h.f / 2.0f) < Math.min(wuaVar.a, wuaVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                xkaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            xkaVar.k = wkaVar;
            if (wkaVar != null) {
                if (wkaVar.b) {
                    xkaVar.c(f, f2, false);
                }
                wka wkaVar5 = xkaVar.k;
                xkaVar.i = wkaVar5.d - fArr[0];
                xkaVar.j = wkaVar5.e - fArr[1];
                return;
            }
            tka tkaVar3 = xkaVar.l;
            if (tkaVar3 != null) {
                if (tkaVar3.b) {
                    xkaVar.c(f, f2, false);
                }
                tka tkaVar4 = xkaVar.l;
                xkaVar.i = tkaVar4.d - fArr[0];
                xkaVar.j = tkaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final nv5 nv5Var = this.e;
        float scaleX = getScaleX();
        if (nv5Var.x != null || nv5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = nv5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = nv5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        nv5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - nv5Var.v;
        nv5Var.w = i2f.a(nv5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (nv5Var.a.getCurrentBrush() != null && (nv5Var.a.getCurrentBrush() instanceof x11)) {
            nv5Var.w = 1.0f - nv5Var.w;
        }
        nv5Var.v = System.currentTimeMillis();
        float f18 = nv5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, nv5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (nv5Var.a.getCurrentBrush() != null) {
                    f18 = (am.U1(nv5Var.a.getCurrentBrush().i(), 1.0f, i2f.a(nv5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = nv5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                mo8 mo8Var = new mo8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (nv5Var.z) {
                            nv5Var.z = false;
                            return;
                        }
                        nv5Var.l = false;
                        nv5Var.s.c();
                        am.r(nv5Var.y);
                        x48 painting = nv5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!nv5Var.e) {
                                ii9 ii9Var = nv5Var.a.a;
                                if (ii9Var == null || ii9Var.A()) {
                                    mo8Var.d = true;
                                    u88 u88Var = new u88();
                                    Vector vector = new Vector();
                                    u88Var.b = vector;
                                    vector.add(mo8Var);
                                    nv5Var.b(u88Var);
                                }
                                nv5Var.n = 0;
                            } else if (nv5Var.n > 0) {
                                nv5Var.c(true, nv5Var.a.getCurrentBrush().i());
                                if (nv5Var.a.getCurrentBrush() instanceof x11) {
                                    final float f19 = nv5Var.k;
                                    final mo8 mo8Var2 = nv5Var.m[nv5Var.n - 1];
                                    mo8 mo8Var3 = nv5Var.h;
                                    double d9 = mo8Var3 == null ? d8 : mo8Var3.c;
                                    final float currentWeight = nv5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = nv5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    nv5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jv5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            nv5 nv5Var2 = nv5.this;
                                            nv5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            mo8 mo8Var4 = mo8Var2;
                                            double d12 = mo8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = mo8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            nv5Var2.b(new u88(new mo8[]{new mo8(d16, d19, d20), new mo8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = mo8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            nv5Var2.b(new u88(new mo8[]{new mo8((d23 * d24) + d22, (d24 * d25) + d17, d20), new mo8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                gy0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    nv5Var.r.addListener(new ax4((Object) nv5Var, (byte) 10));
                                    nv5Var.r.setDuration(240L);
                                    nv5Var.r.setInterpolator(r63.h);
                                    nv5Var.r.start();
                                }
                            }
                            nv5Var.a.getPainting().c(null, nv5Var.a.getCurrentColor(), true, new kv5(nv5Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new r48(painting, b2));
                            painting.L.addListener(new v48(painting, b2));
                            painting.L.setInterpolator(r63.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            gy0.n.a();
                        }
                        nv5Var.n = 0;
                        nv5Var.o = 0;
                        nv5Var.j = false;
                        nv5Var.b = false;
                        nv5Var.p = 0.0d;
                        nv5Var.q = 0.0d;
                        ii9 ii9Var2 = nv5Var.a.a;
                        if (ii9Var2 != null) {
                            ii9Var2.K();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (nv5Var.z) {
                                nv5Var.z = false;
                                return;
                            }
                            nv5Var.l = false;
                            nv5Var.s.c();
                            x48 painting2 = nv5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new s48(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            am.r(nv5Var.y);
                            x48 painting3 = nv5Var.a.getPainting();
                            painting3.f.f(new t48(painting3, b));
                            nv5Var.n = 0;
                            nv5Var.o = 0;
                            nv5Var.j = false;
                            nv5Var.b = false;
                            nv5Var.p = 0.0d;
                            nv5Var.q = 0.0d;
                            e21 e21Var = nv5Var.A;
                            if (e21Var != null) {
                                nv5Var.a.g(e21Var);
                                nv5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (nv5Var.z) {
                    if (!nv5Var.b) {
                        nv5Var.b = true;
                        nv5Var.e = false;
                        nv5Var.c = true;
                        nv5Var.g = mo8Var;
                        nv5Var.d = System.currentTimeMillis();
                        nv5Var.m[0] = mo8Var;
                        nv5Var.n = 1;
                        nv5Var.o = 1;
                        nv5Var.j = false;
                        nv5Var.f = true;
                        nv5Var.l = true;
                        am.g3(nv5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = mo8Var.a(nv5Var.g);
                    if (a3 >= am.M(5.0f) / scaleX) {
                        if (nv5Var.l && (a3 > am.M(6.0f) / scaleX || nv5Var.n > 4)) {
                            nv5Var.l = false;
                            am.r(nv5Var.y);
                        }
                        if (!nv5Var.e) {
                            ii9 ii9Var3 = nv5Var.a.a;
                            if (ii9Var3 != null) {
                                ii9Var3.L();
                            }
                            nv5Var.e = true;
                            if (z && (nv5Var.a.getCurrentBrush() instanceof c21)) {
                                nv5Var.A = nv5Var.a.getCurrentBrush();
                                nv5Var.a.g((e21) kq1.o(1, e21.a));
                            }
                        }
                        nv5Var.m[nv5Var.n] = mo8Var;
                        if (nv5Var.a.getPainting() == null || !nv5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - nv5Var.d > 3000) {
                                nv5Var.s.c();
                                x48 painting4 = nv5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new s48(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((nv5Var.a.getCurrentBrush() instanceof c21) || (nv5Var.a.getCurrentBrush() instanceof z11)) {
                                ska skaVar = nv5Var.s;
                                boolean z3 = a3 > ((float) am.M(6.0f)) / scaleX;
                                synchronized (skaVar) {
                                    skaVar.b.add(new qka(d6, d7));
                                    z2 = skaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    dr3 dr3Var = ska.m;
                                    pka pkaVar = skaVar.l;
                                    AtomicBoolean atomicBoolean = skaVar.k;
                                    if (!skaVar.j.get()) {
                                        if (atomicBoolean.get() && !skaVar.d && z3) {
                                            dr3Var.cancelRunnable(pkaVar);
                                            dr3Var.postRunnable(pkaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            dr3Var.postRunnable(pkaVar, 150L);
                                            i = nv5Var.n + r5;
                                            nv5Var.n = i;
                                            nv5Var.o += r5;
                                            if (i == 3) {
                                                mo8[] mo8VarArr = nv5Var.m;
                                                mo8 mo8Var4 = mo8VarArr[2];
                                                double d11 = mo8Var4.b;
                                                mo8 mo8Var5 = mo8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - mo8Var5.b, mo8Var4.a - mo8Var5.a);
                                                if (nv5Var.j) {
                                                    float a4 = i2f.a(a3 / (am.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = nv5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        nv5Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), zr8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    nv5Var.k = atan2;
                                                    nv5Var.j = r5;
                                                }
                                                nv5Var.c(false, nv5Var.a.getCurrentBrush().i());
                                            }
                                            nv5Var.g = mo8Var;
                                            if (a3 > am.M(8.0f) / scaleX) {
                                                nv5Var.h = mo8Var;
                                            }
                                            nv5Var.w = i2f.a((currentTimeMillis / 75.0f) + nv5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = nv5Var.n + r5;
                        nv5Var.n = i;
                        nv5Var.o += r5;
                        if (i == 3) {
                        }
                        nv5Var.g = mo8Var;
                        if (a3 > am.M(8.0f) / scaleX) {
                        }
                        nv5Var.w = i2f.a((currentTimeMillis / 75.0f) + nv5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (nv5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = nv5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        mo8 mo8Var6 = new mo8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (nv5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        hi9 hi9Var = this.d;
        if (hi9Var == null) {
            return;
        }
        hi9Var.postRunnable(new iz8(this, runnable, (byte) 27));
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

    public x48 getPainting() {
        return this.c;
    }

    public ghc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new di9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        x48 x48Var = this.c;
        float width = x48Var != null ? getWidth() / x48Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        wua wuaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-wuaVar.a) / 2.0f, (-wuaVar.b) / 2.0f);
        if (this.y instanceof d21) {
            xka xkaVar = this.f;
            xkaVar.getClass();
            Matrix matrix2 = new Matrix();
            xkaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            nv5 nv5Var = this.e;
            nv5Var.getClass();
            Matrix matrix3 = new Matrix();
            nv5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        hi9 hi9Var = this.d;
        x48Var.y = kwe.c(kwe.b(hi9Var.n, hi9Var.r), kwe.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(e21 e21Var) {
        boolean z = this.y instanceof d21;
        xka xkaVar = this.f;
        if (z) {
            xkaVar.e();
        }
        this.y = e21Var;
        i();
        this.c.q(this.y);
        e21 e21Var2 = this.y;
        if (e21Var2 instanceof d21) {
            int n = ((d21) e21Var2).n();
            ArrayList arrayList = xkaVar.n;
            ArrayList arrayList2 = xkaVar.m;
            ji9 ji9Var = xkaVar.a;
            if (ji9Var == null || ji9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            xkaVar.h = new oka(d21.o(n));
            wua wuaVar = ji9Var.getPainting().g;
            oka okaVar = xkaVar.h;
            float f = wuaVar.a;
            okaVar.b = f / 2.0f;
            float f2 = wuaVar.b;
            okaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            okaVar.e = min;
            okaVar.d = min;
            xkaVar.h.f = ji9Var.getCurrentWeight();
            xkaVar.h.g = am.M(32.0f);
            xkaVar.h.l = le8.e(djc.t0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (xkaVar.h.a.n() == 4) {
                oka okaVar2 = xkaVar.h;
                float f3 = wuaVar.a / 2.0f;
                okaVar2.d = f3;
                okaVar2.b = f3;
                okaVar2.i = f3 + 1.0f;
                float f4 = wuaVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                okaVar2.c = f6;
                float f7 = f4 / 2.0f;
                okaVar2.j = f7;
                okaVar2.e = f5 * 2.0f;
                okaVar2.k = Math.abs(f6 - f7);
                tka tkaVar = new tka(xkaVar, b3);
                arrayList2.add(tkaVar);
                uka ukaVar = new uka(xkaVar, tkaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(ukaVar);
                arrayList.add(ukaVar);
                uka ukaVar2 = new uka(xkaVar, tkaVar, b2);
                arrayList2.add(ukaVar2);
                arrayList.add(ukaVar2);
            }
            if (xkaVar.h.a.n() == 0) {
                arrayList2.add(new tka(xkaVar, b2));
            }
            byte b4 = 2;
            if (xkaVar.h.a.n() == 2) {
                arrayList2.add(new tka(xkaVar, b4));
            }
            byte b5 = 3;
            if (xkaVar.h.a.n() == 1 || xkaVar.h.a.n() == 3) {
                arrayList2.add(new vka(xkaVar, xkaVar.h, false, false));
                arrayList2.add(new vka(xkaVar, xkaVar.h, true, false));
                arrayList2.add(new vka(xkaVar, xkaVar.h, false, true));
                arrayList2.add(new vka(xkaVar, xkaVar.h, true, true));
                arrayList2.add(new tka(xkaVar, b5, objArr == true ? 1 : 0));
            }
            if (xkaVar.h.a.n() == 3) {
                oka okaVar3 = xkaVar.h;
                okaVar3.i = (okaVar3.d * 0.8f) + okaVar3.b;
                okaVar3.j = (okaVar3.e * 1.2f) + okaVar3.c + okaVar3.f;
                tka tkaVar2 = new tka(xkaVar, b);
                arrayList2.add(tkaVar2);
                tkaVar2.b = false;
                arrayList.add(tkaVar2);
            }
            xkaVar.l = new tka(xkaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (xkaVar.h.a.n() != 4) {
                xkaVar.l.c = false;
            }
            tka tkaVar3 = xkaVar.l;
            tkaVar3.b = false;
            arrayList.add(tkaVar3);
            arrayList2.add(xkaVar.l);
            ji9Var.getPainting().k(xkaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = j10.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof d21) {
            xka xkaVar = this.f;
            ji9 ji9Var = xkaVar.a;
            oka okaVar = xkaVar.h;
            if (okaVar == null || okaVar.f == ji9Var.getCurrentWeight()) {
                return;
            }
            xkaVar.h.f = ji9Var.getCurrentWeight();
            ji9Var.getPainting().k(xkaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof d21) {
            xka xkaVar = this.f;
            if (xkaVar.h != null) {
                xkaVar.a.getPainting().k(xkaVar.h);
            }
        }
    }

    public void setDelegate(ii9 ii9Var) {
        this.a = ii9Var;
    }

    public void setUndoStore(ghc ghcVar) {
        this.b = ghcVar;
    }

    public void g(e21 e21Var) {
    }

    public void setQueue(dr3 dr3Var) {
    }
}
