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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dta implements q8 {
    public float A;
    public float B;
    public tre C;
    public final RectF D;
    private final Path E;
    public final Paint F;
    public final zxa G;
    public final u51 H;
    public final u51 I;
    public final u51 J;
    public final RectF K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public gcc Q;
    public n57 R;
    public boolean S;
    public final t84 T;
    public ny4 U;
    public ny4 V;
    public final int a;
    public final View b;
    public final ave c;
    public final ImageReceiver d;
    public final cn e;
    public int g;
    public RadialGradient h;
    public final e05 j;
    public qwc k;
    public wwc l;
    public swc m;
    public boolean p;
    public float q;
    public tre r;
    public float s;
    public tre t;
    public float u;
    public float v;
    public float x;
    public final vy4 y;
    public boolean z;
    public final Paint f = new Paint(1);
    public final Matrix i = new Matrix();
    public final RectF n = new RectF();
    private final Path o = new Path();
    public final ArrayList w = new ArrayList();

    public dta(int i, ave aveVar, View view) {
        vy4 vy4Var = new vy4();
        this.y = vy4Var;
        this.D = new RectF();
        this.E = new Path();
        this.F = new Paint();
        this.G = new zxa(1, 25);
        this.K = new RectF();
        this.T = new t84(0, new mr9(this, (byte) 18), q33.h, 320L);
        this.a = i;
        this.b = view;
        this.c = aveVar;
        this.j = new e05(view, 1.0f);
        this.H = new u51(view);
        this.I = new u51(view);
        this.J = new u51(view);
        this.d = new ImageReceiver(view);
        this.e = new cn(pm.M(28.0f), view);
        vy4Var.r = view;
        vy4Var.d.n0(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(n57 n57Var, boolean z) {
        gcc gccVar;
        boolean z2;
        cn cnVar;
        ImageReceiver imageReceiver;
        a9c a9cVar;
        this.N = false;
        this.R = n57Var;
        if (n57Var != null && (a9cVar = n57Var.k) != null) {
            b9c b9cVar = a9cVar.action;
            if (b9cVar instanceof gcc) {
                gccVar = (gcc) b9cVar;
                if (gccVar != null || gccVar.refunded || !(gccVar.gift instanceof kxc)) {
                    gccVar = null;
                }
                z2 = this.S;
                cnVar = this.e;
                imageReceiver = this.d;
                if (z2 && gccVar != null && this.Q == null) {
                    imageReceiver.H();
                    cnVar.a();
                    this.y.d.H();
                }
                this.Q = gccVar;
                this.p = n57Var == null && n57Var.k2;
                if (gccVar == null) {
                    kxc kxcVar = (kxc) gccVar.gift;
                    this.k = (qwc) nva.i(kxcVar.attributes, qwc.class);
                    this.l = (wwc) nva.i(kxcVar.attributes, wwc.class);
                    swc swcVar = this.m;
                    this.m = (swc) nva.i(kxcVar.attributes, swc.class);
                    this.h = null;
                    this.f.setShader(null);
                    wwc wwcVar = this.l;
                    if (wwcVar != null) {
                        cnVar.h(wwcVar.document, z);
                    } else {
                        cnVar.i(null, z);
                    }
                    swc swcVar2 = this.m;
                    if (swcVar2 != null && (swcVar == null || swcVar.document.id != swcVar2.document.id)) {
                        if (this.p) {
                            imageReceiver.y0 = true;
                            imageReceiver.x0 = true;
                            imageReceiver.L(1);
                        } else {
                            imageReceiver.M(0);
                            imageReceiver.e();
                            imageReceiver.L(0);
                        }
                        oxa.m1(imageReceiver, this.m.document, jq7.u1);
                    }
                    boolean z3 = kxcVar.burned;
                    this.L = z3;
                    e05 e05Var = this.j;
                    if (z3) {
                        e05Var.f(eve.u0(eve.k7, this.c));
                        this.M = fwe.b;
                        e05Var.h(11, md6.M0(2131749759, null), true);
                    } else {
                        e05Var.e(this.k, true, false);
                        e05Var.h(11, md6.M0(2131749760, null), true);
                    }
                    if (this.p) {
                        this.O = pm.M(200.0f);
                    } else {
                        this.O = b50.z(64.0f, (pm.q.y - a.getCurrentActionBarHeight()) - pm.m, (int) (pm.S1() ? pm.S0() * 0.6f : (pm.q.x * 0.62f) - pm.M(34.0f)));
                        if (!pm.S1()) {
                            this.O = (int) (this.O * 1.2f);
                        }
                        this.O -= pm.M(8.0f);
                    }
                    l(n57Var, gccVar, kxcVar);
                    t84 t84Var = this.T;
                    if (!z) {
                        t84Var.c(this.O);
                        return;
                    }
                    int round = Math.round(t84Var.h ? t84Var.g : t84Var.f);
                    int i = this.O;
                    if (round != i) {
                        t84Var.a(i);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        gccVar = null;
        if (gccVar != null) {
        }
        gccVar = null;
        z2 = this.S;
        cnVar = this.e;
        imageReceiver = this.d;
        if (z2) {
            imageReceiver.H();
            cnVar.a();
            this.y.d.H();
        }
        this.Q = gccVar;
        this.p = n57Var == null && n57Var.k2;
        if (gccVar == null) {
        }
    }

    @Override // q8
    public final void b(Canvas canvas) {
        boolean z = this.L;
        e05 e05Var = this.j;
        if (z && e05Var != null) {
            int i = this.M;
            int i2 = fwe.b;
            if (i != i2) {
                this.M = i2;
                try {
                    e05Var.f(eve.u0(eve.k7, this.c));
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
        }
        t84 t84Var = this.T;
        float f = t84Var.f;
        float f2 = f / 2.0f;
        float f3 = this.P;
        RectF rectF = this.n;
        rectF.set(0.0f, 0.0f, f, f3);
        int height = ((int) (rectF.height() + rectF.width())) / 2;
        if (this.k != null && (this.h == null || this.g != height)) {
            this.g = height;
            qwc qwcVar = this.k;
            this.h = new RadialGradient(0.0f, 0.0f, height, new int[]{qwcVar.center_color | (-16777216), qwcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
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
        qwc qwcVar2 = this.k;
        cn cnVar = this.e;
        if (qwcVar2 != null) {
            cnVar.k(Integer.valueOf(qwcVar2.pattern_color | (-16777216)));
        }
        epa.a(canvas, 1, cnVar, rectF.width(), rectF.height(), 1.0f, 1.1f);
        canvas.restore();
        float M = pm.M(10.0f);
        float M2 = pm.M(110.0f);
        float M3 = pm.M(110.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.g0(f2 - (pm.M(110.0f) / 2.0f), M, M2, M3);
        imageReceiver.g(canvas);
        int q1 = eve.q1(0.6f, -1);
        qwc qwcVar3 = this.k;
        if (qwcVar3 != null) {
            q1 = qwcVar3.text_color | (-16777216);
        }
        int i3 = q1;
        this.r.p = t84Var.f - pm.M(12.0f);
        tre treVar = this.r;
        treVar.c(f2 - (treVar.c / 2.0f), this.q, 1.0f, -1, canvas);
        this.t.p = t84Var.f - pm.M(12.0f);
        tre treVar2 = this.t;
        Canvas canvas2 = canvas;
        int i4 = i3;
        treVar2.c(f2 - (treVar2.c / 2.0f), this.s, 1.0f, i4, canvas2);
        if (this.z) {
            vy4 vy4Var = this.y;
            int i5 = vy4Var.t;
            int i6 = vy4Var.u;
            int i7 = (int) (f2 - (i5 / 2.0f));
            int i8 = (int) this.x;
            int i9 = i5 + i7;
            vy4Var.setBounds(i7, i8, i9, i8 + i6);
            float f4 = this.x;
            RectF rectF2 = this.K;
            rectF2.set(i7, f4, i9, i6 + f4);
            float a2 = this.J.a(0.04f);
            canvas2.save();
            canvas2.scale(a2, a2, rectF2.centerX(), rectF2.centerY());
            vy4Var.draw(canvas2);
            canvas2.restore();
        } else {
            float f5 = 9.0f;
            float M4 = this.u + pm.M(9.0f) + this.v;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                int i11 = i10 + 1;
                cta ctaVar = (cta) arrayList.get(i10);
                tre treVar3 = ctaVar.b;
                float f6 = f2 - (M4 / 2.0f);
                treVar3.c((f6 + this.u) - treVar3.c, ctaVar.a, 1.0f, i4, canvas2);
                canvas2 = canvas;
                ctaVar.c.c(f6 + this.u + pm.M(r19), ctaVar.a, 1.0f, -1, canvas2);
                i4 = i4;
                i10 = i11;
                f5 = f5;
            }
        }
        int i12 = i4;
        if (!this.p) {
            float B = sr2.B(this.C.c, pm.M(30.0f), 2.0f, f2);
            float f7 = this.A;
            float y = vd4.y(this.C.c, pm.M(30.0f), 2.0f, f2);
            float f8 = this.A + this.B;
            RectF rectF3 = this.D;
            rectF3.set(B, f7, y, f8);
            this.E.rewind();
            Path path = this.E;
            float f9 = this.B / 2.0f;
            path.addRoundRect(rectF3, f9, f9, Path.Direction.CW);
            int q12 = eve.q1(0.13f, -16777216);
            Paint paint2 = this.F;
            paint2.setColor(q12);
            float a3 = this.H.a(0.075f);
            canvas2.scale(a3, a3, rectF3.centerX(), rectF3.centerY());
            canvas2.drawPath(this.E, paint2);
            canvas2.restore();
            e05Var.setBounds(((int) rectF.right) - pm.M(46.67f), ((int) rectF.top) - pm.M(1.33f), pm.M(1.33f) + ((int) rectF.right), pm.M(46.67f) + ((int) rectF.top));
            e05Var.y = i12;
            e05Var.draw(canvas2);
        }
        canvas2.restore();
    }

    @Override // q8
    public final void c() {
        this.S = false;
        this.d.J();
        this.e.b();
        vy4 vy4Var = this.y;
        vy4Var.d.J();
        pn.release((View) null, vy4Var.q);
        vy4Var.q = null;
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
        zxa zxaVar = this.G;
        zxaVar.g(rectF2);
        zxaVar.d();
        zxaVar.a(canvas, eve.q1(0.7f, -1));
        this.C.c(rectF2.left + pm.M(15.0f), rectF2.centerY(), 1.0f, -1, canvas);
        canvas.restore();
        View view = this.b;
        if (view instanceof pl1) {
            ((pl1) view).U();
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
                u51 u51Var = this.J;
                u51 u51Var2 = this.H;
                u51 u51Var3 = this.I;
                if (action != 0) {
                    u51Var3.c((!contains2 || contains || z) ? false : true);
                    u51Var2.c(contains);
                    u51Var.c(z);
                } else if (motionEvent.getAction() == 2) {
                    if (u51Var2.i && !contains) {
                        u51Var2.c(false);
                    } else if (u51Var.i && !z) {
                        u51Var.c(false);
                    } else if (u51Var3.i && !contains2) {
                        u51Var3.c(false);
                    }
                } else {
                    if (motionEvent.getAction() == 1 && u51Var.i) {
                        u51Var.c(false);
                        this.U.run();
                        return true;
                    }
                    if (motionEvent.getAction() == 1 && ((z2 = u51Var2.i) || u51Var3.i)) {
                        ny4 ny4Var = this.V;
                        if (ny4Var != null) {
                            if (z2) {
                                ny4Var.run();
                            }
                        } else if (this.L) {
                            e T = LaunchActivity.T();
                            if (T != null) {
                                sr2.u(null, 2131743231, d41.b0(T), R.raw.fire_on, 36);
                            }
                        } else {
                            bta btaVar = new bta(this.b.getContext(), this.a, n57.E0(this.R.k), this.c, null);
                            btaVar.m2(this.R, null);
                            btaVar.show();
                        }
                        u51Var2.c(false);
                        u51Var3.c(false);
                        return true;
                    }
                    if (motionEvent.getAction() == 3 && (u51Var2.i || u51Var3.i || u51Var.i)) {
                        u51Var2.c(false);
                        u51Var3.c(false);
                        u51Var.c(false);
                        return true;
                    }
                }
                return !u51Var2.i || u51Var3.i || u51Var.i;
            }
        }
        z = false;
        boolean contains22 = this.n.contains(motionEvent.getX() - f, motionEvent.getY() - f2);
        action = motionEvent.getAction();
        u51 u51Var4 = this.J;
        u51 u51Var22 = this.H;
        u51 u51Var32 = this.I;
        if (action != 0) {
        }
        if (u51Var22.i) {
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

    public final void l(n57 n57Var, gcc gccVar, kxc kxcVar) {
        tre treVar;
        float f;
        tre treVar2;
        int i;
        int M;
        float f2 = this.O;
        boolean c4 = n57Var.c4();
        boolean z = !gccVar.upgrade;
        int i2 = this.a;
        long e = z == c4 ? yhf.h(i2).e() : n57.E0(n57Var.k);
        ylc ylcVar = gccVar.from_id;
        if (ylcVar != null) {
            e = pth.n(ylcVar);
        }
        String s = pth.s(e);
        float M2 = pm.M(10.0f) + 0.0f + pm.M(110.0f) + pm.M(9.33f);
        if (this.p) {
            treVar = new tre(kxcVar.title, 14.0f, pm.o());
            this.r = treVar;
        } else if (gccVar.peer != null || hif.C(n57.E0(n57Var.k))) {
            treVar = new tre(md6.M0(2131749757, null), 14.0f, pm.o());
            this.r = treVar;
        } else if (n57.E0(n57Var.k) != yhf.h(i2).e()) {
            tre treVar3 = new tre(md6.a0(null, null, 2131749758, s), 14.0f, pm.o());
            this.r = treVar3;
            treVar = treVar3;
        } else if (kxcVar.crafted) {
            treVar = new tre(md6.M0(2131750341, null), 14.0f, pm.o());
            this.r = treVar;
        } else if (gccVar.resale_amount != null) {
            treVar = new tre(md6.M0(2131750328, null), 14.0f, pm.o());
            this.r = treVar;
        } else {
            treVar = new tre(md6.M0(2131750306, null), 14.0f, pm.o());
            this.r = treVar;
        }
        this.q = (treVar.h() / 2.0f) + M2;
        float h = this.r.h() + M2 + pm.M(3.0f);
        if (this.p) {
            f = 2.0f;
            treVar2 = new tre(md6.H(',', "Gift2CollectionNumber", kxcVar.num), 12.0f, pm.o());
            this.t = treVar2;
            i = i2;
        } else {
            f = 2.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(kxcVar.title);
            sb.append(" #");
            i = i2;
            treVar2 = new tre(tm6.n(kxcVar.num, ',', sb), 12.0f, null);
            this.t = treVar2;
        }
        this.s = (treVar2.h() / f) + h;
        float h2 = this.t.h() + h + pm.M(this.p ? 14.0f : 11.0f);
        ArrayList arrayList = this.w;
        arrayList.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        h1d h1dVar = gccVar.message;
        vy4 vy4Var = this.y;
        if (h1dVar != null) {
            TextPaint textPaint = vy4Var.c;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(h1dVar.text);
            n57.b(spannableStringBuilder, h1dVar.entities, false, false, false, false, 0);
            Spannable Q5 = n57.Q5(lw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0), h1dVar.entities, textPaint.getFontMetricsInt(), false);
            TLObject f22 = gccVar.name_hidden ? null : gccVar.from_id != null ? rd7.w1(i).f2(pth.n(gccVar.from_id)) : rd7.w1(i).f2(n57Var.d1());
            this.z = true;
            vy4Var.c(f22);
            vy4Var.m = Q5;
            vy4Var.s = -1;
            vy4Var.b(((int) f2) - pm.M(24.0f));
            if (!this.N) {
                StaticLayout staticLayout = vy4Var.n;
                if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                    this.N = true;
                    this.O = (int) ((Math.min(0.4f, ((vy4Var.n != null ? r4.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                    l(n57Var, gccVar, kxcVar);
                    return;
                }
            }
            float M3 = h2 + pm.M(4.0f);
            this.x = M3;
            h2 = M3 + vy4Var.u + pm.M(3.0f);
        } else {
            this.z = false;
            vy4Var.c(null);
            vy4Var.m = null;
            vy4Var.s = -1;
            if (this.m != null) {
                if (!arrayList.isEmpty()) {
                    h2 += pm.M(6.0f);
                }
                cta ctaVar = new cta(h2, md6.M0(2131750267, null), this.m.name);
                arrayList.add(ctaVar);
                float f3 = f2 * 0.5f;
                tre treVar4 = ctaVar.b;
                treVar4.p = f3;
                this.u = Math.max(this.u, treVar4.c);
                tre treVar5 = ctaVar.c;
                treVar5.p = f3;
                this.v = Math.max(this.v, treVar5.c);
                h2 += ctaVar.a();
            }
            if (this.k != null) {
                if (!arrayList.isEmpty()) {
                    h2 += pm.M(6.0f);
                }
                cta ctaVar2 = new cta(h2, md6.M0(2131750268, null), this.k.name);
                arrayList.add(ctaVar2);
                float f4 = f2 * 0.5f;
                tre treVar6 = ctaVar2.b;
                treVar6.p = f4;
                this.u = Math.max(this.u, treVar6.c);
                tre treVar7 = ctaVar2.c;
                treVar7.p = f4;
                this.v = Math.max(this.v, treVar7.c);
                h2 = ctaVar2.a() + h2;
            }
            if (this.l != null) {
                if (!arrayList.isEmpty()) {
                    h2 += pm.M(6.0f);
                }
                cta ctaVar3 = new cta(h2, md6.M0(2131750260, null), this.l.name);
                arrayList.add(ctaVar3);
                float f5 = f2 * 0.5f;
                tre treVar8 = ctaVar3.b;
                treVar8.p = f5;
                this.u = Math.max(this.u, treVar8.c);
                tre treVar9 = ctaVar3.c;
                treVar9.p = f5;
                this.v = Math.max(this.v, treVar9.c);
                h2 += ctaVar3.a();
            }
        }
        float M4 = h2 + pm.M(11.66f);
        if (this.p) {
            M = pm.M(10.0f);
        } else {
            this.A = M4;
            this.C = new tre(md6.M0(2131749754, null), 14.0f, pm.o());
            float M5 = pm.M(30.0f);
            this.B = M5;
            M4 += M5;
            M = pm.M(11.0f);
        }
        this.P = (int) (M4 + M);
    }

    public final void m(kxc kxcVar, long j, h1d h1dVar, String str) {
        Spanned spanned;
        float f = this.O;
        float M = pm.M(10.0f) + 0.0f + pm.M(110.0f) + pm.M(9.33f);
        tre treVar = new tre(md6.a0(null, null, 2131749758, pth.s(j)), 14.0f, pm.o());
        this.r = treVar;
        this.q = (treVar.h() / 2.0f) + M;
        float h = this.r.h() + M + pm.M(3.0f);
        StringBuilder sb = new StringBuilder();
        sb.append(kxcVar.title);
        sb.append(" #");
        tre treVar2 = new tre(tm6.n(kxcVar.num, ',', sb), 12.0f, null);
        this.t = treVar2;
        this.s = (treVar2.h() / 2.0f) + h;
        float h2 = this.t.h() + h + pm.M(11.0f);
        this.w.clear();
        this.u = 0.0f;
        this.v = 0.0f;
        vy4 vy4Var = this.y;
        TextPaint textPaint = vy4Var.c;
        if (h1dVar == null || TextUtils.isEmpty(h1dVar.text)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131749596, null));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1593835521), 0, spannableStringBuilder.length(), 33);
            spanned = spannableStringBuilder;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(h1dVar.text);
            n57.b(spannableStringBuilder2, h1dVar.entities, false, false, false, false, 0);
            spanned = n57.Q5(lw3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), h1dVar.entities, textPaint.getFontMetricsInt(), false);
        }
        TLObject f2 = j != 0 ? rd7.w1(this.a).f2(j) : null;
        this.z = true;
        vy4Var.c(f2);
        vy4Var.m = spanned;
        vy4Var.s = -1;
        vy4Var.b(((int) f) - pm.M(24.0f));
        if (!this.N) {
            StaticLayout staticLayout = vy4Var.n;
            if ((staticLayout != null ? staticLayout.getLineCount() : 0) > 3) {
                this.N = true;
                this.O = (int) ((Math.min(0.4f, ((vy4Var.n != null ? r5.getLineCount() : 0) - 3) * 0.1f) + 1.0f) * this.O);
                m(kxcVar, j, h1dVar, str);
                return;
            }
        }
        float M2 = h2 + pm.M(4.0f);
        this.x = M2;
        float M3 = M2 + vy4Var.u + pm.M(3.0f) + pm.M(11.66f);
        this.A = M3;
        this.C = new tre(str, 14.0f, pm.o());
        float M4 = pm.M(30.0f);
        this.B = M4;
        this.P = (int) (M3 + M4 + pm.M(11.0f));
    }
}
