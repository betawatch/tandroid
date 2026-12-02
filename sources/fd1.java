// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class fd1 {
    public final ed1 a;
    public final ldb b;
    public gd1 c;
    public Runnable d;
    public ad1 e;
    public kd1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final p1 j = new p1(this, (byte) 14);

    public fd1(File file, ed1 ed1Var) {
        this.a = ed1Var;
        this.b = new ldb(new tp4(file.getAbsolutePath(), file, (byte) 29), ed1Var.G(), ed1Var.z(), new ss0(this, (byte) 22));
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

    public static void g(kd1 kd1Var, float[] fArr) {
        Layout layout = kd1Var.getEditText().getLayout();
        float extendedPaddingTop = (layout == null || layout.getLineCount() <= 0) ? r0.getExtendedPaddingTop() : r0.getBaseline() - layout.getLineBaseline(0);
        fArr[0] = ((r0.getCompoundPaddingLeft() + r0.getLeft()) - r0.getScrollX()) - (kd1Var.getWidth() / 2.0f);
        fArr[1] = (r0.getTop() + extendedPaddingTop) - (kd1Var.getHeight() / 2.0f);
        fArr[2] = (r0.getWidth() - r0.getCompoundPaddingLeft()) - r0.getCompoundPaddingRight();
    }

    public final void a() {
        if (c()) {
            ed1 ed1Var = this.a;
            kd1 m = ed1Var.m();
            m.setLoading(true);
            ldb ldbVar = this.b;
            Objects.requireNonNull(ldbVar);
            m.setPendingProvider(new ah0(ldbVar, (byte) 29));
            ed1Var.H(m);
            ldbVar.i();
            ldbVar.n = new cd1(ed1Var, (byte) 0);
            dd1 dd1Var = new dd1(new TextPaint(m.getEditText().getPaint()), (byte) 0);
            float lineWidth = m.getLineWidth() * 0.96f;
            ldbVar.u = dd1Var;
            ldbVar.v = lineWidth;
            gd1 gd1Var = this.c;
            if (gd1Var != null) {
                gd1Var.e();
                this.c = null;
            }
            Context context = m.getContext();
            FrameLayout k = ed1Var.k();
            stb l = ed1Var.l();
            no3 no3Var = ldbVar.f;
            gd1 gd1Var2 = new gd1(context, k, l, no3Var == null ? "" : cp3.t(no3Var.t()), new x31(this, m, (byte) 15));
            this.c = gd1Var2;
            this.b.h(ed1Var.G(), ed1Var.z(), new o17(this, gd1Var2, m, (byte) 14));
        }
    }

    public final void b(kd1 kd1Var) {
        ed1 ed1Var = this.a;
        kd1Var.setPositionProvider(new cd1(ed1Var, (byte) 1));
        kd1Var.setOnEditing(new y0(this, kd1Var, (byte) 12));
        kd1Var.setOnSeek(new jg2(ed1Var, (byte) 13));
        kd1Var.setRangeProvider(new sfd(this));
    }

    public final boolean c() {
        return this.b.f != null && this.a.p() == null;
    }

    public final float d(kd1 kd1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(kd1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(kd1 kd1Var) {
        ad1 ad1Var = this.e;
        p1 p1Var = this.j;
        if (ad1Var != null) {
            ad1Var.b();
            this.e.removeCallbacks(p1Var);
        }
        this.f = kd1Var;
        ad1 ad1Var2 = this.e;
        if (kd1Var == null) {
            if (ad1Var2 != null) {
                ad1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        final byte b = 0;
        if (ad1Var2 == null) {
            ad1 ad1Var3 = new ad1(kd1Var.getContext());
            this.e = ad1Var3;
            ad1Var3.setOnClick(new qic(this) { // from class: bd1
                public final /* synthetic */ fd1 b;

                {
                    this.b = this;
                }

                @Override // qic
                public final void a(Object obj) {
                    byte b2 = b;
                    fd1 fd1Var = this.b;
                    switch (b2) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            kd1 kd1Var2 = fd1Var.f;
                            if (kd1Var2 != null && fd1Var.e != null && kd1Var2.x(intValue) != null) {
                                fd1Var.e.b();
                                String charSequence = kd1Var2.getText().toString();
                                fd1Var.i = kd1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                fd1.g(kd1Var2, fArr);
                                idb w = kd1Var2.G0 ? kd1Var2.w(intValue) : null;
                                if (w != null) {
                                    kd1Var2.E0 = w;
                                    kd1Var2.H0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    kd1Var2.setText(charSequence2);
                                    kd1Var2.H0 = false;
                                    kd1Var2.getEditText().setSelection(kd1Var2.getEditText().length());
                                    qic qicVar = kd1Var2.M0;
                                    if (qicVar != null) {
                                        jd1 jd1Var = kd1Var2.O0;
                                        long j = w.a;
                                        if (jd1Var != null) {
                                            j = Math.max(j, ((fd1) ((sfd) jd1Var).a).a.G());
                                        }
                                        qicVar.a(Long.valueOf(j));
                                    }
                                    ad1 ad1Var4 = fd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = kd1Var2.x(-1);
                                    CharSequence x2 = kd1Var2.x(1);
                                    ad1Var4.b();
                                    ad1Var4.K = f;
                                    ad1Var4.L = f2;
                                    ad1Var4.M = f3;
                                    zc1[] zc1VarArr = ad1Var4.a;
                                    zc1 zc1Var = zc1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (zc1 zc1Var2 : zc1VarArr) {
                                        nqb nqbVar = zc1Var2.h;
                                        zc1Var2.i = nqbVar;
                                        zc1Var2.k = nqbVar != null;
                                        zc1Var2.j = zc1Var2.e.c;
                                    }
                                    ad1Var4.S = zc1Var.g;
                                    ad1Var4.T = charSequence != null ? charSequence.toString() : "";
                                    zc1VarArr[0].b(x == null ? null : x.toString());
                                    zc1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    ad1Var4.R = zc1Var;
                                    ad1Var4.Q = SystemClock.elapsedRealtime();
                                    ad1Var4.invalidate();
                                    kd1Var2.getEditText().setAlpha(0.0f);
                                    kd1Var2.setSelectionWidth(fd1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            kd1 kd1Var3 = fd1Var.f;
                            if (kd1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    kd1Var3.getEditText().setAlpha(1.0f);
                                    kd1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    kd1Var3.setSelectionWidth(ol.S1(fd1Var.i, kd1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            final byte b2 = 1;
            this.e.setOnSwitchProgress(new qic(this) { // from class: bd1
                public final /* synthetic */ fd1 b;

                {
                    this.b = this;
                }

                @Override // qic
                public final void a(Object obj) {
                    byte b22 = b2;
                    fd1 fd1Var = this.b;
                    switch (b22) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            kd1 kd1Var2 = fd1Var.f;
                            if (kd1Var2 != null && fd1Var.e != null && kd1Var2.x(intValue) != null) {
                                fd1Var.e.b();
                                String charSequence = kd1Var2.getText().toString();
                                fd1Var.i = kd1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                fd1.g(kd1Var2, fArr);
                                idb w = kd1Var2.G0 ? kd1Var2.w(intValue) : null;
                                if (w != null) {
                                    kd1Var2.E0 = w;
                                    kd1Var2.H0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    kd1Var2.setText(charSequence2);
                                    kd1Var2.H0 = false;
                                    kd1Var2.getEditText().setSelection(kd1Var2.getEditText().length());
                                    qic qicVar = kd1Var2.M0;
                                    if (qicVar != null) {
                                        jd1 jd1Var = kd1Var2.O0;
                                        long j = w.a;
                                        if (jd1Var != null) {
                                            j = Math.max(j, ((fd1) ((sfd) jd1Var).a).a.G());
                                        }
                                        qicVar.a(Long.valueOf(j));
                                    }
                                    ad1 ad1Var4 = fd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = kd1Var2.x(-1);
                                    CharSequence x2 = kd1Var2.x(1);
                                    ad1Var4.b();
                                    ad1Var4.K = f;
                                    ad1Var4.L = f2;
                                    ad1Var4.M = f3;
                                    zc1[] zc1VarArr = ad1Var4.a;
                                    zc1 zc1Var = zc1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (zc1 zc1Var2 : zc1VarArr) {
                                        nqb nqbVar = zc1Var2.h;
                                        zc1Var2.i = nqbVar;
                                        zc1Var2.k = nqbVar != null;
                                        zc1Var2.j = zc1Var2.e.c;
                                    }
                                    ad1Var4.S = zc1Var.g;
                                    ad1Var4.T = charSequence != null ? charSequence.toString() : "";
                                    zc1VarArr[0].b(x == null ? null : x.toString());
                                    zc1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    ad1Var4.R = zc1Var;
                                    ad1Var4.Q = SystemClock.elapsedRealtime();
                                    ad1Var4.invalidate();
                                    kd1Var2.getEditText().setAlpha(0.0f);
                                    kd1Var2.setSelectionWidth(fd1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            kd1 kd1Var3 = fd1Var.f;
                            if (kd1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    kd1Var3.getEditText().setAlpha(1.0f);
                                    kd1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    kd1Var3.setSelectionWidth(ol.S1(fd1Var.i, kd1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.a.y().addView(this.e, tye.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        p1Var.run();
    }
}
