// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gd1 {
    public final fd1 a;
    public final afb b;
    public hd1 c;
    public Runnable d;
    public bd1 e;
    public ld1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final p1 j = new p1(this, (byte) 14);

    public gd1(File file, fd1 fd1Var) {
        this.a = fd1Var;
        this.b = new afb(new cq4(file.getAbsolutePath(), file, (byte) 29), fd1Var.H(), fd1Var.G(), new ts0(this, (byte) 22));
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

    public static void g(ld1 ld1Var, float[] fArr) {
        Layout layout = ld1Var.getEditText().getLayout();
        float extendedPaddingTop = (layout == null || layout.getLineCount() <= 0) ? r0.getExtendedPaddingTop() : r0.getBaseline() - layout.getLineBaseline(0);
        fArr[0] = ((r0.getCompoundPaddingLeft() + r0.getLeft()) - r0.getScrollX()) - (ld1Var.getWidth() / 2.0f);
        fArr[1] = (r0.getTop() + extendedPaddingTop) - (ld1Var.getHeight() / 2.0f);
        fArr[2] = (r0.getWidth() - r0.getCompoundPaddingLeft()) - r0.getCompoundPaddingRight();
    }

    public final void a() {
        if (c()) {
            fd1 fd1Var = this.a;
            ld1 s = fd1Var.s();
            s.setLoading(true);
            afb afbVar = this.b;
            Objects.requireNonNull(afbVar);
            s.setPendingProvider(new bh0(afbVar, (byte) 29));
            fd1Var.M(s);
            afbVar.i();
            afbVar.n = new dd1(fd1Var, (byte) 0);
            ed1 ed1Var = new ed1(new TextPaint(s.getEditText().getPaint()), (byte) 0);
            float lineWidth = s.getLineWidth() * 0.96f;
            afbVar.u = ed1Var;
            afbVar.v = lineWidth;
            hd1 hd1Var = this.c;
            if (hd1Var != null) {
                hd1Var.e();
                this.c = null;
            }
            Context context = s.getContext();
            FrameLayout p = fd1Var.p();
            hvb q = fd1Var.q();
            oo3 oo3Var = afbVar.f;
            hd1 hd1Var2 = new hd1(context, p, q, oo3Var == null ? "" : dp3.t(oo3Var.t()), new y31(this, s, (byte) 15));
            this.c = hd1Var2;
            this.b.h(fd1Var.H(), fd1Var.G(), new z17(this, hd1Var2, s, (byte) 14));
        }
    }

    public final void b(ld1 ld1Var) {
        fd1 fd1Var = this.a;
        ld1Var.setPositionProvider(new dd1(fd1Var, (byte) 1));
        ld1Var.setOnEditing(new y0(this, ld1Var, (byte) 12));
        ld1Var.setOnSeek(new jg2(fd1Var, (byte) 13));
        ld1Var.setRangeProvider(new ghd(this));
    }

    public final boolean c() {
        return this.b.f != null && this.a.w() == null;
    }

    public final float d(ld1 ld1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(ld1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(ld1 ld1Var) {
        bd1 bd1Var = this.e;
        p1 p1Var = this.j;
        if (bd1Var != null) {
            bd1Var.b();
            this.e.removeCallbacks(p1Var);
        }
        this.f = ld1Var;
        bd1 bd1Var2 = this.e;
        if (ld1Var == null) {
            if (bd1Var2 != null) {
                bd1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        final byte b = 0;
        if (bd1Var2 == null) {
            bd1 bd1Var3 = new bd1(ld1Var.getContext());
            this.e = bd1Var3;
            bd1Var3.setOnClick(new fkc(this) { // from class: cd1
                public final /* synthetic */ gd1 b;

                {
                    this.b = this;
                }

                @Override // fkc
                public final void a(Object obj) {
                    byte b2 = b;
                    gd1 gd1Var = this.b;
                    switch (b2) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            ld1 ld1Var2 = gd1Var.f;
                            if (ld1Var2 != null && gd1Var.e != null && ld1Var2.x(intValue) != null) {
                                gd1Var.e.b();
                                String charSequence = ld1Var2.getText().toString();
                                gd1Var.i = ld1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                gd1.g(ld1Var2, fArr);
                                xeb w = ld1Var2.G0 ? ld1Var2.w(intValue) : null;
                                if (w != null) {
                                    ld1Var2.E0 = w;
                                    ld1Var2.H0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    ld1Var2.setText(charSequence2);
                                    ld1Var2.H0 = false;
                                    ld1Var2.getEditText().setSelection(ld1Var2.getEditText().length());
                                    fkc fkcVar = ld1Var2.M0;
                                    if (fkcVar != null) {
                                        kd1 kd1Var = ld1Var2.O0;
                                        long j = w.a;
                                        if (kd1Var != null) {
                                            j = Math.max(j, ((gd1) ((ghd) kd1Var).a).a.H());
                                        }
                                        fkcVar.a(Long.valueOf(j));
                                    }
                                    bd1 bd1Var4 = gd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = ld1Var2.x(-1);
                                    CharSequence x2 = ld1Var2.x(1);
                                    bd1Var4.b();
                                    bd1Var4.K = f;
                                    bd1Var4.L = f2;
                                    bd1Var4.M = f3;
                                    ad1[] ad1VarArr = bd1Var4.a;
                                    ad1 ad1Var = ad1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (ad1 ad1Var2 : ad1VarArr) {
                                        asb asbVar = ad1Var2.h;
                                        ad1Var2.i = asbVar;
                                        ad1Var2.k = asbVar != null;
                                        ad1Var2.j = ad1Var2.e.c;
                                    }
                                    bd1Var4.S = ad1Var.g;
                                    bd1Var4.T = charSequence != null ? charSequence.toString() : "";
                                    ad1VarArr[0].b(x == null ? null : x.toString());
                                    ad1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    bd1Var4.R = ad1Var;
                                    bd1Var4.Q = SystemClock.elapsedRealtime();
                                    bd1Var4.invalidate();
                                    ld1Var2.getEditText().setAlpha(0.0f);
                                    ld1Var2.setSelectionWidth(gd1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            ld1 ld1Var3 = gd1Var.f;
                            if (ld1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    ld1Var3.getEditText().setAlpha(1.0f);
                                    ld1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    ld1Var3.setSelectionWidth(pl.T1(gd1Var.i, ld1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            final byte b2 = 1;
            this.e.setOnSwitchProgress(new fkc(this) { // from class: cd1
                public final /* synthetic */ gd1 b;

                {
                    this.b = this;
                }

                @Override // fkc
                public final void a(Object obj) {
                    byte b22 = b2;
                    gd1 gd1Var = this.b;
                    switch (b22) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            ld1 ld1Var2 = gd1Var.f;
                            if (ld1Var2 != null && gd1Var.e != null && ld1Var2.x(intValue) != null) {
                                gd1Var.e.b();
                                String charSequence = ld1Var2.getText().toString();
                                gd1Var.i = ld1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                gd1.g(ld1Var2, fArr);
                                xeb w = ld1Var2.G0 ? ld1Var2.w(intValue) : null;
                                if (w != null) {
                                    ld1Var2.E0 = w;
                                    ld1Var2.H0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    ld1Var2.setText(charSequence2);
                                    ld1Var2.H0 = false;
                                    ld1Var2.getEditText().setSelection(ld1Var2.getEditText().length());
                                    fkc fkcVar = ld1Var2.M0;
                                    if (fkcVar != null) {
                                        kd1 kd1Var = ld1Var2.O0;
                                        long j = w.a;
                                        if (kd1Var != null) {
                                            j = Math.max(j, ((gd1) ((ghd) kd1Var).a).a.H());
                                        }
                                        fkcVar.a(Long.valueOf(j));
                                    }
                                    bd1 bd1Var4 = gd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = ld1Var2.x(-1);
                                    CharSequence x2 = ld1Var2.x(1);
                                    bd1Var4.b();
                                    bd1Var4.K = f;
                                    bd1Var4.L = f2;
                                    bd1Var4.M = f3;
                                    ad1[] ad1VarArr = bd1Var4.a;
                                    ad1 ad1Var = ad1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (ad1 ad1Var2 : ad1VarArr) {
                                        asb asbVar = ad1Var2.h;
                                        ad1Var2.i = asbVar;
                                        ad1Var2.k = asbVar != null;
                                        ad1Var2.j = ad1Var2.e.c;
                                    }
                                    bd1Var4.S = ad1Var.g;
                                    bd1Var4.T = charSequence != null ? charSequence.toString() : "";
                                    ad1VarArr[0].b(x == null ? null : x.toString());
                                    ad1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    bd1Var4.R = ad1Var;
                                    bd1Var4.Q = SystemClock.elapsedRealtime();
                                    bd1Var4.invalidate();
                                    ld1Var2.getEditText().setAlpha(0.0f);
                                    ld1Var2.setSelectionWidth(gd1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            ld1 ld1Var3 = gd1Var.f;
                            if (ld1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    ld1Var3.getEditText().setAlpha(1.0f);
                                    ld1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    ld1Var3.setSelectionWidth(pl.T1(gd1Var.i, ld1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.a.F().addView(this.e, j0f.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        p1Var.run();
    }
}
