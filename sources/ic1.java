// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ic1 {
    public final hc1 a;
    public final nbb b;
    public jc1 c;
    public Runnable d;
    public dc1 e;
    public nc1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final p1 j = new p1(this, 13);

    public ic1(File file, hc1 hc1Var) {
        this.a = hc1Var;
        this.b = new nbb(new gbb(file.getAbsolutePath(), file, (byte) 0), hc1Var.E(), hc1Var.D(), new fv0(this, (byte) 20));
    }

    public static void e(View view, float[] fArr) {
        while (view != null) {
            view.getMatrix().mapPoints(fArr);
            fArr[0] = fArr[0] + view.getLeft();
            fArr[1] = fArr[1] + view.getTop();
            if (!(view.getParent() instanceof View)) {
                return;
            }
            view = (View) view.getParent();
            fArr[0] = fArr[0] - view.getScrollX();
            fArr[1] = fArr[1] - view.getScrollY();
        }
    }

    public static void g(nc1 nc1Var, float[] fArr) {
        Layout layout = nc1Var.getEditText().getLayout();
        float extendedPaddingTop = (layout == null || layout.getLineCount() <= 0) ? r0.getExtendedPaddingTop() : r0.getBaseline() - layout.getLineBaseline(0);
        fArr[0] = ((r0.getCompoundPaddingLeft() + r0.getLeft()) - r0.getScrollX()) - (nc1Var.getWidth() / 2.0f);
        fArr[1] = (r0.getTop() + extendedPaddingTop) - (nc1Var.getHeight() / 2.0f);
        fArr[2] = (r0.getWidth() - r0.getCompoundPaddingLeft()) - r0.getCompoundPaddingRight();
    }

    public final void a() {
        if (c()) {
            hc1 hc1Var = this.a;
            nc1 q = hc1Var.q();
            q.setLoading(true);
            nbb nbbVar = this.b;
            Objects.requireNonNull(nbbVar);
            q.setPendingProvider(new tg0(nbbVar, (byte) 28));
            hc1Var.F(q);
            nbbVar.i();
            nbbVar.n = new fc1(hc1Var, (byte) 0);
            gc1 gc1Var = new gc1(new TextPaint(q.getEditText().getPaint()), (byte) 0);
            float lineWidth = q.getLineWidth() * 0.96f;
            nbbVar.u = gc1Var;
            nbbVar.v = lineWidth;
            jc1 jc1Var = this.c;
            if (jc1Var != null) {
                jc1Var.e();
                this.c = null;
            }
            Context context = q.getContext();
            FrameLayout m = hc1Var.m();
            trb n = hc1Var.n();
            cn3 cn3Var = nbbVar.f;
            jc1 jc1Var2 = new jc1(context, m, n, cn3Var == null ? "" : on3.t(cn3Var.t()), new a31(this, q, (byte) 15));
            this.c = jc1Var2;
            this.b.h(hc1Var.E(), hc1Var.D(), new wz6(this, jc1Var2, q, (byte) 14));
        }
    }

    public final void b(nc1 nc1Var) {
        hc1 hc1Var = this.a;
        nc1Var.setPositionProvider(new fc1(hc1Var, (byte) 1));
        nc1Var.setOnEditing(new y0(this, nc1Var, (byte) 12));
        nc1Var.setOnSeek(new df2(hc1Var, (byte) 13));
        nc1Var.setRangeProvider(new pdd(this, (byte) 16));
    }

    public final boolean c() {
        return this.b.f != null && this.a.v() == null;
    }

    public final float d(nc1 nc1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(nc1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(nc1 nc1Var) {
        dc1 dc1Var = this.e;
        p1 p1Var = this.j;
        if (dc1Var != null) {
            dc1Var.b();
            this.e.removeCallbacks(p1Var);
        }
        this.f = nc1Var;
        dc1 dc1Var2 = this.e;
        if (nc1Var == null) {
            if (dc1Var2 != null) {
                dc1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        final byte b = 0;
        if (dc1Var2 == null) {
            dc1 dc1Var3 = new dc1(nc1Var.getContext());
            this.e = dc1Var3;
            dc1Var3.setOnClick(new ngc(this) { // from class: ec1
                public final /* synthetic */ ic1 b;

                {
                    this.b = this;
                }

                @Override // ngc
                public final void a(Object obj) {
                    byte b2 = b;
                    ic1 ic1Var = this.b;
                    switch (b2) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            nc1 nc1Var2 = ic1Var.f;
                            if (nc1Var2 != null && ic1Var.e != null && nc1Var2.x(intValue) != null) {
                                ic1Var.e.b();
                                String charSequence = nc1Var2.getText().toString();
                                ic1Var.i = nc1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                ic1.g(nc1Var2, fArr);
                                kbb w = nc1Var2.G0 ? nc1Var2.w(intValue) : null;
                                if (w != null) {
                                    nc1Var2.E0 = w;
                                    nc1Var2.H0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    nc1Var2.setText(charSequence2);
                                    nc1Var2.H0 = false;
                                    nc1Var2.getEditText().setSelection(nc1Var2.getEditText().length());
                                    ngc ngcVar = nc1Var2.M0;
                                    if (ngcVar != null) {
                                        mc1 mc1Var = nc1Var2.O0;
                                        long j = w.a;
                                        if (mc1Var != null) {
                                            j = Math.max(j, ((ic1) ((pdd) mc1Var).b).a.E());
                                        }
                                        ngcVar.a(Long.valueOf(j));
                                    }
                                    dc1 dc1Var4 = ic1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = nc1Var2.x(-1);
                                    CharSequence x2 = nc1Var2.x(1);
                                    dc1Var4.b();
                                    dc1Var4.K = f;
                                    dc1Var4.L = f2;
                                    dc1Var4.M = f3;
                                    cc1[] cc1VarArr = dc1Var4.a;
                                    cc1 cc1Var = cc1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (cc1 cc1Var2 : cc1VarArr) {
                                        mob mobVar = cc1Var2.h;
                                        cc1Var2.i = mobVar;
                                        cc1Var2.k = mobVar != null;
                                        cc1Var2.j = cc1Var2.e.c;
                                    }
                                    dc1Var4.S = cc1Var.g;
                                    dc1Var4.T = charSequence != null ? charSequence.toString() : "";
                                    cc1VarArr[0].b(x == null ? null : x.toString());
                                    cc1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    dc1Var4.R = cc1Var;
                                    dc1Var4.Q = SystemClock.elapsedRealtime();
                                    dc1Var4.invalidate();
                                    nc1Var2.getEditText().setAlpha(0.0f);
                                    nc1Var2.setSelectionWidth(ic1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            nc1 nc1Var3 = ic1Var.f;
                            if (nc1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    nc1Var3.getEditText().setAlpha(1.0f);
                                    nc1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    nc1Var3.setSelectionWidth(hl.S1(ic1Var.i, nc1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            final byte b2 = 1;
            this.e.setOnSwitchProgress(new ngc(this) { // from class: ec1
                public final /* synthetic */ ic1 b;

                {
                    this.b = this;
                }

                @Override // ngc
                public final void a(Object obj) {
                    byte b22 = b2;
                    ic1 ic1Var = this.b;
                    switch (b22) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            nc1 nc1Var2 = ic1Var.f;
                            if (nc1Var2 != null && ic1Var.e != null && nc1Var2.x(intValue) != null) {
                                ic1Var.e.b();
                                String charSequence = nc1Var2.getText().toString();
                                ic1Var.i = nc1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                ic1.g(nc1Var2, fArr);
                                kbb w = nc1Var2.G0 ? nc1Var2.w(intValue) : null;
                                if (w != null) {
                                    nc1Var2.E0 = w;
                                    nc1Var2.H0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    nc1Var2.setText(charSequence2);
                                    nc1Var2.H0 = false;
                                    nc1Var2.getEditText().setSelection(nc1Var2.getEditText().length());
                                    ngc ngcVar = nc1Var2.M0;
                                    if (ngcVar != null) {
                                        mc1 mc1Var = nc1Var2.O0;
                                        long j = w.a;
                                        if (mc1Var != null) {
                                            j = Math.max(j, ((ic1) ((pdd) mc1Var).b).a.E());
                                        }
                                        ngcVar.a(Long.valueOf(j));
                                    }
                                    dc1 dc1Var4 = ic1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = nc1Var2.x(-1);
                                    CharSequence x2 = nc1Var2.x(1);
                                    dc1Var4.b();
                                    dc1Var4.K = f;
                                    dc1Var4.L = f2;
                                    dc1Var4.M = f3;
                                    cc1[] cc1VarArr = dc1Var4.a;
                                    cc1 cc1Var = cc1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (cc1 cc1Var2 : cc1VarArr) {
                                        mob mobVar = cc1Var2.h;
                                        cc1Var2.i = mobVar;
                                        cc1Var2.k = mobVar != null;
                                        cc1Var2.j = cc1Var2.e.c;
                                    }
                                    dc1Var4.S = cc1Var.g;
                                    dc1Var4.T = charSequence != null ? charSequence.toString() : "";
                                    cc1VarArr[0].b(x == null ? null : x.toString());
                                    cc1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    dc1Var4.R = cc1Var;
                                    dc1Var4.Q = SystemClock.elapsedRealtime();
                                    dc1Var4.invalidate();
                                    nc1Var2.getEditText().setAlpha(0.0f);
                                    nc1Var2.setSelectionWidth(ic1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            nc1 nc1Var3 = ic1Var.f;
                            if (nc1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    nc1Var3.getEditText().setAlpha(1.0f);
                                    nc1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    nc1Var3.setSelectionWidth(hl.S1(ic1Var.i, nc1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.a.y().addView(this.e, rwe.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        p1Var.run();
    }
}
