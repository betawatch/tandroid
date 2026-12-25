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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class fr9 extends TextureView {
    public boolean H;
    public er9 a;
    public ysc b;
    public final hd8 c;
    public dr9 d;
    public final l26 e;
    public final bva f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public t31 y;

    public fr9(Context context, hd8 hd8Var, Bitmap bitmap, Bitmap bitmap2, so0 so0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = hd8Var;
        hd8Var.f = this;
        setSurfaceTextureListener(new br9(this, so0Var));
        this.e = new l26(this);
        zq9 zq9Var = new zq9(this, (byte) 0);
        bva bvaVar = new bva();
        Paint paint = new Paint(1);
        bvaVar.c = paint;
        Paint paint2 = new Paint(1);
        bvaVar.d = paint2;
        Paint paint3 = new Paint(1);
        bvaVar.e = paint3;
        Paint paint4 = new Paint(1);
        bvaVar.f = paint4;
        Paint paint5 = new Paint(1);
        bvaVar.g = paint5;
        bvaVar.m = new ArrayList();
        bvaVar.n = new ArrayList();
        bvaVar.p = new float[2];
        bvaVar.a = this;
        bvaVar.b = zq9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(cn.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(cn.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(cn.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{cn.M(8.0f), cn.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, TLObject.FLAG_30);
        this.f = bvaVar;
        hd8Var.a = new dv8(this, (byte) 8);
    }

    public final void a() {
        zq9 zq9Var = new zq9(this, (byte) 2);
        l26 l26Var = this.e;
        l26Var.g = new ww8(l26Var.a.getPainting().g.a, 0.0d, 1.0d);
        l26Var.l = true;
        l26Var.a(new p31(), false, zq9Var);
    }

    public final void b() {
        fr9 fr9Var;
        bva bvaVar = this.f;
        if (bvaVar == null || (fr9Var = bvaVar.a) == null || fr9Var.getPainting() == null || bvaVar.h == null) {
            return;
        }
        hd8 painting = fr9Var.getPainting();
        painting.f.f(new ed8(painting, (byte) 0));
        bvaVar.m.clear();
        bvaVar.n.clear();
        bvaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof s31) {
            this.f.e();
        }
        dr9 dr9Var = this.d;
        if (dr9Var == null || !dr9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            dr9Var.postRunnable(new hb7(dr9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof s31) {
            bva bvaVar = this.f;
            Paint paint = bvaVar.c;
            ArrayList arrayList = bvaVar.m;
            fr9 fr9Var = bvaVar.a;
            if (fr9Var == null || fr9Var.getPainting() == null) {
                return;
            }
            d5b d5bVar = fr9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                ava avaVar = (ava) arrayList.get(i);
                if (avaVar.c && !avaVar.b) {
                    bvaVar.b(canvas, d5bVar, avaVar);
                }
            }
            sua suaVar = bvaVar.h;
            if (suaVar != null && suaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (bvaVar.h.b / d5bVar.a) * canvas.getWidth(), (bvaVar.h.c / d5bVar.b) * canvas.getHeight());
            }
            sua suaVar2 = bvaVar.h;
            if (suaVar2 == null || suaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (bvaVar.h.b / d5bVar.a), canvas.getHeight() * (bvaVar.h.c / d5bVar.b), canvas.getWidth() * (bvaVar.h.i / d5bVar.a), canvas.getHeight() * (bvaVar.h.j / d5bVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (bvaVar.h.d / d5bVar.a), canvas2.getHeight() * (bvaVar.h.e / d5bVar.b), canvas2.getWidth() * (bvaVar.h.i / d5bVar.a), canvas2.getHeight() * (bvaVar.h.j / d5bVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ava avaVar2 = (ava) arrayList.get(i2);
                if (avaVar2.c && avaVar2.b) {
                    bvaVar.b(canvas2, d5bVar, avaVar2);
                }
            }
            sua suaVar3 = bvaVar.h;
            if (suaVar3 == null || suaVar3.h == 0.0f) {
                return;
            }
            canvas2.restore();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x024e, code lost:
    
        if (((r7 - java.lang.Math.min(r0.d, r0.e)) - (r1.h.f / 2.0f)) >= cn.M(30.0f)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0212, code lost:
    
        if (r5 < cn.M(r34)) goto L88;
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
        dr9 dr9Var;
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
        if (motionEvent.getPointerCount() > 1 || (dr9Var = this.d) == null || !dr9Var.f || !dr9Var.h) {
            return;
        }
        ava avaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof s31) {
            bva bvaVar = this.f;
            getScaleX();
            ArrayList arrayList = bvaVar.n;
            ArrayList arrayList2 = bvaVar.m;
            zq9 zq9Var = bvaVar.b;
            float[] fArr = bvaVar.p;
            fr9 fr9Var = bvaVar.a;
            if (fr9Var == null || fr9Var.getPainting() == null || bvaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = fr9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            bvaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            zq9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        bvaVar.k = null;
                        return;
                    }
                    return;
                }
                ava avaVar2 = bvaVar.k;
                if (avaVar2 == null) {
                    xua xuaVar = bvaVar.l;
                    if (xuaVar != null) {
                        if (xuaVar.b) {
                            bvaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + bvaVar.i;
                        xua xuaVar2 = bvaVar.l;
                        float f7 = f6 - xuaVar2.d;
                        float f8 = (fArr[1] + bvaVar.j) - xuaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            ava avaVar3 = (ava) arrayList.get(i4);
                            avaVar3.b(avaVar3.d + f7, avaVar3.e + f8);
                        }
                    }
                } else {
                    if (avaVar2.b) {
                        bvaVar.d(false);
                    }
                    bvaVar.k.b(fArr[0] + bvaVar.i, fArr[1] + bvaVar.j);
                }
                fr9Var.getPainting().k(bvaVar.h);
                zq9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                ava avaVar4 = (ava) arrayList2.get(i5);
                if (avaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (avaVar4.b) {
                        bvaVar.c(f4, f5, false);
                    }
                    double a = hgf.a(avaVar4.d, avaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < cn.M(40.0f) && (avaVar == null || a < d)) {
                        avaVar = avaVar4;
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
            bvaVar.c(f4, f5, false);
            if (avaVar == null) {
                sua suaVar = bvaVar.h;
                if (suaVar != null) {
                    if (suaVar.a.n() == 0 || bvaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - bvaVar.h.c, 2.0d) + Math.pow(f - bvaVar.h.b, 2.0d));
                        sua suaVar2 = bvaVar.h;
                    } else if (bvaVar.h.a.n() == i6 || bvaVar.h.a.n() == 3) {
                        sua suaVar3 = bvaVar.h;
                        float f9 = suaVar3.b;
                        float f10 = suaVar3.d;
                        float f11 = suaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = suaVar3.c;
                        float f14 = suaVar3.e;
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
                        if (bvaVar.h.a.n() == 3) {
                            sua suaVar4 = bvaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, bva.a(f4, f5, suaVar4.b, suaVar4.c, suaVar4.i, suaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (bvaVar.h.a.n() == 4) {
                        d5b d5bVar = fr9Var.getPainting().g;
                        sua suaVar5 = bvaVar.h;
                        float a2 = bva.a(f4, f5, suaVar5.b, suaVar5.c, suaVar5.i, suaVar5.j);
                        sua suaVar6 = bvaVar.h;
                        if (Math.min(a2, bva.a(f4, f5, suaVar6.d, suaVar6.e, suaVar6.i, suaVar6.j)) - (bvaVar.h.f / 2.0f) < Math.min(d5bVar.a, d5bVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                bvaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            bvaVar.k = avaVar;
            if (avaVar != null) {
                if (avaVar.b) {
                    bvaVar.c(f, f2, false);
                }
                ava avaVar5 = bvaVar.k;
                bvaVar.i = avaVar5.d - fArr[0];
                bvaVar.j = avaVar5.e - fArr[1];
                return;
            }
            xua xuaVar3 = bvaVar.l;
            if (xuaVar3 != null) {
                if (xuaVar3.b) {
                    bvaVar.c(f, f2, false);
                }
                xua xuaVar4 = bvaVar.l;
                bvaVar.i = xuaVar4.d - fArr[0];
                bvaVar.j = xuaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final l26 l26Var = this.e;
        float scaleX = getScaleX();
        if (l26Var.x != null || l26Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = l26Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = l26Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        l26Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - l26Var.v;
        l26Var.w = igf.a(l26Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (l26Var.a.getCurrentBrush() != null && (l26Var.a.getCurrentBrush() instanceof m31)) {
            l26Var.w = 1.0f - l26Var.w;
        }
        l26Var.v = System.currentTimeMillis();
        float f18 = l26Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, l26.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (l26Var.a.getCurrentBrush() != null) {
                    f18 = (cn.V1(l26Var.a.getCurrentBrush().i(), 1.0f, igf.a(l26Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = l26Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                ww8 ww8Var = new ww8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (l26Var.z) {
                            l26Var.z = false;
                            return;
                        }
                        l26Var.l = false;
                        l26Var.s.c();
                        cn.r(l26Var.y);
                        hd8 painting = l26Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!l26Var.e) {
                                er9 er9Var = l26Var.a.a;
                                if (er9Var == null || er9Var.N()) {
                                    ww8Var.d = true;
                                    fh8 fh8Var = new fh8();
                                    Vector vector = new Vector();
                                    fh8Var.b = vector;
                                    vector.add(ww8Var);
                                    l26Var.b(fh8Var);
                                }
                                l26Var.n = 0;
                            } else if (l26Var.n > 0) {
                                l26Var.c(true, l26Var.a.getCurrentBrush().i());
                                if (l26Var.a.getCurrentBrush() instanceof m31) {
                                    final float f19 = l26Var.k;
                                    final ww8 ww8Var2 = l26Var.m[l26Var.n - 1];
                                    ww8 ww8Var3 = l26Var.h;
                                    double d9 = ww8Var3 == null ? d8 : ww8Var3.c;
                                    final float currentWeight = l26Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = l26Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    l26Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: h26
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            l26 l26Var2 = l26.this;
                                            l26Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            ww8 ww8Var4 = ww8Var2;
                                            double d12 = ww8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = ww8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            l26Var2.b(new fh8(new ww8[]{new ww8(d16, d19, d20), new ww8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = ww8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            l26Var2.b(new fh8(new ww8[]{new ww8((d23 * d24) + d22, (d24 * d25) + d17, d20), new ww8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                sz0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    l26Var.r.addListener(new qo4((Object) l26Var, (byte) 14));
                                    l26Var.r.setDuration(240L);
                                    l26Var.r.setInterpolator(k93.h);
                                    l26Var.r.start();
                                }
                            }
                            l26Var.a.getPainting().c(null, l26Var.a.getCurrentColor(), true, new i26(l26Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new cd8(painting, b2));
                            painting.L.addListener(new gd8(painting, b2));
                            painting.L.setInterpolator(k93.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            sz0.n.a();
                        }
                        l26Var.n = 0;
                        l26Var.o = 0;
                        l26Var.j = false;
                        l26Var.b = false;
                        l26Var.p = 0.0d;
                        l26Var.q = 0.0d;
                        er9 er9Var2 = l26Var.a.a;
                        if (er9Var2 != null) {
                            er9Var2.j0();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (l26Var.z) {
                                l26Var.z = false;
                                return;
                            }
                            l26Var.l = false;
                            l26Var.s.c();
                            hd8 painting2 = l26Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new dd8(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            cn.r(l26Var.y);
                            hd8 painting3 = l26Var.a.getPainting();
                            painting3.f.f(new ed8(painting3, b));
                            l26Var.n = 0;
                            l26Var.o = 0;
                            l26Var.j = false;
                            l26Var.b = false;
                            l26Var.p = 0.0d;
                            l26Var.q = 0.0d;
                            t31 t31Var = l26Var.A;
                            if (t31Var != null) {
                                l26Var.a.g(t31Var);
                                l26Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (l26Var.z) {
                    if (!l26Var.b) {
                        l26Var.b = true;
                        l26Var.e = false;
                        l26Var.c = true;
                        l26Var.g = ww8Var;
                        l26Var.d = System.currentTimeMillis();
                        l26Var.m[0] = ww8Var;
                        l26Var.n = 1;
                        l26Var.o = 1;
                        l26Var.j = false;
                        l26Var.f = true;
                        l26Var.l = true;
                        cn.h3(l26Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = ww8Var.a(l26Var.g);
                    if (a3 >= cn.M(5.0f) / scaleX) {
                        if (l26Var.l && (a3 > cn.M(6.0f) / scaleX || l26Var.n > 4)) {
                            l26Var.l = false;
                            cn.r(l26Var.y);
                        }
                        if (!l26Var.e) {
                            er9 er9Var3 = l26Var.a.a;
                            if (er9Var3 != null) {
                                er9Var3.t0();
                            }
                            l26Var.e = true;
                            if (z && (l26Var.a.getCurrentBrush() instanceof r31)) {
                                l26Var.A = l26Var.a.getCurrentBrush();
                                l26Var.a.g((t31) bs1.n(1, t31.a));
                            }
                        }
                        l26Var.m[l26Var.n] = ww8Var;
                        if (l26Var.a.getPainting() == null || !l26Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - l26Var.d > 3000) {
                                l26Var.s.c();
                                hd8 painting4 = l26Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new dd8(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((l26Var.a.getCurrentBrush() instanceof r31) || (l26Var.a.getCurrentBrush() instanceof o31)) {
                                wua wuaVar = l26Var.s;
                                boolean z3 = a3 > ((float) cn.M(6.0f)) / scaleX;
                                synchronized (wuaVar) {
                                    wuaVar.b.add(new uua(d6, d7));
                                    z2 = wuaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    ov3 ov3Var = wua.m;
                                    tua tuaVar = wuaVar.l;
                                    AtomicBoolean atomicBoolean = wuaVar.k;
                                    if (!wuaVar.j.get()) {
                                        if (atomicBoolean.get() && !wuaVar.d && z3) {
                                            ov3Var.cancelRunnable(tuaVar);
                                            ov3Var.postRunnable(tuaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            ov3Var.postRunnable(tuaVar, 150L);
                                            i = l26Var.n + r5;
                                            l26Var.n = i;
                                            l26Var.o += r5;
                                            if (i == 3) {
                                                ww8[] ww8VarArr = l26Var.m;
                                                ww8 ww8Var4 = ww8VarArr[2];
                                                double d11 = ww8Var4.b;
                                                ww8 ww8Var5 = ww8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - ww8Var5.b, ww8Var4.a - ww8Var5.a);
                                                if (l26Var.j) {
                                                    float a4 = igf.a(a3 / (cn.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = l26Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        l26Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), k09.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    l26Var.k = atan2;
                                                    l26Var.j = r5;
                                                }
                                                l26Var.c(false, l26Var.a.getCurrentBrush().i());
                                            }
                                            l26Var.g = ww8Var;
                                            if (a3 > cn.M(8.0f) / scaleX) {
                                                l26Var.h = ww8Var;
                                            }
                                            l26Var.w = igf.a((currentTimeMillis / 75.0f) + l26Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = l26Var.n + r5;
                        l26Var.n = i;
                        l26Var.o += r5;
                        if (i == 3) {
                        }
                        l26Var.g = ww8Var;
                        if (a3 > cn.M(8.0f) / scaleX) {
                        }
                        l26Var.w = igf.a((currentTimeMillis / 75.0f) + l26Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (l26Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = l26Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        ww8 ww8Var6 = new ww8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (l26Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        dr9 dr9Var = this.d;
        if (dr9Var == null) {
            return;
        }
        dr9Var.postRunnable(new jg9(this, runnable, (byte) 12));
    }

    public t31 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public hd8 getPainting() {
        return this.c;
    }

    public ysc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.H = true;
        if (this.d != null) {
            f(new zq9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        hd8 hd8Var = this.c;
        float width = hd8Var != null ? getWidth() / hd8Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        d5b d5bVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-d5bVar.a) / 2.0f, (-d5bVar.b) / 2.0f);
        if (this.y instanceof s31) {
            bva bvaVar = this.f;
            bvaVar.getClass();
            Matrix matrix2 = new Matrix();
            bvaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            l26 l26Var = this.e;
            l26Var.getClass();
            Matrix matrix3 = new Matrix();
            l26Var.t = matrix3;
            matrix.invert(matrix3);
        }
        dr9 dr9Var = this.d;
        hd8Var.y = waf.c(waf.b(dr9Var.n, dr9Var.r), waf.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(t31 t31Var) {
        boolean z = this.y instanceof s31;
        bva bvaVar = this.f;
        if (z) {
            bvaVar.e();
        }
        this.y = t31Var;
        i();
        this.c.q(this.y);
        t31 t31Var2 = this.y;
        if (t31Var2 instanceof s31) {
            int n = ((s31) t31Var2).n();
            ArrayList arrayList = bvaVar.n;
            ArrayList arrayList2 = bvaVar.m;
            fr9 fr9Var = bvaVar.a;
            if (fr9Var == null || fr9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            bvaVar.h = new sua(s31.o(n));
            d5b d5bVar = fr9Var.getPainting().g;
            sua suaVar = bvaVar.h;
            float f = d5bVar.a;
            suaVar.b = f / 2.0f;
            float f2 = d5bVar.b;
            suaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            suaVar.e = min;
            suaVar.d = min;
            bvaVar.h.f = fr9Var.getCurrentWeight();
            bvaVar.h.g = cn.M(32.0f);
            bvaVar.h.l = vm8.e(yuc.w0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (bvaVar.h.a.n() == 4) {
                sua suaVar2 = bvaVar.h;
                float f3 = d5bVar.a / 2.0f;
                suaVar2.d = f3;
                suaVar2.b = f3;
                suaVar2.i = f3 + 1.0f;
                float f4 = d5bVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                suaVar2.c = f6;
                float f7 = f4 / 2.0f;
                suaVar2.j = f7;
                suaVar2.e = f5 * 2.0f;
                suaVar2.k = Math.abs(f6 - f7);
                xua xuaVar = new xua(bvaVar, b3);
                arrayList2.add(xuaVar);
                yua yuaVar = new yua(bvaVar, xuaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(yuaVar);
                arrayList.add(yuaVar);
                yua yuaVar2 = new yua(bvaVar, xuaVar, b2);
                arrayList2.add(yuaVar2);
                arrayList.add(yuaVar2);
            }
            if (bvaVar.h.a.n() == 0) {
                arrayList2.add(new xua(bvaVar, b2));
            }
            byte b4 = 2;
            if (bvaVar.h.a.n() == 2) {
                arrayList2.add(new xua(bvaVar, b4));
            }
            byte b5 = 3;
            if (bvaVar.h.a.n() == 1 || bvaVar.h.a.n() == 3) {
                arrayList2.add(new zua(bvaVar, bvaVar.h, false, false));
                arrayList2.add(new zua(bvaVar, bvaVar.h, true, false));
                arrayList2.add(new zua(bvaVar, bvaVar.h, false, true));
                arrayList2.add(new zua(bvaVar, bvaVar.h, true, true));
                arrayList2.add(new xua(bvaVar, b5, objArr == true ? 1 : 0));
            }
            if (bvaVar.h.a.n() == 3) {
                sua suaVar3 = bvaVar.h;
                suaVar3.i = (suaVar3.d * 0.8f) + suaVar3.b;
                suaVar3.j = (suaVar3.e * 1.2f) + suaVar3.c + suaVar3.f;
                xua xuaVar2 = new xua(bvaVar, b);
                arrayList2.add(xuaVar2);
                xuaVar2.b = false;
                arrayList.add(xuaVar2);
            }
            bvaVar.l = new xua(bvaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (bvaVar.h.a.n() != 4) {
                bvaVar.l.c = false;
            }
            xua xuaVar3 = bvaVar.l;
            xuaVar3.b = false;
            arrayList.add(xuaVar3);
            arrayList2.add(bvaVar.l);
            fr9Var.getPainting().k(bvaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = y50.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof s31) {
            bva bvaVar = this.f;
            fr9 fr9Var = bvaVar.a;
            sua suaVar = bvaVar.h;
            if (suaVar == null || suaVar.f == fr9Var.getCurrentWeight()) {
                return;
            }
            bvaVar.h.f = fr9Var.getCurrentWeight();
            fr9Var.getPainting().k(bvaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof s31) {
            bva bvaVar = this.f;
            if (bvaVar.h != null) {
                bvaVar.a.getPainting().k(bvaVar.h);
            }
        }
    }

    public void setDelegate(er9 er9Var) {
        this.a = er9Var;
    }

    public void setUndoStore(ysc yscVar) {
        this.b = yscVar;
    }

    public void g(t31 t31Var) {
    }

    public void setQueue(ov3 ov3Var) {
    }
}
