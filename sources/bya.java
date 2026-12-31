// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bya implements q8 {
    public float A;
    public float B;
    public ore C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final y2b G;
    public final a61 H;
    public final a61 I;
    public final a61 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public ldc Q;
    public z77 R;
    public boolean S;
    public final la4 T;
    public i05 U;
    public i05 V;
    public final int a;
    public final View b;
    public final wue c;
    public final ImageReceiver d;
    public final cn e;
    public int g;
    public RadialGradient h;
    public final a25 j;
    public twc k;
    public zwc l;
    public vwc m;
    public boolean p;
    public float q;
    public ore r;
    public float s;
    public ore t;
    public float u;
    public float v;
    public float x;
    public final r05 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public bya(int i, wue wueVar, View view) {
        r05 r05Var = new r05();
        this.y = r05Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new y2b(1, 25);
        this.K = new RectF();
        this.T = new la4(0, new uv9(this, (byte) 18), t43.h, 320L);
        this.a = i;
        this.b = view;
        this.c = wueVar;
        this.j = new a25(view, 1.0f);
        this.H = new a61(view);
        this.I = new a61(view);
        this.J = new a61(view);
        this.d = new ImageReceiver(view);
        this.e = new cn(pm.M(28.0f), view);
        r05Var.r = view;
        r05Var.d.n0(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(z77 z77Var, boolean z) {
        ldc ldcVar;
        boolean z2;
        cn cnVar;
        ImageReceiver imageReceiver;
        fac facVar;
        this.N = false;
        this.R = z77Var;
        if (z77Var != null && (facVar = z77Var.k) != null) {
            gac gacVar = facVar.action;
            if (gacVar instanceof ldc) {
                ldcVar = (ldc) gacVar;
                if (ldcVar != null || ldcVar.refunded || !(ldcVar.gift instanceof nxc)) {
                    ldcVar = null;
                }
                z2 = this.S;
                cnVar = this.e;
                imageReceiver = this.d;
                if (z2 && ldcVar != null && this.Q == null) {
                    imageReceiver.H();
                    cnVar.a();
                    this.y.d.H();
                }
                this.Q = ldcVar;
                this.p = z77Var == null && z77Var.k2;
                if (ldcVar == null) {
                    nxc nxcVar = (nxc) ldcVar.gift;
                    this.k = (twc) l0b.i(nxcVar.attributes, twc.class);
                    this.l = (zwc) l0b.i(nxcVar.attributes, zwc.class);
                    vwc vwcVar = this.m;
                    this.m = (vwc) l0b.i(nxcVar.attributes, vwc.class);
                    this.h = null;
                    this.f.setShader(null);
                    zwc zwcVar = this.l;
                    if (zwcVar != null) {
                        cnVar.i(zwcVar.document, z);
                    } else {
                        cnVar.g(null, z);
                    }
                    vwc vwcVar2 = this.m;
                    if (vwcVar2 != null && (vwcVar == null || vwcVar.document.id != vwcVar2.document.id)) {
                        if (this.p) {
                            imageReceiver.y0 = true;
                            imageReceiver.x0 = true;
                            imageReceiver.L(1);
                        } else {
                            imageReceiver.M(0);
                            imageReceiver.e();
                            imageReceiver.L(0);
                        }
                        n2b.n1(imageReceiver, this.m.document, ws7.u1);
                    }
                    boolean z3 = nxcVar.burned;
                    this.L = z3;
                    a25 a25Var = this.j;
                    if (z3) {
                        a25Var.f(ave.u0(ave.k7, this.c));
                        this.M = bwe.b;
                        a25Var.h(11, rf6.M0(2131749759, null), true);
                    } else {
                        a25Var.e(this.k, true, false);
                        a25Var.h(11, rf6.M0(2131749760, null), true);
                    }
                    if (this.p) {
                        this.O = pm.M(200.0f);
                    } else {
                        this.O = c50.z(64.0f, (pm.q.y - a.getCurrentActionBarHeight()) - pm.m, (int) (pm.S1() ? pm.S0() * 0.6f : (pm.q.x * 0.62f) - pm.M(34.0f)));
                        if (!pm.S1()) {
                            this.O = (int) (this.O * 1.2f);
                        }
                        this.O -= pm.M(8.0f);
                    }
                    l(z77Var, ldcVar, nxcVar);
                    la4 la4Var = this.T;
                    if (!z) {
                        la4Var.c(this.O);
                        return;
                    }
                    int round = Math.round(la4Var.h ? la4Var.g : la4Var.f);
                    int i = this.O;
                    if (round != i) {
                        la4Var.a(i);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        ldcVar = null;
        if (ldcVar != null) {
        }
        ldcVar = null;
        z2 = this.S;
        cnVar = this.e;
        imageReceiver = this.d;
        if (z2) {
            imageReceiver.H();
            cnVar.a();
            this.y.d.H();
        }
        this.Q = ldcVar;
        this.p = z77Var == null && z77Var.k2;
        if (ldcVar == null) {
        }
    }

    @Override // q8
    public final void b(Canvas canvas) {
        boolean z = this.L;
        a25 a25Var = this.j;
        if (z && a25Var != null) {
            int i = this.M;
            int i2 = bwe.b;
            if (i != i2) {
                this.M = i2;
                try {
                    a25Var.f(ave.u0(ave.k7, this.c));
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
        la4 la4Var = this.T;
        float f = la4Var.f;
        float f2 = f / 2.0f;
        float f3 = this.P;
        RectF rectF = this.n;
        rectF.set(0.0f, 0.0f, f, f3);
        int height = ((int) (rectF.height() + rectF.width())) / 2;
        if (this.k != null && (this.h == null || this.g != height)) {
            this.g = height;
            twc twcVar = this.k;
            this.h = new RadialGradient(0.0f, 0.0f, height, new int[]{twcVar.center_color | (-16777216), twcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        }
        RadialGradient radialGradient = this.h;
        Paint paint = this.f;
        if (radialGradient != null) {
            Matrix matrix = this.i;
            matrix.reset();
            matrix.postTranslate(f2, f2);
            this.h.setLocalMatrix(matrix);
            paint.setShader(this.h);
        }
        this.o.rewind();
        this.o.addRoundRect(rectF, pm.M(14.0f), pm.M(14.0f), Path.Direction.CW);
        canvas.save();
        float a = this.I.a(0.0125f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        canvas.clipPath(this.o);
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(f2, pm.M(65.0f));
        twc twcVar2 = this.k;
        cn cnVar = this.e;
        if (twcVar2 != null) {
            cnVar.k(Integer.valueOf(twcVar2.pattern_color | (-16777216)));
        }
        aua.a(canvas, 1, cnVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        float M = pm.M(10.0f);
        float M2 = pm.M(110.0f);
        float M3 = pm.M(110.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.g0(f2 - (pm.M(110.0f) / 2.0f), M, M2, M3);
        imageReceiver.g(canvas);
        int q1 = ave.q1(0.6f, -1);
        twc twcVar3 = this.k;
        if (twcVar3 != null) {
            q1 = twcVar3.text_color | (-16777216);
        }
        int i3 = q1;
        this.r.p = la4Var.f - pm.M(12.0f);
        ore oreVar = this.r;
        oreVar.c(f2 - (oreVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = la4Var.f - pm.M(12.0f);
        ore oreVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        oreVar2.c(f2 - (oreVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            r05 r05Var = this.y;
            int i5 = r05Var.t;
            int i6 = r05Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            r05Var.setBounds(i7, i8, i9, i8 + i6);
            float f4 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f4, i9, i6 + f4);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            r05Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f5 = 9.0f;
            float M4 = this.u + pm.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                aya ayaVar = (aya) arrayList.get(i10);
                ore oreVar3 = ayaVar.b;
                float f6 = f2 - (M4 / 2.0f);
                oreVar3.c((f6 + this.u) - oreVar3.c, ayaVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                ayaVar.c.c(f6 + this.u + pm.M(r19), ayaVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f5 = f5;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float B = os2.B(this.C.c, pm.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float y = of4.y(this.C.c, pm.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(B, f7, y, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int q12 = ave.q1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(q12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            a25Var.setBounds(((int) rectF.right) - pm.M(46.67f), ((int) rectF.top) - pm.M(1.33f), pm.M(1.33f) + ((int) rectF.right), pm.M(46.67f) + ((int) rectF.top));
            a25Var.y = i12;
            a25Var.draw(canvas2);
        }
        canvas2.restore();
    }

    @Override // q8
    public final void c() {
        this.S = false;
        this.d.J();
        this.e.b();
        r05 r05Var = this.y;
        r05Var.d.J();
        pn.release((View) null, r05Var.q);
        r05Var.q = null;
    }

    @Override // q8
    public final void d(RectF rectF) {
        rectF.set(-pm.M(4.0f), -pm.M(4.0f), this.T.f + pm.M(4.0f), this.P + pm.M(4.0f));
    }

    @Override // q8
    public final void e(Canvas canvas) {
        if (this.p) {
            return;
        }
        canvas.save();
        float a = this.I.a(0.0125f);
        RectF rectF = this.n;
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float a2 = this.H.a(0.075f);
        RectF rectF2 = this.D;
        canvas.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
        canvas.clipPath(this.E);
        y2b y2bVar = this.G;
        y2bVar.g(rectF2);
        y2bVar.d();
        y2bVar.a(canvas, ave.q1(0.7f, -1));
        this.C.c(rectF2.left + pm.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof wl1) {
            ((wl1) view).W();
        } else {
            view.invalidate();
        }
    }

    @Override // q8
    public final float f(int i) {
        return this.p ? pm.M(4.0f) : pm.M(16.0f) + i;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    @Override // q8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        int action;
        boolean z2;
        boolean contains = this.D.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        if (this.U != null && this.z && !contains) {
            if (this.K.contains(motionEvent.getX() - f, motionEvent.getY() - f2)) {
                z = true;
                boolean contains2 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
                action = motionEvent.getAction();
                a61 a61Var = this.J;
                a61 a61Var2 = this.H;
                a61 a61Var3 = this.I;
                if (action != 0) {
                    a61Var3.c((!contains2 || contains || z) ? false : true);
                    a61Var2.c(contains);
                    a61Var.c(z);
                } else if (motionEvent.getAction() == 2) {
                    if (a61Var2.i && !contains) {
                        a61Var2.c(false);
                    } else if (a61Var.i && !z) {
                        a61Var.c(false);
                    } else if (a61Var3.i && !contains2) {
                        a61Var3.c(false);
                    }
                } else {
                    if (motionEvent.getAction() == 1 && a61Var.i) {
                        a61Var.c(false);
                        this.U.run();
                        return true;
                    }
                    if (motionEvent.getAction() == 1 && ((z2 = a61Var2.i) || a61Var3.i)) {
                        i05 i05Var = this.V;
                        if (i05Var != null) {
                            if (z2) {
                                i05Var.run();
                            }
                        } else if (this.L) {
                            e T = LaunchActivity.T();
                            if (T != null) {
                                os2.v(null, 2131743293, j41.b0(T), R.raw.fire_on, 36);
                            }
                        } else {
                            zxa zxaVar = new zxa(this.b.getContext(), this.a, z77.E0(this.R.k), this.c, null);
                            zxaVar.m2(this.R, null);
                            zxaVar.show();
                        }
                        a61Var2.c(false);
                        a61Var3.c(false);
                        return true;
                    }
                    if (motionEvent.getAction() == 3 && (a61Var2.i || a61Var3.i || a61Var.i)) {
                        a61Var2.c(false);
                        a61Var3.c(false);
                        a61Var.c(false);
                        return true;
                    }
                }
                return !a61Var2.i || a61Var3.i || a61Var.i;
            }
        }
        z = false;
        boolean contains22 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        action = motionEvent.getAction();
        a61 a61Var4 = this.J;
        a61 a61Var22 = this.H;
        a61 a61Var32 = this.I;
        if (action != 0) {
        }
        if (a61Var22.i) {
        }
    }

    @Override // q8
    public final float getHeight() {
        return this.P;
    }

    @Override // q8
    public final float getWidth() {
        return this.T.f;
    }

    @Override // q8
    public final void h() {
        this.S = true;
        if (this.Q != null) {
            this.d.H();
            this.e.a();
            this.y.d.H();
        }
    }

    @Override // q8
    public final boolean i() {
        return false;
    }

    @Override // q8
    public final int j() {
        return pm.M(this.p ? 4.0f : 8.0f);
    }

    @Override // q8
    public final void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), paint);
    }

    public final void l(z77 z77Var, ldc ldcVar, nxc nxcVar) {
        ore oreVar;
        float f;
        ore oreVar2;
        int i;
        int M;
        float f2 = this.O;
        boolean c4 = z77Var.c4();
        boolean z = !ldcVar.upgrade;
        int i2 = this.a;
        long e = z == c4 ? zhf.h(i2).e() : z77.E0(z77Var.k);
        bnc bncVar = ldcVar.from_id;
        if (bncVar != null) {
            e = nth.n(bncVar);
        }
        String s = nth.s(e);
        float M2 = pm.M(10.0f) + 0.0f + pm.M(110.0f) + pm.M(9.33f);
        if (this.p) {
            oreVar = new ore(nxcVar.title, 14.0f, pm.o());
            this.r = oreVar;
        } else if (ldcVar.peer != null || iif.C(z77.E0(z77Var.k))) {
            oreVar = new ore(rf6.M0(2131749757, null), 14.0f, pm.o());
            this.r = oreVar;
        } else if (z77.E0(z77Var.k) != zhf.h(i2).e()) {
            ore oreVar3 = new ore(rf6.a0(null, null, 2131749758, s), 14.0f, pm.o());
            this.r = oreVar3;
            oreVar = oreVar3;
        } else if (nxcVar.crafted) {
            oreVar = new ore(rf6.M0(2131750341, null), 14.0f, pm.o());
            this.r = oreVar;
        } else if (ldcVar.resale_amount != null) {
            oreVar = new ore(rf6.M0(2131750328, null), 14.0f, pm.o());
            this.r = oreVar;
        } else {
            oreVar = new ore(rf6.M0(2131750306, null), 14.0f, pm.o());
            this.r = oreVar;
        }
        this.q = (oreVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + pm.M(3.0f);
        if (this.p) {
            f = 2.0f;
            oreVar2 = new ore(rf6.H(',', "Gift2CollectionNumber", nxcVar.num), 12.0f, pm.o());
            this.t = oreVar2;
            i = i2;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(nxcVar.title);
            sb.append(" #");
            i = i2;
            oreVar2 = new ore(zo6.m(nxcVar.num, ',', sb), 12.0f, null);
            this.t = oreVar2;
        }
        this.s = (oreVar2.h() / f) + h;
        float h2 = this.t.h() + h + pm.M(this.p ? 14.0f : 11.0f);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        TLRPC.TL_textWithEntities tL_textWithEntities = ldcVar.message;
        r05 r05Var = this.y;
        if (tL_textWithEntities != null) {
            TextPaint textPaint = r05Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities.text);
            z77.b(spannableStringBuilder, tL_textWithEntities.entities, false, false, false, false, 0);
            Spannable Q5 = z77.Q5(wx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
            TLObject f22 = ldcVar.name_hidden ? null : ldcVar.from_id != null ? gg7.w1(i).f2(nth.n(ldcVar.from_id)) : gg7.w1(i).f2(z77Var.d1());
            this.z = true;
            r05Var.c(f22);
            r05Var.m = Q5;
            r05Var.s = -1;
            r05Var.b(((int) f2) - pm.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = r05Var.n;
                if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                    this.N = true;
                    this.O = (int) ((Math.min(0.4f, ((r05Var.n != null ? r4.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                    l(z77Var, ldcVar, nxcVar);
                    return;
                }
            }
            float M3 = h2 + pm.M(4.0f);
            this.x = M3;
            h2 = M3 + r05Var.u + pm.M(3.0f);
        } else {
            this.z = false;
            r05Var.c(null);
            r05Var.m = null;
            r05Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    h2 += pm.M(6.0f);
                }
                aya ayaVar = new aya(h2, rf6.M0(2131750267, null), this.m.name);
                arrayList.add(ayaVar);
                float f3 = f2 * 0.5f;
                ore oreVar4 = ayaVar.b;
                oreVar4.p = f3;
                this.u = Math.max(this.u, oreVar4.c);
                ore oreVar5 = ayaVar.c;
                oreVar5.p = f3;
                this.v = Math.max(this.v, oreVar5.c);
                h2 += ayaVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    h2 += pm.M(6.0f);
                }
                aya ayaVar2 = new aya(h2, rf6.M0(2131750268, null), this.k.name);
                arrayList.add(ayaVar2);
                float f4 = f2 * 0.5f;
                ore oreVar6 = ayaVar2.b;
                oreVar6.p = f4;
                this.u = Math.max(this.u, oreVar6.c);
                ore oreVar7 = ayaVar2.c;
                oreVar7.p = f4;
                this.v = Math.max(this.v, oreVar7.c);
                h2 = ayaVar2.a() + h2;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    h2 += pm.M(6.0f);
                }
                aya ayaVar3 = new aya(h2, rf6.M0(2131750260, null), this.l.name);
                arrayList.add(ayaVar3);
                float f5 = f2 * 0.5f;
                ore oreVar8 = ayaVar3.b;
                oreVar8.p = f5;
                this.u = Math.max(this.u, oreVar8.c);
                ore oreVar9 = ayaVar3.c;
                oreVar9.p = f5;
                this.v = Math.max(this.v, oreVar9.c);
                h2 += ayaVar3.a();
            }
        }
        float M4 = h2 + pm.M(11.66f);
        if (this.p) {
            M = pm.M(10.0f);
        } else {
            this.A = M4;
            this.C = new ore(rf6.M0(2131749754, null), 14.0f, pm.o());
            float M5 = pm.M(30.0f);
            this.B = M5;
            M4 += M5;
            M = pm.M(11.0f);
        }
        this.P = (int) (M4 + M);
    }

    public final void m(nxc nxcVar, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str) {
        Spanned spanned;
        float f = this.O;
        float M = pm.M(10.0f) + 0.0f + pm.M(110.0f) + pm.M(9.33f);
        ore oreVar = new ore(rf6.a0(null, null, 2131749758, nth.s(j)), 14.0f, pm.o());
        this.r = oreVar;
        this.q = (oreVar.h() / 2.0f) + M;
        float h = this.r.h() + M + pm.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(nxcVar.title);
        sb.append(" #");
        ore oreVar2 = new ore(zo6.m(nxcVar.num, ',', sb), 12.0f, null);
        this.t = oreVar2;
        this.s = (oreVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + pm.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        r05 r05Var = this.y;
        TextPaint textPaint = r05Var.c;
        if (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131749596, null));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder.length(), 33);
            spanned = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
            z77.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
            spanned = z77.Q5(wx3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
        }
        TLObject f2 = j != 0 ? gg7.w1(this.a).f2(j) : null;
        this.z = true;
        r05Var.c(f2);
        r05Var.m = spanned;
        r05Var.s = -1;
        r05Var.b(((int) f) - pm.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = r05Var.n;
            if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                this.N = true;
                this.O = (int) ((Math.min(0.4f, ((r05Var.n != null ? r5.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                m(nxcVar, j, tL_textWithEntities, str);
                return;
            }
        }
        float M2 = h2 + pm.M(4.0f);
        this.x = M2;
        float M3 = M2 + r05Var.u + pm.M(3.0f) + pm.M(11.66f);
        this.A = M3;
        this.C = new ore(str, 14.0f, pm.o());
        float M4 = pm.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + pm.M(11.0f));
    }
}
