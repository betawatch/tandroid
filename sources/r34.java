// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r34 implements bff {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ t54 b;

    public r34(t54 t54Var, boolean z) {
        this.b = t54Var;
        this.a = z;
    }

    @Override // bff
    public final void a(int i) {
        t54 t54Var = this.b;
        p34 p34Var = t54Var.h;
        boolean z = false;
        if (p34Var != null) {
            int currentItem = p34Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (t54Var.E1 != i2) {
                t54Var.E1 = i2;
                gj7.f1().edit().putInt("selected_page", i2).commit();
            }
        }
        t54Var.K(i == 0, true);
        if (i == 2 && (this.a || t54Var.z0)) {
            z = true;
        }
        t54Var.P(z, true);
        if (t54Var.x1.y()) {
            if (i == 0) {
                h34 h34Var = t54Var.c0;
                if (h34Var != null) {
                    h34Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                h34 h34Var2 = t54Var.s0;
                if (h34Var2 != null) {
                    h34Var2.d.requestFocus();
                    return;
                }
                return;
            }
            h34 h34Var3 = t54Var.K0;
            if (h34Var3 != null) {
                h34Var3.d.requestFocus();
            }
        }
    }

    @Override // bff
    public final void b(float f, int i, int i2) {
        t54 t54Var = this.b;
        h34 h34Var = t54Var.K0;
        h34 h34Var2 = t54Var.s0;
        h34 h34Var3 = t54Var.c0;
        u6a u6aVar = t54Var.G0;
        j34 j34Var = t54Var.H0;
        d44 d44Var = t54Var.t0;
        j34 j34Var2 = t54Var.l0;
        h44 h44Var = t54Var.T;
        boolean z = true;
        if (t54Var.B0 != null && t54Var.k0 != null) {
            if (i == 0) {
                h44Var.setVisibility(0);
                j34Var2.setVisibility(f == 0.0f ? 8 : 0);
                d44Var.setVisibility(f == 0.0f ? 8 : 0);
                j34Var.setVisibility(8);
                if (u6aVar != null) {
                    u6aVar.setVisibility(8);
                }
            } else if (i == 1) {
                h44Var.setVisibility(8);
                j34Var2.setVisibility(0);
                d44Var.setVisibility(0);
                j34Var.setVisibility(f == 0.0f ? 8 : 0);
                if (u6aVar != null) {
                    u6aVar.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                h44Var.setVisibility(8);
                j34Var2.setVisibility(8);
                d44Var.setVisibility(8);
                j34Var.setVisibility(0);
                if (u6aVar != null) {
                    u6aVar.setVisibility(0);
                }
            }
        }
        t54Var.getMeasuredWidth();
        t54Var.getPaddingLeft();
        t54Var.getPaddingRight();
        v44 v44Var = t54Var.x1;
        if (v44Var != null) {
            if (i == 1) {
                v44Var.q(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                v44Var.q(3);
            } else {
                v44Var.q(0);
            }
        }
        t54Var.L(true);
        int currentItem = t54Var.h.getCurrentItem();
        h34 h34Var4 = currentItem == 0 ? h34Var3 : currentItem == 1 ? h34Var2 : h34Var;
        String obj = h34Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            h34 h34Var5 = i3 == 0 ? h34Var3 : i3 == 1 ? h34Var2 : h34Var;
            if (h34Var5 != null) {
                g54 g54Var = h34Var5.d;
                if (h34Var5 != h34Var4 && g54Var != null && !g54Var.getText().toString().equals(obj)) {
                    g54Var.setText(obj);
                    g54Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        t54Var.Q(z);
        t54Var.Y();
    }

    @Override // bff
    public final void c(int i) {
    }
}
