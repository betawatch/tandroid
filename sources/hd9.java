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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class hd9 extends TextureView {
    public boolean E;
    public gd9 a;
    public dcc b;
    public final wz7 c;
    public fd9 d;
    public final wr5 e;
    public final vfa f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public v11 y;

    public hd9(Context context, wz7 wz7Var, Bitmap bitmap, Bitmap bitmap2, tm0 tm0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = wz7Var;
        wz7Var.f = this;
        setSurfaceTextureListener(new dd9(this, tm0Var));
        this.e = new wr5(this);
        bd9 bd9Var = new bd9(this, (byte) 0);
        vfa vfaVar = new vfa();
        Paint paint = new Paint(1);
        vfaVar.c = paint;
        Paint paint2 = new Paint(1);
        vfaVar.d = paint2;
        Paint paint3 = new Paint(1);
        vfaVar.e = paint3;
        Paint paint4 = new Paint(1);
        vfaVar.f = paint4;
        Paint paint5 = new Paint(1);
        vfaVar.g = paint5;
        vfaVar.m = new ArrayList();
        vfaVar.n = new ArrayList();
        vfaVar.p = new float[2];
        vfaVar.a = this;
        vfaVar.b = bd9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(hm.L(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(hm.L(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(hm.L(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{hm.L(8.0f), hm.L(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, TLObject.FLAG_30);
        this.f = vfaVar;
        wz7Var.a = new dr8(this, (byte) 6);
    }

    public final void a() {
        bd9 bd9Var = new bd9(this, (byte) 2);
        wr5 wr5Var = this.e;
        wr5Var.g = new hj8(wr5Var.a.getPainting().g.a, 0.0d, 1.0d);
        wr5Var.l = true;
        wr5Var.a(new r11(), false, bd9Var);
    }

    public final void b() {
        hd9 hd9Var;
        vfa vfaVar = this.f;
        if (vfaVar == null || (hd9Var = vfaVar.a) == null || hd9Var.getPainting() == null || vfaVar.h == null) {
            return;
        }
        wz7 painting = hd9Var.getPainting();
        painting.f.f(new tz7(painting, (byte) 0));
        vfaVar.m.clear();
        vfaVar.n.clear();
        vfaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof u11) {
            this.f.e();
        }
        fd9 fd9Var = this.d;
        if (fd9Var == null || !fd9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            fd9Var.postRunnable(new j07(fd9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof u11) {
            vfa vfaVar = this.f;
            Paint paint = vfaVar.c;
            ArrayList arrayList = vfaVar.m;
            hd9 hd9Var = vfaVar.a;
            if (hd9Var == null || hd9Var.getPainting() == null) {
                return;
            }
            kpa kpaVar = hd9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                ufa ufaVar = (ufa) arrayList.get(i);
                if (ufaVar.c && !ufaVar.b) {
                    vfaVar.b(canvas, kpaVar, ufaVar);
                }
            }
            mfa mfaVar = vfaVar.h;
            if (mfaVar != null && mfaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (vfaVar.h.b / kpaVar.a) * canvas.getWidth(), (vfaVar.h.c / kpaVar.b) * canvas.getHeight());
            }
            mfa mfaVar2 = vfaVar.h;
            if (mfaVar2 == null || mfaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (vfaVar.h.b / kpaVar.a), canvas.getHeight() * (vfaVar.h.c / kpaVar.b), canvas.getWidth() * (vfaVar.h.i / kpaVar.a), canvas.getHeight() * (vfaVar.h.j / kpaVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (vfaVar.h.d / kpaVar.a), canvas2.getHeight() * (vfaVar.h.e / kpaVar.b), canvas2.getWidth() * (vfaVar.h.i / kpaVar.a), canvas2.getHeight() * (vfaVar.h.j / kpaVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ufa ufaVar2 = (ufa) arrayList.get(i2);
                if (ufaVar2.c && ufaVar2.b) {
                    vfaVar.b(canvas2, kpaVar, ufaVar2);
                }
            }
            mfa mfaVar3 = vfaVar.h;
            if (mfaVar3 == null || mfaVar3.h == 0.0f) {
                return;
            }
            canvas2.restore();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x024e, code lost:
    
        if (((r7 - java.lang.Math.min(r0.d, r0.e)) - (r1.h.f / 2.0f)) >= hm.L(30.0f)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0212, code lost:
    
        if (r5 < hm.L(r34)) goto L88;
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
        fd9 fd9Var;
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
        if (motionEvent.getPointerCount() > 1 || (fd9Var = this.d) == null || !fd9Var.f || !fd9Var.h) {
            return;
        }
        ufa ufaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof u11) {
            vfa vfaVar = this.f;
            getScaleX();
            ArrayList arrayList = vfaVar.n;
            ArrayList arrayList2 = vfaVar.m;
            bd9 bd9Var = vfaVar.b;
            float[] fArr = vfaVar.p;
            hd9 hd9Var = vfaVar.a;
            if (hd9Var == null || hd9Var.getPainting() == null || vfaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = hd9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            vfaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            bd9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        vfaVar.k = null;
                        return;
                    }
                    return;
                }
                ufa ufaVar2 = vfaVar.k;
                if (ufaVar2 == null) {
                    rfa rfaVar = vfaVar.l;
                    if (rfaVar != null) {
                        if (rfaVar.b) {
                            vfaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + vfaVar.i;
                        rfa rfaVar2 = vfaVar.l;
                        float f7 = f6 - rfaVar2.d;
                        float f8 = (fArr[1] + vfaVar.j) - rfaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            ufa ufaVar3 = (ufa) arrayList.get(i4);
                            ufaVar3.b(ufaVar3.d + f7, ufaVar3.e + f8);
                        }
                    }
                } else {
                    if (ufaVar2.b) {
                        vfaVar.d(false);
                    }
                    vfaVar.k.b(fArr[0] + vfaVar.i, fArr[1] + vfaVar.j);
                }
                hd9Var.getPainting().k(vfaVar.h);
                bd9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                ufa ufaVar4 = (ufa) arrayList2.get(i5);
                if (ufaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (ufaVar4.b) {
                        vfaVar.c(f4, f5, false);
                    }
                    double a = nwe.a(ufaVar4.d, ufaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < hm.L(40.0f) && (ufaVar == null || a < d)) {
                        ufaVar = ufaVar4;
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
            vfaVar.c(f4, f5, false);
            if (ufaVar == null) {
                mfa mfaVar = vfaVar.h;
                if (mfaVar != null) {
                    if (mfaVar.a.n() == 0 || vfaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - vfaVar.h.c, 2.0d) + Math.pow(f - vfaVar.h.b, 2.0d));
                        mfa mfaVar2 = vfaVar.h;
                    } else if (vfaVar.h.a.n() == i6 || vfaVar.h.a.n() == 3) {
                        mfa mfaVar3 = vfaVar.h;
                        float f9 = mfaVar3.b;
                        float f10 = mfaVar3.d;
                        float f11 = mfaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = mfaVar3.c;
                        float f14 = mfaVar3.e;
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
                        if (vfaVar.h.a.n() == 3) {
                            mfa mfaVar4 = vfaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, vfa.a(f4, f5, mfaVar4.b, mfaVar4.c, mfaVar4.i, mfaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (vfaVar.h.a.n() == 4) {
                        kpa kpaVar = hd9Var.getPainting().g;
                        mfa mfaVar5 = vfaVar.h;
                        float a2 = vfa.a(f4, f5, mfaVar5.b, mfaVar5.c, mfaVar5.i, mfaVar5.j);
                        mfa mfaVar6 = vfaVar.h;
                        if (Math.min(a2, vfa.a(f4, f5, mfaVar6.d, mfaVar6.e, mfaVar6.i, mfaVar6.j)) - (vfaVar.h.f / 2.0f) < Math.min(kpaVar.a, kpaVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                vfaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            vfaVar.k = ufaVar;
            if (ufaVar != null) {
                if (ufaVar.b) {
                    vfaVar.c(f, f2, false);
                }
                ufa ufaVar5 = vfaVar.k;
                vfaVar.i = ufaVar5.d - fArr[0];
                vfaVar.j = ufaVar5.e - fArr[1];
                return;
            }
            rfa rfaVar3 = vfaVar.l;
            if (rfaVar3 != null) {
                if (rfaVar3.b) {
                    vfaVar.c(f, f2, false);
                }
                rfa rfaVar4 = vfaVar.l;
                vfaVar.i = rfaVar4.d - fArr[0];
                vfaVar.j = rfaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final wr5 wr5Var = this.e;
        float scaleX = getScaleX();
        if (wr5Var.x != null || wr5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = wr5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = wr5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        wr5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - wr5Var.v;
        wr5Var.w = owe.a(wr5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (wr5Var.a.getCurrentBrush() != null && (wr5Var.a.getCurrentBrush() instanceof o11)) {
            wr5Var.w = 1.0f - wr5Var.w;
        }
        wr5Var.v = System.currentTimeMillis();
        float f18 = wr5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, wr5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (wr5Var.a.getCurrentBrush() != null) {
                    f18 = (hm.R1(wr5Var.a.getCurrentBrush().i(), 1.0f, owe.a(wr5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = wr5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                hj8 hj8Var = new hj8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (wr5Var.z) {
                            wr5Var.z = false;
                            return;
                        }
                        wr5Var.l = false;
                        wr5Var.s.c();
                        hm.r(wr5Var.y);
                        wz7 painting = wr5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!wr5Var.e) {
                                gd9 gd9Var = wr5Var.a.a;
                                if (gd9Var == null || gd9Var.u()) {
                                    hj8Var.d = true;
                                    r38 r38Var = new r38();
                                    Vector vector = new Vector();
                                    r38Var.b = vector;
                                    vector.add(hj8Var);
                                    wr5Var.b(r38Var);
                                }
                                wr5Var.n = 0;
                            } else if (wr5Var.n > 0) {
                                wr5Var.c(true, wr5Var.a.getCurrentBrush().i());
                                if (wr5Var.a.getCurrentBrush() instanceof o11) {
                                    final float f19 = wr5Var.k;
                                    final hj8 hj8Var2 = wr5Var.m[wr5Var.n - 1];
                                    hj8 hj8Var3 = wr5Var.h;
                                    double d9 = hj8Var3 == null ? d8 : hj8Var3.c;
                                    final float currentWeight = wr5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = wr5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    wr5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sr5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            wr5 wr5Var2 = wr5.this;
                                            wr5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            hj8 hj8Var4 = hj8Var2;
                                            double d12 = hj8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = hj8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            wr5Var2.b(new r38(new hj8[]{new hj8(d16, d19, d20), new hj8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = hj8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            wr5Var2.b(new r38(new hj8[]{new hj8((d23 * d24) + d22, (d24 * d25) + d17, d20), new hj8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                xx0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    wr5Var.r.addListener(new zb5(wr5Var, (byte) 4));
                                    wr5Var.r.setDuration(240L);
                                    wr5Var.r.setInterpolator(r53.h);
                                    wr5Var.r.start();
                                }
                            }
                            wr5Var.a.getPainting().c(null, wr5Var.a.getCurrentColor(), true, new tr5(wr5Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new rz7(painting, b2));
                            painting.L.addListener(new vz7(painting, b2));
                            painting.L.setInterpolator(r53.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            xx0.n.a();
                        }
                        wr5Var.n = 0;
                        wr5Var.o = 0;
                        wr5Var.j = false;
                        wr5Var.b = false;
                        wr5Var.p = 0.0d;
                        wr5Var.q = 0.0d;
                        gd9 gd9Var2 = wr5Var.a.a;
                        if (gd9Var2 != null) {
                            gd9Var2.x();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (wr5Var.z) {
                                wr5Var.z = false;
                                return;
                            }
                            wr5Var.l = false;
                            wr5Var.s.c();
                            wz7 painting2 = wr5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new sz7(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            hm.r(wr5Var.y);
                            wz7 painting3 = wr5Var.a.getPainting();
                            painting3.f.f(new tz7(painting3, b));
                            wr5Var.n = 0;
                            wr5Var.o = 0;
                            wr5Var.j = false;
                            wr5Var.b = false;
                            wr5Var.p = 0.0d;
                            wr5Var.q = 0.0d;
                            v11 v11Var = wr5Var.A;
                            if (v11Var != null) {
                                wr5Var.a.g(v11Var);
                                wr5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (wr5Var.z) {
                    if (!wr5Var.b) {
                        wr5Var.b = true;
                        wr5Var.e = false;
                        wr5Var.c = true;
                        wr5Var.g = hj8Var;
                        wr5Var.d = System.currentTimeMillis();
                        wr5Var.m[0] = hj8Var;
                        wr5Var.n = 1;
                        wr5Var.o = 1;
                        wr5Var.j = false;
                        wr5Var.f = true;
                        wr5Var.l = true;
                        hm.d3(wr5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = hj8Var.a(wr5Var.g);
                    if (a3 >= hm.L(5.0f) / scaleX) {
                        if (wr5Var.l && (a3 > hm.L(6.0f) / scaleX || wr5Var.n > 4)) {
                            wr5Var.l = false;
                            hm.r(wr5Var.y);
                        }
                        if (!wr5Var.e) {
                            gd9 gd9Var3 = wr5Var.a.a;
                            if (gd9Var3 != null) {
                                gd9Var3.B();
                            }
                            wr5Var.e = true;
                            if (z && (wr5Var.a.getCurrentBrush() instanceof t11)) {
                                wr5Var.A = wr5Var.a.getCurrentBrush();
                                wr5Var.a.g((v11) bq1.m(1, v11.a));
                            }
                        }
                        wr5Var.m[wr5Var.n] = hj8Var;
                        if (wr5Var.a.getPainting() == null || !wr5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - wr5Var.d > 3000) {
                                wr5Var.s.c();
                                wz7 painting4 = wr5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new sz7(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((wr5Var.a.getCurrentBrush() instanceof t11) || (wr5Var.a.getCurrentBrush() instanceof q11)) {
                                qfa qfaVar = wr5Var.s;
                                boolean z3 = a3 > ((float) hm.L(6.0f)) / scaleX;
                                synchronized (qfaVar) {
                                    qfaVar.b.add(new ofa(d6, d7));
                                    z2 = qfaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    bq3 bq3Var = qfa.m;
                                    nfa nfaVar = qfaVar.l;
                                    AtomicBoolean atomicBoolean = qfaVar.k;
                                    if (!qfaVar.j.get()) {
                                        if (atomicBoolean.get() && !qfaVar.d && z3) {
                                            bq3Var.cancelRunnable(nfaVar);
                                            bq3Var.postRunnable(nfaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            bq3Var.postRunnable(nfaVar, 150L);
                                            i = wr5Var.n + r5;
                                            wr5Var.n = i;
                                            wr5Var.o += r5;
                                            if (i == 3) {
                                                hj8[] hj8VarArr = wr5Var.m;
                                                hj8 hj8Var4 = hj8VarArr[2];
                                                double d11 = hj8Var4.b;
                                                hj8 hj8Var5 = hj8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - hj8Var5.b, hj8Var4.a - hj8Var5.a);
                                                if (wr5Var.j) {
                                                    float a4 = owe.a(a3 / (hm.L(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = wr5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        wr5Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), um8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    wr5Var.k = atan2;
                                                    wr5Var.j = r5;
                                                }
                                                wr5Var.c(false, wr5Var.a.getCurrentBrush().i());
                                            }
                                            wr5Var.g = hj8Var;
                                            if (a3 > hm.L(8.0f) / scaleX) {
                                                wr5Var.h = hj8Var;
                                            }
                                            wr5Var.w = owe.a((currentTimeMillis / 75.0f) + wr5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = wr5Var.n + r5;
                        wr5Var.n = i;
                        wr5Var.o += r5;
                        if (i == 3) {
                        }
                        wr5Var.g = hj8Var;
                        if (a3 > hm.L(8.0f) / scaleX) {
                        }
                        wr5Var.w = owe.a((currentTimeMillis / 75.0f) + wr5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (wr5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = wr5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        hj8 hj8Var6 = new hj8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (wr5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        fd9 fd9Var = this.d;
        if (fd9Var == null) {
            return;
        }
        fd9Var.postRunnable(new d29(this, runnable, (byte) 10));
    }

    public v11 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public wz7 getPainting() {
        return this.c;
    }

    public dcc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.E = true;
        if (this.d != null) {
            f(new bd9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        wz7 wz7Var = this.c;
        float width = wz7Var != null ? getWidth() / wz7Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        kpa kpaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-kpaVar.a) / 2.0f, (-kpaVar.b) / 2.0f);
        if (this.y instanceof u11) {
            vfa vfaVar = this.f;
            vfaVar.getClass();
            Matrix matrix2 = new Matrix();
            vfaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            wr5 wr5Var = this.e;
            wr5Var.getClass();
            Matrix matrix3 = new Matrix();
            wr5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        fd9 fd9Var = this.d;
        wz7Var.y = tqe.c(tqe.b(fd9Var.n, fd9Var.r), tqe.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(v11 v11Var) {
        boolean z = this.y instanceof u11;
        vfa vfaVar = this.f;
        if (z) {
            vfaVar.e();
        }
        this.y = v11Var;
        i();
        this.c.q(this.y);
        v11 v11Var2 = this.y;
        if (v11Var2 instanceof u11) {
            int n = ((u11) v11Var2).n();
            ArrayList arrayList = vfaVar.n;
            ArrayList arrayList2 = vfaVar.m;
            hd9 hd9Var = vfaVar.a;
            if (hd9Var == null || hd9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            vfaVar.h = new mfa(u11.o(n));
            kpa kpaVar = hd9Var.getPainting().g;
            mfa mfaVar = vfaVar.h;
            float f = kpaVar.a;
            mfaVar.b = f / 2.0f;
            float f2 = kpaVar.b;
            mfaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            mfaVar.e = min;
            mfaVar.d = min;
            vfaVar.h.f = hd9Var.getCurrentWeight();
            vfaVar.h.g = hm.L(32.0f);
            vfaVar.h.l = j98.e(aec.t0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (vfaVar.h.a.n() == 4) {
                mfa mfaVar2 = vfaVar.h;
                float f3 = kpaVar.a / 2.0f;
                mfaVar2.d = f3;
                mfaVar2.b = f3;
                mfaVar2.i = f3 + 1.0f;
                float f4 = kpaVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                mfaVar2.c = f6;
                float f7 = f4 / 2.0f;
                mfaVar2.j = f7;
                mfaVar2.e = f5 * 2.0f;
                mfaVar2.k = Math.abs(f6 - f7);
                rfa rfaVar = new rfa(vfaVar, b3);
                arrayList2.add(rfaVar);
                sfa sfaVar = new sfa(vfaVar, rfaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(sfaVar);
                arrayList.add(sfaVar);
                sfa sfaVar2 = new sfa(vfaVar, rfaVar, b2);
                arrayList2.add(sfaVar2);
                arrayList.add(sfaVar2);
            }
            if (vfaVar.h.a.n() == 0) {
                arrayList2.add(new rfa(vfaVar, b2));
            }
            byte b4 = 2;
            if (vfaVar.h.a.n() == 2) {
                arrayList2.add(new rfa(vfaVar, b4));
            }
            byte b5 = 3;
            if (vfaVar.h.a.n() == 1 || vfaVar.h.a.n() == 3) {
                arrayList2.add(new tfa(vfaVar, vfaVar.h, false, false));
                arrayList2.add(new tfa(vfaVar, vfaVar.h, true, false));
                arrayList2.add(new tfa(vfaVar, vfaVar.h, false, true));
                arrayList2.add(new tfa(vfaVar, vfaVar.h, true, true));
                arrayList2.add(new rfa(vfaVar, b5, objArr == true ? 1 : 0));
            }
            if (vfaVar.h.a.n() == 3) {
                mfa mfaVar3 = vfaVar.h;
                mfaVar3.i = (mfaVar3.d * 0.8f) + mfaVar3.b;
                mfaVar3.j = (mfaVar3.e * 1.2f) + mfaVar3.c + mfaVar3.f;
                rfa rfaVar2 = new rfa(vfaVar, b);
                arrayList2.add(rfaVar2);
                rfaVar2.b = false;
                arrayList.add(rfaVar2);
            }
            vfaVar.l = new rfa(vfaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (vfaVar.h.a.n() != 4) {
                vfaVar.l.c = false;
            }
            rfa rfaVar3 = vfaVar.l;
            rfaVar3.b = false;
            arrayList.add(rfaVar3);
            arrayList2.add(vfaVar.l);
            hd9Var.getPainting().k(vfaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = b10.x(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof u11) {
            vfa vfaVar = this.f;
            hd9 hd9Var = vfaVar.a;
            mfa mfaVar = vfaVar.h;
            if (mfaVar == null || mfaVar.f == hd9Var.getCurrentWeight()) {
                return;
            }
            vfaVar.h.f = hd9Var.getCurrentWeight();
            hd9Var.getPainting().k(vfaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof u11) {
            vfa vfaVar = this.f;
            if (vfaVar.h != null) {
                vfaVar.a.getPainting().k(vfaVar.h);
            }
        }
    }

    public void setDelegate(gd9 gd9Var) {
        this.a = gd9Var;
    }

    public void setUndoStore(dcc dccVar) {
        this.b = dccVar;
    }

    public void g(v11 v11Var) {
    }

    public void setQueue(bq3 bq3Var) {
    }
}
