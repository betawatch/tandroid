// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class td1 {
    public final sd1 a;
    public final lhb b;
    public ud1 c;
    public Runnable d;
    public od1 e;
    public yd1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final p1 j = new p1(this, (byte) 14);

    public td1(File file, sd1 sd1Var) {
        this.a = sd1Var;
        this.b = new lhb(new oq4(file.getAbsolutePath(), file, (byte) 27), sd1Var.T(), sd1Var.K(), new ct0(this, (byte) 23));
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

    public static void g(yd1 yd1Var, float[] fArr) {
        Layout layout = yd1Var.getEditText().getLayout();
        float extendedPaddingTop = (layout == null || layout.getLineCount() <= 0) ? r0.getExtendedPaddingTop() : r0.getBaseline() - layout.getLineBaseline(0);
        fArr[0] = ((r0.getCompoundPaddingLeft() + r0.getLeft()) - r0.getScrollX()) - (yd1Var.getWidth() / 2.0f);
        fArr[1] = (r0.getTop() + extendedPaddingTop) - (yd1Var.getHeight() / 2.0f);
        fArr[2] = (r0.getWidth() - r0.getCompoundPaddingLeft()) - r0.getCompoundPaddingRight();
    }

    public final void a() {
        if (c()) {
            sd1 sd1Var = this.a;
            yd1 r = sd1Var.r();
            r.setLoading(true);
            lhb lhbVar = this.b;
            Objects.requireNonNull(lhbVar);
            r.setPendingProvider(new mh0(lhbVar, (byte) 29));
            sd1Var.W(r);
            lhbVar.i();
            lhbVar.n = new qd1(sd1Var, (byte) 0);
            rd1 rd1Var = new rd1(new TextPaint(r.getEditText().getPaint()), (byte) 0);
            float lineWidth = r.getLineWidth() * 0.96f;
            lhbVar.u = rd1Var;
            lhbVar.v = lineWidth;
            ud1 ud1Var = this.c;
            if (ud1Var != null) {
                ud1Var.e();
                this.c = null;
            }
            Context context = r.getContext();
            FrameLayout o = sd1Var.o();
            rxb q = sd1Var.q();
            jp3 jp3Var = lhbVar.f;
            ud1 ud1Var2 = new ud1(context, o, q, jp3Var == null ? "" : xp3.t(jp3Var.s()), new i41(this, r, (byte) 16));
            this.c = ud1Var2;
            this.b.h(sd1Var.T(), sd1Var.K(), new s37(this, ud1Var2, r, (byte) 14));
        }
    }

    public final void b(yd1 yd1Var) {
        sd1 sd1Var = this.a;
        yd1Var.setPositionProvider(new qd1(sd1Var, (byte) 1));
        byte b = 13;
        yd1Var.setOnEditing(new y0(this, yd1Var, b));
        yd1Var.setOnSeek(new ah2(sd1Var, b));
        yd1Var.setRangeProvider(new rjd(this));
    }

    public final boolean c() {
        return this.b.f != null && this.a.x() == null;
    }

    public final float d(yd1 yd1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(yd1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(yd1 yd1Var) {
        od1 od1Var = this.e;
        p1 p1Var = this.j;
        if (od1Var != null) {
            od1Var.b();
            this.e.removeCallbacks(p1Var);
        }
        this.f = yd1Var;
        od1 od1Var2 = this.e;
        if (yd1Var == null) {
            if (od1Var2 != null) {
                od1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        final byte b = 0;
        if (od1Var2 == null) {
            od1 od1Var3 = new od1(yd1Var.getContext());
            this.e = od1Var3;
            od1Var3.setOnClick(new qmc(this) { // from class: pd1
                public final /* synthetic */ td1 b;

                {
                    this.b = this;
                }

                @Override // qmc
                public final void a(Object obj) {
                    byte b2 = b;
                    td1 td1Var = this.b;
                    switch (b2) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            yd1 yd1Var2 = td1Var.f;
                            if (yd1Var2 != null && td1Var.e != null && yd1Var2.x(intValue) != null) {
                                td1Var.e.b();
                                String charSequence = yd1Var2.getText().toString();
                                td1Var.i = yd1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                td1.g(yd1Var2, fArr);
                                ihb w = yd1Var2.G0 ? yd1Var2.w(intValue) : null;
                                if (w != null) {
                                    yd1Var2.E0 = w;
                                    yd1Var2.H0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    yd1Var2.setText(charSequence2);
                                    yd1Var2.H0 = false;
                                    yd1Var2.getEditText().setSelection(yd1Var2.getEditText().length());
                                    qmc qmcVar = yd1Var2.M0;
                                    if (qmcVar != null) {
                                        xd1 xd1Var = yd1Var2.O0;
                                        long j = w.a;
                                        if (xd1Var != null) {
                                            j = Math.max(j, ((td1) ((rjd) xd1Var).a).a.T());
                                        }
                                        qmcVar.a(Long.valueOf(j));
                                    }
                                    od1 od1Var4 = td1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = yd1Var2.x(-1);
                                    CharSequence x2 = yd1Var2.x(1);
                                    od1Var4.b();
                                    od1Var4.K = f;
                                    od1Var4.L = f2;
                                    od1Var4.M = f3;
                                    nd1[] nd1VarArr = od1Var4.a;
                                    nd1 nd1Var = nd1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (nd1 nd1Var2 : nd1VarArr) {
                                        mub mubVar = nd1Var2.h;
                                        nd1Var2.i = mubVar;
                                        nd1Var2.k = mubVar != null;
                                        nd1Var2.j = nd1Var2.e.c;
                                    }
                                    od1Var4.S = nd1Var.g;
                                    od1Var4.T = charSequence != null ? charSequence.toString() : "";
                                    nd1VarArr[0].b(x == null ? null : x.toString());
                                    nd1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    od1Var4.R = nd1Var;
                                    od1Var4.Q = SystemClock.elapsedRealtime();
                                    od1Var4.invalidate();
                                    yd1Var2.getEditText().setAlpha(0.0f);
                                    yd1Var2.setSelectionWidth(td1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            yd1 yd1Var3 = td1Var.f;
                            if (yd1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    yd1Var3.getEditText().setAlpha(1.0f);
                                    yd1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    yd1Var3.setSelectionWidth(bm.U1(td1Var.i, yd1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            final byte b2 = 1;
            this.e.setOnSwitchProgress(new qmc(this) { // from class: pd1
                public final /* synthetic */ td1 b;

                {
                    this.b = this;
                }

                @Override // qmc
                public final void a(Object obj) {
                    byte b22 = b2;
                    td1 td1Var = this.b;
                    switch (b22) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            yd1 yd1Var2 = td1Var.f;
                            if (yd1Var2 != null && td1Var.e != null && yd1Var2.x(intValue) != null) {
                                td1Var.e.b();
                                String charSequence = yd1Var2.getText().toString();
                                td1Var.i = yd1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                td1.g(yd1Var2, fArr);
                                ihb w = yd1Var2.G0 ? yd1Var2.w(intValue) : null;
                                if (w != null) {
                                    yd1Var2.E0 = w;
                                    yd1Var2.H0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    yd1Var2.setText(charSequence2);
                                    yd1Var2.H0 = false;
                                    yd1Var2.getEditText().setSelection(yd1Var2.getEditText().length());
                                    qmc qmcVar = yd1Var2.M0;
                                    if (qmcVar != null) {
                                        xd1 xd1Var = yd1Var2.O0;
                                        long j = w.a;
                                        if (xd1Var != null) {
                                            j = Math.max(j, ((td1) ((rjd) xd1Var).a).a.T());
                                        }
                                        qmcVar.a(Long.valueOf(j));
                                    }
                                    od1 od1Var4 = td1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = yd1Var2.x(-1);
                                    CharSequence x2 = yd1Var2.x(1);
                                    od1Var4.b();
                                    od1Var4.K = f;
                                    od1Var4.L = f2;
                                    od1Var4.M = f3;
                                    nd1[] nd1VarArr = od1Var4.a;
                                    nd1 nd1Var = nd1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (nd1 nd1Var2 : nd1VarArr) {
                                        mub mubVar = nd1Var2.h;
                                        nd1Var2.i = mubVar;
                                        nd1Var2.k = mubVar != null;
                                        nd1Var2.j = nd1Var2.e.c;
                                    }
                                    od1Var4.S = nd1Var.g;
                                    od1Var4.T = charSequence != null ? charSequence.toString() : "";
                                    nd1VarArr[0].b(x == null ? null : x.toString());
                                    nd1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    od1Var4.R = nd1Var;
                                    od1Var4.Q = SystemClock.elapsedRealtime();
                                    od1Var4.invalidate();
                                    yd1Var2.getEditText().setAlpha(0.0f);
                                    yd1Var2.setSelectionWidth(td1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            yd1 yd1Var3 = td1Var.f;
                            if (yd1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    yd1Var3.getEditText().setAlpha(1.0f);
                                    yd1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    yd1Var3.setSelectionWidth(bm.U1(td1Var.i, yd1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.a.J().addView(this.e, x2f.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        p1Var.run();
    }
}
