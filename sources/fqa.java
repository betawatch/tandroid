// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fqa extends i5a {
    public final /* synthetic */ nsa J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fqa(nsa nsaVar, Context context, e eVar, int i, long j, rxb rxbVar) {
        super(context, eVar, i, j, rxbVar);
        this.J = nsaVar;
    }

    @Override // i5a
    public final void b(boolean z) {
        iqa iqaVar = this.J.L0;
        iqaVar.setAlpha(1.0f - this.F);
        iqaVar.setPivotX(iqaVar.getWidth() / 2.0f);
        iqaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        iqaVar.setPivotY(bm.M(48.0f));
        iqaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override // i5a
    public final boolean f(ud9 ud9Var) {
        tqa tqaVar;
        nsa nsaVar = this.J;
        t7 t7Var = nsaVar.q0;
        if (t7Var == null) {
            return false;
        }
        nsaVar.Z0 = ud9Var;
        String obj = t7Var.getSearchField().getText().toString();
        nsaVar.X0 = (obj.length() == 0 && nsaVar.Z0 == null) ? false : true;
        nsaVar.E1(false);
        int i = nsaVar.n0[0].F;
        if (i == 11) {
            zra zraVar = nsaVar.V;
            if (zraVar != null) {
                zraVar.E(nsaVar.Z0, obj);
            }
            bm.w1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (tqaVar = nsaVar.W) != null) {
            ow1 ow1Var = tqaVar.a;
            ht1 ht1Var = ow1Var.D1;
            if (ht1Var != null) {
                ht1Var.e(ud9Var, true);
            }
            boolean z = (TextUtils.isEmpty(ow1Var.I3) && ow1Var.F3 == null) ? false : true;
            ow1Var.H3 = z;
            ow1Var.r0 = z;
            ow1Var.Oc(false);
            ow1Var.rd();
        }
        return true;
    }

    @Override // i5a
    public final void h(boolean z) {
        super.h(z);
        nsa nsaVar = this.J;
        fqa fqaVar = nsaVar.M0;
        g(nsaVar.Y0 && (nsaVar.getSelectedTab() == 11 || nsaVar.getSelectedTab() == 12) && fqaVar.a());
        t7 t7Var = nsaVar.p0;
        if (t7Var != null) {
            int i = (a() && nsaVar.y1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            db9 db9Var = t7Var.y;
            if (db9Var != null && t7Var.E != i) {
                if (z) {
                    t7Var.E = i;
                    bm.O3(db9Var, i);
                } else {
                    t7Var.E = i;
                    db9Var.setImageResource(i);
                }
            }
        }
        t7 t7Var2 = nsaVar.q0;
        if (t7Var2 != null) {
            t7Var2.setSearchFieldHint(fi6.M0((fqaVar != null && fqaVar.a() && nsaVar.getSelectedTab() == 11) ? 2131745508 : 2131745476, null));
        }
    }
}
