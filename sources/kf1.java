// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kf1 {
    public final jf1 a;
    public final qrb b;
    public lf1 c;
    public Runnable d;
    public ff1 e;
    public pf1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final o1 j = new o1(this, (byte) 14);

    public kf1(File file, jf1 jf1Var) {
        this.a = jf1Var;
        this.b = new qrb(file, jf1Var.k0(), jf1Var.X(), new qu0(this, (byte) 24));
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

    public static void g(pf1 pf1Var, float[] fArr) {
        Layout layout = pf1Var.getEditText().getLayout();
        float extendedPaddingTop = (layout == null || layout.getLineCount() <= 0) ? r0.getExtendedPaddingTop() : r0.getBaseline() - layout.getLineBaseline(0);
        fArr[0] = ((r0.getCompoundPaddingLeft() + r0.getLeft()) - r0.getScrollX()) - (pf1Var.getWidth() / 2.0f);
        fArr[1] = (r0.getTop() + extendedPaddingTop) - (pf1Var.getHeight() / 2.0f);
        fArr[2] = (r0.getWidth() - r0.getCompoundPaddingLeft()) - r0.getCompoundPaddingRight();
    }

    public final void a() {
        if (c()) {
            jf1 jf1Var = this.a;
            pf1 A = jf1Var.A();
            A.setLoading(true);
            qrb qrbVar = this.b;
            Objects.requireNonNull(qrbVar);
            A.setPendingProvider(new af1(qrbVar, (byte) 1));
            jf1Var.o0(A);
            qrbVar.u();
            qrbVar.y = new hf1(jf1Var, (byte) 0);
            qrbVar.r(new if1(new TextPaint(A.getEditText().getPaint()), (byte) 0), A.getLineWidth() * 0.96f, 1);
            lf1 lf1Var = this.c;
            if (lf1Var != null) {
                lf1Var.e();
                this.c = null;
            }
            Context context = A.getContext();
            FrameLayout t = jf1Var.t();
            h8c u = jf1Var.u();
            b73 b73Var = qrbVar.f;
            lf1 lf1Var2 = new lf1(context, t, u, b73Var == null ? "" : ut3.t(b73Var.o()), new h31(this, A, (byte) 18));
            this.c = lf1Var2;
            this.b.t(jf1Var.k0(), jf1Var.X(), new bb7(this, lf1Var2, A, (byte) 14));
        }
    }

    public final void b(pf1 pf1Var) {
        jf1 jf1Var = this.a;
        pf1Var.setPositionProvider(new hf1(jf1Var, (byte) 1));
        pf1Var.setOnEditing(new x0(this, pf1Var, (byte) 14));
        pf1Var.setOnSeek(new hj2(jf1Var, (byte) 12));
        pf1Var.setRangeProvider(new fxd(this, (byte) 15));
    }

    public final boolean c() {
        return this.b.f != null && this.a.F() == null;
    }

    public final float d(pf1 pf1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(pf1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(pf1 pf1Var) {
        ff1 ff1Var = this.e;
        o1 o1Var = this.j;
        if (ff1Var != null) {
            ff1Var.b();
            this.e.removeCallbacks(o1Var);
        }
        this.f = pf1Var;
        ff1 ff1Var2 = this.e;
        if (pf1Var == null) {
            if (ff1Var2 != null) {
                ff1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        final byte b = 0;
        if (ff1Var2 == null) {
            ff1 ff1Var3 = new ff1(pf1Var.getContext());
            this.e = ff1Var3;
            ff1Var3.setOnClick(new kyc(this) { // from class: gf1
                public final /* synthetic */ kf1 b;

                {
                    this.b = this;
                }

                @Override // kyc
                public final void a(Object obj) {
                    byte b2 = b;
                    kf1 kf1Var = this.b;
                    switch (b2) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            pf1 pf1Var2 = kf1Var.f;
                            if (pf1Var2 != null && kf1Var.e != null && pf1Var2.x(intValue) != null) {
                                kf1Var.e.b();
                                String charSequence = pf1Var2.getText().toString();
                                kf1Var.i = pf1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                kf1.g(pf1Var2, fArr);
                                nrb w = pf1Var2.J0 ? pf1Var2.w(intValue) : null;
                                if (w != null) {
                                    pf1Var2.H0 = w;
                                    pf1Var2.K0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    pf1Var2.setText(charSequence2);
                                    pf1Var2.K0 = false;
                                    pf1Var2.getEditText().setSelection(pf1Var2.getEditText().length());
                                    kyc kycVar = pf1Var2.P0;
                                    if (kycVar != null) {
                                        of1 of1Var = pf1Var2.R0;
                                        long j = w.a;
                                        if (of1Var != null) {
                                            j = Math.max(j, ((kf1) ((fxd) of1Var).b).a.k0());
                                        }
                                        kycVar.a(Long.valueOf(j));
                                    }
                                    ff1 ff1Var4 = kf1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = pf1Var2.x(-1);
                                    CharSequence x2 = pf1Var2.x(1);
                                    ff1Var4.b();
                                    ff1Var4.N = f;
                                    ff1Var4.O = f2;
                                    ff1Var4.P = f3;
                                    ef1[] ef1VarArr = ff1Var4.a;
                                    ef1 ef1Var = ef1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (ef1 ef1Var2 : ef1VarArr) {
                                        z4c z4cVar = ef1Var2.h;
                                        ef1Var2.i = z4cVar;
                                        ef1Var2.k = z4cVar != null;
                                        ef1Var2.j = ef1Var2.e.c;
                                    }
                                    ff1Var4.V = ef1Var.g;
                                    ff1Var4.W = charSequence != null ? charSequence.toString() : "";
                                    ef1VarArr[0].b(x == null ? null : x.toString());
                                    ef1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    ff1Var4.U = ef1Var;
                                    ff1Var4.T = SystemClock.elapsedRealtime();
                                    ff1Var4.invalidate();
                                    pf1Var2.getEditText().setAlpha(0.0f);
                                    pf1Var2.setSelectionWidth(kf1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            pf1 pf1Var3 = kf1Var.f;
                            if (pf1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    pf1Var3.getEditText().setAlpha(1.0f);
                                    pf1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    pf1Var3.setSelectionWidth(cn.V1(kf1Var.i, pf1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            final byte b2 = 1;
            this.e.setOnSwitchProgress(new kyc(this) { // from class: gf1
                public final /* synthetic */ kf1 b;

                {
                    this.b = this;
                }

                @Override // kyc
                public final void a(Object obj) {
                    byte b22 = b2;
                    kf1 kf1Var = this.b;
                    switch (b22) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            pf1 pf1Var2 = kf1Var.f;
                            if (pf1Var2 != null && kf1Var.e != null && pf1Var2.x(intValue) != null) {
                                kf1Var.e.b();
                                String charSequence = pf1Var2.getText().toString();
                                kf1Var.i = pf1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                kf1.g(pf1Var2, fArr);
                                nrb w = pf1Var2.J0 ? pf1Var2.w(intValue) : null;
                                if (w != null) {
                                    pf1Var2.H0 = w;
                                    pf1Var2.K0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    pf1Var2.setText(charSequence2);
                                    pf1Var2.K0 = false;
                                    pf1Var2.getEditText().setSelection(pf1Var2.getEditText().length());
                                    kyc kycVar = pf1Var2.P0;
                                    if (kycVar != null) {
                                        of1 of1Var = pf1Var2.R0;
                                        long j = w.a;
                                        if (of1Var != null) {
                                            j = Math.max(j, ((kf1) ((fxd) of1Var).b).a.k0());
                                        }
                                        kycVar.a(Long.valueOf(j));
                                    }
                                    ff1 ff1Var4 = kf1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = pf1Var2.x(-1);
                                    CharSequence x2 = pf1Var2.x(1);
                                    ff1Var4.b();
                                    ff1Var4.N = f;
                                    ff1Var4.O = f2;
                                    ff1Var4.P = f3;
                                    ef1[] ef1VarArr = ff1Var4.a;
                                    ef1 ef1Var = ef1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (ef1 ef1Var2 : ef1VarArr) {
                                        z4c z4cVar = ef1Var2.h;
                                        ef1Var2.i = z4cVar;
                                        ef1Var2.k = z4cVar != null;
                                        ef1Var2.j = ef1Var2.e.c;
                                    }
                                    ff1Var4.V = ef1Var.g;
                                    ff1Var4.W = charSequence != null ? charSequence.toString() : "";
                                    ef1VarArr[0].b(x == null ? null : x.toString());
                                    ef1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    ff1Var4.U = ef1Var;
                                    ff1Var4.T = SystemClock.elapsedRealtime();
                                    ff1Var4.invalidate();
                                    pf1Var2.getEditText().setAlpha(0.0f);
                                    pf1Var2.setSelectionWidth(kf1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            pf1 pf1Var3 = kf1Var.f;
                            if (pf1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    pf1Var3.getEditText().setAlpha(1.0f);
                                    pf1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    pf1Var3.setSelectionWidth(cn.V1(kf1Var.i, pf1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.a.V().addView(this.e, mgf.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        o1Var.run();
    }
}
