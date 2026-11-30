// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ic1 {
    public final hc1 a;
    public final gab b;
    public ce4 c;
    public Runnable d;
    public dc1 e;
    public mc1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final p1 j = new p1(this, 13);

    public ic1(File file, hc1 hc1Var) {
        this.a = hc1Var;
        this.b = new gab(new z9b(file.getAbsolutePath(), file, (byte) 0), hc1Var.J(), hc1Var.G(), new fv0(this, (byte) 20));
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

    public static void g(mc1 mc1Var, float[] fArr) {
        Layout layout = mc1Var.getEditText().getLayout();
        float extendedPaddingTop = (layout == null || layout.getLineCount() <= 0) ? r0.getExtendedPaddingTop() : r0.getBaseline() - layout.getLineBaseline(0);
        fArr[0] = ((r0.getCompoundPaddingLeft() + r0.getLeft()) - r0.getScrollX()) - (mc1Var.getWidth() / 2.0f);
        fArr[1] = (r0.getTop() + extendedPaddingTop) - (mc1Var.getHeight() / 2.0f);
        fArr[2] = (r0.getWidth() - r0.getCompoundPaddingLeft()) - r0.getCompoundPaddingRight();
    }

    public final void a() {
        if (c()) {
            hc1 hc1Var = this.a;
            mc1 t = hc1Var.t();
            t.setLoading(true);
            gab gabVar = this.b;
            Objects.requireNonNull(gabVar);
            t.setPendingProvider(new tg0(gabVar, (byte) 29));
            hc1Var.K(t);
            gabVar.i();
            gabVar.n = new fc1(hc1Var, (byte) 0);
            gc1 gc1Var = new gc1(new TextPaint(t.getEditText().getPaint()), (byte) 0);
            float lineWidth = t.getLineWidth() * 0.96f;
            gabVar.u = gc1Var;
            gabVar.v = lineWidth;
            ce4 ce4Var = this.c;
            if (ce4Var != null) {
                ce4Var.f = null;
                w21 w21Var = (w21) ce4Var.g;
                if (w21Var != null) {
                    w21Var.b();
                    ce4Var.g = null;
                }
                this.c = null;
            }
            Context context = t.getContext();
            FrameLayout m = hc1Var.m();
            kqb r = hc1Var.r();
            zm3 zm3Var = gabVar.f;
            ce4 ce4Var2 = new ce4(context, m, r, zm3Var == null ? "" : ln3.t(zm3Var.t()), new a31(this, t, (byte) 15));
            this.c = ce4Var2;
            this.b.h(hc1Var.J(), hc1Var.G(), new vy6(this, ce4Var2, t, (byte) 14));
        }
    }

    public final void b(mc1 mc1Var) {
        hc1 hc1Var = this.a;
        mc1Var.setPositionProvider(new fc1(hc1Var, (byte) 1));
        mc1Var.setOnEditing(new y0(this, mc1Var, (byte) 12));
        mc1Var.setOnSeek(new cf2(hc1Var, (byte) 13));
        mc1Var.setRangeProvider(new wbd(this, (byte) 16));
    }

    public final boolean c() {
        return this.b.f != null && this.a.w() == null;
    }

    public final float d(mc1 mc1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(mc1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(mc1 mc1Var) {
        dc1 dc1Var = this.e;
        p1 p1Var = this.j;
        if (dc1Var != null) {
            dc1Var.b();
            this.e.removeCallbacks(p1Var);
        }
        this.f = mc1Var;
        dc1 dc1Var2 = this.e;
        if (mc1Var == null) {
            if (dc1Var2 != null) {
                dc1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        final byte b = 0;
        if (dc1Var2 == null) {
            dc1 dc1Var3 = new dc1(mc1Var.getContext());
            this.e = dc1Var3;
            dc1Var3.setOnClick(new gfc(this) { // from class: ec1
                public final /* synthetic */ ic1 b;

                {
                    this.b = this;
                }

                @Override // gfc
                public final void a(Object obj) {
                    byte b2 = b;
                    ic1 ic1Var = this.b;
                    switch (b2) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            mc1 mc1Var2 = ic1Var.f;
                            if (mc1Var2 != null && ic1Var.e != null && mc1Var2.x(intValue) != null) {
                                ic1Var.e.b();
                                String charSequence = mc1Var2.getText().toString();
                                ic1Var.i = mc1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                ic1.g(mc1Var2, fArr);
                                dab w = mc1Var2.G0 ? mc1Var2.w(intValue) : null;
                                if (w != null) {
                                    mc1Var2.E0 = w;
                                    mc1Var2.H0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    mc1Var2.setText(charSequence2);
                                    mc1Var2.H0 = false;
                                    mc1Var2.getEditText().setSelection(mc1Var2.getEditText().length());
                                    gfc gfcVar = mc1Var2.M0;
                                    if (gfcVar != null) {
                                        lc1 lc1Var = mc1Var2.O0;
                                        long j = w.a;
                                        if (lc1Var != null) {
                                            j = Math.max(j, ((ic1) ((wbd) lc1Var).b).a.J());
                                        }
                                        gfcVar.a(Long.valueOf(j));
                                    }
                                    dc1 dc1Var4 = ic1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = mc1Var2.x(-1);
                                    CharSequence x2 = mc1Var2.x(1);
                                    dc1Var4.b();
                                    dc1Var4.K = f;
                                    dc1Var4.L = f2;
                                    dc1Var4.M = f3;
                                    cc1[] cc1VarArr = dc1Var4.a;
                                    cc1 cc1Var = cc1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (cc1 cc1Var2 : cc1VarArr) {
                                        enb enbVar = cc1Var2.h;
                                        cc1Var2.i = enbVar;
                                        cc1Var2.k = enbVar != null;
                                        cc1Var2.j = cc1Var2.e.c;
                                    }
                                    dc1Var4.S = cc1Var.g;
                                    dc1Var4.T = charSequence != null ? charSequence.toString() : "";
                                    cc1VarArr[0].b(x == null ? null : x.toString());
                                    cc1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    dc1Var4.R = cc1Var;
                                    dc1Var4.Q = SystemClock.elapsedRealtime();
                                    dc1Var4.invalidate();
                                    mc1Var2.getEditText().setAlpha(0.0f);
                                    mc1Var2.setSelectionWidth(ic1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            mc1 mc1Var3 = ic1Var.f;
                            if (mc1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    mc1Var3.getEditText().setAlpha(1.0f);
                                    mc1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    mc1Var3.setSelectionWidth(gl.S1(ic1Var.i, mc1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            final byte b2 = 1;
            this.e.setOnSwitchProgress(new gfc(this) { // from class: ec1
                public final /* synthetic */ ic1 b;

                {
                    this.b = this;
                }

                @Override // gfc
                public final void a(Object obj) {
                    byte b22 = b2;
                    ic1 ic1Var = this.b;
                    switch (b22) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            mc1 mc1Var2 = ic1Var.f;
                            if (mc1Var2 != null && ic1Var.e != null && mc1Var2.x(intValue) != null) {
                                ic1Var.e.b();
                                String charSequence = mc1Var2.getText().toString();
                                ic1Var.i = mc1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                ic1.g(mc1Var2, fArr);
                                dab w = mc1Var2.G0 ? mc1Var2.w(intValue) : null;
                                if (w != null) {
                                    mc1Var2.E0 = w;
                                    mc1Var2.H0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    mc1Var2.setText(charSequence2);
                                    mc1Var2.H0 = false;
                                    mc1Var2.getEditText().setSelection(mc1Var2.getEditText().length());
                                    gfc gfcVar = mc1Var2.M0;
                                    if (gfcVar != null) {
                                        lc1 lc1Var = mc1Var2.O0;
                                        long j = w.a;
                                        if (lc1Var != null) {
                                            j = Math.max(j, ((ic1) ((wbd) lc1Var).b).a.J());
                                        }
                                        gfcVar.a(Long.valueOf(j));
                                    }
                                    dc1 dc1Var4 = ic1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = mc1Var2.x(-1);
                                    CharSequence x2 = mc1Var2.x(1);
                                    dc1Var4.b();
                                    dc1Var4.K = f;
                                    dc1Var4.L = f2;
                                    dc1Var4.M = f3;
                                    cc1[] cc1VarArr = dc1Var4.a;
                                    cc1 cc1Var = cc1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (cc1 cc1Var2 : cc1VarArr) {
                                        enb enbVar = cc1Var2.h;
                                        cc1Var2.i = enbVar;
                                        cc1Var2.k = enbVar != null;
                                        cc1Var2.j = cc1Var2.e.c;
                                    }
                                    dc1Var4.S = cc1Var.g;
                                    dc1Var4.T = charSequence != null ? charSequence.toString() : "";
                                    cc1VarArr[0].b(x == null ? null : x.toString());
                                    cc1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    dc1Var4.R = cc1Var;
                                    dc1Var4.Q = SystemClock.elapsedRealtime();
                                    dc1Var4.invalidate();
                                    mc1Var2.getEditText().setAlpha(0.0f);
                                    mc1Var2.setSelectionWidth(ic1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            mc1 mc1Var3 = ic1Var.f;
                            if (mc1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    mc1Var3.getEditText().setAlpha(1.0f);
                                    mc1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    mc1Var3.setSelectionWidth(gl.S1(ic1Var.i, mc1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.a.D().addView(this.e, que.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        p1Var.run();
    }
}
