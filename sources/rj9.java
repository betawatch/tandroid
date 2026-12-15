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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class rj9 extends TextureView {
    public boolean E;
    public qj9 a;
    public kjc b;
    public final e68 c;
    public pj9 d;
    public final nw5 e;
    public final nma f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public e21 y;

    public rj9(Context context, e68 e68Var, Bitmap bitmap, Bitmap bitmap2, cn0 cn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = e68Var;
        e68Var.f = this;
        setSurfaceTextureListener(new nj9(this, cn0Var));
        this.e = new nw5(this);
        lj9 lj9Var = new lj9(this, (byte) 0);
        nma nmaVar = new nma();
        Paint paint = new Paint(1);
        nmaVar.c = paint;
        Paint paint2 = new Paint(1);
        nmaVar.d = paint2;
        Paint paint3 = new Paint(1);
        nmaVar.e = paint3;
        Paint paint4 = new Paint(1);
        nmaVar.f = paint4;
        Paint paint5 = new Paint(1);
        nmaVar.g = paint5;
        nmaVar.m = new ArrayList();
        nmaVar.n = new ArrayList();
        nmaVar.p = new float[2];
        nmaVar.a = this;
        nmaVar.b = lj9Var;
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
        this.f = nmaVar;
        e68Var.a = new lv8(this, (byte) 5);
    }

    public final void a() {
        lj9 lj9Var = new lj9(this, (byte) 2);
        nw5 nw5Var = this.e;
        nw5Var.g = new sp8(nw5Var.a.getPainting().g.a, 0.0d, 1.0d);
        nw5Var.l = true;
        nw5Var.a(new a21(), false, lj9Var);
    }

    public final void b() {
        rj9 rj9Var;
        nma nmaVar = this.f;
        if (nmaVar == null || (rj9Var = nmaVar.a) == null || rj9Var.getPainting() == null || nmaVar.h == null) {
            return;
        }
        e68 painting = rj9Var.getPainting();
        painting.f.f(new b68(painting, (byte) 0));
        nmaVar.m.clear();
        nmaVar.n.clear();
        nmaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof d21) {
            this.f.e();
        }
        pj9 pj9Var = this.d;
        if (pj9Var == null || !pj9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            pj9Var.postRunnable(new u47(pj9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            cg4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof d21) {
            nma nmaVar = this.f;
            Paint paint = nmaVar.c;
            ArrayList arrayList = nmaVar.m;
            rj9 rj9Var = nmaVar.a;
            if (rj9Var == null || rj9Var.getPainting() == null) {
                return;
            }
            kwa kwaVar = rj9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                mma mmaVar = (mma) arrayList.get(i);
                if (mmaVar.c && !mmaVar.b) {
                    nmaVar.b(canvas, kwaVar, mmaVar);
                }
            }
            ema emaVar = nmaVar.h;
            if (emaVar != null && emaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (nmaVar.h.b / kwaVar.a) * canvas.getWidth(), (nmaVar.h.c / kwaVar.b) * canvas.getHeight());
            }
            ema emaVar2 = nmaVar.h;
            if (emaVar2 == null || emaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (nmaVar.h.b / kwaVar.a), canvas.getHeight() * (nmaVar.h.c / kwaVar.b), canvas.getWidth() * (nmaVar.h.i / kwaVar.a), canvas.getHeight() * (nmaVar.h.j / kwaVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (nmaVar.h.d / kwaVar.a), canvas2.getHeight() * (nmaVar.h.e / kwaVar.b), canvas2.getWidth() * (nmaVar.h.i / kwaVar.a), canvas2.getHeight() * (nmaVar.h.j / kwaVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                mma mmaVar2 = (mma) arrayList.get(i2);
                if (mmaVar2.c && mmaVar2.b) {
                    nmaVar.b(canvas2, kwaVar, mmaVar2);
                }
            }
            ema emaVar3 = nmaVar.h;
            if (emaVar3 == null || emaVar3.h == 0.0f) {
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
        pj9 pj9Var;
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
        if (motionEvent.getPointerCount() > 1 || (pj9Var = this.d) == null || !pj9Var.f || !pj9Var.h) {
            return;
        }
        mma mmaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof d21) {
            nma nmaVar = this.f;
            getScaleX();
            ArrayList arrayList = nmaVar.n;
            ArrayList arrayList2 = nmaVar.m;
            lj9 lj9Var = nmaVar.b;
            float[] fArr = nmaVar.p;
            rj9 rj9Var = nmaVar.a;
            if (rj9Var == null || rj9Var.getPainting() == null || nmaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = rj9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            nmaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            lj9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        nmaVar.k = null;
                        return;
                    }
                    return;
                }
                mma mmaVar2 = nmaVar.k;
                if (mmaVar2 == null) {
                    jma jmaVar = nmaVar.l;
                    if (jmaVar != null) {
                        if (jmaVar.b) {
                            nmaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + nmaVar.i;
                        jma jmaVar2 = nmaVar.l;
                        float f7 = f6 - jmaVar2.d;
                        float f8 = (fArr[1] + nmaVar.j) - jmaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            mma mmaVar3 = (mma) arrayList.get(i4);
                            mmaVar3.b(mmaVar3.d + f7, mmaVar3.e + f8);
                        }
                    }
                } else {
                    if (mmaVar2.b) {
                        nmaVar.d(false);
                    }
                    nmaVar.k.b(fArr[0] + nmaVar.i, fArr[1] + nmaVar.j);
                }
                rj9Var.getPainting().k(nmaVar.h);
                lj9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                mma mmaVar4 = (mma) arrayList2.get(i5);
                if (mmaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (mmaVar4.b) {
                        nmaVar.c(f4, f5, false);
                    }
                    double a = p4f.a(mmaVar4.d, mmaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < bm.M(40.0f) && (mmaVar == null || a < d)) {
                        mmaVar = mmaVar4;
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
            nmaVar.c(f4, f5, false);
            if (mmaVar == null) {
                ema emaVar = nmaVar.h;
                if (emaVar != null) {
                    if (emaVar.a.n() == 0 || nmaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - nmaVar.h.c, 2.0d) + Math.pow(f - nmaVar.h.b, 2.0d));
                        ema emaVar2 = nmaVar.h;
                    } else if (nmaVar.h.a.n() == i6 || nmaVar.h.a.n() == 3) {
                        ema emaVar3 = nmaVar.h;
                        float f9 = emaVar3.b;
                        float f10 = emaVar3.d;
                        float f11 = emaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = emaVar3.c;
                        float f14 = emaVar3.e;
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
                        if (nmaVar.h.a.n() == 3) {
                            ema emaVar4 = nmaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, nma.a(f4, f5, emaVar4.b, emaVar4.c, emaVar4.i, emaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (nmaVar.h.a.n() == 4) {
                        kwa kwaVar = rj9Var.getPainting().g;
                        ema emaVar5 = nmaVar.h;
                        float a2 = nma.a(f4, f5, emaVar5.b, emaVar5.c, emaVar5.i, emaVar5.j);
                        ema emaVar6 = nmaVar.h;
                        if (Math.min(a2, nma.a(f4, f5, emaVar6.d, emaVar6.e, emaVar6.i, emaVar6.j)) - (nmaVar.h.f / 2.0f) < Math.min(kwaVar.a, kwaVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                nmaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            nmaVar.k = mmaVar;
            if (mmaVar != null) {
                if (mmaVar.b) {
                    nmaVar.c(f, f2, false);
                }
                mma mmaVar5 = nmaVar.k;
                nmaVar.i = mmaVar5.d - fArr[0];
                nmaVar.j = mmaVar5.e - fArr[1];
                return;
            }
            jma jmaVar3 = nmaVar.l;
            if (jmaVar3 != null) {
                if (jmaVar3.b) {
                    nmaVar.c(f, f2, false);
                }
                jma jmaVar4 = nmaVar.l;
                nmaVar.i = jmaVar4.d - fArr[0];
                nmaVar.j = jmaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final nw5 nw5Var = this.e;
        float scaleX = getScaleX();
        if (nw5Var.x != null || nw5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = nw5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = nw5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        nw5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - nw5Var.v;
        nw5Var.w = q4f.a(nw5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (nw5Var.a.getCurrentBrush() != null && (nw5Var.a.getCurrentBrush() instanceof x11)) {
            nw5Var.w = 1.0f - nw5Var.w;
        }
        nw5Var.v = System.currentTimeMillis();
        float f18 = nw5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, nw5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (nw5Var.a.getCurrentBrush() != null) {
                    f18 = (bm.U1(nw5Var.a.getCurrentBrush().i(), 1.0f, q4f.a(nw5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = nw5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                sp8 sp8Var = new sp8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (nw5Var.z) {
                            nw5Var.z = false;
                            return;
                        }
                        nw5Var.l = false;
                        nw5Var.s.c();
                        bm.r(nw5Var.y);
                        e68 painting = nw5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!nw5Var.e) {
                                qj9 qj9Var = nw5Var.a.a;
                                if (qj9Var == null || qj9Var.E()) {
                                    sp8Var.d = true;
                                    ca8 ca8Var = new ca8();
                                    Vector vector = new Vector();
                                    ca8Var.b = vector;
                                    vector.add(sp8Var);
                                    nw5Var.b(ca8Var);
                                }
                                nw5Var.n = 0;
                            } else if (nw5Var.n > 0) {
                                nw5Var.c(true, nw5Var.a.getCurrentBrush().i());
                                if (nw5Var.a.getCurrentBrush() instanceof x11) {
                                    final float f19 = nw5Var.k;
                                    final sp8 sp8Var2 = nw5Var.m[nw5Var.n - 1];
                                    sp8 sp8Var3 = nw5Var.h;
                                    double d9 = sp8Var3 == null ? d8 : sp8Var3.c;
                                    final float currentWeight = nw5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = nw5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    nw5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jw5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            nw5 nw5Var2 = nw5.this;
                                            nw5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            sp8 sp8Var4 = sp8Var2;
                                            double d12 = sp8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = sp8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            nw5Var2.b(new ca8(new sp8[]{new sp8(d16, d19, d20), new sp8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = sp8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            nw5Var2.b(new ca8(new sp8[]{new sp8((d23 * d24) + d22, (d24 * d25) + d17, d20), new sp8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                gy0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    nw5Var.r.addListener(new sx4((Object) nw5Var, (byte) 11));
                                    nw5Var.r.setDuration(240L);
                                    nw5Var.r.setInterpolator(f73.h);
                                    nw5Var.r.start();
                                }
                            }
                            nw5Var.a.getPainting().c(null, nw5Var.a.getCurrentColor(), true, new kw5(nw5Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new z58(painting, b2));
                            painting.L.addListener(new d68(painting, b2));
                            painting.L.setInterpolator(f73.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            gy0.n.a();
                        }
                        nw5Var.n = 0;
                        nw5Var.o = 0;
                        nw5Var.j = false;
                        nw5Var.b = false;
                        nw5Var.p = 0.0d;
                        nw5Var.q = 0.0d;
                        qj9 qj9Var2 = nw5Var.a.a;
                        if (qj9Var2 != null) {
                            qj9Var2.Y();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (nw5Var.z) {
                                nw5Var.z = false;
                                return;
                            }
                            nw5Var.l = false;
                            nw5Var.s.c();
                            e68 painting2 = nw5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new a68(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            bm.r(nw5Var.y);
                            e68 painting3 = nw5Var.a.getPainting();
                            painting3.f.f(new b68(painting3, b));
                            nw5Var.n = 0;
                            nw5Var.o = 0;
                            nw5Var.j = false;
                            nw5Var.b = false;
                            nw5Var.p = 0.0d;
                            nw5Var.q = 0.0d;
                            e21 e21Var = nw5Var.A;
                            if (e21Var != null) {
                                nw5Var.a.g(e21Var);
                                nw5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (nw5Var.z) {
                    if (!nw5Var.b) {
                        nw5Var.b = true;
                        nw5Var.e = false;
                        nw5Var.c = true;
                        nw5Var.g = sp8Var;
                        nw5Var.d = System.currentTimeMillis();
                        nw5Var.m[0] = sp8Var;
                        nw5Var.n = 1;
                        nw5Var.o = 1;
                        nw5Var.j = false;
                        nw5Var.f = true;
                        nw5Var.l = true;
                        bm.g3(nw5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = sp8Var.a(nw5Var.g);
                    if (a3 >= bm.M(5.0f) / scaleX) {
                        if (nw5Var.l && (a3 > bm.M(6.0f) / scaleX || nw5Var.n > 4)) {
                            nw5Var.l = false;
                            bm.r(nw5Var.y);
                        }
                        if (!nw5Var.e) {
                            qj9 qj9Var3 = nw5Var.a.a;
                            if (qj9Var3 != null) {
                                qj9Var3.h0();
                            }
                            nw5Var.e = true;
                            if (z && (nw5Var.a.getCurrentBrush() instanceof c21)) {
                                nw5Var.A = nw5Var.a.getCurrentBrush();
                                nw5Var.a.g((e21) ds1.p(1, e21.a));
                            }
                        }
                        nw5Var.m[nw5Var.n] = sp8Var;
                        if (nw5Var.a.getPainting() == null || !nw5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - nw5Var.d > 3000) {
                                nw5Var.s.c();
                                e68 painting4 = nw5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new a68(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((nw5Var.a.getCurrentBrush() instanceof c21) || (nw5Var.a.getCurrentBrush() instanceof z11)) {
                                ima imaVar = nw5Var.s;
                                boolean z3 = a3 > ((float) bm.M(6.0f)) / scaleX;
                                synchronized (imaVar) {
                                    imaVar.b.add(new gma(d6, d7));
                                    z2 = imaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    ur3 ur3Var = ima.m;
                                    fma fmaVar = imaVar.l;
                                    AtomicBoolean atomicBoolean = imaVar.k;
                                    if (!imaVar.j.get()) {
                                        if (atomicBoolean.get() && !imaVar.d && z3) {
                                            ur3Var.cancelRunnable(fmaVar);
                                            ur3Var.postRunnable(fmaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            ur3Var.postRunnable(fmaVar, 150L);
                                            i = nw5Var.n + r5;
                                            nw5Var.n = i;
                                            nw5Var.o += r5;
                                            if (i == 3) {
                                                sp8[] sp8VarArr = nw5Var.m;
                                                sp8 sp8Var4 = sp8VarArr[2];
                                                double d11 = sp8Var4.b;
                                                sp8 sp8Var5 = sp8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - sp8Var5.b, sp8Var4.a - sp8Var5.a);
                                                if (nw5Var.j) {
                                                    float a4 = q4f.a(a3 / (bm.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = nw5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        nw5Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), ft8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    nw5Var.k = atan2;
                                                    nw5Var.j = r5;
                                                }
                                                nw5Var.c(false, nw5Var.a.getCurrentBrush().i());
                                            }
                                            nw5Var.g = sp8Var;
                                            if (a3 > bm.M(8.0f) / scaleX) {
                                                nw5Var.h = sp8Var;
                                            }
                                            nw5Var.w = q4f.a((currentTimeMillis / 75.0f) + nw5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = nw5Var.n + r5;
                        nw5Var.n = i;
                        nw5Var.o += r5;
                        if (i == 3) {
                        }
                        nw5Var.g = sp8Var;
                        if (a3 > bm.M(8.0f) / scaleX) {
                        }
                        nw5Var.w = q4f.a((currentTimeMillis / 75.0f) + nw5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (nw5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = nw5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        sp8 sp8Var6 = new sp8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (nw5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        pj9 pj9Var = this.d;
        if (pj9Var == null) {
            return;
        }
        pj9Var.postRunnable(new zz8((Object) this, (Object) runnable, (byte) 28));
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

    public e68 getPainting() {
        return this.c;
    }

    public kjc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new lj9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        e68 e68Var = this.c;
        float width = e68Var != null ? getWidth() / e68Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        kwa kwaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-kwaVar.a) / 2.0f, (-kwaVar.b) / 2.0f);
        if (this.y instanceof d21) {
            nma nmaVar = this.f;
            nmaVar.getClass();
            Matrix matrix2 = new Matrix();
            nmaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            nw5 nw5Var = this.e;
            nw5Var.getClass();
            Matrix matrix3 = new Matrix();
            nw5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        pj9 pj9Var = this.d;
        e68Var.y = uye.c(uye.b(pj9Var.n, pj9Var.r), uye.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(e21 e21Var) {
        boolean z = this.y instanceof d21;
        nma nmaVar = this.f;
        if (z) {
            nmaVar.e();
        }
        this.y = e21Var;
        i();
        this.c.q(this.y);
        e21 e21Var2 = this.y;
        if (e21Var2 instanceof d21) {
            int n = ((d21) e21Var2).n();
            ArrayList arrayList = nmaVar.n;
            ArrayList arrayList2 = nmaVar.m;
            rj9 rj9Var = nmaVar.a;
            if (rj9Var == null || rj9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            nmaVar.h = new ema(d21.o(n));
            kwa kwaVar = rj9Var.getPainting().g;
            ema emaVar = nmaVar.h;
            float f = kwaVar.a;
            emaVar.b = f / 2.0f;
            float f2 = kwaVar.b;
            emaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            emaVar.e = min;
            emaVar.d = min;
            nmaVar.h.f = rj9Var.getCurrentWeight();
            nmaVar.h.g = bm.M(32.0f);
            nmaVar.h.l = tf8.e(ilc.t0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (nmaVar.h.a.n() == 4) {
                ema emaVar2 = nmaVar.h;
                float f3 = kwaVar.a / 2.0f;
                emaVar2.d = f3;
                emaVar2.b = f3;
                emaVar2.i = f3 + 1.0f;
                float f4 = kwaVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                emaVar2.c = f6;
                float f7 = f4 / 2.0f;
                emaVar2.j = f7;
                emaVar2.e = f5 * 2.0f;
                emaVar2.k = Math.abs(f6 - f7);
                jma jmaVar = new jma(nmaVar, b3);
                arrayList2.add(jmaVar);
                kma kmaVar = new kma(nmaVar, jmaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(kmaVar);
                arrayList.add(kmaVar);
                kma kmaVar2 = new kma(nmaVar, jmaVar, b2);
                arrayList2.add(kmaVar2);
                arrayList.add(kmaVar2);
            }
            if (nmaVar.h.a.n() == 0) {
                arrayList2.add(new jma(nmaVar, b2));
            }
            byte b4 = 2;
            if (nmaVar.h.a.n() == 2) {
                arrayList2.add(new jma(nmaVar, b4));
            }
            byte b5 = 3;
            if (nmaVar.h.a.n() == 1 || nmaVar.h.a.n() == 3) {
                arrayList2.add(new lma(nmaVar, nmaVar.h, false, false));
                arrayList2.add(new lma(nmaVar, nmaVar.h, true, false));
                arrayList2.add(new lma(nmaVar, nmaVar.h, false, true));
                arrayList2.add(new lma(nmaVar, nmaVar.h, true, true));
                arrayList2.add(new jma(nmaVar, b5, objArr == true ? 1 : 0));
            }
            if (nmaVar.h.a.n() == 3) {
                ema emaVar3 = nmaVar.h;
                emaVar3.i = (emaVar3.d * 0.8f) + emaVar3.b;
                emaVar3.j = (emaVar3.e * 1.2f) + emaVar3.c + emaVar3.f;
                jma jmaVar2 = new jma(nmaVar, b);
                arrayList2.add(jmaVar2);
                jmaVar2.b = false;
                arrayList.add(jmaVar2);
            }
            nmaVar.l = new jma(nmaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (nmaVar.h.a.n() != 4) {
                nmaVar.l.c = false;
            }
            jma jmaVar3 = nmaVar.l;
            jmaVar3.b = false;
            arrayList.add(jmaVar3);
            arrayList2.add(nmaVar.l);
            rj9Var.getPainting().k(nmaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = o40.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof d21) {
            nma nmaVar = this.f;
            rj9 rj9Var = nmaVar.a;
            ema emaVar = nmaVar.h;
            if (emaVar == null || emaVar.f == rj9Var.getCurrentWeight()) {
                return;
            }
            nmaVar.h.f = rj9Var.getCurrentWeight();
            rj9Var.getPainting().k(nmaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof d21) {
            nma nmaVar = this.f;
            if (nmaVar.h != null) {
                nmaVar.a.getPainting().k(nmaVar.h);
            }
        }
    }

    public void setDelegate(qj9 qj9Var) {
        this.a = qj9Var;
    }

    public void setUndoStore(kjc kjcVar) {
        this.b = kjcVar;
    }

    public void g(e21 e21Var) {
    }

    public void setQueue(ur3 ur3Var) {
    }
}
