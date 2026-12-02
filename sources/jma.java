// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class jma extends n7 {
    public final /* synthetic */ foa a;

    public jma(foa foaVar) {
        this.a = foaVar;
    }

    @Override // n7
    public final void g() {
        this.a.q0.setTranslationX(((View) r2.getParent()).getMeasuredWidth() - r2.getRight());
    }

    @Override // n7
    public final void h() {
        foa foaVar = this.a;
        yla ylaVar = foaVar.M0;
        ImageView imageView = foaVar.u0;
        foaVar.Y0 = false;
        foaVar.Z0 = null;
        r7 r7Var = foaVar.p0;
        if (r7Var != null) {
            r7Var.setVisibility(0);
        }
        if (imageView != null && foaVar.U(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (ylaVar != null) {
            ylaVar.d.N(new q52((byte) 2));
            ylaVar.h = 0L;
            ylaVar.g(false);
        }
        mma mmaVar = foaVar.W;
        if (mmaVar != null) {
            vv1 vv1Var = mmaVar.a;
            fv1 fv1Var = vv1Var.nd;
            if (fv1Var != null) {
                fv1Var.h();
            }
            vv1Var.H3 = false;
            vv1Var.r0 = false;
            vv1Var.Oc(false);
            vv1Var.pd();
        }
        foaVar.X0 = false;
        foaVar.setSearchItemVisibility(0);
        foaVar.j0.G(null, true);
        foaVar.l0.G(null, true);
        foaVar.k0.G(null, true);
        foaVar.m0.F(null, true);
        rna rnaVar = foaVar.V;
        if (rnaVar != null) {
            rnaVar.E(null, null);
        }
        foaVar.R0(false);
        w69 w69Var = foaVar.v0;
        if (w69Var != null) {
            w69Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(q53.h).start();
        }
        if (foaVar.C0) {
            foaVar.C0 = false;
        } else {
            foaVar.z1(false);
        }
    }

    @Override // n7
    public final void i() {
        foa foaVar = this.a;
        foaVar.Y0 = true;
        yla ylaVar = foaVar.M0;
        if (ylaVar != null) {
            ylaVar.g((foaVar.getSelectedTab() == 11 || foaVar.getSelectedTab() == 12) && ylaVar.a());
        }
        ImageView imageView = foaVar.u0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        r7 r7Var = foaVar.p0;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        foaVar.setSearchItemVisibility(8);
        foaVar.R0(true);
        w69 w69Var = foaVar.v0;
        if (w69Var != null) {
            w69Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(q53.h).start();
        }
    }

    @Override // n7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        mma mmaVar = this.a.W;
        if (mmaVar != null) {
            mmaVar.a.L7();
        }
    }

    @Override // n7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        rna rnaVar;
        String obj = editTextBoldCursor.getText().toString();
        foa foaVar = this.a;
        mma mmaVar = foaVar.W;
        if (mmaVar != null) {
            vv1 vv1Var = mmaVar.a;
            r7 r7Var = vv1Var.k0;
            if (r7Var != null) {
                vv1Var.I3 = obj;
                r7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && foaVar.Z0 == null) {
                vv1 vv1Var2 = mmaVar.a;
                fv1 fv1Var = vv1Var2.nd;
                if (fv1Var != null) {
                    fv1Var.h();
                }
                vv1Var2.H3 = false;
                vv1Var2.r0 = false;
                vv1Var2.Oc(false);
                vv1Var2.pd();
            }
        }
        foaVar.setSearchItemVisibility(8);
        foaVar.X0 = (obj.length() == 0 && foaVar.Z0 == null) ? false : true;
        foaVar.post(new n0a(this, (byte) 27));
        int i = foaVar.n0[0].F;
        if (i == 1) {
            bna bnaVar = foaVar.j0;
            if (bnaVar != null) {
                bnaVar.G(obj, true);
                return;
            }
            return;
        }
        if (i == 3) {
            bna bnaVar2 = foaVar.l0;
            if (bnaVar2 != null) {
                bnaVar2.G(obj, true);
                return;
            }
            return;
        }
        if (i == 4) {
            bna bnaVar3 = foaVar.k0;
            if (bnaVar3 != null) {
                bnaVar3.G(obj, true);
                return;
            }
            return;
        }
        if (i == 7) {
            xma xmaVar = foaVar.m0;
            if (xmaVar != null) {
                xmaVar.F(obj, true);
                return;
            }
            return;
        }
        if (i != 11 || (rnaVar = foaVar.V) == null) {
            return;
        }
        rnaVar.E(foaVar.Z0, obj);
    }
}
