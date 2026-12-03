// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mma extends z1a {
    public final /* synthetic */ toa J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mma(toa toaVar, Context context, e eVar, int i, long j, rtb rtbVar) {
        super(context, eVar, i, j, rtbVar);
        this.J = toaVar;
    }

    @Override // z1a
    public final void b(boolean z) {
        pma pmaVar = this.J.L0;
        pmaVar.setAlpha(1.0f - this.F);
        pmaVar.setPivotX(pmaVar.getWidth() / 2.0f);
        pmaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        pmaVar.setPivotY(ol.M(48.0f));
        pmaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override // z1a
    public final boolean f(ea9 ea9Var) {
        ana anaVar;
        toa toaVar = this.J;
        r7 r7Var = toaVar.q0;
        if (r7Var == null) {
            return false;
        }
        toaVar.Z0 = ea9Var;
        String obj = r7Var.getSearchField().getText().toString();
        toaVar.X0 = (obj.length() == 0 && toaVar.Z0 == null) ? false : true;
        toaVar.z1(false);
        int i = toaVar.n0[0].F;
        if (i == 11) {
            foa foaVar = toaVar.V;
            if (foaVar != null) {
                foaVar.E(toaVar.Z0, obj);
            }
            ol.u1(r7Var.getSearchField());
            return true;
        }
        if (i == 12 && (anaVar = toaVar.W) != null) {
            iw1 iw1Var = anaVar.a;
            zs1 zs1Var = iw1Var.D1;
            if (zs1Var != null) {
                zs1Var.e(ea9Var, true);
            }
            boolean z = (TextUtils.isEmpty(iw1Var.I3) && iw1Var.F3 == null) ? false : true;
            iw1Var.H3 = z;
            iw1Var.r0 = z;
            iw1Var.Pc(false);
            iw1Var.qd();
        }
        return true;
    }

    @Override // z1a
    public final void h(boolean z) {
        super.h(z);
        toa toaVar = this.J;
        mma mmaVar = toaVar.M0;
        g(toaVar.Y0 && (toaVar.getSelectedTab() == 11 || toaVar.getSelectedTab() == 12) && mmaVar.a());
        r7 r7Var = toaVar.p0;
        if (r7Var != null) {
            int i = (a() && toaVar.y1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            n79 n79Var = r7Var.y;
            if (n79Var != null && r7Var.E != i) {
                if (z) {
                    r7Var.E = i;
                    ol.M3(n79Var, i);
                } else {
                    r7Var.E = i;
                    n79Var.setImageResource(i);
                }
            }
        }
        r7 r7Var2 = toaVar.q0;
        if (r7Var2 != null) {
            r7Var2.setSearchFieldHint(of6.M0((mmaVar != null && mmaVar.a() && toaVar.getSelectedTab() == 11) ? 2131745583 : 2131745551, null));
        }
    }
}
