// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class j24 implements eoc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ r44 b;

    public j24(r44 r44Var, boolean z) {
        this.b = r44Var;
        this.a = z;
    }

    @Override // eoc
    public final void a(int i) {
        r44 r44Var = this.b;
        g24 g24Var = r44Var.h;
        boolean z = false;
        if (g24Var != null) {
            int currentItem = g24Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (r44Var.B1 != i2) {
                r44Var.B1 = i2;
                zg7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        r44Var.L(i == 0, true);
        if (i == 2 && (this.a || r44Var.w0)) {
            z = true;
        }
        r44Var.Q(z, true);
        if (r44Var.u1.z()) {
            if (i == 0) {
                r14 r14Var = r44Var.W;
                if (r14Var != null) {
                    r14Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                w14 w14Var = r44Var.p0;
                if (w14Var != null) {
                    w14Var.d.requestFocus();
                    return;
                }
                return;
            }
            d24 d24Var = r44Var.H0;
            if (d24Var != null) {
                d24Var.d.requestFocus();
            }
        }
    }

    @Override // eoc
    public final void b(float f, int i, int i2) {
        r44 r44Var = this.b;
        f44 f44Var = r44Var.H0;
        f44 f44Var2 = r44Var.p0;
        f44 f44Var3 = r44Var.W;
        f24 f24Var = r44Var.D0;
        z14 z14Var = r44Var.E0;
        z24 z24Var = r44Var.q0;
        u14 u14Var = r44Var.i0;
        e34 e34Var = r44Var.Q;
        boolean z = true;
        if (r44Var.y0 != null && r44Var.h0 != null) {
            if (i == 0) {
                e34Var.setVisibility(0);
                u14Var.setVisibility(f == 0.0f ? 8 : 0);
                z24Var.setVisibility(f == 0.0f ? 8 : 0);
                z14Var.setVisibility(8);
                if (f24Var != null) {
                    f24Var.setVisibility(8);
                }
            } else if (i == 1) {
                e34Var.setVisibility(8);
                u14Var.setVisibility(0);
                z24Var.setVisibility(0);
                z14Var.setVisibility(f == 0.0f ? 8 : 0);
                if (f24Var != null) {
                    f24Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                e34Var.setVisibility(8);
                u14Var.setVisibility(8);
                z24Var.setVisibility(8);
                z14Var.setVisibility(0);
                if (f24Var != null) {
                    f24Var.setVisibility(0);
                }
            }
        }
        r44Var.getMeasuredWidth();
        r44Var.getPaddingLeft();
        r44Var.getPaddingRight();
        s34 s34Var = r44Var.u1;
        if (s34Var != null) {
            if (i == 1) {
                s34Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                s34Var.r(3);
            } else {
                s34Var.r(0);
            }
        }
        r44Var.M(true);
        int currentItem = r44Var.h.getCurrentItem();
        f44 f44Var4 = currentItem == 0 ? f44Var3 : currentItem == 1 ? f44Var2 : f44Var;
        String obj = f44Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            f44 f44Var5 = i3 == 0 ? f44Var3 : i3 == 1 ? f44Var2 : f44Var;
            if (f44Var5 != null) {
                d44 d44Var = f44Var5.d;
                if (f44Var5 != f44Var4 && d44Var != null && !d44Var.getText().toString().equals(obj)) {
                    d44Var.setText(obj);
                    d44Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        r44Var.R(z);
        r44Var.Z();
    }

    @Override // eoc
    public final void c(int i) {
    }
}
