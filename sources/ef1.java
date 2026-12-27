// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ef1 {
    public final df1 a;
    public final jrb b;
    public ff1 c;
    public Runnable d;
    public ze1 e;
    public jf1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final o1 j = new o1(this, (byte) 14);

    public ef1(File file, df1 df1Var) {
        this.a = df1Var;
        this.b = new jrb(file, df1Var.v0(), df1Var.a0(), new lu0(this, (byte) 24));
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

    public static void g(jf1 jf1Var, float[] fArr) {
        Layout layout = jf1Var.getEditText().getLayout();
        float extendedPaddingTop = (layout == null || layout.getLineCount() <= 0) ? r0.getExtendedPaddingTop() : r0.getBaseline() - layout.getLineBaseline(0);
        fArr[0] = ((r0.getCompoundPaddingLeft() + r0.getLeft()) - r0.getScrollX()) - (jf1Var.getWidth() / 2.0f);
        fArr[1] = (r0.getTop() + extendedPaddingTop) - (jf1Var.getHeight() / 2.0f);
        fArr[2] = (r0.getWidth() - r0.getCompoundPaddingLeft()) - r0.getCompoundPaddingRight();
    }

    public final void a() {
        if (c()) {
            df1 df1Var = this.a;
            jf1 E = df1Var.E();
            E.setLoading(true);
            jrb jrbVar = this.b;
            Objects.requireNonNull(jrbVar);
            E.setPendingProvider(new ue1(jrbVar, (byte) 1));
            df1Var.y0(E);
            jrbVar.u();
            jrbVar.y = new bf1(df1Var, (byte) 0);
            jrbVar.r(new cf1(new TextPaint(E.getEditText().getPaint()), (byte) 0), E.getLineWidth() * 0.96f, 1);
            ff1 ff1Var = this.c;
            if (ff1Var != null) {
                ff1Var.e();
                this.c = null;
            }
            Context context = E.getContext();
            FrameLayout A = df1Var.A();
            krd B = df1Var.B();
            t63 t63Var = jrbVar.f;
            ff1 ff1Var2 = new ff1(context, A, B, t63Var == null ? "" : nt3.t(t63Var.o()), new b31(this, E, (byte) 18));
            this.c = ff1Var2;
            this.b.t(df1Var.v0(), df1Var.a0(), new ta7(this, ff1Var2, E, (byte) 14));
        }
    }

    public final void b(jf1 jf1Var) {
        df1 df1Var = this.a;
        jf1Var.setPositionProvider(new bf1(df1Var, (byte) 1));
        jf1Var.setOnEditing(new x0(this, jf1Var, (byte) 14));
        jf1Var.setOnSeek(new yi2(df1Var, (byte) 12));
        jf1Var.setRangeProvider(new mgf(this, (byte) 15));
    }

    public final boolean c() {
        return this.b.f != null && this.a.N() == null;
    }

    public final float d(jf1 jf1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(jf1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(jf1 jf1Var) {
        ze1 ze1Var = this.e;
        o1 o1Var = this.j;
        if (ze1Var != null) {
            ze1Var.b();
            this.e.removeCallbacks(o1Var);
        }
        this.f = jf1Var;
        ze1 ze1Var2 = this.e;
        if (jf1Var == null) {
            if (ze1Var2 != null) {
                ze1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        final byte b = 0;
        if (ze1Var2 == null) {
            ze1 ze1Var3 = new ze1(jf1Var.getContext());
            this.e = ze1Var3;
            ze1Var3.setOnClick(new qhe(this) { // from class: af1
                public final /* synthetic */ ef1 b;

                {
                    this.b = this;
                }

                @Override // qhe
                public final void a(Object obj) {
                    byte b2 = b;
                    ef1 ef1Var = this.b;
                    switch (b2) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            jf1 jf1Var2 = ef1Var.f;
                            if (jf1Var2 != null && ef1Var.e != null && jf1Var2.x(intValue) != null) {
                                ef1Var.e.b();
                                String charSequence = jf1Var2.getText().toString();
                                ef1Var.i = jf1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                ef1.g(jf1Var2, fArr);
                                grb w = jf1Var2.J0 ? jf1Var2.w(intValue) : null;
                                if (w != null) {
                                    jf1Var2.H0 = w;
                                    jf1Var2.K0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    jf1Var2.setText(charSequence2);
                                    jf1Var2.K0 = false;
                                    jf1Var2.getEditText().setSelection(jf1Var2.getEditText().length());
                                    qhe qheVar = jf1Var2.P0;
                                    if (qheVar != null) {
                                        if1 if1Var = jf1Var2.R0;
                                        long j = w.a;
                                        if (if1Var != null) {
                                            j = Math.max(j, ((ef1) ((mgf) if1Var).b).a.v0());
                                        }
                                        qheVar.a(Long.valueOf(j));
                                    }
                                    ze1 ze1Var4 = ef1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = jf1Var2.x(-1);
                                    CharSequence x2 = jf1Var2.x(1);
                                    ze1Var4.b();
                                    ze1Var4.N = f;
                                    ze1Var4.O = f2;
                                    ze1Var4.P = f3;
                                    ye1[] ye1VarArr = ze1Var4.a;
                                    ye1 ye1Var = ye1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (ye1 ye1Var2 : ye1VarArr) {
                                        eod eodVar = ye1Var2.h;
                                        ye1Var2.i = eodVar;
                                        ye1Var2.k = eodVar != null;
                                        ye1Var2.j = ye1Var2.e.c;
                                    }
                                    ze1Var4.V = ye1Var.g;
                                    ze1Var4.W = charSequence != null ? charSequence.toString() : "";
                                    ye1VarArr[0].b(x == null ? null : x.toString());
                                    ye1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    ze1Var4.U = ye1Var;
                                    ze1Var4.T = SystemClock.elapsedRealtime();
                                    ze1Var4.invalidate();
                                    jf1Var2.getEditText().setAlpha(0.0f);
                                    jf1Var2.setSelectionWidth(ef1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            jf1 jf1Var3 = ef1Var.f;
                            if (jf1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    jf1Var3.getEditText().setAlpha(1.0f);
                                    jf1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    jf1Var3.setSelectionWidth(an.V1(ef1Var.i, jf1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            final byte b2 = 1;
            this.e.setOnSwitchProgress(new qhe(this) { // from class: af1
                public final /* synthetic */ ef1 b;

                {
                    this.b = this;
                }

                @Override // qhe
                public final void a(Object obj) {
                    byte b22 = b2;
                    ef1 ef1Var = this.b;
                    switch (b22) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            jf1 jf1Var2 = ef1Var.f;
                            if (jf1Var2 != null && ef1Var.e != null && jf1Var2.x(intValue) != null) {
                                ef1Var.e.b();
                                String charSequence = jf1Var2.getText().toString();
                                ef1Var.i = jf1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                ef1.g(jf1Var2, fArr);
                                grb w = jf1Var2.J0 ? jf1Var2.w(intValue) : null;
                                if (w != null) {
                                    jf1Var2.H0 = w;
                                    jf1Var2.K0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    jf1Var2.setText(charSequence2);
                                    jf1Var2.K0 = false;
                                    jf1Var2.getEditText().setSelection(jf1Var2.getEditText().length());
                                    qhe qheVar = jf1Var2.P0;
                                    if (qheVar != null) {
                                        if1 if1Var = jf1Var2.R0;
                                        long j = w.a;
                                        if (if1Var != null) {
                                            j = Math.max(j, ((ef1) ((mgf) if1Var).b).a.v0());
                                        }
                                        qheVar.a(Long.valueOf(j));
                                    }
                                    ze1 ze1Var4 = ef1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = jf1Var2.x(-1);
                                    CharSequence x2 = jf1Var2.x(1);
                                    ze1Var4.b();
                                    ze1Var4.N = f;
                                    ze1Var4.O = f2;
                                    ze1Var4.P = f3;
                                    ye1[] ye1VarArr = ze1Var4.a;
                                    ye1 ye1Var = ye1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (ye1 ye1Var2 : ye1VarArr) {
                                        eod eodVar = ye1Var2.h;
                                        ye1Var2.i = eodVar;
                                        ye1Var2.k = eodVar != null;
                                        ye1Var2.j = ye1Var2.e.c;
                                    }
                                    ze1Var4.V = ye1Var.g;
                                    ze1Var4.W = charSequence != null ? charSequence.toString() : "";
                                    ye1VarArr[0].b(x == null ? null : x.toString());
                                    ye1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    ze1Var4.U = ye1Var;
                                    ze1Var4.T = SystemClock.elapsedRealtime();
                                    ze1Var4.invalidate();
                                    jf1Var2.getEditText().setAlpha(0.0f);
                                    jf1Var2.setSelectionWidth(ef1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            jf1 jf1Var3 = ef1Var.f;
                            if (jf1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    jf1Var3.getEditText().setAlpha(1.0f);
                                    jf1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    jf1Var3.setSelectionWidth(an.V1(ef1Var.i, jf1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.a.W().addView(this.e, tzg.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        o1Var.run();
    }
}
