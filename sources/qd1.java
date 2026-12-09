// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qd1 {
    public final pd1 a;
    public final egb b;
    public rd1 c;
    public Runnable d;
    public ld1 e;
    public vd1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final p1 j = new p1(this, (byte) 14);

    public qd1(File file, pd1 pd1Var) {
        this.a = pd1Var;
        this.b = new egb(new dq4(file.getAbsolutePath(), file, (byte) 27), pd1Var.O(), pd1Var.M(), new ct0(this, (byte) 24));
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

    public static void g(vd1 vd1Var, float[] fArr) {
        Layout layout = vd1Var.getEditText().getLayout();
        float extendedPaddingTop = (layout == null || layout.getLineCount() <= 0) ? r0.getExtendedPaddingTop() : r0.getBaseline() - layout.getLineBaseline(0);
        fArr[0] = ((r0.getCompoundPaddingLeft() + r0.getLeft()) - r0.getScrollX()) - (vd1Var.getWidth() / 2.0f);
        fArr[1] = (r0.getTop() + extendedPaddingTop) - (vd1Var.getHeight() / 2.0f);
        fArr[2] = (r0.getWidth() - r0.getCompoundPaddingLeft()) - r0.getCompoundPaddingRight();
    }

    public final void a() {
        if (c()) {
            pd1 pd1Var = this.a;
            vd1 p = pd1Var.p();
            p.setLoading(true);
            egb egbVar = this.b;
            Objects.requireNonNull(egbVar);
            p.setPendingProvider(new lh0(egbVar, (byte) 29));
            pd1Var.P(p);
            egbVar.i();
            egbVar.n = new nd1(pd1Var, (byte) 0);
            od1 od1Var = new od1(new TextPaint(p.getEditText().getPaint()), (byte) 0);
            float lineWidth = p.getLineWidth() * 0.96f;
            egbVar.u = od1Var;
            egbVar.v = lineWidth;
            rd1 rd1Var = this.c;
            if (rd1Var != null) {
                rd1Var.e();
                this.c = null;
            }
            Context context = p.getContext();
            FrameLayout k = pd1Var.k();
            iwb o = pd1Var.o();
            xo3 xo3Var = egbVar.f;
            rd1 rd1Var2 = new rd1(context, k, o, xo3Var == null ? "" : lp3.t(xo3Var.t()), new i41(this, p, (byte) 16));
            this.c = rd1Var2;
            this.b.h(pd1Var.O(), pd1Var.M(), new j37(this, rd1Var2, p, (byte) 14));
        }
    }

    public final void b(vd1 vd1Var) {
        pd1 pd1Var = this.a;
        vd1Var.setPositionProvider(new nd1(pd1Var, (byte) 1));
        byte b = 13;
        vd1Var.setOnEditing(new y0(this, vd1Var, b));
        vd1Var.setOnSeek(new sg2(pd1Var, b));
        vd1Var.setRangeProvider(new oo6(this));
    }

    public final boolean c() {
        return this.b.f != null && this.a.v() == null;
    }

    public final float d(vd1 vd1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(vd1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(vd1 vd1Var) {
        ld1 ld1Var = this.e;
        p1 p1Var = this.j;
        if (ld1Var != null) {
            ld1Var.b();
            this.e.removeCallbacks(p1Var);
        }
        this.f = vd1Var;
        ld1 ld1Var2 = this.e;
        if (vd1Var == null) {
            if (ld1Var2 != null) {
                ld1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        final byte b = 0;
        if (ld1Var2 == null) {
            ld1 ld1Var3 = new ld1(vd1Var.getContext());
            this.e = ld1Var3;
            ld1Var3.setOnClick(new glc(this) { // from class: md1
                public final /* synthetic */ qd1 b;

                {
                    this.b = this;
                }

                @Override // glc
                public final void a(Object obj) {
                    byte b2 = b;
                    qd1 qd1Var = this.b;
                    switch (b2) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            vd1 vd1Var2 = qd1Var.f;
                            if (vd1Var2 != null && qd1Var.e != null && vd1Var2.x(intValue) != null) {
                                qd1Var.e.b();
                                String charSequence = vd1Var2.getText().toString();
                                qd1Var.i = vd1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                qd1.g(vd1Var2, fArr);
                                bgb w = vd1Var2.G0 ? vd1Var2.w(intValue) : null;
                                if (w != null) {
                                    vd1Var2.E0 = w;
                                    vd1Var2.H0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    vd1Var2.setText(charSequence2);
                                    vd1Var2.H0 = false;
                                    vd1Var2.getEditText().setSelection(vd1Var2.getEditText().length());
                                    glc glcVar = vd1Var2.M0;
                                    if (glcVar != null) {
                                        ud1 ud1Var = vd1Var2.O0;
                                        long j = w.a;
                                        if (ud1Var != null) {
                                            j = Math.max(j, ((qd1) ((oo6) ud1Var).a).a.O());
                                        }
                                        glcVar.a(Long.valueOf(j));
                                    }
                                    ld1 ld1Var4 = qd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = vd1Var2.x(-1);
                                    CharSequence x2 = vd1Var2.x(1);
                                    ld1Var4.b();
                                    ld1Var4.K = f;
                                    ld1Var4.L = f2;
                                    ld1Var4.M = f3;
                                    kd1[] kd1VarArr = ld1Var4.a;
                                    kd1 kd1Var = kd1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (kd1 kd1Var2 : kd1VarArr) {
                                        dtb dtbVar = kd1Var2.h;
                                        kd1Var2.i = dtbVar;
                                        kd1Var2.k = dtbVar != null;
                                        kd1Var2.j = kd1Var2.e.c;
                                    }
                                    ld1Var4.S = kd1Var.g;
                                    ld1Var4.T = charSequence != null ? charSequence.toString() : "";
                                    kd1VarArr[0].b(x == null ? null : x.toString());
                                    kd1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    ld1Var4.R = kd1Var;
                                    ld1Var4.Q = SystemClock.elapsedRealtime();
                                    ld1Var4.invalidate();
                                    vd1Var2.getEditText().setAlpha(0.0f);
                                    vd1Var2.setSelectionWidth(qd1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            vd1 vd1Var3 = qd1Var.f;
                            if (vd1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    vd1Var3.getEditText().setAlpha(1.0f);
                                    vd1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    vd1Var3.setSelectionWidth(bm.U1(qd1Var.i, vd1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            final byte b2 = 1;
            this.e.setOnSwitchProgress(new glc(this) { // from class: md1
                public final /* synthetic */ qd1 b;

                {
                    this.b = this;
                }

                @Override // glc
                public final void a(Object obj) {
                    byte b22 = b2;
                    qd1 qd1Var = this.b;
                    switch (b22) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            vd1 vd1Var2 = qd1Var.f;
                            if (vd1Var2 != null && qd1Var.e != null && vd1Var2.x(intValue) != null) {
                                qd1Var.e.b();
                                String charSequence = vd1Var2.getText().toString();
                                qd1Var.i = vd1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                qd1.g(vd1Var2, fArr);
                                bgb w = vd1Var2.G0 ? vd1Var2.w(intValue) : null;
                                if (w != null) {
                                    vd1Var2.E0 = w;
                                    vd1Var2.H0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    vd1Var2.setText(charSequence2);
                                    vd1Var2.H0 = false;
                                    vd1Var2.getEditText().setSelection(vd1Var2.getEditText().length());
                                    glc glcVar = vd1Var2.M0;
                                    if (glcVar != null) {
                                        ud1 ud1Var = vd1Var2.O0;
                                        long j = w.a;
                                        if (ud1Var != null) {
                                            j = Math.max(j, ((qd1) ((oo6) ud1Var).a).a.O());
                                        }
                                        glcVar.a(Long.valueOf(j));
                                    }
                                    ld1 ld1Var4 = qd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = vd1Var2.x(-1);
                                    CharSequence x2 = vd1Var2.x(1);
                                    ld1Var4.b();
                                    ld1Var4.K = f;
                                    ld1Var4.L = f2;
                                    ld1Var4.M = f3;
                                    kd1[] kd1VarArr = ld1Var4.a;
                                    kd1 kd1Var = kd1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (kd1 kd1Var2 : kd1VarArr) {
                                        dtb dtbVar = kd1Var2.h;
                                        kd1Var2.i = dtbVar;
                                        kd1Var2.k = dtbVar != null;
                                        kd1Var2.j = kd1Var2.e.c;
                                    }
                                    ld1Var4.S = kd1Var.g;
                                    ld1Var4.T = charSequence != null ? charSequence.toString() : "";
                                    kd1VarArr[0].b(x == null ? null : x.toString());
                                    kd1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    ld1Var4.R = kd1Var;
                                    ld1Var4.Q = SystemClock.elapsedRealtime();
                                    ld1Var4.invalidate();
                                    vd1Var2.getEditText().setAlpha(0.0f);
                                    vd1Var2.setSelectionWidth(qd1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            vd1 vd1Var3 = qd1Var.f;
                            if (vd1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    vd1Var3.getEditText().setAlpha(1.0f);
                                    vd1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    vd1Var3.setSelectionWidth(bm.U1(qd1Var.i, vd1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.a.J().addView(this.e, k1f.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        p1Var.run();
    }
}
