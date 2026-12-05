// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class k24 implements tpc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ s44 b;

    public k24(s44 s44Var, boolean z) {
        this.b = s44Var;
        this.a = z;
    }

    @Override // tpc
    public final void a(int i) {
        s44 s44Var = this.b;
        h24 h24Var = s44Var.h;
        boolean z = false;
        if (h24Var != null) {
            int currentItem = h24Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (s44Var.B1 != i2) {
                s44Var.B1 = i2;
                kh7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        s44Var.L(i == 0, true);
        if (i == 2 && (this.a || s44Var.w0)) {
            z = true;
        }
        s44Var.Q(z, true);
        if (s44Var.u1.z()) {
            if (i == 0) {
                s14 s14Var = s44Var.W;
                if (s14Var != null) {
                    s14Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                x14 x14Var = s44Var.p0;
                if (x14Var != null) {
                    x14Var.d.requestFocus();
                    return;
                }
                return;
            }
            e24 e24Var = s44Var.H0;
            if (e24Var != null) {
                e24Var.d.requestFocus();
            }
        }
    }

    @Override // tpc
    public final void b(float f, int i, int i2) {
        s44 s44Var = this.b;
        g44 g44Var = s44Var.H0;
        g44 g44Var2 = s44Var.p0;
        g44 g44Var3 = s44Var.W;
        g24 g24Var = s44Var.D0;
        a24 a24Var = s44Var.E0;
        a34 a34Var = s44Var.q0;
        v14 v14Var = s44Var.i0;
        f34 f34Var = s44Var.Q;
        boolean z = true;
        if (s44Var.y0 != null && s44Var.h0 != null) {
            if (i == 0) {
                f34Var.setVisibility(0);
                v14Var.setVisibility(f == 0.0f ? 8 : 0);
                a34Var.setVisibility(f == 0.0f ? 8 : 0);
                a24Var.setVisibility(8);
                if (g24Var != null) {
                    g24Var.setVisibility(8);
                }
            } else if (i == 1) {
                f34Var.setVisibility(8);
                v14Var.setVisibility(0);
                a34Var.setVisibility(0);
                a24Var.setVisibility(f == 0.0f ? 8 : 0);
                if (g24Var != null) {
                    g24Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                f34Var.setVisibility(8);
                v14Var.setVisibility(8);
                a34Var.setVisibility(8);
                a24Var.setVisibility(0);
                if (g24Var != null) {
                    g24Var.setVisibility(0);
                }
            }
        }
        s44Var.getMeasuredWidth();
        s44Var.getPaddingLeft();
        s44Var.getPaddingRight();
        t34 t34Var = s44Var.u1;
        if (t34Var != null) {
            if (i == 1) {
                t34Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                t34Var.r(3);
            } else {
                t34Var.r(0);
            }
        }
        s44Var.M(true);
        int currentItem = s44Var.h.getCurrentItem();
        g44 g44Var4 = currentItem == 0 ? g44Var3 : currentItem == 1 ? g44Var2 : g44Var;
        String obj = g44Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            g44 g44Var5 = i3 == 0 ? g44Var3 : i3 == 1 ? g44Var2 : g44Var;
            if (g44Var5 != null) {
                e44 e44Var = g44Var5.d;
                if (g44Var5 != g44Var4 && e44Var != null && !e44Var.getText().toString().equals(obj)) {
                    e44Var.setText(obj);
                    e44Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        s44Var.R(z);
        s44Var.Z();
    }

    @Override // tpc
    public final void c(int i) {
    }
}
