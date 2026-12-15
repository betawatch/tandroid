// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class uqa extends p7 {
    public final /* synthetic */ rsa a;

    public uqa(rsa rsaVar) {
        this.a = rsaVar;
    }

    @Override // p7
    public final void g() {
        this.a.q0.setTranslationX(((View) r2.getParent()).getMeasuredWidth() - r2.getRight());
    }

    @Override // p7
    public final void h() {
        rsa rsaVar = this.a;
        jqa jqaVar = rsaVar.M0;
        ImageView imageView = rsaVar.u0;
        rsaVar.Y0 = false;
        rsaVar.Z0 = null;
        t7 t7Var = rsaVar.p0;
        if (t7Var != null) {
            t7Var.setVisibility(0);
        }
        if (imageView != null && rsaVar.W(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (jqaVar != null) {
            jqaVar.d.O(new j62((byte) 2));
            jqaVar.h = 0L;
            jqaVar.g(false);
        }
        xqa xqaVar = rsaVar.W;
        if (xqaVar != null) {
            ow1 ow1Var = xqaVar.a;
            xv1 xv1Var = ow1Var.vd;
            if (xv1Var != null) {
                xv1Var.h();
            }
            ow1Var.H3 = false;
            ow1Var.r0 = false;
            ow1Var.Oc(false);
            ow1Var.rd();
        }
        rsaVar.X0 = false;
        rsaVar.setSearchItemVisibility(0);
        rsaVar.j0.G(null, true);
        rsaVar.l0.G(null, true);
        rsaVar.k0.G(null, true);
        rsaVar.m0.F(null, true);
        dsa dsaVar = rsaVar.V;
        if (dsaVar != null) {
            dsaVar.E(null, null);
        }
        rsaVar.V0(false);
        hb9 hb9Var = rsaVar.v0;
        if (hb9Var != null) {
            hb9Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(f73.h).start();
        }
        if (rsaVar.C0) {
            rsaVar.C0 = false;
        } else {
            rsaVar.E1(false);
        }
    }

    @Override // p7
    public final void i() {
        rsa rsaVar = this.a;
        rsaVar.Y0 = true;
        jqa jqaVar = rsaVar.M0;
        if (jqaVar != null) {
            jqaVar.g((rsaVar.getSelectedTab() == 11 || rsaVar.getSelectedTab() == 12) && jqaVar.a());
        }
        ImageView imageView = rsaVar.u0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        t7 t7Var = rsaVar.p0;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        rsaVar.setSearchItemVisibility(8);
        rsaVar.V0(true);
        hb9 hb9Var = rsaVar.v0;
        if (hb9Var != null) {
            hb9Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(f73.h).start();
        }
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        xqa xqaVar = this.a.W;
        if (xqaVar != null) {
            xqaVar.a.I7();
        }
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        dsa dsaVar;
        String obj = editTextBoldCursor.getText().toString();
        rsa rsaVar = this.a;
        xqa xqaVar = rsaVar.W;
        if (xqaVar != null) {
            ow1 ow1Var = xqaVar.a;
            t7 t7Var = ow1Var.k0;
            if (t7Var != null) {
                ow1Var.I3 = obj;
                t7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && rsaVar.Z0 == null) {
                ow1 ow1Var2 = xqaVar.a;
                xv1 xv1Var = ow1Var2.vd;
                if (xv1Var != null) {
                    xv1Var.h();
                }
                ow1Var2.H3 = false;
                ow1Var2.r0 = false;
                ow1Var2.Oc(false);
                ow1Var2.rd();
            }
        }
        rsaVar.setSearchItemVisibility(8);
        rsaVar.X0 = (obj.length() == 0 && rsaVar.Z0 == null) ? false : true;
        rsaVar.post(new afa(this, (byte) 8));
        int i = rsaVar.n0[0].F;
        if (i == 1) {
            mra mraVar = rsaVar.j0;
            if (mraVar != null) {
                mraVar.G(obj, true);
                return;
            }
            return;
        }
        if (i == 3) {
            mra mraVar2 = rsaVar.l0;
            if (mraVar2 != null) {
                mraVar2.G(obj, true);
                return;
            }
            return;
        }
        if (i == 4) {
            mra mraVar3 = rsaVar.k0;
            if (mraVar3 != null) {
                mraVar3.G(obj, true);
                return;
            }
            return;
        }
        if (i == 7) {
            jra jraVar = rsaVar.m0;
            if (jraVar != null) {
                jraVar.F(obj, true);
                return;
            }
            return;
        }
        if (i != 11 || (dsaVar = rsaVar.V) == null) {
            return;
        }
        dsaVar.E(rsaVar.Z0, obj);
    }
}
