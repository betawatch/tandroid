// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class i74 implements h5d {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ p94 b;

    public i74(p94 p94Var, boolean z) {
        this.b = p94Var;
        this.a = z;
    }

    @Override // h5d
    public final void a(int i) {
        p94 p94Var = this.b;
        f74 f74Var = p94Var.h;
        boolean z = false;
        if (f74Var != null) {
            int currentItem = f74Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (p94Var.E1 != i2) {
                p94Var.E1 = i2;
                pq7.e1().edit().putInt("selected_page", i2).commit();
            }
        }
        p94Var.K(i == 0, true);
        if (i == 2 && (this.a || p94Var.z0)) {
            z = true;
        }
        p94Var.P(z, true);
        if (p94Var.x1.z()) {
            if (i == 0) {
                r64 r64Var = p94Var.c0;
                if (r64Var != null) {
                    r64Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                w64 w64Var = p94Var.s0;
                if (w64Var != null) {
                    w64Var.d.requestFocus();
                    return;
                }
                return;
            }
            c74 c74Var = p94Var.K0;
            if (c74Var != null) {
                c74Var.d.requestFocus();
            }
        }
    }

    @Override // h5d
    public final void b(float f, int i, int i2) {
        p94 p94Var = this.b;
        d94 d94Var = p94Var.K0;
        d94 d94Var2 = p94Var.s0;
        d94 d94Var3 = p94Var.c0;
        e74 e74Var = p94Var.G0;
        z64 z64Var = p94Var.H0;
        y74 y74Var = p94Var.t0;
        u64 u64Var = p94Var.l0;
        c84 c84Var = p94Var.T;
        boolean z = true;
        if (p94Var.B0 != null && p94Var.k0 != null) {
            if (i == 0) {
                c84Var.setVisibility(0);
                u64Var.setVisibility(f == 0.0f ? 8 : 0);
                y74Var.setVisibility(f == 0.0f ? 8 : 0);
                z64Var.setVisibility(8);
                if (e74Var != null) {
                    e74Var.setVisibility(8);
                }
            } else if (i == 1) {
                c84Var.setVisibility(8);
                u64Var.setVisibility(0);
                y74Var.setVisibility(0);
                z64Var.setVisibility(f == 0.0f ? 8 : 0);
                if (e74Var != null) {
                    e74Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                c84Var.setVisibility(8);
                u64Var.setVisibility(8);
                y74Var.setVisibility(8);
                z64Var.setVisibility(0);
                if (e74Var != null) {
                    e74Var.setVisibility(0);
                }
            }
        }
        p94Var.getMeasuredWidth();
        p94Var.getPaddingLeft();
        p94Var.getPaddingRight();
        q84 q84Var = p94Var.x1;
        if (q84Var != null) {
            if (i == 1) {
                q84Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                q84Var.r(3);
            } else {
                q84Var.r(0);
            }
        }
        p94Var.L(true);
        int currentItem = p94Var.h.getCurrentItem();
        d94 d94Var4 = currentItem == 0 ? d94Var3 : currentItem == 1 ? d94Var2 : d94Var;
        String obj = d94Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            d94 d94Var5 = i3 == 0 ? d94Var3 : i3 == 1 ? d94Var2 : d94Var;
            if (d94Var5 != null) {
                b94 b94Var = d94Var5.d;
                if (d94Var5 != d94Var4 && b94Var != null && !b94Var.getText().toString().equals(obj)) {
                    b94Var.setText(obj);
                    b94Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        p94Var.Q(z);
        p94Var.Y();
    }

    @Override // h5d
    public final void c(int i) {
    }
}
