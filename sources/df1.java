// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class df1 {
    public final cf1 a;
    public final kqb b;
    public ef1 c;
    public Runnable d;
    public ye1 e;
    public if1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final o1 j = new o1(this, (byte) 14);

    public df1(File file, cf1 cf1Var) {
        this.a = cf1Var;
        this.b = new kqb(file, cf1Var.x0(), cf1Var.a0(), new lu0(this, (byte) 24));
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

    public static void g(if1 if1Var, float[] fArr) {
        Layout layout = if1Var.getEditText().getLayout();
        float extendedPaddingTop = (layout == null || layout.getLineCount() <= 0) ? r0.getExtendedPaddingTop() : r0.getBaseline() - layout.getLineBaseline(0);
        fArr[0] = ((r0.getCompoundPaddingLeft() + r0.getLeft()) - r0.getScrollX()) - (if1Var.getWidth() / 2.0f);
        fArr[1] = (r0.getTop() + extendedPaddingTop) - (if1Var.getHeight() / 2.0f);
        fArr[2] = (r0.getWidth() - r0.getCompoundPaddingLeft()) - r0.getCompoundPaddingRight();
    }

    public final void a() {
        if (c()) {
            cf1 cf1Var = this.a;
            if1 E = cf1Var.E();
            E.setLoading(true);
            kqb kqbVar = this.b;
            Objects.requireNonNull(kqbVar);
            E.setPendingProvider(new te1(kqbVar, (byte) 1));
            cf1Var.y0(E);
            kqbVar.u();
            kqbVar.y = new af1(cf1Var, (byte) 0);
            kqbVar.r(new bf1(new TextPaint(E.getEditText().getPaint()), (byte) 0), E.getLineWidth() * 0.96f, 1);
            ef1 ef1Var = this.c;
            if (ef1Var != null) {
                ef1Var.e();
                this.c = null;
            }
            Context context = E.getContext();
            FrameLayout A = cf1Var.A();
            bqd B = cf1Var.B();
            s63 s63Var = kqbVar.f;
            ef1 ef1Var2 = new ef1(context, A, B, s63Var == null ? "" : mt3.t(s63Var.o()), new a31(this, E, (byte) 18));
            this.c = ef1Var2;
            this.b.t(cf1Var.x0(), cf1Var.a0(), new fa7(this, ef1Var2, E, (byte) 14));
        }
    }

    public final void b(if1 if1Var) {
        cf1 cf1Var = this.a;
        if1Var.setPositionProvider(new af1(cf1Var, (byte) 1));
        if1Var.setOnEditing(new x0(this, if1Var, (byte) 14));
        if1Var.setOnSeek(new xi2(cf1Var, (byte) 12));
        if1Var.setRangeProvider(new xef(this, (byte) 15));
    }

    public final boolean c() {
        return this.b.f != null && this.a.N() == null;
    }

    public final float d(if1 if1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(if1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(if1 if1Var) {
        ye1 ye1Var = this.e;
        o1 o1Var = this.j;
        if (ye1Var != null) {
            ye1Var.b();
            this.e.removeCallbacks(o1Var);
        }
        this.f = if1Var;
        ye1 ye1Var2 = this.e;
        if (if1Var == null) {
            if (ye1Var2 != null) {
                ye1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        final byte b = 0;
        if (ye1Var2 == null) {
            ye1 ye1Var3 = new ye1(if1Var.getContext());
            this.e = ye1Var3;
            ye1Var3.setOnClick(new ege(this) { // from class: ze1
                public final /* synthetic */ df1 b;

                {
                    this.b = this;
                }

                @Override // ege
                public final void a(Object obj) {
                    byte b2 = b;
                    df1 df1Var = this.b;
                    switch (b2) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            if1 if1Var2 = df1Var.f;
                            if (if1Var2 != null && df1Var.e != null && if1Var2.x(intValue) != null) {
                                df1Var.e.b();
                                String charSequence = if1Var2.getText().toString();
                                df1Var.i = if1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                df1.g(if1Var2, fArr);
                                hqb w = if1Var2.J0 ? if1Var2.w(intValue) : null;
                                if (w != null) {
                                    if1Var2.H0 = w;
                                    if1Var2.K0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    if1Var2.setText(charSequence2);
                                    if1Var2.K0 = false;
                                    if1Var2.getEditText().setSelection(if1Var2.getEditText().length());
                                    ege egeVar = if1Var2.P0;
                                    if (egeVar != null) {
                                        hf1 hf1Var = if1Var2.R0;
                                        long j = w.a;
                                        if (hf1Var != null) {
                                            j = Math.max(j, ((df1) ((xef) hf1Var).b).a.x0());
                                        }
                                        egeVar.a(Long.valueOf(j));
                                    }
                                    ye1 ye1Var4 = df1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = if1Var2.x(-1);
                                    CharSequence x2 = if1Var2.x(1);
                                    ye1Var4.b();
                                    ye1Var4.N = f;
                                    ye1Var4.O = f2;
                                    ye1Var4.P = f3;
                                    xe1[] xe1VarArr = ye1Var4.a;
                                    xe1 xe1Var = xe1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (xe1 xe1Var2 : xe1VarArr) {
                                        vmd vmdVar = xe1Var2.h;
                                        xe1Var2.i = vmdVar;
                                        xe1Var2.k = vmdVar != null;
                                        xe1Var2.j = xe1Var2.e.c;
                                    }
                                    ye1Var4.V = xe1Var.g;
                                    ye1Var4.W = charSequence != null ? charSequence.toString() : "";
                                    xe1VarArr[0].b(x == null ? null : x.toString());
                                    xe1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    ye1Var4.U = xe1Var;
                                    ye1Var4.T = SystemClock.elapsedRealtime();
                                    ye1Var4.invalidate();
                                    if1Var2.getEditText().setAlpha(0.0f);
                                    if1Var2.setSelectionWidth(df1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            if1 if1Var3 = df1Var.f;
                            if (if1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    if1Var3.getEditText().setAlpha(1.0f);
                                    if1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    if1Var3.setSelectionWidth(an.V1(df1Var.i, if1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            final byte b2 = 1;
            this.e.setOnSwitchProgress(new ege(this) { // from class: ze1
                public final /* synthetic */ df1 b;

                {
                    this.b = this;
                }

                @Override // ege
                public final void a(Object obj) {
                    byte b22 = b2;
                    df1 df1Var = this.b;
                    switch (b22) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            if1 if1Var2 = df1Var.f;
                            if (if1Var2 != null && df1Var.e != null && if1Var2.x(intValue) != null) {
                                df1Var.e.b();
                                String charSequence = if1Var2.getText().toString();
                                df1Var.i = if1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                df1.g(if1Var2, fArr);
                                hqb w = if1Var2.J0 ? if1Var2.w(intValue) : null;
                                if (w != null) {
                                    if1Var2.H0 = w;
                                    if1Var2.K0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    if1Var2.setText(charSequence2);
                                    if1Var2.K0 = false;
                                    if1Var2.getEditText().setSelection(if1Var2.getEditText().length());
                                    ege egeVar = if1Var2.P0;
                                    if (egeVar != null) {
                                        hf1 hf1Var = if1Var2.R0;
                                        long j = w.a;
                                        if (hf1Var != null) {
                                            j = Math.max(j, ((df1) ((xef) hf1Var).b).a.x0());
                                        }
                                        egeVar.a(Long.valueOf(j));
                                    }
                                    ye1 ye1Var4 = df1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = if1Var2.x(-1);
                                    CharSequence x2 = if1Var2.x(1);
                                    ye1Var4.b();
                                    ye1Var4.N = f;
                                    ye1Var4.O = f2;
                                    ye1Var4.P = f3;
                                    xe1[] xe1VarArr = ye1Var4.a;
                                    xe1 xe1Var = xe1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (xe1 xe1Var2 : xe1VarArr) {
                                        vmd vmdVar = xe1Var2.h;
                                        xe1Var2.i = vmdVar;
                                        xe1Var2.k = vmdVar != null;
                                        xe1Var2.j = xe1Var2.e.c;
                                    }
                                    ye1Var4.V = xe1Var.g;
                                    ye1Var4.W = charSequence != null ? charSequence.toString() : "";
                                    xe1VarArr[0].b(x == null ? null : x.toString());
                                    xe1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    ye1Var4.U = xe1Var;
                                    ye1Var4.T = SystemClock.elapsedRealtime();
                                    ye1Var4.invalidate();
                                    if1Var2.getEditText().setAlpha(0.0f);
                                    if1Var2.setSelectionWidth(df1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            if1 if1Var3 = df1Var.f;
                            if (if1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    if1Var3.getEditText().setAlpha(1.0f);
                                    if1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    if1Var3.setSelectionWidth(an.V1(df1Var.i, if1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.a.W().addView(this.e, hyg.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        o1Var.run();
    }
}
