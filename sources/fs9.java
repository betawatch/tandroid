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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class fs9 extends TextureView {
    public boolean H;
    public es9 a;
    public huc b;
    public final he8 c;
    public ds9 d;
    public final p26 e;
    public final bwa f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public v31 y;

    public fs9(Context context, he8 he8Var, Bitmap bitmap, Bitmap bitmap2, to0 to0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = he8Var;
        he8Var.f = this;
        setSurfaceTextureListener(new bs9(this, to0Var));
        this.e = new p26(this);
        zr9 zr9Var = new zr9(this, (byte) 0);
        bwa bwaVar = new bwa();
        Paint paint = new Paint(1);
        bwaVar.c = paint;
        Paint paint2 = new Paint(1);
        bwaVar.d = paint2;
        Paint paint3 = new Paint(1);
        bwaVar.e = paint3;
        Paint paint4 = new Paint(1);
        bwaVar.f = paint4;
        Paint paint5 = new Paint(1);
        bwaVar.g = paint5;
        bwaVar.m = new ArrayList();
        bwaVar.n = new ArrayList();
        bwaVar.p = new float[2];
        bwaVar.a = this;
        bwaVar.b = zr9Var;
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
        this.f = bwaVar;
        he8Var.a = new dw8(this, (byte) 8);
    }

    public final void a() {
        zr9 zr9Var = new zr9(this, (byte) 2);
        p26 p26Var = this.e;
        p26Var.g = new wx8(p26Var.a.getPainting().g.a, 0.0d, 1.0d);
        p26Var.l = true;
        p26Var.a(new r31(), false, zr9Var);
    }

    public final void b() {
        fs9 fs9Var;
        bwa bwaVar = this.f;
        if (bwaVar == null || (fs9Var = bwaVar.a) == null || fs9Var.getPainting() == null || bwaVar.h == null) {
            return;
        }
        he8 painting = fs9Var.getPainting();
        painting.f.f(new ee8(painting, (byte) 0));
        bwaVar.m.clear();
        bwaVar.n.clear();
        bwaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof u31) {
            this.f.e();
        }
        ds9 ds9Var = this.d;
        if (ds9Var == null || !ds9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            ds9Var.postRunnable(new wb7(ds9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof u31) {
            bwa bwaVar = this.f;
            Paint paint = bwaVar.c;
            ArrayList arrayList = bwaVar.m;
            fs9 fs9Var = bwaVar.a;
            if (fs9Var == null || fs9Var.getPainting() == null) {
                return;
            }
            c6b c6bVar = fs9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                awa awaVar = (awa) arrayList.get(i);
                if (awaVar.c && !awaVar.b) {
                    bwaVar.b(canvas, c6bVar, awaVar);
                }
            }
            sva svaVar = bwaVar.h;
            if (svaVar != null && svaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (bwaVar.h.b / c6bVar.a) * canvas.getWidth(), (bwaVar.h.c / c6bVar.b) * canvas.getHeight());
            }
            sva svaVar2 = bwaVar.h;
            if (svaVar2 == null || svaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (bwaVar.h.b / c6bVar.a), canvas.getHeight() * (bwaVar.h.c / c6bVar.b), canvas.getWidth() * (bwaVar.h.i / c6bVar.a), canvas.getHeight() * (bwaVar.h.j / c6bVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (bwaVar.h.d / c6bVar.a), canvas2.getHeight() * (bwaVar.h.e / c6bVar.b), canvas2.getWidth() * (bwaVar.h.i / c6bVar.a), canvas2.getHeight() * (bwaVar.h.j / c6bVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                awa awaVar2 = (awa) arrayList.get(i2);
                if (awaVar2.c && awaVar2.b) {
                    bwaVar.b(canvas2, c6bVar, awaVar2);
                }
            }
            sva svaVar3 = bwaVar.h;
            if (svaVar3 == null || svaVar3.h == 0.0f) {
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
        ds9 ds9Var;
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
        if (motionEvent.getPointerCount() > 1 || (ds9Var = this.d) == null || !ds9Var.f || !ds9Var.h) {
            return;
        }
        awa awaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof u31) {
            bwa bwaVar = this.f;
            getScaleX();
            ArrayList arrayList = bwaVar.n;
            ArrayList arrayList2 = bwaVar.m;
            zr9 zr9Var = bwaVar.b;
            float[] fArr = bwaVar.p;
            fs9 fs9Var = bwaVar.a;
            if (fs9Var == null || fs9Var.getPainting() == null || bwaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = fs9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            bwaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            zr9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        bwaVar.k = null;
                        return;
                    }
                    return;
                }
                awa awaVar2 = bwaVar.k;
                if (awaVar2 == null) {
                    xva xvaVar = bwaVar.l;
                    if (xvaVar != null) {
                        if (xvaVar.b) {
                            bwaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + bwaVar.i;
                        xva xvaVar2 = bwaVar.l;
                        float f7 = f6 - xvaVar2.d;
                        float f8 = (fArr[1] + bwaVar.j) - xvaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            awa awaVar3 = (awa) arrayList.get(i4);
                            awaVar3.b(awaVar3.d + f7, awaVar3.e + f8);
                        }
                    }
                } else {
                    if (awaVar2.b) {
                        bwaVar.d(false);
                    }
                    bwaVar.k.b(fArr[0] + bwaVar.i, fArr[1] + bwaVar.j);
                }
                fs9Var.getPainting().k(bwaVar.h);
                zr9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                awa awaVar4 = (awa) arrayList2.get(i5);
                if (awaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (awaVar4.b) {
                        bwaVar.c(f4, f5, false);
                    }
                    double a = phf.a(awaVar4.d, awaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < cn.M(40.0f) && (awaVar == null || a < d)) {
                        awaVar = awaVar4;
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
            bwaVar.c(f4, f5, false);
            if (awaVar == null) {
                sva svaVar = bwaVar.h;
                if (svaVar != null) {
                    if (svaVar.a.n() == 0 || bwaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - bwaVar.h.c, 2.0d) + Math.pow(f - bwaVar.h.b, 2.0d));
                        sva svaVar2 = bwaVar.h;
                    } else if (bwaVar.h.a.n() == i6 || bwaVar.h.a.n() == 3) {
                        sva svaVar3 = bwaVar.h;
                        float f9 = svaVar3.b;
                        float f10 = svaVar3.d;
                        float f11 = svaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = svaVar3.c;
                        float f14 = svaVar3.e;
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
                        if (bwaVar.h.a.n() == 3) {
                            sva svaVar4 = bwaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, bwa.a(f4, f5, svaVar4.b, svaVar4.c, svaVar4.i, svaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (bwaVar.h.a.n() == 4) {
                        c6b c6bVar = fs9Var.getPainting().g;
                        sva svaVar5 = bwaVar.h;
                        float a2 = bwa.a(f4, f5, svaVar5.b, svaVar5.c, svaVar5.i, svaVar5.j);
                        sva svaVar6 = bwaVar.h;
                        if (Math.min(a2, bwa.a(f4, f5, svaVar6.d, svaVar6.e, svaVar6.i, svaVar6.j)) - (bwaVar.h.f / 2.0f) < Math.min(c6bVar.a, c6bVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                bwaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            bwaVar.k = awaVar;
            if (awaVar != null) {
                if (awaVar.b) {
                    bwaVar.c(f, f2, false);
                }
                awa awaVar5 = bwaVar.k;
                bwaVar.i = awaVar5.d - fArr[0];
                bwaVar.j = awaVar5.e - fArr[1];
                return;
            }
            xva xvaVar3 = bwaVar.l;
            if (xvaVar3 != null) {
                if (xvaVar3.b) {
                    bwaVar.c(f, f2, false);
                }
                xva xvaVar4 = bwaVar.l;
                bwaVar.i = xvaVar4.d - fArr[0];
                bwaVar.j = xvaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final p26 p26Var = this.e;
        float scaleX = getScaleX();
        if (p26Var.x != null || p26Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = p26Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = p26Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        p26Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - p26Var.v;
        p26Var.w = qhf.a(p26Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (p26Var.a.getCurrentBrush() != null && (p26Var.a.getCurrentBrush() instanceof o31)) {
            p26Var.w = 1.0f - p26Var.w;
        }
        p26Var.v = System.currentTimeMillis();
        float f18 = p26Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, p26.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (p26Var.a.getCurrentBrush() != null) {
                    f18 = (cn.V1(p26Var.a.getCurrentBrush().i(), 1.0f, qhf.a(p26Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = p26Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                wx8 wx8Var = new wx8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (p26Var.z) {
                            p26Var.z = false;
                            return;
                        }
                        p26Var.l = false;
                        p26Var.s.c();
                        cn.r(p26Var.y);
                        he8 painting = p26Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!p26Var.e) {
                                es9 es9Var = p26Var.a.a;
                                if (es9Var == null || es9Var.N()) {
                                    wx8Var.d = true;
                                    fi8 fi8Var = new fi8();
                                    Vector vector = new Vector();
                                    fi8Var.b = vector;
                                    vector.add(wx8Var);
                                    p26Var.b(fi8Var);
                                }
                                p26Var.n = 0;
                            } else if (p26Var.n > 0) {
                                p26Var.c(true, p26Var.a.getCurrentBrush().i());
                                if (p26Var.a.getCurrentBrush() instanceof o31) {
                                    final float f19 = p26Var.k;
                                    final wx8 wx8Var2 = p26Var.m[p26Var.n - 1];
                                    wx8 wx8Var3 = p26Var.h;
                                    double d9 = wx8Var3 == null ? d8 : wx8Var3.c;
                                    final float currentWeight = p26Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = p26Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    p26Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: l26
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            p26 p26Var2 = p26.this;
                                            p26Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            wx8 wx8Var4 = wx8Var2;
                                            double d12 = wx8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = wx8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            p26Var2.b(new fi8(new wx8[]{new wx8(d16, d19, d20), new wx8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = wx8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            p26Var2.b(new fi8(new wx8[]{new wx8((d23 * d24) + d22, (d24 * d25) + d17, d20), new wx8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                tz0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    p26Var.r.addListener(new so4((Object) p26Var, (byte) 14));
                                    p26Var.r.setDuration(240L);
                                    p26Var.r.setInterpolator(m93.h);
                                    p26Var.r.start();
                                }
                            }
                            p26Var.a.getPainting().c(null, p26Var.a.getCurrentColor(), true, new m26(p26Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new ce8(painting, b2));
                            painting.L.addListener(new ge8(painting, b2));
                            painting.L.setInterpolator(m93.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            tz0.n.a();
                        }
                        p26Var.n = 0;
                        p26Var.o = 0;
                        p26Var.j = false;
                        p26Var.b = false;
                        p26Var.p = 0.0d;
                        p26Var.q = 0.0d;
                        es9 es9Var2 = p26Var.a.a;
                        if (es9Var2 != null) {
                            es9Var2.j0();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (p26Var.z) {
                                p26Var.z = false;
                                return;
                            }
                            p26Var.l = false;
                            p26Var.s.c();
                            he8 painting2 = p26Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new de8(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            cn.r(p26Var.y);
                            he8 painting3 = p26Var.a.getPainting();
                            painting3.f.f(new ee8(painting3, b));
                            p26Var.n = 0;
                            p26Var.o = 0;
                            p26Var.j = false;
                            p26Var.b = false;
                            p26Var.p = 0.0d;
                            p26Var.q = 0.0d;
                            v31 v31Var = p26Var.A;
                            if (v31Var != null) {
                                p26Var.a.g(v31Var);
                                p26Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (p26Var.z) {
                    if (!p26Var.b) {
                        p26Var.b = true;
                        p26Var.e = false;
                        p26Var.c = true;
                        p26Var.g = wx8Var;
                        p26Var.d = System.currentTimeMillis();
                        p26Var.m[0] = wx8Var;
                        p26Var.n = 1;
                        p26Var.o = 1;
                        p26Var.j = false;
                        p26Var.f = true;
                        p26Var.l = true;
                        cn.h3(p26Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = wx8Var.a(p26Var.g);
                    if (a3 >= cn.M(5.0f) / scaleX) {
                        if (p26Var.l && (a3 > cn.M(6.0f) / scaleX || p26Var.n > 4)) {
                            p26Var.l = false;
                            cn.r(p26Var.y);
                        }
                        if (!p26Var.e) {
                            es9 es9Var3 = p26Var.a.a;
                            if (es9Var3 != null) {
                                es9Var3.u0();
                            }
                            p26Var.e = true;
                            if (z && (p26Var.a.getCurrentBrush() instanceof t31)) {
                                p26Var.A = p26Var.a.getCurrentBrush();
                                p26Var.a.g((v31) ds1.n(1, v31.a));
                            }
                        }
                        p26Var.m[p26Var.n] = wx8Var;
                        if (p26Var.a.getPainting() == null || !p26Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - p26Var.d > 3000) {
                                p26Var.s.c();
                                he8 painting4 = p26Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new de8(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((p26Var.a.getCurrentBrush() instanceof t31) || (p26Var.a.getCurrentBrush() instanceof q31)) {
                                wva wvaVar = p26Var.s;
                                boolean z3 = a3 > ((float) cn.M(6.0f)) / scaleX;
                                synchronized (wvaVar) {
                                    wvaVar.b.add(new uva(d6, d7));
                                    z2 = wvaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    qv3 qv3Var = wva.m;
                                    tva tvaVar = wvaVar.l;
                                    AtomicBoolean atomicBoolean = wvaVar.k;
                                    if (!wvaVar.j.get()) {
                                        if (atomicBoolean.get() && !wvaVar.d && z3) {
                                            qv3Var.cancelRunnable(tvaVar);
                                            qv3Var.postRunnable(tvaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            qv3Var.postRunnable(tvaVar, 150L);
                                            i = p26Var.n + r5;
                                            p26Var.n = i;
                                            p26Var.o += r5;
                                            if (i == 3) {
                                                wx8[] wx8VarArr = p26Var.m;
                                                wx8 wx8Var4 = wx8VarArr[2];
                                                double d11 = wx8Var4.b;
                                                wx8 wx8Var5 = wx8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - wx8Var5.b, wx8Var4.a - wx8Var5.a);
                                                if (p26Var.j) {
                                                    float a4 = qhf.a(a3 / (cn.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = p26Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        p26Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), j19.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    p26Var.k = atan2;
                                                    p26Var.j = r5;
                                                }
                                                p26Var.c(false, p26Var.a.getCurrentBrush().i());
                                            }
                                            p26Var.g = wx8Var;
                                            if (a3 > cn.M(8.0f) / scaleX) {
                                                p26Var.h = wx8Var;
                                            }
                                            p26Var.w = qhf.a((currentTimeMillis / 75.0f) + p26Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = p26Var.n + r5;
                        p26Var.n = i;
                        p26Var.o += r5;
                        if (i == 3) {
                        }
                        p26Var.g = wx8Var;
                        if (a3 > cn.M(8.0f) / scaleX) {
                        }
                        p26Var.w = qhf.a((currentTimeMillis / 75.0f) + p26Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (p26Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = p26Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        wx8 wx8Var6 = new wx8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (p26Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        ds9 ds9Var = this.d;
        if (ds9Var == null) {
            return;
        }
        ds9Var.postRunnable(new bh9(this, runnable, (byte) 15));
    }

    public v31 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public he8 getPainting() {
        return this.c;
    }

    public huc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.H = true;
        if (this.d != null) {
            f(new zr9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        he8 he8Var = this.c;
        float width = he8Var != null ? getWidth() / he8Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        c6b c6bVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-c6bVar.a) / 2.0f, (-c6bVar.b) / 2.0f);
        if (this.y instanceof u31) {
            bwa bwaVar = this.f;
            bwaVar.getClass();
            Matrix matrix2 = new Matrix();
            bwaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            p26 p26Var = this.e;
            p26Var.getClass();
            Matrix matrix3 = new Matrix();
            p26Var.t = matrix3;
            matrix.invert(matrix3);
        }
        ds9 ds9Var = this.d;
        he8Var.y = ecf.c(ecf.b(ds9Var.n, ds9Var.r), ecf.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(v31 v31Var) {
        boolean z = this.y instanceof u31;
        bwa bwaVar = this.f;
        if (z) {
            bwaVar.e();
        }
        this.y = v31Var;
        i();
        this.c.q(this.y);
        v31 v31Var2 = this.y;
        if (v31Var2 instanceof u31) {
            int n = ((u31) v31Var2).n();
            ArrayList arrayList = bwaVar.n;
            ArrayList arrayList2 = bwaVar.m;
            fs9 fs9Var = bwaVar.a;
            if (fs9Var == null || fs9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            bwaVar.h = new sva(u31.o(n));
            c6b c6bVar = fs9Var.getPainting().g;
            sva svaVar = bwaVar.h;
            float f = c6bVar.a;
            svaVar.b = f / 2.0f;
            float f2 = c6bVar.b;
            svaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            svaVar.e = min;
            svaVar.d = min;
            bwaVar.h.f = fs9Var.getCurrentWeight();
            bwaVar.h.g = cn.M(32.0f);
            bwaVar.h.l = vn8.e(hwc.w0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (bwaVar.h.a.n() == 4) {
                sva svaVar2 = bwaVar.h;
                float f3 = c6bVar.a / 2.0f;
                svaVar2.d = f3;
                svaVar2.b = f3;
                svaVar2.i = f3 + 1.0f;
                float f4 = c6bVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                svaVar2.c = f6;
                float f7 = f4 / 2.0f;
                svaVar2.j = f7;
                svaVar2.e = f5 * 2.0f;
                svaVar2.k = Math.abs(f6 - f7);
                xva xvaVar = new xva(bwaVar, b3);
                arrayList2.add(xvaVar);
                yva yvaVar = new yva(bwaVar, xvaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(yvaVar);
                arrayList.add(yvaVar);
                yva yvaVar2 = new yva(bwaVar, xvaVar, b2);
                arrayList2.add(yvaVar2);
                arrayList.add(yvaVar2);
            }
            if (bwaVar.h.a.n() == 0) {
                arrayList2.add(new xva(bwaVar, b2));
            }
            byte b4 = 2;
            if (bwaVar.h.a.n() == 2) {
                arrayList2.add(new xva(bwaVar, b4));
            }
            byte b5 = 3;
            if (bwaVar.h.a.n() == 1 || bwaVar.h.a.n() == 3) {
                arrayList2.add(new zva(bwaVar, bwaVar.h, false, false));
                arrayList2.add(new zva(bwaVar, bwaVar.h, true, false));
                arrayList2.add(new zva(bwaVar, bwaVar.h, false, true));
                arrayList2.add(new zva(bwaVar, bwaVar.h, true, true));
                arrayList2.add(new xva(bwaVar, b5, objArr == true ? 1 : 0));
            }
            if (bwaVar.h.a.n() == 3) {
                sva svaVar3 = bwaVar.h;
                svaVar3.i = (svaVar3.d * 0.8f) + svaVar3.b;
                svaVar3.j = (svaVar3.e * 1.2f) + svaVar3.c + svaVar3.f;
                xva xvaVar2 = new xva(bwaVar, b);
                arrayList2.add(xvaVar2);
                xvaVar2.b = false;
                arrayList.add(xvaVar2);
            }
            bwaVar.l = new xva(bwaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (bwaVar.h.a.n() != 4) {
                bwaVar.l.c = false;
            }
            xva xvaVar3 = bwaVar.l;
            xvaVar3.b = false;
            arrayList.add(xvaVar3);
            arrayList2.add(bwaVar.l);
            fs9Var.getPainting().k(bwaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = y50.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof u31) {
            bwa bwaVar = this.f;
            fs9 fs9Var = bwaVar.a;
            sva svaVar = bwaVar.h;
            if (svaVar == null || svaVar.f == fs9Var.getCurrentWeight()) {
                return;
            }
            bwaVar.h.f = fs9Var.getCurrentWeight();
            fs9Var.getPainting().k(bwaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof u31) {
            bwa bwaVar = this.f;
            if (bwaVar.h != null) {
                bwaVar.a.getPainting().k(bwaVar.h);
            }
        }
    }

    public void setDelegate(es9 es9Var) {
        this.a = es9Var;
    }

    public void setUndoStore(huc hucVar) {
        this.b = hucVar;
    }

    public void g(v31 v31Var) {
    }

    public void setQueue(qv3 qv3Var) {
    }
}
