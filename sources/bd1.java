// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bd1 {
    public final ad1 a;
    public final j5b b;
    public cd1 c;
    public Runnable d;
    public wc1 e;
    public gd1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final o1 j = new o1(this, (byte) 15);

    public bd1(File file, ad1 ad1Var) {
        this.a = ad1Var;
        this.b = new j5b(file, ad1Var.D(), ad1Var.A(), new zs0(this, (byte) 24));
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

    public static void g(gd1 gd1Var, float[] fArr) {
        Layout layout = gd1Var.getEditText().getLayout();
        float extendedPaddingTop = (layout == null || layout.getLineCount() <= 0) ? r0.getExtendedPaddingTop() : r0.getBaseline() - layout.getLineBaseline(0);
        fArr[0] = ((r0.getCompoundPaddingLeft() + r0.getLeft()) - r0.getScrollX()) - (gd1Var.getWidth() / 2.0f);
        fArr[1] = (r0.getTop() + extendedPaddingTop) - (gd1Var.getHeight() / 2.0f);
        fArr[2] = (r0.getWidth() - r0.getCompoundPaddingLeft()) - r0.getCompoundPaddingRight();
    }

    public final void a() {
        if (c()) {
            ad1 ad1Var = this.a;
            gd1 o = ad1Var.o();
            o.setLoading(true);
            j5b j5bVar = this.b;
            Objects.requireNonNull(j5bVar);
            o.setPendingProvider(new rc1(j5bVar, (byte) 1));
            ad1Var.E(o);
            j5bVar.z();
            j5bVar.y = new yc1(ad1Var, (byte) 0);
            j5bVar.v(new zc1(new TextPaint(o.getEditText().getPaint()), (byte) 0), o.getLineWidth() * 0.96f, 1);
            cd1 cd1Var = this.c;
            if (cd1Var != null) {
                cd1Var.b();
                this.c = null;
            }
            Context context = o.getContext();
            FrameLayout e = ad1Var.e();
            ave i = ad1Var.i();
            qg2 qg2Var = j5bVar.f;
            cd1 cd1Var2 = new cd1(context, e, i, qg2Var == null ? "" : on3.u((String) qg2Var.c), new k11(this, o, (byte) 18));
            this.c = cd1Var2;
            this.b.y(ad1Var.D(), ad1Var.A(), new yy6(this, cd1Var2, o, (byte) 16));
        }
    }

    public final void b(gd1 gd1Var) {
        ad1 ad1Var = this.a;
        gd1Var.setPositionProvider(new yc1(ad1Var, (byte) 1));
        gd1Var.setOnEditing(new x0(this, gd1Var, (byte) 14));
        gd1Var.setOnSeek(new fe2(ad1Var, (byte) 12));
        gd1Var.setRangeProvider(new pk6(this, (byte) 13));
    }

    public final boolean c() {
        return this.b.f != null && this.a.p() == null;
    }

    public final float d(gd1 gd1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(gd1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(gd1 gd1Var) {
        wc1 wc1Var = this.e;
        o1 o1Var = this.j;
        if (wc1Var != null) {
            wc1Var.b();
            this.e.removeCallbacks(o1Var);
        }
        this.f = gd1Var;
        wc1 wc1Var2 = this.e;
        if (gd1Var == null) {
            if (wc1Var2 != null) {
                wc1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        final byte b = 0;
        if (wc1Var2 == null) {
            wc1 wc1Var3 = new wc1(gd1Var.getContext());
            this.e = wc1Var3;
            wc1Var3.setOnClick(new xjf(this) { // from class: xc1
                public final /* synthetic */ bd1 b;

                {
                    this.b = this;
                }

                @Override // xjf
                public final void a(Object obj) {
                    byte b2 = b;
                    bd1 bd1Var = this.b;
                    switch (b2) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            gd1 gd1Var2 = bd1Var.f;
                            if (gd1Var2 != null && bd1Var.e != null && gd1Var2.x(intValue) != null) {
                                bd1Var.e.b();
                                String charSequence = gd1Var2.getText().toString();
                                bd1Var.i = gd1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                bd1.g(gd1Var2, fArr);
                                f5b w = gd1Var2.J0 ? gd1Var2.w(intValue) : null;
                                if (w != null) {
                                    gd1Var2.H0 = w;
                                    gd1Var2.K0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    gd1Var2.setText(charSequence2);
                                    gd1Var2.K0 = false;
                                    gd1Var2.getEditText().setSelection(gd1Var2.getEditText().length());
                                    xjf xjfVar = gd1Var2.P0;
                                    if (xjfVar != null) {
                                        fd1 fd1Var = gd1Var2.R0;
                                        long j = w.a;
                                        if (fd1Var != null) {
                                            j = Math.max(j, ((bd1) ((pk6) fd1Var).b).a.D());
                                        }
                                        xjfVar.a(Long.valueOf(j));
                                    }
                                    wc1 wc1Var4 = bd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = gd1Var2.x(-1);
                                    CharSequence x2 = gd1Var2.x(1);
                                    wc1Var4.b();
                                    wc1Var4.N = f;
                                    wc1Var4.O = f2;
                                    wc1Var4.P = f3;
                                    vc1[] vc1VarArr = wc1Var4.a;
                                    vc1 vc1Var = vc1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (vc1 vc1Var2 : vc1VarArr) {
                                        tre treVar = vc1Var2.h;
                                        vc1Var2.i = treVar;
                                        vc1Var2.k = treVar != null;
                                        vc1Var2.j = vc1Var2.e.c;
                                    }
                                    wc1Var4.V = vc1Var.g;
                                    wc1Var4.W = charSequence != null ? charSequence.toString() : "";
                                    vc1VarArr[0].b(x == null ? null : x.toString());
                                    vc1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    wc1Var4.U = vc1Var;
                                    wc1Var4.T = SystemClock.elapsedRealtime();
                                    wc1Var4.invalidate();
                                    gd1Var2.getEditText().setAlpha(0.0f);
                                    gd1Var2.setSelectionWidth(bd1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            gd1 gd1Var3 = bd1Var.f;
                            if (gd1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    gd1Var3.getEditText().setAlpha(1.0f);
                                    gd1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    gd1Var3.setSelectionWidth(pm.V1(bd1Var.i, gd1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            final byte b2 = 1;
            this.e.setOnSwitchProgress(new xjf(this) { // from class: xc1
                public final /* synthetic */ bd1 b;

                {
                    this.b = this;
                }

                @Override // xjf
                public final void a(Object obj) {
                    byte b22 = b2;
                    bd1 bd1Var = this.b;
                    switch (b22) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            gd1 gd1Var2 = bd1Var.f;
                            if (gd1Var2 != null && bd1Var.e != null && gd1Var2.x(intValue) != null) {
                                bd1Var.e.b();
                                String charSequence = gd1Var2.getText().toString();
                                bd1Var.i = gd1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                bd1.g(gd1Var2, fArr);
                                f5b w = gd1Var2.J0 ? gd1Var2.w(intValue) : null;
                                if (w != null) {
                                    gd1Var2.H0 = w;
                                    gd1Var2.K0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    gd1Var2.setText(charSequence2);
                                    gd1Var2.K0 = false;
                                    gd1Var2.getEditText().setSelection(gd1Var2.getEditText().length());
                                    xjf xjfVar = gd1Var2.P0;
                                    if (xjfVar != null) {
                                        fd1 fd1Var = gd1Var2.R0;
                                        long j = w.a;
                                        if (fd1Var != null) {
                                            j = Math.max(j, ((bd1) ((pk6) fd1Var).b).a.D());
                                        }
                                        xjfVar.a(Long.valueOf(j));
                                    }
                                    wc1 wc1Var4 = bd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = gd1Var2.x(-1);
                                    CharSequence x2 = gd1Var2.x(1);
                                    wc1Var4.b();
                                    wc1Var4.N = f;
                                    wc1Var4.O = f2;
                                    wc1Var4.P = f3;
                                    vc1[] vc1VarArr = wc1Var4.a;
                                    vc1 vc1Var = vc1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (vc1 vc1Var2 : vc1VarArr) {
                                        tre treVar = vc1Var2.h;
                                        vc1Var2.i = treVar;
                                        vc1Var2.k = treVar != null;
                                        vc1Var2.j = vc1Var2.e.c;
                                    }
                                    wc1Var4.V = vc1Var.g;
                                    wc1Var4.W = charSequence != null ? charSequence.toString() : "";
                                    vc1VarArr[0].b(x == null ? null : x.toString());
                                    vc1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    wc1Var4.U = vc1Var;
                                    wc1Var4.T = SystemClock.elapsedRealtime();
                                    wc1Var4.invalidate();
                                    gd1Var2.getEditText().setAlpha(0.0f);
                                    gd1Var2.setSelectionWidth(bd1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            gd1 gd1Var3 = bd1Var.f;
                            if (gd1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    gd1Var3.getEditText().setAlpha(1.0f);
                                    gd1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    gd1Var3.setSelectionWidth(pm.V1(bd1Var.i, gd1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.a.w().addView(this.e, f2i.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        o1Var.run();
    }
}
