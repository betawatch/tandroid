// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class s34 implements yif {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ u54 b;

    public s34(u54 u54Var, boolean z) {
        this.b = u54Var;
        this.a = z;
    }

    @Override // yif
    public final void a(int i) {
        u54 u54Var = this.b;
        q34 q34Var = u54Var.h;
        boolean z = false;
        if (q34Var != null) {
            int currentItem = q34Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (u54Var.E1 != i2) {
                u54Var.E1 = i2;
                mk7.f1().edit().putInt("selected_page", i2).commit();
            }
        }
        u54Var.K(i == 0, true);
        if (i == 2 && (this.a || u54Var.z0)) {
            z = true;
        }
        u54Var.P(z, true);
        if (u54Var.x1.y()) {
            if (i == 0) {
                i34 i34Var = u54Var.c0;
                if (i34Var != null) {
                    i34Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                i34 i34Var2 = u54Var.s0;
                if (i34Var2 != null) {
                    i34Var2.d.requestFocus();
                    return;
                }
                return;
            }
            i34 i34Var3 = u54Var.K0;
            if (i34Var3 != null) {
                i34Var3.d.requestFocus();
            }
        }
    }

    @Override // yif
    public final void b(float f, int i, int i2) {
        u54 u54Var = this.b;
        i34 i34Var = u54Var.K0;
        i34 i34Var2 = u54Var.s0;
        i34 i34Var3 = u54Var.c0;
        p8a p8aVar = u54Var.G0;
        k34 k34Var = u54Var.H0;
        e44 e44Var = u54Var.t0;
        k34 k34Var2 = u54Var.l0;
        i44 i44Var = u54Var.T;
        boolean z = true;
        if (u54Var.B0 != null && u54Var.k0 != null) {
            if (i == 0) {
                i44Var.setVisibility(0);
                k34Var2.setVisibility(f == 0.0f ? 8 : 0);
                e44Var.setVisibility(f == 0.0f ? 8 : 0);
                k34Var.setVisibility(8);
                if (p8aVar != null) {
                    p8aVar.setVisibility(8);
                }
            } else if (i == 1) {
                i44Var.setVisibility(8);
                k34Var2.setVisibility(0);
                e44Var.setVisibility(0);
                k34Var.setVisibility(f == 0.0f ? 8 : 0);
                if (p8aVar != null) {
                    p8aVar.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                i44Var.setVisibility(8);
                k34Var2.setVisibility(8);
                e44Var.setVisibility(8);
                k34Var.setVisibility(0);
                if (p8aVar != null) {
                    p8aVar.setVisibility(0);
                }
            }
        }
        u54Var.getMeasuredWidth();
        u54Var.getPaddingLeft();
        u54Var.getPaddingRight();
        w44 w44Var = u54Var.x1;
        if (w44Var != null) {
            if (i == 1) {
                w44Var.q(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                w44Var.q(3);
            } else {
                w44Var.q(0);
            }
        }
        u54Var.L(true);
        int currentItem = u54Var.h.getCurrentItem();
        i34 i34Var4 = currentItem == 0 ? i34Var3 : currentItem == 1 ? i34Var2 : i34Var;
        String obj = i34Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            i34 i34Var5 = i3 == 0 ? i34Var3 : i3 == 1 ? i34Var2 : i34Var;
            if (i34Var5 != null) {
                h54 h54Var = i34Var5.d;
                if (i34Var5 != i34Var4 && h54Var != null && !h54Var.getText().toString().equals(obj)) {
                    h54Var.setText(obj);
                    h54Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        u54Var.Q(z);
        u54Var.Z();
    }

    @Override // yif
    public final void c(int i) {
    }
}
