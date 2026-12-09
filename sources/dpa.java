// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dpa extends m4a {
    public final /* synthetic */ kra J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dpa(kra kraVar, Context context, e eVar, int i, long j, iwb iwbVar) {
        super(context, eVar, i, j, iwbVar);
        this.J = kraVar;
    }

    @Override // m4a
    public final void b(boolean z) {
        gpa gpaVar = this.J.L0;
        gpaVar.setAlpha(1.0f - this.F);
        gpaVar.setPivotX(gpaVar.getWidth() / 2.0f);
        gpaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        gpaVar.setPivotY(bm.M(48.0f));
        gpaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override // m4a
    public final boolean f(bd9 bd9Var) {
        rpa rpaVar;
        kra kraVar = this.J;
        t7 t7Var = kraVar.q0;
        if (t7Var == null) {
            return false;
        }
        kraVar.Z0 = bd9Var;
        String obj = t7Var.getSearchField().getText().toString();
        kraVar.X0 = (obj.length() == 0 && kraVar.Z0 == null) ? false : true;
        kraVar.E1(false);
        int i = kraVar.n0[0].F;
        if (i == 11) {
            wqa wqaVar = kraVar.V;
            if (wqaVar != null) {
                wqaVar.E(kraVar.Z0, obj);
            }
            bm.w1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (rpaVar = kraVar.W) != null) {
            rw1 rw1Var = rpaVar.a;
            kt1 kt1Var = rw1Var.D1;
            if (kt1Var != null) {
                kt1Var.e(bd9Var, true);
            }
            boolean z = (TextUtils.isEmpty(rw1Var.I3) && rw1Var.F3 == null) ? false : true;
            rw1Var.H3 = z;
            rw1Var.r0 = z;
            rw1Var.Qc(false);
            rw1Var.sd();
        }
        return true;
    }

    @Override // m4a
    public final void h(boolean z) {
        super.h(z);
        kra kraVar = this.J;
        dpa dpaVar = kraVar.M0;
        g(kraVar.Y0 && (kraVar.getSelectedTab() == 11 || kraVar.getSelectedTab() == 12) && dpaVar.a());
        t7 t7Var = kraVar.p0;
        if (t7Var != null) {
            int i = (a() && kraVar.y1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            la9 la9Var = t7Var.y;
            if (la9Var != null && t7Var.E != i) {
                if (z) {
                    t7Var.E = i;
                    bm.O3(la9Var, i);
                } else {
                    t7Var.E = i;
                    la9Var.setImageResource(i);
                }
            }
        }
        t7 t7Var2 = kraVar.q0;
        if (t7Var2 != null) {
            t7Var2.setSearchFieldHint(kh6.M0((dpaVar != null && dpaVar.a() && kraVar.getSelectedTab() == 11) ? 2131745532 : 2131745500, null));
        }
    }
}
