// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class iqa extends l5a {
    public final /* synthetic */ qsa J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iqa(qsa qsaVar, Context context, e eVar, int i, long j, yxb yxbVar) {
        super(context, eVar, i, j, yxbVar);
        this.J = qsaVar;
    }

    @Override // l5a
    public final void b(boolean z) {
        lqa lqaVar = this.J.L0;
        lqaVar.setAlpha(1.0f - this.F);
        lqaVar.setPivotX(lqaVar.getWidth() / 2.0f);
        lqaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        lqaVar.setPivotY(bm.M(48.0f));
        lqaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override // l5a
    public final boolean f(xd9 xd9Var) {
        wqa wqaVar;
        qsa qsaVar = this.J;
        t7 t7Var = qsaVar.q0;
        if (t7Var == null) {
            return false;
        }
        qsaVar.Z0 = xd9Var;
        String obj = t7Var.getSearchField().getText().toString();
        qsaVar.X0 = (obj.length() == 0 && qsaVar.Z0 == null) ? false : true;
        qsaVar.E1(false);
        int i = qsaVar.n0[0].F;
        if (i == 11) {
            csa csaVar = qsaVar.V;
            if (csaVar != null) {
                csaVar.E(qsaVar.Z0, obj);
            }
            bm.w1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (wqaVar = qsaVar.W) != null) {
            ow1 ow1Var = wqaVar.a;
            ht1 ht1Var = ow1Var.D1;
            if (ht1Var != null) {
                ht1Var.e(xd9Var, true);
            }
            boolean z = (TextUtils.isEmpty(ow1Var.I3) && ow1Var.F3 == null) ? false : true;
            ow1Var.H3 = z;
            ow1Var.r0 = z;
            ow1Var.Oc(false);
            ow1Var.rd();
        }
        return true;
    }

    @Override // l5a
    public final void h(boolean z) {
        super.h(z);
        qsa qsaVar = this.J;
        iqa iqaVar = qsaVar.M0;
        g(qsaVar.Y0 && (qsaVar.getSelectedTab() == 11 || qsaVar.getSelectedTab() == 12) && iqaVar.a());
        t7 t7Var = qsaVar.p0;
        if (t7Var != null) {
            int i = (a() && qsaVar.y1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            gb9 gb9Var = t7Var.y;
            if (gb9Var != null && t7Var.E != i) {
                if (z) {
                    t7Var.E = i;
                    bm.O3(gb9Var, i);
                } else {
                    t7Var.E = i;
                    gb9Var.setImageResource(i);
                }
            }
        }
        t7 t7Var2 = qsaVar.q0;
        if (t7Var2 != null) {
            t7Var2.setSearchFieldHint(hi6.M0((iqaVar != null && iqaVar.a() && qsaVar.getSelectedTab() == 11) ? 2131745508 : 2131745476, null));
        }
    }
}
