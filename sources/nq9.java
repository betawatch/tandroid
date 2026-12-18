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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class nq9 extends TextureView {
    public boolean H;
    public mq9 a;
    public zrc b;
    public final sc8 c;
    public lq9 d;
    public final i16 e;
    public final lua f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public v21 y;

    public nq9(Context context, sc8 sc8Var, Bitmap bitmap, Bitmap bitmap2, tn0 tn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = sc8Var;
        sc8Var.f = this;
        setSurfaceTextureListener(new jq9(this, tn0Var));
        this.e = new i16(this);
        hq9 hq9Var = new hq9(this, (byte) 0);
        lua luaVar = new lua();
        Paint paint = new Paint(1);
        luaVar.c = paint;
        Paint paint2 = new Paint(1);
        luaVar.d = paint2;
        Paint paint3 = new Paint(1);
        luaVar.e = paint3;
        Paint paint4 = new Paint(1);
        luaVar.f = paint4;
        Paint paint5 = new Paint(1);
        luaVar.g = paint5;
        luaVar.m = new ArrayList();
        luaVar.n = new ArrayList();
        luaVar.p = new float[2];
        luaVar.a = this;
        luaVar.b = hq9Var;
        paint2.setColor(-13840296);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setStrokeWidth(cm.M(1.0f));
        paint4.setColor(-16745729);
        paint5.setStyle(style);
        paint5.setColor(-1);
        paint5.setStrokeWidth(cm.M(1.0f));
        paint.setStyle(style);
        paint.setColor(-1);
        paint.setStrokeWidth(cm.M(0.8f));
        paint.setPathEffect(new DashPathEffect(new float[]{cm.M(8.0f), cm.M(8.0f)}, 0.0f));
        paint.setShadowLayer(4.0f, 0.0f, 1.5f, TLObject.FLAG_30);
        this.f = luaVar;
        sc8Var.a = new it8(this, (byte) 7);
    }

    public final void a() {
        hq9 hq9Var = new hq9(this, (byte) 2);
        i16 i16Var = this.e;
        i16Var.g = new jw8(i16Var.a.getPainting().g.a, 0.0d, 1.0d);
        i16Var.l = true;
        i16Var.a(new r21(), false, hq9Var);
    }

    public final void b() {
        nq9 nq9Var;
        lua luaVar = this.f;
        if (luaVar == null || (nq9Var = luaVar.a) == null || nq9Var.getPainting() == null || luaVar.h == null) {
            return;
        }
        sc8 painting = nq9Var.getPainting();
        painting.f.f(new pc8(painting, (byte) 0));
        luaVar.m.clear();
        luaVar.n.clear();
        luaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof u21) {
            this.f.e();
        }
        lq9 lq9Var = this.d;
        if (lq9Var == null || !lq9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            lq9Var.postRunnable(new ka7(lq9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof u21) {
            lua luaVar = this.f;
            Paint paint = luaVar.c;
            ArrayList arrayList = luaVar.m;
            nq9 nq9Var = luaVar.a;
            if (nq9Var == null || nq9Var.getPainting() == null) {
                return;
            }
            g4b g4bVar = nq9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                kua kuaVar = (kua) arrayList.get(i);
                if (kuaVar.c && !kuaVar.b) {
                    luaVar.b(canvas, g4bVar, kuaVar);
                }
            }
            cua cuaVar = luaVar.h;
            if (cuaVar != null && cuaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (luaVar.h.b / g4bVar.a) * canvas.getWidth(), (luaVar.h.c / g4bVar.b) * canvas.getHeight());
            }
            cua cuaVar2 = luaVar.h;
            if (cuaVar2 == null || cuaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (luaVar.h.b / g4bVar.a), canvas.getHeight() * (luaVar.h.c / g4bVar.b), canvas.getWidth() * (luaVar.h.i / g4bVar.a), canvas.getHeight() * (luaVar.h.j / g4bVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (luaVar.h.d / g4bVar.a), canvas2.getHeight() * (luaVar.h.e / g4bVar.b), canvas2.getWidth() * (luaVar.h.i / g4bVar.a), canvas2.getHeight() * (luaVar.h.j / g4bVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                kua kuaVar2 = (kua) arrayList.get(i2);
                if (kuaVar2.c && kuaVar2.b) {
                    luaVar.b(canvas2, g4bVar, kuaVar2);
                }
            }
            cua cuaVar3 = luaVar.h;
            if (cuaVar3 == null || cuaVar3.h == 0.0f) {
                return;
            }
            canvas2.restore();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x024e, code lost:
    
        if (((r7 - java.lang.Math.min(r0.d, r0.e)) - (r1.h.f / 2.0f)) >= cm.M(30.0f)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0212, code lost:
    
        if (r5 < cm.M(r34)) goto L88;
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
        lq9 lq9Var;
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
        if (motionEvent.getPointerCount() > 1 || (lq9Var = this.d) == null || !lq9Var.f || !lq9Var.h) {
            return;
        }
        kua kuaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof u21) {
            lua luaVar = this.f;
            getScaleX();
            ArrayList arrayList = luaVar.n;
            ArrayList arrayList2 = luaVar.m;
            hq9 hq9Var = luaVar.b;
            float[] fArr = luaVar.p;
            nq9 nq9Var = luaVar.a;
            if (nq9Var == null || nq9Var.getPainting() == null || luaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = nq9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            luaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            hq9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        luaVar.k = null;
                        return;
                    }
                    return;
                }
                kua kuaVar2 = luaVar.k;
                if (kuaVar2 == null) {
                    hua huaVar = luaVar.l;
                    if (huaVar != null) {
                        if (huaVar.b) {
                            luaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + luaVar.i;
                        hua huaVar2 = luaVar.l;
                        float f7 = f6 - huaVar2.d;
                        float f8 = (fArr[1] + luaVar.j) - huaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            kua kuaVar3 = (kua) arrayList.get(i4);
                            kuaVar3.b(kuaVar3.d + f7, kuaVar3.e + f8);
                        }
                    }
                } else {
                    if (kuaVar2.b) {
                        luaVar.d(false);
                    }
                    luaVar.k.b(fArr[0] + luaVar.i, fArr[1] + luaVar.j);
                }
                nq9Var.getPainting().k(luaVar.h);
                hq9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                kua kuaVar4 = (kua) arrayList2.get(i5);
                if (kuaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (kuaVar4.b) {
                        luaVar.c(f4, f5, false);
                    }
                    double a = cff.a(kuaVar4.d, kuaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < cm.M(40.0f) && (kuaVar == null || a < d)) {
                        kuaVar = kuaVar4;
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
            luaVar.c(f4, f5, false);
            if (kuaVar == null) {
                cua cuaVar = luaVar.h;
                if (cuaVar != null) {
                    if (cuaVar.a.n() == 0 || luaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - luaVar.h.c, 2.0d) + Math.pow(f - luaVar.h.b, 2.0d));
                        cua cuaVar2 = luaVar.h;
                    } else if (luaVar.h.a.n() == i6 || luaVar.h.a.n() == 3) {
                        cua cuaVar3 = luaVar.h;
                        float f9 = cuaVar3.b;
                        float f10 = cuaVar3.d;
                        float f11 = cuaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = cuaVar3.c;
                        float f14 = cuaVar3.e;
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
                        if (luaVar.h.a.n() == 3) {
                            cua cuaVar4 = luaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, lua.a(f4, f5, cuaVar4.b, cuaVar4.c, cuaVar4.i, cuaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (luaVar.h.a.n() == 4) {
                        g4b g4bVar = nq9Var.getPainting().g;
                        cua cuaVar5 = luaVar.h;
                        float a2 = lua.a(f4, f5, cuaVar5.b, cuaVar5.c, cuaVar5.i, cuaVar5.j);
                        cua cuaVar6 = luaVar.h;
                        if (Math.min(a2, lua.a(f4, f5, cuaVar6.d, cuaVar6.e, cuaVar6.i, cuaVar6.j)) - (luaVar.h.f / 2.0f) < Math.min(g4bVar.a, g4bVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                luaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            luaVar.k = kuaVar;
            if (kuaVar != null) {
                if (kuaVar.b) {
                    luaVar.c(f, f2, false);
                }
                kua kuaVar5 = luaVar.k;
                luaVar.i = kuaVar5.d - fArr[0];
                luaVar.j = kuaVar5.e - fArr[1];
                return;
            }
            hua huaVar3 = luaVar.l;
            if (huaVar3 != null) {
                if (huaVar3.b) {
                    luaVar.c(f, f2, false);
                }
                hua huaVar4 = luaVar.l;
                luaVar.i = huaVar4.d - fArr[0];
                luaVar.j = huaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final i16 i16Var = this.e;
        float scaleX = getScaleX();
        if (i16Var.x != null || i16Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = i16Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = i16Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        i16Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - i16Var.v;
        i16Var.w = dff.a(i16Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (i16Var.a.getCurrentBrush() != null && (i16Var.a.getCurrentBrush() instanceof o21)) {
            i16Var.w = 1.0f - i16Var.w;
        }
        i16Var.v = System.currentTimeMillis();
        float f18 = i16Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, i16.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (i16Var.a.getCurrentBrush() != null) {
                    f18 = (cm.U1(i16Var.a.getCurrentBrush().i(), 1.0f, dff.a(i16Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = i16Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                jw8 jw8Var = new jw8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (i16Var.z) {
                            i16Var.z = false;
                            return;
                        }
                        i16Var.l = false;
                        i16Var.s.c();
                        cm.r(i16Var.y);
                        sc8 painting = i16Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!i16Var.e) {
                                mq9 mq9Var = i16Var.a.a;
                                if (mq9Var == null || mq9Var.P()) {
                                    jw8Var.d = true;
                                    tg8 tg8Var = new tg8();
                                    Vector vector = new Vector();
                                    tg8Var.b = vector;
                                    vector.add(jw8Var);
                                    i16Var.b(tg8Var);
                                }
                                i16Var.n = 0;
                            } else if (i16Var.n > 0) {
                                i16Var.c(true, i16Var.a.getCurrentBrush().i());
                                if (i16Var.a.getCurrentBrush() instanceof o21) {
                                    final float f19 = i16Var.k;
                                    final jw8 jw8Var2 = i16Var.m[i16Var.n - 1];
                                    jw8 jw8Var3 = i16Var.h;
                                    double d9 = jw8Var3 == null ? d8 : jw8Var3.c;
                                    final float currentWeight = i16Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = i16Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    i16Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: e16
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            i16 i16Var2 = i16.this;
                                            i16Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            jw8 jw8Var4 = jw8Var2;
                                            double d12 = jw8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = jw8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            i16Var2.b(new tg8(new jw8[]{new jw8(d16, d19, d20), new jw8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = jw8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            i16Var2.b(new tg8(new jw8[]{new jw8((d23 * d24) + d22, (d24 * d25) + d17, d20), new jw8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                uy0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    i16Var.r.addListener(new g15((Object) i16Var, (byte) 12));
                                    i16Var.r.setDuration(240L);
                                    i16Var.r.setInterpolator(i83.h);
                                    i16Var.r.start();
                                }
                            }
                            i16Var.a.getPainting().c(null, i16Var.a.getCurrentColor(), true, new f16(i16Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new nc8(painting, b2));
                            painting.L.addListener(new rc8(painting, b2));
                            painting.L.setInterpolator(i83.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            uy0.n.a();
                        }
                        i16Var.n = 0;
                        i16Var.o = 0;
                        i16Var.j = false;
                        i16Var.b = false;
                        i16Var.p = 0.0d;
                        i16Var.q = 0.0d;
                        mq9 mq9Var2 = i16Var.a.a;
                        if (mq9Var2 != null) {
                            mq9Var2.p0();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (i16Var.z) {
                                i16Var.z = false;
                                return;
                            }
                            i16Var.l = false;
                            i16Var.s.c();
                            sc8 painting2 = i16Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new oc8(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            cm.r(i16Var.y);
                            sc8 painting3 = i16Var.a.getPainting();
                            painting3.f.f(new pc8(painting3, b));
                            i16Var.n = 0;
                            i16Var.o = 0;
                            i16Var.j = false;
                            i16Var.b = false;
                            i16Var.p = 0.0d;
                            i16Var.q = 0.0d;
                            v21 v21Var = i16Var.A;
                            if (v21Var != null) {
                                i16Var.a.g(v21Var);
                                i16Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (i16Var.z) {
                    if (!i16Var.b) {
                        i16Var.b = true;
                        i16Var.e = false;
                        i16Var.c = true;
                        i16Var.g = jw8Var;
                        i16Var.d = System.currentTimeMillis();
                        i16Var.m[0] = jw8Var;
                        i16Var.n = 1;
                        i16Var.o = 1;
                        i16Var.j = false;
                        i16Var.f = true;
                        i16Var.l = true;
                        cm.g3(i16Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = jw8Var.a(i16Var.g);
                    if (a3 >= cm.M(5.0f) / scaleX) {
                        if (i16Var.l && (a3 > cm.M(6.0f) / scaleX || i16Var.n > 4)) {
                            i16Var.l = false;
                            cm.r(i16Var.y);
                        }
                        if (!i16Var.e) {
                            mq9 mq9Var3 = i16Var.a.a;
                            if (mq9Var3 != null) {
                                mq9Var3.A0();
                            }
                            i16Var.e = true;
                            if (z && (i16Var.a.getCurrentBrush() instanceof t21)) {
                                i16Var.A = i16Var.a.getCurrentBrush();
                                i16Var.a.g((v21) fr1.n(1, v21.a));
                            }
                        }
                        i16Var.m[i16Var.n] = jw8Var;
                        if (i16Var.a.getPainting() == null || !i16Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - i16Var.d > 3000) {
                                i16Var.s.c();
                                sc8 painting4 = i16Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new oc8(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((i16Var.a.getCurrentBrush() instanceof t21) || (i16Var.a.getCurrentBrush() instanceof q21)) {
                                gua guaVar = i16Var.s;
                                boolean z3 = a3 > ((float) cm.M(6.0f)) / scaleX;
                                synchronized (guaVar) {
                                    guaVar.b.add(new eua(d6, d7));
                                    z2 = guaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    ju3 ju3Var = gua.m;
                                    dua duaVar = guaVar.l;
                                    AtomicBoolean atomicBoolean = guaVar.k;
                                    if (!guaVar.j.get()) {
                                        if (atomicBoolean.get() && !guaVar.d && z3) {
                                            ju3Var.cancelRunnable(duaVar);
                                            ju3Var.postRunnable(duaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            ju3Var.postRunnable(duaVar, 150L);
                                            i = i16Var.n + r5;
                                            i16Var.n = i;
                                            i16Var.o += r5;
                                            if (i == 3) {
                                                jw8[] jw8VarArr = i16Var.m;
                                                jw8 jw8Var4 = jw8VarArr[2];
                                                double d11 = jw8Var4.b;
                                                jw8 jw8Var5 = jw8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - jw8Var5.b, jw8Var4.a - jw8Var5.a);
                                                if (i16Var.j) {
                                                    float a4 = dff.a(a3 / (cm.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = i16Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        i16Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), wz8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    i16Var.k = atan2;
                                                    i16Var.j = r5;
                                                }
                                                i16Var.c(false, i16Var.a.getCurrentBrush().i());
                                            }
                                            i16Var.g = jw8Var;
                                            if (a3 > cm.M(8.0f) / scaleX) {
                                                i16Var.h = jw8Var;
                                            }
                                            i16Var.w = dff.a((currentTimeMillis / 75.0f) + i16Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = i16Var.n + r5;
                        i16Var.n = i;
                        i16Var.o += r5;
                        if (i == 3) {
                        }
                        i16Var.g = jw8Var;
                        if (a3 > cm.M(8.0f) / scaleX) {
                        }
                        i16Var.w = dff.a((currentTimeMillis / 75.0f) + i16Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (i16Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = i16Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        jw8 jw8Var6 = new jw8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (i16Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        lq9 lq9Var = this.d;
        if (lq9Var == null) {
            return;
        }
        lq9Var.postRunnable(new of9(this, runnable, (byte) 11));
    }

    public v21 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public sc8 getPainting() {
        return this.c;
    }

    public zrc getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.H = true;
        if (this.d != null) {
            f(new hq9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        sc8 sc8Var = this.c;
        float width = sc8Var != null ? getWidth() / sc8Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        g4b g4bVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-g4bVar.a) / 2.0f, (-g4bVar.b) / 2.0f);
        if (this.y instanceof u21) {
            lua luaVar = this.f;
            luaVar.getClass();
            Matrix matrix2 = new Matrix();
            luaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            i16 i16Var = this.e;
            i16Var.getClass();
            Matrix matrix3 = new Matrix();
            i16Var.t = matrix3;
            matrix.invert(matrix3);
        }
        lq9 lq9Var = this.d;
        sc8Var.y = r9f.c(r9f.b(lq9Var.n, lq9Var.r), r9f.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(v21 v21Var) {
        boolean z = this.y instanceof u21;
        lua luaVar = this.f;
        if (z) {
            luaVar.e();
        }
        this.y = v21Var;
        i();
        this.c.q(this.y);
        v21 v21Var2 = this.y;
        if (v21Var2 instanceof u21) {
            int n = ((u21) v21Var2).n();
            ArrayList arrayList = luaVar.n;
            ArrayList arrayList2 = luaVar.m;
            nq9 nq9Var = luaVar.a;
            if (nq9Var == null || nq9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            luaVar.h = new cua(u21.o(n));
            g4b g4bVar = nq9Var.getPainting().g;
            cua cuaVar = luaVar.h;
            float f = g4bVar.a;
            cuaVar.b = f / 2.0f;
            float f2 = g4bVar.b;
            cuaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            cuaVar.e = min;
            cuaVar.d = min;
            luaVar.h.f = nq9Var.getCurrentWeight();
            luaVar.h.g = cm.M(32.0f);
            luaVar.h.l = jm8.e(ztc.w0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (luaVar.h.a.n() == 4) {
                cua cuaVar2 = luaVar.h;
                float f3 = g4bVar.a / 2.0f;
                cuaVar2.d = f3;
                cuaVar2.b = f3;
                cuaVar2.i = f3 + 1.0f;
                float f4 = g4bVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                cuaVar2.c = f6;
                float f7 = f4 / 2.0f;
                cuaVar2.j = f7;
                cuaVar2.e = f5 * 2.0f;
                cuaVar2.k = Math.abs(f6 - f7);
                hua huaVar = new hua(luaVar, b3);
                arrayList2.add(huaVar);
                iua iuaVar = new iua(luaVar, huaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(iuaVar);
                arrayList.add(iuaVar);
                iua iuaVar2 = new iua(luaVar, huaVar, b2);
                arrayList2.add(iuaVar2);
                arrayList.add(iuaVar2);
            }
            if (luaVar.h.a.n() == 0) {
                arrayList2.add(new hua(luaVar, b2));
            }
            byte b4 = 2;
            if (luaVar.h.a.n() == 2) {
                arrayList2.add(new hua(luaVar, b4));
            }
            byte b5 = 3;
            if (luaVar.h.a.n() == 1 || luaVar.h.a.n() == 3) {
                arrayList2.add(new jua(luaVar, luaVar.h, false, false));
                arrayList2.add(new jua(luaVar, luaVar.h, true, false));
                arrayList2.add(new jua(luaVar, luaVar.h, false, true));
                arrayList2.add(new jua(luaVar, luaVar.h, true, true));
                arrayList2.add(new hua(luaVar, b5, objArr == true ? 1 : 0));
            }
            if (luaVar.h.a.n() == 3) {
                cua cuaVar3 = luaVar.h;
                cuaVar3.i = (cuaVar3.d * 0.8f) + cuaVar3.b;
                cuaVar3.j = (cuaVar3.e * 1.2f) + cuaVar3.c + cuaVar3.f;
                hua huaVar2 = new hua(luaVar, b);
                arrayList2.add(huaVar2);
                huaVar2.b = false;
                arrayList.add(huaVar2);
            }
            luaVar.l = new hua(luaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (luaVar.h.a.n() != 4) {
                luaVar.l.c = false;
            }
            hua huaVar3 = luaVar.l;
            huaVar3.b = false;
            arrayList.add(huaVar3);
            arrayList2.add(luaVar.l);
            nq9Var.getPainting().k(luaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = y40.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof u21) {
            lua luaVar = this.f;
            nq9 nq9Var = luaVar.a;
            cua cuaVar = luaVar.h;
            if (cuaVar == null || cuaVar.f == nq9Var.getCurrentWeight()) {
                return;
            }
            luaVar.h.f = nq9Var.getCurrentWeight();
            nq9Var.getPainting().k(luaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof u21) {
            lua luaVar = this.f;
            if (luaVar.h != null) {
                luaVar.a.getPainting().k(luaVar.h);
            }
        }
    }

    public void setDelegate(mq9 mq9Var) {
        this.a = mq9Var;
    }

    public void setUndoStore(zrc zrcVar) {
        this.b = zrcVar;
    }

    public void g(v21 v21Var) {
    }

    public void setQueue(ju3 ju3Var) {
    }
}
