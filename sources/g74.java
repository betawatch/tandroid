// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class g74 implements w3d {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ n94 b;

    public g74(n94 n94Var, boolean z) {
        this.b = n94Var;
        this.a = z;
    }

    @Override // w3d
    public final void a(int i) {
        n94 n94Var = this.b;
        d74 d74Var = n94Var.h;
        boolean z = false;
        if (d74Var != null) {
            int currentItem = d74Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (n94Var.E1 != i2) {
                n94Var.E1 = i2;
                cq7.f1().edit().putInt("selected_page", i2).commit();
            }
        }
        n94Var.K(i == 0, true);
        if (i == 2 && (this.a || n94Var.z0)) {
            z = true;
        }
        n94Var.P(z, true);
        if (n94Var.x1.z()) {
            if (i == 0) {
                p64 p64Var = n94Var.c0;
                if (p64Var != null) {
                    p64Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                u64 u64Var = n94Var.s0;
                if (u64Var != null) {
                    u64Var.d.requestFocus();
                    return;
                }
                return;
            }
            a74 a74Var = n94Var.K0;
            if (a74Var != null) {
                a74Var.d.requestFocus();
            }
        }
    }

    @Override // w3d
    public final void b(float f, int i, int i2) {
        n94 n94Var = this.b;
        b94 b94Var = n94Var.K0;
        b94 b94Var2 = n94Var.s0;
        b94 b94Var3 = n94Var.c0;
        c74 c74Var = n94Var.G0;
        x64 x64Var = n94Var.H0;
        w74 w74Var = n94Var.t0;
        s64 s64Var = n94Var.l0;
        a84 a84Var = n94Var.T;
        boolean z = true;
        if (n94Var.B0 != null && n94Var.k0 != null) {
            if (i == 0) {
                a84Var.setVisibility(0);
                s64Var.setVisibility(f == 0.0f ? 8 : 0);
                w74Var.setVisibility(f == 0.0f ? 8 : 0);
                x64Var.setVisibility(8);
                if (c74Var != null) {
                    c74Var.setVisibility(8);
                }
            } else if (i == 1) {
                a84Var.setVisibility(8);
                s64Var.setVisibility(0);
                w74Var.setVisibility(0);
                x64Var.setVisibility(f == 0.0f ? 8 : 0);
                if (c74Var != null) {
                    c74Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                a84Var.setVisibility(8);
                s64Var.setVisibility(8);
                w74Var.setVisibility(8);
                x64Var.setVisibility(0);
                if (c74Var != null) {
                    c74Var.setVisibility(0);
                }
            }
        }
        n94Var.getMeasuredWidth();
        n94Var.getPaddingLeft();
        n94Var.getPaddingRight();
        o84 o84Var = n94Var.x1;
        if (o84Var != null) {
            if (i == 1) {
                o84Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                o84Var.r(3);
            } else {
                o84Var.r(0);
            }
        }
        n94Var.L(true);
        int currentItem = n94Var.h.getCurrentItem();
        b94 b94Var4 = currentItem == 0 ? b94Var3 : currentItem == 1 ? b94Var2 : b94Var;
        String obj = b94Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            b94 b94Var5 = i3 == 0 ? b94Var3 : i3 == 1 ? b94Var2 : b94Var;
            if (b94Var5 != null) {
                z84 z84Var = b94Var5.d;
                if (b94Var5 != b94Var4 && z84Var != null && !z84Var.getText().toString().equals(obj)) {
                    z84Var.setText(obj);
                    z84Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        n94Var.Q(z);
        n94Var.Y();
    }

    @Override // w3d
    public final void c(int i) {
    }
}
