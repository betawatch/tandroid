// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class o14 implements jnc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ w34 b;

    public o14(w34 w34Var, boolean z) {
        this.b = w34Var;
        this.a = z;
    }

    @Override // jnc
    public final void a(int i) {
        w34 w34Var = this.b;
        l14 l14Var = w34Var.h;
        boolean z = false;
        if (l14Var != null) {
            int currentItem = l14Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (w34Var.B1 != i2) {
                w34Var.B1 = i2;
                fg7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        w34Var.L(i == 0, true);
        if (i == 2 && (this.a || w34Var.w0)) {
            z = true;
        }
        w34Var.Q(z, true);
        if (w34Var.u1.z()) {
            if (i == 0) {
                w04 w04Var = w34Var.W;
                if (w04Var != null) {
                    w04Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                b14 b14Var = w34Var.p0;
                if (b14Var != null) {
                    b14Var.d.requestFocus();
                    return;
                }
                return;
            }
            i14 i14Var = w34Var.H0;
            if (i14Var != null) {
                i14Var.d.requestFocus();
            }
        }
    }

    @Override // jnc
    public final void b(float f, int i, int i2) {
        w34 w34Var = this.b;
        k34 k34Var = w34Var.H0;
        k34 k34Var2 = w34Var.p0;
        k34 k34Var3 = w34Var.W;
        k14 k14Var = w34Var.D0;
        e14 e14Var = w34Var.E0;
        e24 e24Var = w34Var.q0;
        z04 z04Var = w34Var.i0;
        j24 j24Var = w34Var.Q;
        boolean z = true;
        if (w34Var.y0 != null && w34Var.h0 != null) {
            if (i == 0) {
                j24Var.setVisibility(0);
                z04Var.setVisibility(f == 0.0f ? 8 : 0);
                e24Var.setVisibility(f == 0.0f ? 8 : 0);
                e14Var.setVisibility(8);
                if (k14Var != null) {
                    k14Var.setVisibility(8);
                }
            } else if (i == 1) {
                j24Var.setVisibility(8);
                z04Var.setVisibility(0);
                e24Var.setVisibility(0);
                e14Var.setVisibility(f == 0.0f ? 8 : 0);
                if (k14Var != null) {
                    k14Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                j24Var.setVisibility(8);
                z04Var.setVisibility(8);
                e24Var.setVisibility(8);
                e14Var.setVisibility(0);
                if (k14Var != null) {
                    k14Var.setVisibility(0);
                }
            }
        }
        w34Var.getMeasuredWidth();
        w34Var.getPaddingLeft();
        w34Var.getPaddingRight();
        x24 x24Var = w34Var.u1;
        if (x24Var != null) {
            if (i == 1) {
                x24Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                x24Var.r(3);
            } else {
                x24Var.r(0);
            }
        }
        w34Var.M(true);
        int currentItem = w34Var.h.getCurrentItem();
        k34 k34Var4 = currentItem == 0 ? k34Var3 : currentItem == 1 ? k34Var2 : k34Var;
        String obj = k34Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            k34 k34Var5 = i3 == 0 ? k34Var3 : i3 == 1 ? k34Var2 : k34Var;
            if (k34Var5 != null) {
                i34 i34Var = k34Var5.d;
                if (k34Var5 != k34Var4 && i34Var != null && !i34Var.getText().toString().equals(obj)) {
                    i34Var.setText(obj);
                    i34Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        w34Var.R(z);
        w34Var.Z();
    }

    @Override // jnc
    public final void c(int i) {
    }
}
