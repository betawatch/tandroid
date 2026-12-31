// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.io.File;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hd1 {
    public final gd1 a;
    public final qab b;
    public id1 c;
    public Runnable d;
    public cd1 e;
    public md1 f;
    public float i;
    public final float[] g = new float[2];
    public final float[] h = new float[3];
    public final o1 j = new o1(this, (byte) 15);

    public hd1(File file, gd1 gd1Var) {
        this.a = gd1Var;
        this.b = new qab(file, gd1Var.j0(), gd1Var.W(), new ct0(this, (byte) 24));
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

    public static void g(md1 md1Var, float[] fArr) {
        Layout layout = md1Var.getEditText().getLayout();
        float extendedPaddingTop = (layout == null || layout.getLineCount() <= 0) ? r0.getExtendedPaddingTop() : r0.getBaseline() - layout.getLineBaseline(0);
        fArr[0] = ((r0.getCompoundPaddingLeft() + r0.getLeft()) - r0.getScrollX()) - (md1Var.getWidth() / 2.0f);
        fArr[1] = (r0.getTop() + extendedPaddingTop) - (md1Var.getHeight() / 2.0f);
        fArr[2] = (r0.getWidth() - r0.getCompoundPaddingLeft()) - r0.getCompoundPaddingRight();
    }

    public final void a() {
        if (c()) {
            gd1 gd1Var = this.a;
            md1 w = gd1Var.w();
            w.setLoading(true);
            qab qabVar = this.b;
            Objects.requireNonNull(qabVar);
            w.setPendingProvider(new xc1(qabVar, (byte) 1));
            gd1Var.l0(w);
            qabVar.A();
            qabVar.y = new ed1(gd1Var, (byte) 0);
            qabVar.w(new fd1(new TextPaint(w.getEditText().getPaint()), (byte) 0), w.getLineWidth() * 0.96f, 1);
            id1 id1Var = this.c;
            if (id1Var != null) {
                id1Var.b();
                this.c = null;
            }
            Context context = w.getContext();
            FrameLayout s = gd1Var.s();
            wue u = gd1Var.u();
            oh2 oh2Var = qabVar.f;
            id1 id1Var2 = new id1(context, s, u, oh2Var == null ? "" : xo3.u(oh2Var.o()), new p11(this, w, (byte) 18));
            this.c = id1Var2;
            this.b.z(gd1Var.j0(), gd1Var.W(), new f17(this, id1Var2, w, (byte) 16));
        }
    }

    public final void b(md1 md1Var) {
        gd1 gd1Var = this.a;
        md1Var.setPositionProvider(new ed1(gd1Var, (byte) 1));
        md1Var.setOnEditing(new x0(this, md1Var, (byte) 14));
        md1Var.setOnSeek(new af2(gd1Var, (byte) 12));
        md1Var.setRangeProvider(new jt2(this, (byte) 16));
    }

    public final boolean c() {
        return this.b.f != null && this.a.A() == null;
    }

    public final float d(md1 md1Var, float f, float f2) {
        float[] fArr = this.g;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        e(this.e, fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
        fArr[0] = f;
        fArr[1] = f2;
        e(md1Var, fArr);
        fArr[1] = fArr[1] - f4;
        float f5 = fArr[0] - f3;
        fArr[0] = f5;
        return f5;
    }

    public final void f(md1 md1Var) {
        cd1 cd1Var = this.e;
        o1 o1Var = this.j;
        if (cd1Var != null) {
            cd1Var.b();
            this.e.removeCallbacks(o1Var);
        }
        this.f = md1Var;
        cd1 cd1Var2 = this.e;
        if (md1Var == null) {
            if (cd1Var2 != null) {
                cd1Var2.e(null, null);
                this.e.setVisibility(8);
                return;
            }
            return;
        }
        final byte b = 0;
        if (cd1Var2 == null) {
            cd1 cd1Var3 = new cd1(md1Var.getContext());
            this.e = cd1Var3;
            cd1Var3.setOnClick(new yjf(this) { // from class: dd1
                public final /* synthetic */ hd1 b;

                {
                    this.b = this;
                }

                @Override // yjf
                public final void a(Object obj) {
                    byte b2 = b;
                    hd1 hd1Var = this.b;
                    switch (b2) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            md1 md1Var2 = hd1Var.f;
                            if (md1Var2 != null && hd1Var.e != null && md1Var2.x(intValue) != null) {
                                hd1Var.e.b();
                                String charSequence = md1Var2.getText().toString();
                                hd1Var.i = md1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                hd1.g(md1Var2, fArr);
                                mab w = md1Var2.J0 ? md1Var2.w(intValue) : null;
                                if (w != null) {
                                    md1Var2.H0 = w;
                                    md1Var2.K0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    md1Var2.setText(charSequence2);
                                    md1Var2.K0 = false;
                                    md1Var2.getEditText().setSelection(md1Var2.getEditText().length());
                                    yjf yjfVar = md1Var2.P0;
                                    if (yjfVar != null) {
                                        ld1 ld1Var = md1Var2.R0;
                                        long j = w.a;
                                        if (ld1Var != null) {
                                            j = Math.max(j, ((hd1) ((jt2) ld1Var).b).a.j0());
                                        }
                                        yjfVar.a(Long.valueOf(j));
                                    }
                                    cd1 cd1Var4 = hd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = md1Var2.x(-1);
                                    CharSequence x2 = md1Var2.x(1);
                                    cd1Var4.b();
                                    cd1Var4.N = f;
                                    cd1Var4.O = f2;
                                    cd1Var4.P = f3;
                                    bd1[] bd1VarArr = cd1Var4.a;
                                    bd1 bd1Var = bd1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (bd1 bd1Var2 : bd1VarArr) {
                                        ore oreVar = bd1Var2.h;
                                        bd1Var2.i = oreVar;
                                        bd1Var2.k = oreVar != null;
                                        bd1Var2.j = bd1Var2.e.c;
                                    }
                                    cd1Var4.V = bd1Var.g;
                                    cd1Var4.W = charSequence != null ? charSequence.toString() : "";
                                    bd1VarArr[0].b(x == null ? null : x.toString());
                                    bd1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    cd1Var4.U = bd1Var;
                                    cd1Var4.T = SystemClock.elapsedRealtime();
                                    cd1Var4.invalidate();
                                    md1Var2.getEditText().setAlpha(0.0f);
                                    md1Var2.setSelectionWidth(hd1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            md1 md1Var3 = hd1Var.f;
                            if (md1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    md1Var3.getEditText().setAlpha(1.0f);
                                    md1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    md1Var3.setSelectionWidth(pm.V1(hd1Var.i, md1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            final byte b2 = 1;
            this.e.setOnSwitchProgress(new yjf(this) { // from class: dd1
                public final /* synthetic */ hd1 b;

                {
                    this.b = this;
                }

                @Override // yjf
                public final void a(Object obj) {
                    byte b22 = b2;
                    hd1 hd1Var = this.b;
                    switch (b22) {
                        case 0:
                            int intValue = ((Integer) obj).intValue();
                            md1 md1Var2 = hd1Var.f;
                            if (md1Var2 != null && hd1Var.e != null && md1Var2.x(intValue) != null) {
                                hd1Var.e.b();
                                String charSequence = md1Var2.getText().toString();
                                hd1Var.i = md1Var2.getMeasuredWidth();
                                float[] fArr = new float[3];
                                hd1.g(md1Var2, fArr);
                                mab w = md1Var2.J0 ? md1Var2.w(intValue) : null;
                                if (w != null) {
                                    md1Var2.H0 = w;
                                    md1Var2.K0 = true;
                                    CharSequence charSequence2 = w.c;
                                    if (charSequence2 == null) {
                                        charSequence2 = "";
                                    }
                                    md1Var2.setText(charSequence2);
                                    md1Var2.K0 = false;
                                    md1Var2.getEditText().setSelection(md1Var2.getEditText().length());
                                    yjf yjfVar = md1Var2.P0;
                                    if (yjfVar != null) {
                                        ld1 ld1Var = md1Var2.R0;
                                        long j = w.a;
                                        if (ld1Var != null) {
                                            j = Math.max(j, ((hd1) ((jt2) ld1Var).b).a.j0());
                                        }
                                        yjfVar.a(Long.valueOf(j));
                                    }
                                    cd1 cd1Var4 = hd1Var.e;
                                    float f = fArr[0];
                                    float f2 = fArr[1];
                                    float f3 = fArr[2];
                                    CharSequence x = md1Var2.x(-1);
                                    CharSequence x2 = md1Var2.x(1);
                                    cd1Var4.b();
                                    cd1Var4.N = f;
                                    cd1Var4.O = f2;
                                    cd1Var4.P = f3;
                                    bd1[] bd1VarArr = cd1Var4.a;
                                    bd1 bd1Var = bd1VarArr[intValue < 0 ? (char) 0 : (char) 1];
                                    for (bd1 bd1Var2 : bd1VarArr) {
                                        ore oreVar = bd1Var2.h;
                                        bd1Var2.i = oreVar;
                                        bd1Var2.k = oreVar != null;
                                        bd1Var2.j = bd1Var2.e.c;
                                    }
                                    cd1Var4.V = bd1Var.g;
                                    cd1Var4.W = charSequence != null ? charSequence.toString() : "";
                                    bd1VarArr[0].b(x == null ? null : x.toString());
                                    bd1VarArr[1].b(x2 != null ? x2.toString() : null);
                                    cd1Var4.U = bd1Var;
                                    cd1Var4.T = SystemClock.elapsedRealtime();
                                    cd1Var4.invalidate();
                                    md1Var2.getEditText().setAlpha(0.0f);
                                    md1Var2.setSelectionWidth(hd1Var.i);
                                    break;
                                }
                            }
                            break;
                        default:
                            Float f4 = (Float) obj;
                            md1 md1Var3 = hd1Var.f;
                            if (md1Var3 != null) {
                                if (f4.floatValue() >= 1.0f) {
                                    md1Var3.getEditText().setAlpha(1.0f);
                                    md1Var3.setSelectionWidth(-1.0f);
                                    break;
                                } else {
                                    md1Var3.setSelectionWidth(pm.V1(hd1Var.i, md1Var3.getMeasuredWidth(), f4.floatValue()));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.a.T().addView(this.e, g2i.c(-1.0f, -1));
        }
        this.e.setVisibility(0);
        o1Var.run();
    }
}
