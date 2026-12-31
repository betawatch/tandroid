// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pf9 {
    public int A;
    public int B;
    public int C;
    public final View D;
    public final tm E;
    public final tm F;
    public final tm G;
    public final tm H;
    public final tm I;
    public final un J;
    public final un K;
    public final un L;
    public final un M;
    public final un N;
    public int O;
    public int P;
    public long Q;
    public boolean R;
    public byte S;
    public wue T;
    public int U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public long Z;
    public of9[] a0;
    public float b0;
    public boolean c0;
    public ge6 h;
    public boolean i;
    public boolean j;
    public Bitmap k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public boolean s;
    public cn t;
    public cn u;
    public long v;
    public long w;
    public int x;
    public int y;
    public int z;
    public final RectF a = new RectF();
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(3);
    public final Matrix d = new Matrix();
    public final float[] e = new float[8];
    private final Path f = new Path();
    public final Paint g = new Paint();
    public int q = 0;
    public float r = 1.0f;

    public pf9(View view) {
        this.D = view;
        if (view != null) {
            view.addOnAttachStateChangeListener(new ie(this, (byte) 14));
        }
        t43 t43Var = t43.h;
        this.E = new tm(view, 400L, t43Var, 0);
        this.F = new tm(view, 400L, t43Var, 0);
        this.G = new tm(view, 400L, t43Var, 0);
        this.H = new tm(view, 400L, t43Var, 0);
        this.I = new tm(view, 400L, t43Var, 0);
        this.J = new un(view, 0L, 400L, t43Var);
        this.K = new un(view, 0L, 400L, t43Var);
        this.L = new un(view, 0L, 440L, t43Var);
        this.M = new un(view, 0L, 320L, t43Var);
        this.N = new un(view, 0L, 320L, t43Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(z77 z77Var, s8d s8dVar, iqb iqbVar, wue wueVar, int i) {
        tm tmVar;
        fac facVar;
        ihc ihcVar;
        jfc jfcVar;
        z77 z77Var2;
        fac facVar2;
        int F;
        jfc jfcVar2;
        bnc bncVar;
        int f;
        dnc dncVar;
        fac facVar3;
        dnc dncVar2;
        jfc jfcVar3;
        int u0;
        fac facVar4;
        int i2;
        gnc gncVar;
        s8d s8dVar2 = s8dVar;
        this.R = false;
        boolean a = wueVar != null ? wueVar.a() : ave.I.o();
        if (z77Var != null && !z77Var.c4() && i != 2 && (gncVar = z77Var.g1) != null) {
            return l(z77Var, gncVar, wueVar);
        }
        this.V = false;
        this.v = 0L;
        this.w = 0L;
        this.s = z77Var != null && z77Var.E4();
        tm tmVar2 = this.I;
        if (z77Var == null) {
            this.R = true;
            this.S = i;
            this.T = wueVar;
            this.U = bwe.b;
            this.j = false;
            this.i = false;
            int u02 = ave.u0(ave.Fd, wueVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.x = ave.q1(a ? 0.12f : 0.1f, u02);
            this.C = h();
            int u03 = ave.u0(ave.Hd, wueVar);
            this.y = u03;
            return tmVar2.a(u03, false);
        }
        int i3 = z77Var.K1;
        gnc gncVar2 = null;
        gncVar2 = null;
        gncVar2 = null;
        gncVar2 = null;
        gncVar2 = null;
        gncVar2 = null;
        gncVar2 = null;
        gncVar2 = null;
        if (i != 4 || (facVar4 = z77Var.k) == null || z77.s1(facVar4) == null || !(z77.s1(z77Var.k) instanceof nfc)) {
            tmVar = tmVar2;
            if (i != 0 && (z77Var.e1 >= 0 || (z77Var.k != null && (((z77Var.D3() || nth.B(z77.E0(z77Var.k))) && s8dVar2 != null) || ((z77Var.B3() && iqbVar != null) || (((facVar3 = z77Var.k) != null && (jfcVar3 = facVar3.fwd_from) != null && jfcVar3.from_id != null) || (z77Var.E4() && (dncVar2 = z77Var.Z0) != null && dncVar2.color != -1))))))) {
                int i4 = z77Var.e1;
                if (i4 < 0) {
                    if (!z77Var.E4() || (dncVar = z77Var.Z0) == null || (f = dncVar.color) == -1) {
                        fac facVar5 = z77Var.k;
                        if (facVar5 != null && (jfcVar2 = facVar5.fwd_from) != null && (bncVar = jfcVar2.from_id) != null) {
                            long n = nth.n(bncVar);
                            if (n < 0) {
                                iqb O0 = gg7.w1(i3).O0(Long.valueOf(-n));
                                if (!z77Var.c4() && i != 2 && O0 != null) {
                                    dnc dncVar3 = O0.color;
                                    if (dncVar3 instanceof gnc) {
                                        return l(z77Var, (gnc) dncVar3, wueVar);
                                    }
                                }
                                f = O0 != null ? gd2.F(O0) : 5;
                                if (i == 3) {
                                    this.v = gd2.G(O0);
                                }
                            } else {
                                s8d b2 = gg7.w1(i3).b2(Long.valueOf(n));
                                if (!z77Var.c4() && i != 2 && b2 != null) {
                                    dnc dncVar4 = b2.color;
                                    if (dncVar4 instanceof gnc) {
                                        return l(z77Var, (gnc) dncVar4, wueVar);
                                    }
                                }
                                f = b2 != null ? iif.f(b2) : 5;
                                if (i == 3) {
                                    this.v = iif.g(b2);
                                }
                            }
                        } else if (nth.B(z77.E0(facVar5)) && s8dVar2 != null) {
                            s8d f2 = z77Var.c4() ? zhf.h(i3).f() : s8dVar2;
                            if (f2 != null) {
                                s8dVar2 = f2;
                            }
                            if (!z77Var.c4() && i != 2) {
                                dnc dncVar5 = s8dVar2.color;
                                if (dncVar5 instanceof gnc) {
                                    return l(z77Var, (gnc) dncVar5, wueVar);
                                }
                            }
                            i4 = iif.f(s8dVar2);
                            if (i == 3) {
                                this.v = iif.g(s8dVar2);
                            }
                        } else if (z77Var.D3() && s8dVar2 != null) {
                            if (!z77Var.c4() && i != 2) {
                                dnc dncVar6 = s8dVar2.color;
                                if (dncVar6 instanceof gnc) {
                                    return l(z77Var, (gnc) dncVar6, wueVar);
                                }
                            }
                            i4 = iif.f(s8dVar2);
                            if (i == 3) {
                                this.v = iif.g(s8dVar2);
                            }
                        } else if (!z77Var.B3() || iqbVar == null) {
                            i4 = 0;
                        } else {
                            if (!z77Var.c4() && i != 2) {
                                dnc dncVar7 = iqbVar.color;
                                if (dncVar7 instanceof gnc) {
                                    return l(z77Var, (gnc) dncVar7, wueVar);
                                }
                            }
                            if (iqbVar.signature_profiles) {
                                long d1 = z77Var.d1();
                                if (d1 >= 0) {
                                    s8d b22 = gg7.w1(i3).b2(Long.valueOf(d1));
                                    F = iif.f(b22);
                                    if (i == 3) {
                                        this.v = iif.g(b22);
                                    }
                                } else {
                                    iqb O02 = gg7.w1(i3).O0(Long.valueOf(-d1));
                                    F = gd2.F(O02);
                                    if (i == 3) {
                                        this.v = gd2.G(O02);
                                    }
                                }
                                i4 = F;
                            } else {
                                i4 = gd2.F(iqbVar);
                                if (i == 3) {
                                    this.v = gd2.G(iqbVar);
                                }
                            }
                        }
                    } else if (i == 3) {
                        this.v = dncVar.background_emoji_id;
                    }
                    i4 = f;
                }
                m(z77Var, i4, wueVar);
                this.x = ave.q1(0.1f, this.z);
                this.y = this.z;
            } else if (i != 0 || (z77Var.e1 < 0 && ((facVar = z77Var.k) == null || z77Var.C == null || (ihcVar = facVar.reply_to) == null || (!((jfcVar = ihcVar.reply_from) == null || TextUtils.isEmpty(jfcVar.from_name)) || (facVar2 = (z77Var2 = z77Var.C).k) == null || facVar2.from_id == null || !(z77Var2.D3() || nth.B(z77.E0(z77Var.k)) || z77Var.C.B3()))))) {
                this.i = false;
                this.j = false;
                int u04 = ave.u0(ave.Fd, wueVar);
                this.B = u04;
                this.A = u04;
                this.z = u04;
                this.x = ave.q1(0.1f, u04);
                this.y = ave.u0(ave.Hd, wueVar);
            } else {
                int i5 = z77Var.e1;
                if (i5 < 0) {
                    boolean B = nth.B(z77.E0(z77Var.C.k));
                    z77 z77Var3 = z77Var.C;
                    if (B) {
                        if (z77Var3.c4()) {
                            s8dVar2 = zhf.h(z77Var.C.K1).f();
                        }
                        if (s8dVar2 != null) {
                            i5 = iif.f(s8dVar2);
                            this.v = iif.g(s8dVar2);
                        }
                        i5 = 0;
                    } else if (z77Var3.D3()) {
                        s8d b23 = gg7.w1(i3).b2(Long.valueOf(z77Var.C.k.from_id.user_id));
                        if (!z77Var.c4() && i != 2 && b23 != null) {
                            dnc dncVar8 = b23.color;
                            if (dncVar8 instanceof gnc) {
                                return l(z77Var, (gnc) dncVar8, wueVar);
                            }
                        }
                        if (b23 != null) {
                            dnc dncVar9 = b23.color;
                            if (dncVar9 instanceof gnc) {
                                gncVar2 = (gnc) dncVar9;
                            }
                        }
                        if (b23 != null) {
                            i5 = iif.f(b23);
                            this.v = iif.g(b23);
                        }
                        i5 = 0;
                    } else {
                        if (z77Var.C.B3()) {
                            iqb O03 = gg7.w1(i3).O0(Long.valueOf(z77Var.C.k.from_id.channel_id));
                            if (!z77Var.c4() && i != 2 && O03 != null) {
                                dnc dncVar10 = O03.color;
                                if (dncVar10 instanceof gnc) {
                                    return l(z77Var, (gnc) dncVar10, wueVar);
                                }
                            }
                            if (O03 != null) {
                                dnc dncVar11 = O03.color;
                                if (dncVar11 instanceof gnc) {
                                    gncVar2 = (gnc) dncVar11;
                                }
                            }
                            if (O03 != null) {
                                i5 = gd2.F(O03);
                                this.v = gd2.G(O03);
                            }
                        }
                        i5 = 0;
                    }
                }
                gnc gncVar3 = gncVar2;
                m(z77Var.C, i5, wueVar);
                if (gncVar3 != null) {
                    ArrayList<Integer> arrayList = (!a || (gncVar3.flags & 2) == 0) ? gncVar3.colors : gncVar3.dark_colors;
                    this.i = arrayList != null && arrayList.size() >= 2;
                    this.j = arrayList != null && arrayList.size() >= 3;
                    this.v = gncVar3.background_emoji_id;
                    this.w = gncVar3.gift_emoji_id;
                }
                this.x = ave.q1(0.1f, this.z);
                this.y = this.z;
            }
        } else {
            long j = z77.s1(z77Var.k).user_id;
            s8d b24 = j != 0 ? gg7.w1(i3).b2(Long.valueOf(j)) : null;
            if (!z77Var.c4() && i != 2 && b24 != null) {
                dnc dncVar12 = b24.color;
                if (dncVar12 instanceof gnc) {
                    return l(z77Var, (gnc) dncVar12, wueVar);
                }
            }
            if (b24 != null) {
                i2 = iif.f(b24);
                tmVar = tmVar2;
                this.v = iif.g(b24);
            } else {
                tmVar = tmVar2;
                i2 = 0;
            }
            m(z77Var, i2, wueVar);
            this.x = ave.q1(0.1f, this.z);
            this.y = this.z;
        }
        if (z77Var.f6()) {
            this.i = false;
            this.j = false;
            this.B = -1;
            this.A = -1;
            this.z = -1;
            this.x = 0;
            this.y = ave.u0(ave.Id, wueVar);
        } else if (z77Var.c4() || i == 2) {
            if (i != 2 || z77Var.c4()) {
                int i6 = ave.Lb;
                Integer x0 = ave.x0(i6, wueVar);
                if (x0 != null) {
                    u0 = x0.intValue();
                } else {
                    if (this.i || this.j) {
                        i6 = ave.Mb;
                    }
                    u0 = ave.u0(i6, wueVar);
                }
                this.B = u0;
                this.A = u0;
                this.z = u0;
            } else {
                u0 = ave.u0(ave.Yk, wueVar);
                this.B = u0;
                this.A = u0;
                this.z = u0;
            }
            if (this.j) {
                this.V = true;
                this.z = ave.q1(0.2f, u0);
                this.A = ave.q1(0.5f, this.A);
            } else if (this.i) {
                this.V = true;
                this.z = ave.q1(0.35f, u0);
            }
            this.x = ave.q1(a ? 0.12f : 0.1f, this.B);
            int i7 = ave.Nb;
            this.y = ave.u0(i7, wueVar);
            if (oia.B0 && z77Var.c4()) {
                this.x = en2.l(ave.u0(ave.Ia, wueVar), ave.y0(wueVar));
                this.y = ave.x0(i7, wueVar).intValue();
            }
        }
        if (i == 0 || i == 3 || i == 4) {
            long j2 = z77Var.f1;
            if (j2 != -1) {
                this.v = j2;
            }
        }
        long j3 = this.v;
        View view = this.D;
        if (j3 != 0 && this.t == null && view != null) {
            this.t = new cn(pm.M(20.0f), 13, view, false);
            if (!(view instanceof hc2) ? view.isAttachedToWindow() : ((hc2) view).R0) {
                this.t.a();
            }
        }
        cn cnVar = this.t;
        if (cnVar != null && cnVar.j(this.v, true)) {
            this.c0 = false;
        }
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new cn(pm.M(20.0f), 13, view, false);
            if (!(view instanceof hc2) ? view.isAttachedToWindow() : ((hc2) view).R0) {
                this.u.a();
            }
        }
        cn cnVar2 = this.u;
        if (cnVar2 != null) {
            cnVar2.j(this.w, true);
        }
        this.C = h();
        return tmVar.a(this.y, false);
    }

    public final void b() {
        pf9 pf9Var;
        if (!this.R || this.U == bwe.b) {
            return;
        }
        try {
            pf9Var = this;
        } catch (Exception e) {
            e = e;
            pf9Var = this;
        }
        try {
            pf9Var.a(null, null, null, this.T, this.S);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            pf9Var.R = false;
            qe4.g(exc, true);
        }
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        d(canvas, rectF, f, f2, f3, f4, false, false);
    }

    public final void d(Canvas canvas, RectF rectF, float f, float f2, float f3, float f4, boolean z, boolean z2) {
        float max = Math.max(pm.M((int) Math.floor(oia.U0 / 3.0f)), pm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = pm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = pm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(pm.M((int) Math.floor(oia.U0 / 3.0f)), pm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        e(canvas, rectF, f4, z, z2);
    }

    public final void e(Canvas canvas, RectF rectF, float f, boolean z, boolean z2) {
        boolean z3;
        vm vmVar;
        float e;
        int i;
        cn cnVar;
        b();
        if (!z2) {
            int q1 = ave.q1(f, this.E.a(this.x, false));
            Paint paint = this.g;
            paint.setColor(q1);
            float[] fArr = this.e;
            if (q7i.a(fArr)) {
                float f2 = fArr[0];
                canvas.drawRoundRect(rectF, f2, f2, paint);
            } else {
                this.f.rewind();
                this.f.addRoundRect(rectF, fArr, Path.Direction.CW);
                canvas.drawPath(this.f, paint);
            }
        }
        cn cnVar2 = this.t;
        if (cnVar2 != null) {
            if (!this.c0) {
                Drawable drawable = cnVar2.f[0];
                if ((drawable instanceof en) && (vmVar = ((en) drawable).k) != null && vmVar.B()) {
                    this.c0 = true;
                } else {
                    z3 = false;
                    e = this.L.e(z3);
                    if (e > 0.0f || this.r <= 0.0f) {
                    }
                    if (this.a0 == null) {
                        i = 0;
                        this.a0 = new of9[]{new of9(4.0f, -6.33f, 1.0f, 1.0f), new of9(30.0f, 3.0f, 0.78f, 0.9f), new of9(46.0f, -17.0f, 0.6f, 0.6f), new of9(69.66f, -0.666f, 0.87f, 0.7f), new of9(98.0f, -12.6f, 1.03f, 0.3f), new of9(51.0f, 24.0f, 1.0f, 0.5f), new of9(6.33f, 20.0f, 0.77f, 0.7f), new of9(-19.0f, 12.0f, 0.8f, 0.6f, 0), new of9(-22.0f, 36.0f, 0.7f, 0.5f, 0)};
                    } else {
                        i = 0;
                    }
                    canvas.save();
                    canvas.clipRect(rectF);
                    canvas.translate(0.0f, this.b0);
                    float max = Math.max(rectF.right - pm.M(15.0f), rectF.centerX());
                    if (z) {
                        max -= pm.M(12.0f);
                    }
                    float min = Math.min(rectF.centerY(), rectF.top + pm.M(21.0f));
                    cn cnVar3 = this.u;
                    if (cnVar3 != null) {
                        cnVar3.w = (int) (f * 255.0f);
                    }
                    this.t.k(Integer.valueOf(this.C));
                    int i2 = i;
                    while (true) {
                        of9[] of9VarArr = this.a0;
                        if (i2 >= of9VarArr.length) {
                            canvas.restore();
                            return;
                        }
                        if (i2 != 0 || (cnVar = this.u) == null || this.w == 0) {
                            cnVar = this.t;
                        }
                        of9 of9Var = of9VarArr[i2];
                        if (!of9Var.e || z) {
                            cnVar.w = (int) ((cnVar == this.u ? 1.0f : 0.3f) * 255.0f * of9Var.d * this.r);
                            float M = max - pm.M(of9Var.a);
                            float M2 = pm.M(of9Var.b) + min;
                            float M3 = pm.M(10.0f) * of9Var.c * e;
                            cnVar.setBounds((int) (M - M3), (int) (M2 - M3), (int) (M + M3), (int) (M2 + M3));
                            cnVar.draw(canvas);
                        }
                        i2++;
                    }
                }
            }
            z3 = true;
            e = this.L.e(z3);
            if (e > 0.0f) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0182, code lost:
    
        if ((((r10 ^ r18) >> 31) | 1) > 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x01a5, code lost:
    
        r19 = r19 + r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x01a2, code lost:
    
        r10 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0244, code lost:
    
        if (r26.k.getHeight() == r10) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01a0, code lost:
    
        if ((((r10 ^ r18) >> 31) | 1) > 0) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Canvas canvas, RectF rectF, float f) {
        float f2;
        float height;
        int M;
        int i;
        int i2;
        float f3;
        b();
        int floor = (int) Math.floor(oia.U0 / (this.s ? 2.0f : 3.0f));
        float max = rectF.left + Math.max(pm.M(3.0f), pm.M(floor << 1));
        int a = this.F.a(this.z, false);
        int q1 = ave.q1(f, a);
        Paint paint = this.b;
        paint.setColor(q1);
        float e = this.M.e(this.W);
        float e2 = this.J.e(this.i);
        float e3 = this.K.e(this.j);
        RectF rectF2 = this.a;
        if (e > 0.0f && !this.i) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * 0.3f));
            rectF2.set(rectF.left, rectF.top, max, rectF.bottom);
            canvas.save();
            float f4 = rectF2.left;
            canvas.clipRect(f4, rectF2.top, pm.M(3.0f) + f4, rectF2.bottom);
            float f5 = floor;
            canvas.drawRoundRect(rectF2, pm.M(f5), pm.M(f5), paint);
            paint.setAlpha(alpha);
            i();
            float pow = ((float) Math.pow((this.X / 240.0f) / 4.0f, 0.8500000238418579d)) * 4.0f;
            rectF2.set(rectF.left, (pm.V1(0.0f, 1.0f - t43.i.getInterpolation(o3i.a(((Math.max(pow, 0.5f) + 1.5f) % 3.5f) * 0.5f, 0.0f, 1.0f)), e) * rectF.height()) + rectF.top, rectF.left + pm.M(6.0f), (pm.V1(1.0f, 1.0f - t43.g.getInterpolation(o3i.a((((pow + 1.5f) % 3.5f) - 1.5f) * 0.5f, 0.0f, 1.0f)), e) * rectF.height()) + rectF.top);
            canvas.drawRoundRect(rectF2, pm.M(4.0f), pm.M(4.0f), paint);
            canvas.restore();
            View view = this.D;
            if (view != null) {
                view.invalidate();
                return;
            }
            return;
        }
        if (e2 <= 0.0f) {
            rectF2.set(rectF.left, rectF.top, max, rectF.bottom);
            canvas.save();
            float f6 = rectF2.left;
            canvas.clipRect(f6, rectF2.top, pm.M(3.0f) + f6, rectF2.bottom);
            float f7 = floor;
            canvas.drawRoundRect(rectF2, pm.M(f7), pm.M(f7), paint);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.translate(rectF.left, rectF.top);
        i();
        if (this.j) {
            height = rectF.height();
            f2 = 12.66f;
            int height2 = (int) rectF.height();
            M = pm.M(18.99f);
            i = height2 % M;
            if (i != 0) {
            }
            i2 = 0;
        } else {
            f2 = 12.66f;
            height = rectF.height();
            int height3 = (int) rectF.height();
            M = pm.M(12.66f);
            i = height3 % M;
            if (i != 0) {
            }
            i2 = 0;
        }
        float f8 = ((((this.N.f(false, this.q * 425) + this.Y) + (this.V ? 100 : 0)) / 1000.0f) * pm.M(30.0f)) % (height - i2);
        int a2 = this.G.a(this.A, false);
        int a3 = this.H.a(this.B, false);
        int q12 = ave.q1(f, a);
        int l = en2.l(ave.q1(e2 * f, a2), q12);
        int l2 = this.j ? en2.l(ave.q1(f * e3, a3), q12) : 0;
        int round = Math.round(pm.O(6.33f));
        int max2 = Math.max(1, pm.M(3.0f));
        int M2 = this.j ? pm.M(18.99f) : pm.M(f2);
        Bitmap bitmap = this.k;
        Paint paint2 = this.c;
        if (bitmap != null && this.l == q12 && this.m == l && this.n == l2) {
            f3 = max;
            if (this.p == this.j) {
                if (this.o == round) {
                    if (bitmap.getWidth() == max2) {
                    }
                }
            }
        } else {
            f3 = max;
        }
        this.l = q12;
        this.m = l;
        this.n = l2;
        this.p = this.j;
        this.o = round;
        Bitmap bitmap2 = this.k;
        if (bitmap2 == null || bitmap2.getWidth() != max2 || this.k.getHeight() != M2) {
            Bitmap bitmap3 = this.k;
            if (bitmap3 != null) {
                bitmap3.recycle();
            }
            this.k = Bitmap.createBitmap(max2, M2, Bitmap.Config.ARGB_8888);
            paint2.setShader(new BitmapShader(this.k, Shader.TileMode.CLAMP, Shader.TileMode.REPEAT));
        }
        Utilities.drawReplyLinePattern(this.k, q12, l, l2, round, this.j);
        Matrix matrix = this.d;
        matrix.setTranslate(0.0f, -f8);
        paint2.getShader().setLocalMatrix(matrix);
        paint2.setAlpha(ws7.d4);
        rectF2.set(0.0f, 0.0f, f3 - rectF.left, rectF.bottom - rectF.top);
        float f9 = rectF2.left;
        canvas.clipRect(f9, rectF2.top, pm.M(3.0f) + f9, rectF2.bottom);
        float f10 = floor;
        canvas.drawRoundRect(rectF2, pm.M(f10), pm.M(f10), paint2);
        canvas.restore();
    }

    public final void g(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF) {
        ge6 ge6Var;
        float max = Math.max(pm.M((int) Math.floor(oia.U0 / 3.0f)), pm.M(f));
        float[] fArr = this.e;
        fArr[1] = max;
        fArr[0] = max;
        float M = pm.M(f2);
        fArr[3] = M;
        fArr[2] = M;
        float M2 = pm.M(f3);
        fArr[5] = M2;
        fArr[4] = M2;
        float max2 = Math.max(pm.M((int) Math.floor(oia.U0 / 3.0f)), pm.M(f3));
        fArr[7] = max2;
        fArr[6] = max2;
        if (!this.W && ((ge6Var = this.h) == null || !ge6Var.d())) {
            ge6 ge6Var2 = this.h;
            if (ge6Var2 != null) {
                ge6Var2.b = -1L;
                return;
            }
            return;
        }
        ge6 ge6Var3 = this.h;
        if (ge6Var3 == null) {
            ge6Var3 = new ge6();
            this.h = ge6Var3;
            ge6Var3.D = true;
            ge6Var3.t = 3.5f;
            ge6Var3.u = 0.5f;
        }
        ge6Var3.g(ave.q1(0.1f, this.z), ave.q1(0.3f, this.z), ave.q1(0.3f, this.z), ave.q1(1.25f, this.z));
        this.h.e(rectF);
        this.h.i(fArr);
        this.h.x.setStrokeWidth(pm.M(1.0f));
        this.h.setAlpha((int) (f4 * 255.0f));
        this.h.draw(canvas);
        View view = this.D;
        if (view != null) {
            view.invalidate();
        }
    }

    public final int h() {
        return this.V ? this.A : this.z;
    }

    public final void i() {
        long currentTimeMillis = System.currentTimeMillis();
        float e = this.M.e(this.W);
        this.X = (Math.min(30L, currentTimeMillis - this.Z) * e) + this.X;
        this.Y = (Math.min(30L, currentTimeMillis - this.Z) * e) + this.Y;
        this.Z = currentTimeMillis;
    }

    public final void j(float f) {
        this.b0 = f;
    }

    public final void k() {
        this.F.a(this.z, true);
        this.G.a(this.A, true);
        this.J.g(this.i, true);
        this.I.a(this.y, true);
        this.E.a(this.x, true);
        cn cnVar = this.t;
        if (cnVar != null) {
            cnVar.d.f(true, 1.0f);
        }
    }

    public final int l(z77 z77Var, gnc gncVar, wue wueVar) {
        boolean a = wueVar != null ? wueVar.a() : ave.I.o();
        int i = (!a || (gncVar.flags & 1) == 0) ? gncVar.accent_color : gncVar.dark_accent_color;
        ArrayList<Integer> arrayList = (!a || (gncVar.flags & 2) == 0) ? gncVar.colors : gncVar.dark_colors;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        if (this.Q != gncVar.collectible_id) {
            int j1 = z77Var != null ? z77Var.j1() : 0;
            if (j1 == this.O) {
                this.q++;
            }
            this.P = 0;
            this.Q = gncVar.collectible_id;
            this.O = j1;
        }
        this.V = false;
        this.z = gncVar.colors.get(0).intValue() | (-16777216);
        boolean z = arrayList.size() >= 2;
        this.i = z;
        if (z) {
            this.A = gncVar.colors.get(1).intValue() | (-16777216);
        }
        boolean z2 = arrayList.size() >= 3;
        this.j = z2;
        if (z2) {
            this.B = gncVar.colors.get(2).intValue() | (-16777216);
        }
        int i2 = i | (-16777216);
        this.y = i2;
        this.x = ave.q1(0.1f, i2);
        long j = gncVar.background_emoji_id;
        this.v = j;
        this.w = gncVar.gift_emoji_id;
        View view = this.D;
        if (j != 0 && this.t == null && view != null) {
            this.t = new cn(pm.M(20.0f), 13, view, false);
            if (!(view instanceof hc2) ? view.isAttachedToWindow() : ((hc2) view).R0) {
                this.t.a();
            }
        }
        cn cnVar = this.t;
        if (cnVar != null && cnVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = this.y;
        if (this.w != 0 && this.u == null && view != null) {
            this.u = new cn(pm.M(20.0f), 13, view, false);
            if (!(view instanceof hc2) ? view.isAttachedToWindow() : ((hc2) view).R0) {
                this.u.a();
            }
        }
        cn cnVar2 = this.u;
        if (cnVar2 != null) {
            cnVar2.j(this.w, true);
        }
        return this.I.a(this.y, false);
    }

    public final void m(z77 z77Var, int i, wue wueVar) {
        if (wueVar != null) {
            wueVar.a();
        } else {
            ave.i1();
        }
        if (this.P != i) {
            int j1 = z77Var != null ? z77Var.j1() : 0;
            if (j1 == this.O) {
                this.q++;
            }
            this.Q = 0L;
            this.P = i;
            this.O = j1;
        }
        if (i < 7) {
            int u0 = ave.u0(ave.l8[i], wueVar);
            this.B = u0;
            this.A = u0;
            this.z = u0;
            this.j = false;
            this.i = false;
            return;
        }
        a01 a01Var = gg7.w1(z77Var != null ? z77Var.K1 : zhf.w0).K3;
        wf7 g = a01Var != null ? a01Var.g(i) : null;
        if (g == null) {
            int u02 = ave.u0((z77Var == null || !z77Var.c4()) ? ave.Fd : ave.Lb, wueVar);
            this.B = u02;
            this.A = u02;
            this.z = u02;
            this.j = false;
            this.i = false;
            return;
        }
        this.z = g.e(0, wueVar);
        this.A = g.e(1, wueVar);
        int e = g.e(2, wueVar);
        this.B = e;
        int i2 = this.A;
        int i3 = this.z;
        this.i = i2 != i3;
        boolean z = e != i3;
        this.j = z;
        if (z) {
            this.B = i2;
            this.A = e;
        }
    }

    public final int n(wue wueVar) {
        View view;
        this.R = false;
        int i = ave.k7;
        this.y = ave.u0(i, wueVar);
        this.z = ave.u0(i, wueVar);
        this.i = false;
        this.j = false;
        this.x = ave.q1(0.1f, ave.u0(i, wueVar));
        if (this.v != 0 && this.t == null && (view = this.D) != null) {
            this.t = new cn(pm.M(20.0f), 13, view, false);
            if (!(view instanceof hc2) ? view.isAttachedToWindow() : ((hc2) view).R0) {
                this.t.a();
            }
        }
        cn cnVar = this.t;
        if (cnVar != null && cnVar.j(this.v, true)) {
            this.c0 = false;
        }
        this.C = h();
        return this.I.a(this.y, false);
    }

    public final void o(boolean z) {
        ge6 ge6Var;
        boolean z2 = this.W;
        if (z) {
            if (!z2 && (ge6Var = this.h) != null) {
                ge6Var.c = -1L;
                ge6Var.b = -1L;
            }
        } else if (z2) {
            this.X = 0.0f;
            ge6 ge6Var2 = this.h;
            if (ge6Var2 != null) {
                ge6Var2.a();
            }
        }
        this.W = z;
    }

    public final void p(int i, boolean z) {
        this.R = false;
        this.V = false;
        this.j = false;
        this.i = false;
        this.B = i;
        this.A = i;
        this.z = i;
        this.x = ave.q1(z ? 0.12f : 0.1f, i);
        this.C = i;
    }
}
