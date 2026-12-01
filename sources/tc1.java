// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class tc1 {
    public final sc1 a;
    public final scb b;
    public uc1 c;
    public Runnable d;
    public oc1 e;
    public yc1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final p1 j = new p1(this, (byte) 14);

    public tc1(File file, sc1 sc1Var) {
        this.a = sc1Var;
        this.b = new scb(new zo4(file.getAbsolutePath(), file, (byte) 29), sc1Var.D(), sc1Var.y(), new gs0(this, (byte) 22));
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

    public static void g(yc1 yc1Var, float[] fArr) {
        Layout layout = yc1Var.getEditText().getLayout();
        float extendedPaddingTop = (layout == null || layout.getLineCount() <= 0) ? r0.getExtendedPaddingTop() : r0.getBaseline() - layout.getLineBaseline(0);
        fArr[0] = ((r0.getCompoundPaddingLeft() + r0.getLeft()) - r0.getScrollX()) - (yc1Var.getWidth() / 2.0f);
        fArr[1] = (r0.getTop() + extendedPaddingTop) - (yc1Var.getHeight() / 2.0f);
        fArr[2] = (r0.getWidth() - r0.getCompoundPaddingLeft()) - r0.getCompoundPaddingRight();
    }

    public final void a() {
        if (c()) {
            sc1 sc1Var = this.a;
            yc1 m = sc1Var.m();
            m.setLoading(true);
            scb scbVar = this.b;
            Objects.requireNonNull(scbVar);
            m.setPendingProvider(new ng0(scbVar, (byte) 29));
            sc1Var.F(m);
            scbVar.i();
            scbVar.n = new qc1(sc1Var, (byte) 0);
            rc1 rc1Var = new rc1(new TextPaint(m.getEditText().getPaint()), (byte) 0);
            float lineWidth = m.getLineWidth() * 0.96f;
            scbVar.u = rc1Var;
            scbVar.v = lineWidth;
            uc1 uc1Var = this.c;
            if (uc1Var != null) {
                uc1Var.e();
                this.c = null;
            }
            Context context = m.getContext();
            FrameLayout j = sc1Var.j();
            atb l = sc1Var.l();
            un3 un3Var = scbVar.f;
            uc1 uc1Var2 = new uc1(context, j, l, un3Var == null ? "" : ho3.t(un3Var.u()), new l31(this, m, (byte) 15));
            this.c = uc1Var2;
            this.b.h(sc1Var.D(), sc1Var.y(), new u07(this, uc1Var2, m, (byte) 14));
        }
    }

    public final void b(yc1 yc1Var) {
        sc1 sc1Var = this.a;
        yc1Var.setPositionProvider(new qc1(sc1Var, (byte) 1));
        yc1Var.setOnEditing(new y0(this, yc1Var, (byte) 12));
        yc1Var.setOnSeek(new wf2(sc1Var, (byte) 13));
        yc1Var.setRangeProvider(new sed(this));
    }

    public final boolean c() {
        return this.b.f != null && this.a.p() == null;
    }

    public final float d(yc1 yc1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(yc1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(yc1 yc1Var) {
        oc1 oc1Var = this.e;
        p1 p1Var = this.j;
        if (oc1Var != null) {
            oc1Var.b();
            this.e.removeCallbacks(p1Var);
        }
        this.f = yc1Var;
        oc1 oc1Var2 = this.e;
        if (yc1Var == null) {
            if (oc1Var2 != null) {
                oc1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        final byte b = 0;
        if (oc1Var2 == null) {
            oc1 oc1Var3 = new oc1(yc1Var.getContext());
            this.e = oc1Var3;
            oc1Var3.setOnClick(new vhc(this) { // from class: pc1
                public final /* synthetic */ tc1 b;

                {
                    this.b = this;
                }

                @Override // vhc
                public final void a(Object obj) {
                    byte b2 = b;
                    tc1 tc1Var = this.b;
                    switch (b2) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            yc1 yc1Var2 = tc1Var.f;
                            if (yc1Var2 != null && tc1Var.e != null && yc1Var2.x(intValue) != null) {
                                tc1Var.e.b();
                                String charSequence = yc1Var2.getText().toString();
                                tc1Var.i = yc1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                tc1.g(yc1Var2, fArr);
                                pcb w = yc1Var2.G0 ? yc1Var2.w(intValue) : null;
                                if (w != null) {
                                    yc1Var2.E0 = w;
                                    yc1Var2.H0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    yc1Var2.setText(charSequence2);
                                    yc1Var2.H0 = false;
                                    yc1Var2.getEditText().setSelection(yc1Var2.getEditText().length());
                                    vhc vhcVar = yc1Var2.M0;
                                    if (vhcVar != null) {
                                        xc1 xc1Var = yc1Var2.O0;
                                        long j = w.a;
                                        if (xc1Var != null) {
                                            j = Math.max(j, ((tc1) ((sed) xc1Var).a).a.D());
                                        }
                                        vhcVar.a(Long.valueOf(j));
                                    }
                                    oc1 oc1Var4 = tc1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = yc1Var2.x(-1);
                                    CharSequence x2 = yc1Var2.x(1);
                                    oc1Var4.b();
                                    oc1Var4.K = f;
                                    oc1Var4.L = f2;
                                    oc1Var4.M = f3;
                                    nc1[] nc1VarArr = oc1Var4.a;
                                    nc1 nc1Var = nc1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (nc1 nc1Var2 : nc1VarArr) {
                                        upb upbVar = nc1Var2.h;
                                        nc1Var2.i = upbVar;
                                        nc1Var2.k = upbVar != null;
                                        nc1Var2.j = nc1Var2.e.c;
                                    }
                                    oc1Var4.S = nc1Var.g;
                                    oc1Var4.T = charSequence != null ? charSequence.toString() : "";
                                    nc1VarArr[0].b(x == null ? null : x.toString());
                                    nc1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    oc1Var4.R = nc1Var;
                                    oc1Var4.Q = SystemClock.elapsedRealtime();
                                    oc1Var4.invalidate();
                                    yc1Var2.getEditText().setAlpha(0.0f);
                                    yc1Var2.setSelectionWidth(tc1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            yc1 yc1Var3 = tc1Var.f;
                            if (yc1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    yc1Var3.getEditText().setAlpha(1.0f);
                                    yc1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    yc1Var3.setSelectionWidth(gl.S1(tc1Var.i, yc1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            final byte b2 = 1;
            this.e.setOnSwitchProgress(new vhc(this) { // from class: pc1
                public final /* synthetic */ tc1 b;

                {
                    this.b = this;
                }

                @Override // vhc
                public final void a(Object obj) {
                    byte b22 = b2;
                    tc1 tc1Var = this.b;
                    switch (b22) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            yc1 yc1Var2 = tc1Var.f;
                            if (yc1Var2 != null && tc1Var.e != null && yc1Var2.x(intValue) != null) {
                                tc1Var.e.b();
                                String charSequence = yc1Var2.getText().toString();
                                tc1Var.i = yc1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                tc1.g(yc1Var2, fArr);
                                pcb w = yc1Var2.G0 ? yc1Var2.w(intValue) : null;
                                if (w != null) {
                                    yc1Var2.E0 = w;
                                    yc1Var2.H0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    yc1Var2.setText(charSequence2);
                                    yc1Var2.H0 = false;
                                    yc1Var2.getEditText().setSelection(yc1Var2.getEditText().length());
                                    vhc vhcVar = yc1Var2.M0;
                                    if (vhcVar != null) {
                                        xc1 xc1Var = yc1Var2.O0;
                                        long j = w.a;
                                        if (xc1Var != null) {
                                            j = Math.max(j, ((tc1) ((sed) xc1Var).a).a.D());
                                        }
                                        vhcVar.a(Long.valueOf(j));
                                    }
                                    oc1 oc1Var4 = tc1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = yc1Var2.x(-1);
                                    CharSequence x2 = yc1Var2.x(1);
                                    oc1Var4.b();
                                    oc1Var4.K = f;
                                    oc1Var4.L = f2;
                                    oc1Var4.M = f3;
                                    nc1[] nc1VarArr = oc1Var4.a;
                                    nc1 nc1Var = nc1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (nc1 nc1Var2 : nc1VarArr) {
                                        upb upbVar = nc1Var2.h;
                                        nc1Var2.i = upbVar;
                                        nc1Var2.k = upbVar != null;
                                        nc1Var2.j = nc1Var2.e.c;
                                    }
                                    oc1Var4.S = nc1Var.g;
                                    oc1Var4.T = charSequence != null ? charSequence.toString() : "";
                                    nc1VarArr[0].b(x == null ? null : x.toString());
                                    nc1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    oc1Var4.R = nc1Var;
                                    oc1Var4.Q = SystemClock.elapsedRealtime();
                                    oc1Var4.invalidate();
                                    yc1Var2.getEditText().setAlpha(0.0f);
                                    yc1Var2.setSelectionWidth(tc1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            yc1 yc1Var3 = tc1Var.f;
                            if (yc1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    yc1Var3.getEditText().setAlpha(1.0f);
                                    yc1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    yc1Var3.setSelectionWidth(gl.S1(tc1Var.i, yc1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.a.t().addView(this.e, vxe.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        p1Var.run();
    }
}
