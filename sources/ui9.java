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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class ui9 extends TextureView {
    public boolean H;
    public ti9 a;
    public d4f b;
    public final i68 c;
    public si9 d;
    public final rw5 e;
    public final jla f;
    public Bitmap h;
    public Bitmap n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public n21 y;

    public ui9(Context context, i68 i68Var, Bitmap bitmap, Bitmap bitmap2, tn0 tn0Var) {
        super(context);
        setOpaque(false);
        this.h = bitmap;
        this.n = bitmap2;
        this.c = i68Var;
        i68Var.f = this;
        setSurfaceTextureListener(new qi9(this, tn0Var));
        this.e = new rw5(this);
        oi9 oi9Var = new oi9(this, (byte) 0);
        jla jlaVar = new jla();
        Paint paint = new Paint(1);
        jlaVar.c = paint;
        Paint paint2 = new Paint(1);
        jlaVar.d = paint2;
        Paint paint3 = new Paint(1);
        jlaVar.e = paint3;
        Paint paint4 = new Paint(1);
        jlaVar.f = paint4;
        Paint paint5 = new Paint(1);
        jlaVar.g = paint5;
        jlaVar.m = new ArrayList();
        jlaVar.n = new ArrayList();
        jlaVar.p = new float[2];
        jlaVar.a = this;
        jlaVar.b = oi9Var;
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
        this.f = jlaVar;
        i68Var.a = new p77((Object) this, (byte) 16);
    }

    public final void a() {
        oi9 oi9Var = new oi9(this, (byte) 2);
        rw5 rw5Var = this.e;
        rw5Var.g = new hp8(rw5Var.a.getPainting().g.a, 0.0d, 1.0d);
        rw5Var.l = true;
        rw5Var.a(new j21(), false, oi9Var);
    }

    public final void b() {
        ui9 ui9Var;
        jla jlaVar = this.f;
        if (jlaVar == null || (ui9Var = jlaVar.a) == null || ui9Var.getPainting() == null || jlaVar.h == null) {
            return;
        }
        i68 painting = ui9Var.getPainting();
        painting.f.f(new f68(painting, (byte) 0));
        jlaVar.m.clear();
        jlaVar.n.clear();
        jlaVar.h = null;
    }

    public final Bitmap c(boolean z, boolean z2) {
        if (this.y instanceof m21) {
            this.f.e();
        }
        si9 si9Var = this.d;
        if (si9Var == null || !si9Var.f) {
            return null;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Bitmap[] bitmapArr = new Bitmap[1];
        try {
            si9Var.postRunnable(new r47(si9Var, z, z2, bitmapArr, countDownLatch));
            countDownLatch.await();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        return bitmapArr[0];
    }

    public final void d(Canvas canvas) {
        Canvas canvas2;
        if (this.y instanceof m21) {
            jla jlaVar = this.f;
            Paint paint = jlaVar.c;
            ArrayList arrayList = jlaVar.m;
            ui9 ui9Var = jlaVar.a;
            if (ui9Var == null || ui9Var.getPainting() == null) {
                return;
            }
            uua uuaVar = ui9Var.getPainting().g;
            for (int i = 0; i < arrayList.size(); i++) {
                ila ilaVar = (ila) arrayList.get(i);
                if (ilaVar.c && !ilaVar.b) {
                    jlaVar.b(canvas, uuaVar, ilaVar);
                }
            }
            ala alaVar = jlaVar.h;
            if (alaVar != null && alaVar.h != 0.0f) {
                canvas.save();
                canvas.rotate((float) (((-r0.h) / 3.141592653589793d) * 180.0d), (jlaVar.h.b / uuaVar.a) * canvas.getWidth(), (jlaVar.h.c / uuaVar.b) * canvas.getHeight());
            }
            ala alaVar2 = jlaVar.h;
            if (alaVar2 == null || alaVar2.a.n() != 4) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawLine(canvas.getWidth() * (jlaVar.h.b / uuaVar.a), canvas.getHeight() * (jlaVar.h.c / uuaVar.b), canvas.getWidth() * (jlaVar.h.i / uuaVar.a), canvas.getHeight() * (jlaVar.h.j / uuaVar.b), paint);
                canvas2.drawLine(canvas2.getWidth() * (jlaVar.h.d / uuaVar.a), canvas2.getHeight() * (jlaVar.h.e / uuaVar.b), canvas2.getWidth() * (jlaVar.h.i / uuaVar.a), canvas2.getHeight() * (jlaVar.h.j / uuaVar.b), paint);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ila ilaVar2 = (ila) arrayList.get(i2);
                if (ilaVar2.c && ilaVar2.b) {
                    jlaVar.b(canvas2, uuaVar, ilaVar2);
                }
            }
            ala alaVar3 = jlaVar.h;
            if (alaVar3 == null || alaVar3.h == 0.0f) {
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
        si9 si9Var;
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
        if (motionEvent.getPointerCount() > 1 || (si9Var = this.d) == null || !si9Var.f || !si9Var.h) {
            return;
        }
        ila ilaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (this.y instanceof m21) {
            jla jlaVar = this.f;
            getScaleX();
            ArrayList arrayList = jlaVar.n;
            ArrayList arrayList2 = jlaVar.m;
            oi9 oi9Var = jlaVar.b;
            float[] fArr = jlaVar.p;
            ui9 ui9Var = jlaVar.a;
            if (ui9Var == null || ui9Var.getPainting() == null || jlaVar.h == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            float x = motionEvent.getX();
            float height = ui9Var.getHeight() - motionEvent.getY();
            fArr[0] = x;
            fArr[1] = height;
            jlaVar.o.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            oi9Var.run();
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        jlaVar.k = null;
                        return;
                    }
                    return;
                }
                ila ilaVar2 = jlaVar.k;
                if (ilaVar2 == null) {
                    fla flaVar = jlaVar.l;
                    if (flaVar != null) {
                        if (flaVar.b) {
                            jlaVar.c(f4, f5, false);
                        }
                        float f6 = fArr[0] + jlaVar.i;
                        fla flaVar2 = jlaVar.l;
                        float f7 = f6 - flaVar2.d;
                        float f8 = (fArr[1] + jlaVar.j) - flaVar2.e;
                        for (int i4 = 0; i4 < arrayList.size(); i4++) {
                            ila ilaVar3 = (ila) arrayList.get(i4);
                            ilaVar3.b(ilaVar3.d + f7, ilaVar3.e + f8);
                        }
                    }
                } else {
                    if (ilaVar2.b) {
                        jlaVar.d(false);
                    }
                    jlaVar.k.b(fArr[0] + jlaVar.i, fArr[1] + jlaVar.j);
                }
                ui9Var.getPainting().k(jlaVar.h);
                oi9Var.run();
                return;
            }
            double d = Double.MAX_VALUE;
            int i5 = 0;
            while (i5 < arrayList2.size()) {
                ila ilaVar4 = (ila) arrayList2.get(i5);
                if (ilaVar4.c) {
                    fArr[0] = f4;
                    fArr[i3] = f5;
                    if (ilaVar4.b) {
                        jlaVar.c(f4, f5, false);
                    }
                    double a = srh.a(ilaVar4.d, ilaVar4.e, fArr[0], fArr[i3]);
                    i2 = i3;
                    if (a < nm.M(40.0f) && (ilaVar == null || a < d)) {
                        ilaVar = ilaVar4;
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
            jlaVar.c(f4, f5, false);
            if (ilaVar == null) {
                ala alaVar = jlaVar.h;
                if (alaVar != null) {
                    if (alaVar.a.n() == 0 || jlaVar.h.a.n() == 2) {
                        f = f4;
                        f2 = f5;
                        double sqrt2 = Math.sqrt(Math.pow(f2 - jlaVar.h.c, 2.0d) + Math.pow(f - jlaVar.h.b, 2.0d));
                        ala alaVar2 = jlaVar.h;
                    } else if (jlaVar.h.a.n() == i6 || jlaVar.h.a.n() == 3) {
                        ala alaVar3 = jlaVar.h;
                        float f9 = alaVar3.b;
                        float f10 = alaVar3.d;
                        float f11 = alaVar3.f / 2.0f;
                        float f12 = (f9 - f10) - f11;
                        float f13 = alaVar3.c;
                        float f14 = alaVar3.e;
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
                        if (jlaVar.h.a.n() == 3) {
                            ala alaVar4 = jlaVar.h;
                            f = f4;
                            f2 = f5;
                            sqrt = Math.min(sqrt, jla.a(f4, f5, alaVar4.b, alaVar4.c, alaVar4.i, alaVar4.j));
                        } else {
                            f = f4;
                            f2 = f5;
                        }
                    } else if (jlaVar.h.a.n() == 4) {
                        uua uuaVar = ui9Var.getPainting().g;
                        ala alaVar5 = jlaVar.h;
                        float a2 = jla.a(f4, f5, alaVar5.b, alaVar5.c, alaVar5.i, alaVar5.j);
                        ala alaVar6 = jlaVar.h;
                        if (Math.min(a2, jla.a(f4, f5, alaVar6.d, alaVar6.e, alaVar6.i, alaVar6.j)) - (jlaVar.h.f / 2.0f) < Math.min(uuaVar.a, uuaVar.b) * 0.1f) {
                            f = f4;
                            f2 = f5;
                        }
                    }
                }
                jlaVar.e();
                return;
            }
            f = f4;
            f2 = f5;
            fArr[0] = f;
            fArr[1] = f2;
            jlaVar.k = ilaVar;
            if (ilaVar != null) {
                if (ilaVar.b) {
                    jlaVar.c(f, f2, false);
                }
                ila ilaVar5 = jlaVar.k;
                jlaVar.i = ilaVar5.d - fArr[0];
                jlaVar.j = ilaVar5.e - fArr[1];
                return;
            }
            fla flaVar3 = jlaVar.l;
            if (flaVar3 != null) {
                if (flaVar3.b) {
                    jlaVar.c(f, f2, false);
                }
                fla flaVar4 = jlaVar.l;
                jlaVar.i = flaVar4.d - fArr[0];
                jlaVar.j = flaVar4.e - fArr[1];
                return;
            }
            return;
        }
        final rw5 rw5Var = this.e;
        float scaleX = getScaleX();
        if (rw5Var.x != null || rw5Var.r != null) {
            return;
        }
        int actionMasked2 = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float height2 = rw5Var.a.getHeight() - motionEvent.getY();
        float[] fArr2 = rw5Var.u;
        fArr2[0] = x2;
        fArr2[1] = height2;
        rw5Var.t.mapPoints(fArr2);
        float currentTimeMillis = System.currentTimeMillis() - rw5Var.v;
        rw5Var.w = trh.a(rw5Var.w - (currentTimeMillis / 125.0f), 0.6f, 1.0f);
        if (rw5Var.a.getCurrentBrush() != null && (rw5Var.a.getCurrentBrush() instanceof g21)) {
            rw5Var.w = 1.0f - rw5Var.w;
        }
        rw5Var.v = System.currentTimeMillis();
        float f18 = rw5Var.w;
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
            f18 = Math.max(0.1f, rw5.B.getInterpolation(motionEvent.getPressure()));
            if ((motionEvent.getButtonState() & 32) == 32) {
                z = true;
                if (rw5Var.a.getCurrentBrush() != null) {
                    f18 = (nm.V1(rw5Var.a.getCurrentBrush().i(), 1.0f, trh.a(rw5Var.o / 16.0f, 0.0f, 1.0f)) * (f18 - 1.0f)) + 1.0f;
                }
                float[] fArr3 = rw5Var.u;
                double d6 = fArr3[0];
                double d7 = fArr3[1];
                double d8 = f18;
                hp8 hp8Var = new hp8(d6, d7, d8);
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        if (rw5Var.z) {
                            rw5Var.z = false;
                            return;
                        }
                        rw5Var.l = false;
                        rw5Var.s.c();
                        nm.r(rw5Var.y);
                        i68 painting = rw5Var.a.getPainting();
                        if (painting.d == null || !painting.H || painting.q == 0) {
                            if (!rw5Var.e) {
                                ti9 ti9Var = rw5Var.a.a;
                                if (ti9Var == null || ti9Var.U()) {
                                    hp8Var.d = true;
                                    ca8 ca8Var = new ca8();
                                    Vector vector = new Vector();
                                    ca8Var.b = vector;
                                    vector.add(hp8Var);
                                    rw5Var.b(ca8Var);
                                }
                                rw5Var.n = 0;
                            } else if (rw5Var.n > 0) {
                                rw5Var.c(true, rw5Var.a.getCurrentBrush().i());
                                if (rw5Var.a.getCurrentBrush() instanceof g21) {
                                    final float f19 = rw5Var.k;
                                    final hp8 hp8Var2 = rw5Var.m[rw5Var.n - 1];
                                    hp8 hp8Var3 = rw5Var.h;
                                    double d9 = hp8Var3 == null ? d8 : hp8Var3.c;
                                    final float currentWeight = rw5Var.a.getCurrentWeight() * ((float) d9) * 12.0f;
                                    ValueAnimator valueAnimator = rw5Var.r;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    final float[] fArr4 = new float[1];
                                    final boolean[] zArr = new boolean[1];
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    rw5Var.r = ofFloat;
                                    final double d10 = d9;
                                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: nw5
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                            rw5 rw5Var2 = rw5.this;
                                            rw5Var2.getClass();
                                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            double d11 = f19;
                                            double cos = Math.cos(d11 - 2.5918139392115793d);
                                            double sin = Math.sin(d11 - 2.748893571891069d);
                                            hp8 hp8Var4 = hp8Var2;
                                            double d12 = hp8Var4.a;
                                            double d13 = currentWeight;
                                            double d14 = cos * d13;
                                            float[] fArr5 = fArr4;
                                            double d15 = fArr5[0];
                                            double d16 = (d14 * d15) + d12;
                                            double d17 = hp8Var4.b;
                                            double d18 = sin * d13;
                                            double d19 = (d15 * d18) + d17;
                                            double d20 = d10;
                                            double d21 = floatValue;
                                            rw5Var2.b(new ca8(new hp8[]{new hp8(d16, d19, d20), new hp8((d14 * d21) + d12, (d18 * d21) + d17, d20, 0)}));
                                            double cos2 = Math.cos(d11 + 2.5918139392115793d);
                                            double sin2 = Math.sin(d11 + 2.748893571891069d);
                                            double d22 = hp8Var4.a;
                                            double d23 = cos2 * d13;
                                            double d24 = fArr5[0];
                                            double d25 = sin2 * d13;
                                            rw5Var2.b(new ca8(new hp8[]{new hp8((d23 * d24) + d22, (d24 * d25) + d17, d20), new hp8((d23 * d21) + d22, (d25 * d21) + d17, d20, 0)}));
                                            boolean[] zArr2 = zArr;
                                            if (!zArr2[0] && floatValue > 0.4f) {
                                                zArr2[0] = true;
                                                oy0.y.a();
                                            }
                                            fArr5[0] = floatValue;
                                        }
                                    });
                                    rw5Var.r.addListener(new ti4((Object) rw5Var, (byte) 15));
                                    rw5Var.r.setDuration(240L);
                                    rw5Var.r.setInterpolator(h63.h);
                                    rw5Var.r.start();
                                }
                            }
                            rw5Var.a.getPainting().c(null, rw5Var.a.getCurrentColor(), true, new ow5(rw5Var, objArr3 == true ? 1 : 0));
                        } else {
                            ValueAnimator valueAnimator2 = painting.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            painting.L = ofFloat2;
                            byte b2 = 1;
                            ofFloat2.addUpdateListener(new d68(painting, b2));
                            painting.L.addListener(new h68(painting, b2));
                            painting.L.setInterpolator(h63.h);
                            painting.L.setDuration(350L);
                            painting.L.start();
                            oy0.n.a();
                        }
                        rw5Var.n = 0;
                        rw5Var.o = 0;
                        rw5Var.j = false;
                        rw5Var.b = false;
                        rw5Var.p = 0.0d;
                        rw5Var.q = 0.0d;
                        ti9 ti9Var2 = rw5Var.a.a;
                        if (ti9Var2 != null) {
                            ti9Var2.z0();
                            return;
                        }
                        return;
                    }
                    if (actionMasked2 != 2) {
                        if (actionMasked2 == 3) {
                            if (rw5Var.z) {
                                rw5Var.z = false;
                                return;
                            }
                            rw5Var.l = false;
                            rw5Var.s.c();
                            i68 painting2 = rw5Var.a.getPainting();
                            if (painting2.L != null) {
                                b = 1;
                            } else {
                                b = 1;
                                painting2.f.f(new e68(painting2, objArr2 == true ? 1 : 0, b));
                            }
                            nm.r(rw5Var.y);
                            i68 painting3 = rw5Var.a.getPainting();
                            painting3.f.f(new f68(painting3, b));
                            rw5Var.n = 0;
                            rw5Var.o = 0;
                            rw5Var.j = false;
                            rw5Var.b = false;
                            rw5Var.p = 0.0d;
                            rw5Var.q = 0.0d;
                            n21 n21Var = rw5Var.A;
                            if (n21Var != null) {
                                rw5Var.a.g(n21Var);
                                rw5Var.A = null;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                if (rw5Var.z) {
                    if (!rw5Var.b) {
                        rw5Var.b = true;
                        rw5Var.e = false;
                        rw5Var.c = true;
                        rw5Var.g = hp8Var;
                        rw5Var.d = System.currentTimeMillis();
                        rw5Var.m[0] = hp8Var;
                        rw5Var.n = 1;
                        rw5Var.o = 1;
                        rw5Var.j = false;
                        rw5Var.f = true;
                        rw5Var.l = true;
                        nm.i3(rw5Var.y, ViewConfiguration.getLongPressTimeout());
                        return;
                    }
                    float a3 = hp8Var.a(rw5Var.g);
                    if (a3 >= nm.M(5.0f) / scaleX) {
                        if (rw5Var.l && (a3 > nm.M(6.0f) / scaleX || rw5Var.n > 4)) {
                            rw5Var.l = false;
                            nm.r(rw5Var.y);
                        }
                        if (!rw5Var.e) {
                            ti9 ti9Var3 = rw5Var.a.a;
                            if (ti9Var3 != null) {
                                ti9Var3.N0();
                            }
                            rw5Var.e = true;
                            if (z && (rw5Var.a.getCurrentBrush() instanceof l21)) {
                                rw5Var.A = rw5Var.a.getCurrentBrush();
                                rw5Var.a.g((n21) mq1.n(1, n21.a));
                            }
                        }
                        rw5Var.m[rw5Var.n] = hp8Var;
                        if (rw5Var.a.getPainting() == null || !rw5Var.a.getPainting().G) {
                            if (System.currentTimeMillis() - rw5Var.d > 3000) {
                                rw5Var.s.c();
                                i68 painting4 = rw5Var.a.getPainting();
                                if (painting4.L == null) {
                                    painting4.f.f(new e68(painting4, objArr == true ? 1 : 0, (byte) 1));
                                }
                            } else if ((rw5Var.a.getCurrentBrush() instanceof l21) || (rw5Var.a.getCurrentBrush() instanceof i21)) {
                                ela elaVar = rw5Var.s;
                                boolean z3 = a3 > ((float) nm.M(6.0f)) / scaleX;
                                synchronized (elaVar) {
                                    elaVar.b.add(new cla(d6, d7));
                                    z2 = elaVar.b.size() >= 8;
                                }
                                if (z2) {
                                    js3 js3Var = ela.m;
                                    bla blaVar = elaVar.l;
                                    AtomicBoolean atomicBoolean = elaVar.k;
                                    if (!elaVar.j.get()) {
                                        if (atomicBoolean.get() && !elaVar.d && z3) {
                                            js3Var.cancelRunnable(blaVar);
                                            js3Var.postRunnable(blaVar, 150L);
                                        }
                                        if (!atomicBoolean.get()) {
                                            r5 = 1;
                                            atomicBoolean.set(true);
                                            js3Var.postRunnable(blaVar, 150L);
                                            i = rw5Var.n + r5;
                                            rw5Var.n = i;
                                            rw5Var.o += r5;
                                            if (i == 3) {
                                                hp8[] hp8VarArr = rw5Var.m;
                                                hp8 hp8Var4 = hp8VarArr[2];
                                                double d11 = hp8Var4.b;
                                                hp8 hp8Var5 = hp8VarArr[r5];
                                                float atan2 = (float) Math.atan2(d11 - hp8Var5.b, hp8Var4.a - hp8Var5.a);
                                                if (rw5Var.j) {
                                                    float a4 = trh.a(a3 / (nm.M(16.0f) / scaleX), 0.0f, 1.0f);
                                                    if (a4 > 0.4f) {
                                                        double d12 = 1.0f - a4;
                                                        double d13 = rw5Var.k;
                                                        double d14 = a4;
                                                        double d15 = atan2;
                                                        rw5Var.k = (float) Math.atan2((Math.sin(d15) * d14) + (Math.sin(d13) * d12), vs8.d(d15, d14, Math.cos(d13) * d12));
                                                    }
                                                } else {
                                                    rw5Var.k = atan2;
                                                    rw5Var.j = r5;
                                                }
                                                rw5Var.c(false, rw5Var.a.getCurrentBrush().i());
                                            }
                                            rw5Var.g = hp8Var;
                                            if (a3 > nm.M(8.0f) / scaleX) {
                                                rw5Var.h = hp8Var;
                                            }
                                            rw5Var.w = trh.a((currentTimeMillis / 75.0f) + rw5Var.w, 0.6f, 1.0f);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        r5 = 1;
                        i = rw5Var.n + r5;
                        rw5Var.n = i;
                        rw5Var.o += r5;
                        if (i == 3) {
                        }
                        rw5Var.g = hp8Var;
                        if (a3 > nm.M(8.0f) / scaleX) {
                        }
                        rw5Var.w = trh.a((currentTimeMillis / 75.0f) + rw5Var.w, 0.6f, 1.0f);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z = false;
        if (rw5Var.a.getCurrentBrush() != null) {
        }
        float[] fArr32 = rw5Var.u;
        double d62 = fArr32[0];
        double d72 = fArr32[1];
        double d82 = f18;
        hp8 hp8Var6 = new hp8(d62, d72, d82);
        if (actionMasked2 != 0) {
        }
        if (rw5Var.z) {
        }
    }

    public final void f(Runnable runnable) {
        si9 si9Var = this.d;
        if (si9Var == null) {
            return;
        }
        si9Var.postRunnable(new e89(this, runnable, (byte) 12));
    }

    public n21 getCurrentBrush() {
        return this.y;
    }

    public int getCurrentColor() {
        return this.x;
    }

    public float getCurrentWeight() {
        return this.w;
    }

    public i68 getPainting() {
        return this.c;
    }

    public d4f getUndoStore() {
        return this.b;
    }

    public final void h() {
        this.H = true;
        if (this.d != null) {
            f(new oi9(this, (byte) 1));
        }
        setVisibility(8);
    }

    public final void i() {
        if (this.d == null) {
            return;
        }
        Matrix matrix = new Matrix();
        i68 i68Var = this.c;
        float width = i68Var != null ? getWidth() / i68Var.g.a : 1.0f;
        float f = width > 0.0f ? width : 1.0f;
        uua uuaVar = getPainting().g;
        matrix.preTranslate(getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.preScale(f, -f);
        matrix.preTranslate((-uuaVar.a) / 2.0f, (-uuaVar.b) / 2.0f);
        if (this.y instanceof m21) {
            jla jlaVar = this.f;
            jlaVar.getClass();
            Matrix matrix2 = new Matrix();
            jlaVar.o = matrix2;
            matrix.invert(matrix2);
        } else {
            rw5 rw5Var = this.e;
            rw5Var.getClass();
            Matrix matrix3 = new Matrix();
            rw5Var.t = matrix3;
            matrix.invert(matrix3);
        }
        si9 si9Var = this.d;
        i68Var.y = fmh.c(fmh.b(si9Var.n, si9Var.r), fmh.a(matrix));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBrush(n21 n21Var) {
        boolean z = this.y instanceof m21;
        jla jlaVar = this.f;
        if (z) {
            jlaVar.e();
        }
        this.y = n21Var;
        i();
        this.c.q(this.y);
        n21 n21Var2 = this.y;
        if (n21Var2 instanceof m21) {
            int n = ((m21) n21Var2).n();
            ArrayList arrayList = jlaVar.n;
            ArrayList arrayList2 = jlaVar.m;
            ui9 ui9Var = jlaVar.a;
            if (ui9Var == null || ui9Var.getPainting() == null) {
                return;
            }
            arrayList2.clear();
            arrayList.clear();
            jlaVar.h = new ala(m21.o(n));
            uua uuaVar = ui9Var.getPainting().g;
            ala alaVar = jlaVar.h;
            float f = uuaVar.a;
            alaVar.b = f / 2.0f;
            float f2 = uuaVar.b;
            alaVar.c = f2 / 2.0f;
            float min = Math.min(f, f2) / 5.0f;
            alaVar.e = min;
            alaVar.d = min;
            jlaVar.h.f = ui9Var.getCurrentWeight();
            jlaVar.h.g = nm.M(32.0f);
            jlaVar.h.l = nf8.e(b6f.w0).k;
            byte b = 4;
            byte b2 = 1;
            byte b3 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            if (jlaVar.h.a.n() == 4) {
                ala alaVar2 = jlaVar.h;
                float f3 = uuaVar.a / 2.0f;
                alaVar2.d = f3;
                alaVar2.b = f3;
                alaVar2.i = f3 + 1.0f;
                float f4 = uuaVar.b;
                float f5 = f4 / 3.0f;
                float f6 = 1.0f * f5;
                alaVar2.c = f6;
                float f7 = f4 / 2.0f;
                alaVar2.j = f7;
                alaVar2.e = f5 * 2.0f;
                alaVar2.k = Math.abs(f6 - f7);
                fla flaVar = new fla(jlaVar, b3);
                arrayList2.add(flaVar);
                gla glaVar = new gla(jlaVar, flaVar, objArr3 == true ? 1 : 0);
                arrayList2.add(glaVar);
                arrayList.add(glaVar);
                gla glaVar2 = new gla(jlaVar, flaVar, b2);
                arrayList2.add(glaVar2);
                arrayList.add(glaVar2);
            }
            if (jlaVar.h.a.n() == 0) {
                arrayList2.add(new fla(jlaVar, b2));
            }
            byte b4 = 2;
            if (jlaVar.h.a.n() == 2) {
                arrayList2.add(new fla(jlaVar, b4));
            }
            byte b5 = 3;
            if (jlaVar.h.a.n() == 1 || jlaVar.h.a.n() == 3) {
                arrayList2.add(new hla(jlaVar, jlaVar.h, false, false));
                arrayList2.add(new hla(jlaVar, jlaVar.h, true, false));
                arrayList2.add(new hla(jlaVar, jlaVar.h, false, true));
                arrayList2.add(new hla(jlaVar, jlaVar.h, true, true));
                arrayList2.add(new fla(jlaVar, b5, objArr == true ? 1 : 0));
            }
            if (jlaVar.h.a.n() == 3) {
                ala alaVar3 = jlaVar.h;
                alaVar3.i = (alaVar3.d * 0.8f) + alaVar3.b;
                alaVar3.j = (alaVar3.e * 1.2f) + alaVar3.c + alaVar3.f;
                fla flaVar2 = new fla(jlaVar, b);
                arrayList2.add(flaVar2);
                flaVar2.b = false;
                arrayList.add(flaVar2);
            }
            jlaVar.l = new fla(jlaVar, (byte) 5, objArr2 == true ? 1 : 0);
            if (jlaVar.h.a.n() != 4) {
                jlaVar.l.c = false;
            }
            fla flaVar3 = jlaVar.l;
            flaVar3.b = false;
            arrayList.add(flaVar3);
            arrayList2.add(jlaVar.l);
            ui9Var.getPainting().k(jlaVar.h);
        }
    }

    public void setBrushSize(float f) {
        float f2 = this.c.g.a;
        this.w = h50.y(f2, 0.043945312f, f, 0.00390625f * f2);
        if (this.y instanceof m21) {
            jla jlaVar = this.f;
            ui9 ui9Var = jlaVar.a;
            ala alaVar = jlaVar.h;
            if (alaVar == null || alaVar.f == ui9Var.getCurrentWeight()) {
                return;
            }
            jlaVar.h.f = ui9Var.getCurrentWeight();
            ui9Var.getPainting().k(jlaVar.h);
        }
    }

    public void setColor(int i) {
        this.x = i;
        if (this.y instanceof m21) {
            jla jlaVar = this.f;
            if (jlaVar.h != null) {
                jlaVar.a.getPainting().k(jlaVar.h);
            }
        }
    }

    public void setDelegate(ti9 ti9Var) {
        this.a = ti9Var;
    }

    public void setUndoStore(d4f d4fVar) {
        this.b = d4fVar;
    }

    public void g(n21 n21Var) {
    }

    public void setQueue(js3 js3Var) {
    }
}
