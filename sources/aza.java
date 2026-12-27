// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class aza extends p7 {
    public final /* synthetic */ t0b a;

    public aza(t0b t0bVar) {
        this.a = t0bVar;
    }

    @Override // p7
    public final void g() {
        this.a.e0.setTranslationX(((View) r2.getParent()).getMeasuredWidth() - r2.getRight());
    }

    @Override // p7
    public final void h() {
        t0b t0bVar = this.a;
        oya oyaVar = t0bVar.A0;
        ImageView imageView = t0bVar.i0;
        t0bVar.M0 = false;
        t0bVar.N0 = null;
        t7 t7Var = t0bVar.d0;
        if (t7Var != null) {
            t7Var.setVisibility(0);
        }
        if (imageView != null && t0bVar.V(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (oyaVar != null) {
            oyaVar.d.P(new a82((byte) 2));
            oyaVar.h = 0L;
            oyaVar.g(false);
        }
        bza bzaVar = t0bVar.M;
        if (bzaVar != null) {
            yx1 yx1Var = bzaVar.a;
            hx1 hx1Var = yx1Var.Ed;
            if (hx1Var != null) {
                hx1Var.h();
            }
            yx1Var.L3 = false;
            yx1Var.v0 = false;
            yx1Var.fd(false);
            yx1Var.Jd();
        }
        t0bVar.L0 = false;
        t0bVar.setSearchItemVisibility(0);
        t0bVar.U.G(null, true);
        t0bVar.W.G(null, true);
        t0bVar.V.G(null, true);
        t0bVar.a0.F(null, true);
        f0b f0bVar = t0bVar.L;
        if (f0bVar != null) {
            f0bVar.E(null, null);
        }
        t0bVar.X0(false);
        ti9 ti9Var = t0bVar.j0;
        if (ti9Var != null) {
            ti9Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(c93.h).start();
        }
        if (t0bVar.q0) {
            t0bVar.q0 = false;
        } else {
            t0bVar.D1(false);
        }
    }

    @Override // p7
    public final void i() {
        t0b t0bVar = this.a;
        t0bVar.M0 = true;
        oya oyaVar = t0bVar.A0;
        if (oyaVar != null) {
            oyaVar.g((t0bVar.getSelectedTab() == 11 || t0bVar.getSelectedTab() == 12) && oyaVar.a());
        }
        ImageView imageView = t0bVar.i0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        t7 t7Var = t0bVar.d0;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        t0bVar.setSearchItemVisibility(8);
        t0bVar.X0(true);
        ti9 ti9Var = t0bVar.j0;
        if (ti9Var != null) {
            ti9Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(c93.h).start();
        }
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        bza bzaVar = this.a.M;
        if (bzaVar != null) {
            bzaVar.a.U7();
        }
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        f0b f0bVar;
        String obj = editTextBoldCursor.getText().toString();
        t0b t0bVar = this.a;
        bza bzaVar = t0bVar.M;
        if (bzaVar != null) {
            yx1 yx1Var = bzaVar.a;
            t7 t7Var = yx1Var.o0;
            if (t7Var != null) {
                yx1Var.M3 = obj;
                t7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && t0bVar.N0 == null) {
                yx1 yx1Var2 = bzaVar.a;
                hx1 hx1Var = yx1Var2.Ed;
                if (hx1Var != null) {
                    hx1Var.h();
                }
                yx1Var2.L3 = false;
                yx1Var2.v0 = false;
                yx1Var2.fd(false);
                yx1Var2.Jd();
            }
        }
        t0bVar.setSearchItemVisibility(8);
        t0bVar.L0 = (obj.length() == 0 && t0bVar.N0 == null) ? false : true;
        t0bVar.post(new xia(this, (byte) 17));
        int i = t0bVar.b0[0].y;
        if (i == 1) {
            qza qzaVar = t0bVar.U;
            if (qzaVar != null) {
                qzaVar.G(obj, true);
                return;
            }
            return;
        }
        if (i == 3) {
            qza qzaVar2 = t0bVar.W;
            if (qzaVar2 != null) {
                qzaVar2.G(obj, true);
                return;
            }
            return;
        }
        if (i == 4) {
            qza qzaVar3 = t0bVar.V;
            if (qzaVar3 != null) {
                qzaVar3.G(obj, true);
                return;
            }
            return;
        }
        if (i == 7) {
            nza nzaVar = t0bVar.a0;
            if (nzaVar != null) {
                nzaVar.F(obj, true);
                return;
            }
            return;
        }
        if (i != 11 || (f0bVar = t0bVar.L) == null) {
            return;
        }
        f0bVar.E(t0bVar.N0, obj);
    }
}
