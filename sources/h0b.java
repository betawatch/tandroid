// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class h0b extends p7 {
    public final /* synthetic */ a2b a;

    public h0b(a2b a2bVar) {
        this.a = a2bVar;
    }

    @Override // p7
    public final void g() {
        this.a.e0.setTranslationX(((View) r2.getParent()).getMeasuredWidth() - r2.getRight());
    }

    @Override // p7
    public final void h() {
        a2b a2bVar = this.a;
        wza wzaVar = a2bVar.A0;
        ImageView imageView = a2bVar.i0;
        a2bVar.M0 = false;
        a2bVar.N0 = null;
        t7 t7Var = a2bVar.d0;
        if (t7Var != null) {
            t7Var.setVisibility(0);
        }
        if (imageView != null && a2bVar.V(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (wzaVar != null) {
            wzaVar.d.P(new i82((byte) 2));
            wzaVar.h = 0L;
            wzaVar.g(false);
        }
        i0b i0bVar = a2bVar.M;
        if (i0bVar != null) {
            gy1 gy1Var = i0bVar.a;
            px1 px1Var = gy1Var.Dd;
            if (px1Var != null) {
                px1Var.h();
            }
            gy1Var.L3 = false;
            gy1Var.v0 = false;
            gy1Var.bd(false);
            gy1Var.Ed();
        }
        a2bVar.L0 = false;
        a2bVar.setSearchItemVisibility(0);
        a2bVar.U.G(null, true);
        a2bVar.W.G(null, true);
        a2bVar.V.G(null, true);
        a2bVar.a0.F(null, true);
        m1b m1bVar = a2bVar.L;
        if (m1bVar != null) {
            m1bVar.E(null, null);
        }
        a2bVar.X0(false);
        yj9 yj9Var = a2bVar.j0;
        if (yj9Var != null) {
            yj9Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(m93.h).start();
        }
        if (a2bVar.q0) {
            a2bVar.q0 = false;
        } else {
            a2bVar.D1(false);
        }
    }

    @Override // p7
    public final void i() {
        a2b a2bVar = this.a;
        a2bVar.M0 = true;
        wza wzaVar = a2bVar.A0;
        if (wzaVar != null) {
            wzaVar.g((a2bVar.getSelectedTab() == 11 || a2bVar.getSelectedTab() == 12) && wzaVar.a());
        }
        ImageView imageView = a2bVar.i0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        t7 t7Var = a2bVar.d0;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        a2bVar.setSearchItemVisibility(8);
        a2bVar.X0(true);
        yj9 yj9Var = a2bVar.j0;
        if (yj9Var != null) {
            yj9Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(m93.h).start();
        }
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        i0b i0bVar = this.a.M;
        if (i0bVar != null) {
            i0bVar.a.R7();
        }
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        m1b m1bVar;
        String obj = editTextBoldCursor.getText().toString();
        a2b a2bVar = this.a;
        i0b i0bVar = a2bVar.M;
        if (i0bVar != null) {
            gy1 gy1Var = i0bVar.a;
            t7 t7Var = gy1Var.o0;
            if (t7Var != null) {
                gy1Var.M3 = obj;
                t7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && a2bVar.N0 == null) {
                gy1 gy1Var2 = i0bVar.a;
                px1 px1Var = gy1Var2.Dd;
                if (px1Var != null) {
                    px1Var.h();
                }
                gy1Var2.L3 = false;
                gy1Var2.v0 = false;
                gy1Var2.bd(false);
                gy1Var2.Ed();
            }
        }
        a2bVar.setSearchItemVisibility(8);
        a2bVar.L0 = (obj.length() == 0 && a2bVar.N0 == null) ? false : true;
        a2bVar.post(new fka(this, (byte) 17));
        int i = a2bVar.b0[0].y;
        if (i == 1) {
            x0b x0bVar = a2bVar.U;
            if (x0bVar != null) {
                x0bVar.G(obj, true);
                return;
            }
            return;
        }
        if (i == 3) {
            x0b x0bVar2 = a2bVar.W;
            if (x0bVar2 != null) {
                x0bVar2.G(obj, true);
                return;
            }
            return;
        }
        if (i == 4) {
            x0b x0bVar3 = a2bVar.V;
            if (x0bVar3 != null) {
                x0bVar3.G(obj, true);
                return;
            }
            return;
        }
        if (i == 7) {
            u0b u0bVar = a2bVar.a0;
            if (u0bVar != null) {
                u0bVar.F(obj, true);
                return;
            }
            return;
        }
        if (i != 11 || (m1bVar = a2bVar.L) == null) {
            return;
        }
        m1bVar.E(a2bVar.N0, obj);
    }
}
