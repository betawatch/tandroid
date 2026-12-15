// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class lqa extends o5a {
    public final /* synthetic */ tsa J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lqa(tsa tsaVar, Context context, e eVar, int i, long j, cyb cybVar) {
        super(context, eVar, i, j, cybVar);
        this.J = tsaVar;
    }

    @Override // o5a
    public final void b(boolean z) {
        oqa oqaVar = this.J.L0;
        oqaVar.setAlpha(1.0f - this.F);
        oqaVar.setPivotX(oqaVar.getWidth() / 2.0f);
        oqaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        oqaVar.setPivotY(bm.M(48.0f));
        oqaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override // o5a
    public final boolean f(ae9 ae9Var) {
        zqa zqaVar;
        tsa tsaVar = this.J;
        t7 t7Var = tsaVar.q0;
        if (t7Var == null) {
            return false;
        }
        tsaVar.Z0 = ae9Var;
        String obj = t7Var.getSearchField().getText().toString();
        tsaVar.X0 = (obj.length() == 0 && tsaVar.Z0 == null) ? false : true;
        tsaVar.E1(false);
        int i = tsaVar.n0[0].F;
        if (i == 11) {
            fsa fsaVar = tsaVar.V;
            if (fsaVar != null) {
                fsaVar.E(tsaVar.Z0, obj);
            }
            bm.w1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (zqaVar = tsaVar.W) != null) {
            ow1 ow1Var = zqaVar.a;
            ht1 ht1Var = ow1Var.D1;
            if (ht1Var != null) {
                ht1Var.e(ae9Var, true);
            }
            boolean z = (TextUtils.isEmpty(ow1Var.I3) && ow1Var.F3 == null) ? false : true;
            ow1Var.H3 = z;
            ow1Var.r0 = z;
            ow1Var.Oc(false);
            ow1Var.rd();
        }
        return true;
    }

    @Override // o5a
    public final void h(boolean z) {
        super.h(z);
        tsa tsaVar = this.J;
        lqa lqaVar = tsaVar.M0;
        g(tsaVar.Y0 && (tsaVar.getSelectedTab() == 11 || tsaVar.getSelectedTab() == 12) && lqaVar.a());
        t7 t7Var = tsaVar.p0;
        if (t7Var != null) {
            int i = (a() && tsaVar.y1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            jb9 jb9Var = t7Var.y;
            if (jb9Var != null && t7Var.E != i) {
                if (z) {
                    t7Var.E = i;
                    bm.O3(jb9Var, i);
                } else {
                    t7Var.E = i;
                    jb9Var.setImageResource(i);
                }
            }
        }
        t7 t7Var2 = tsaVar.q0;
        if (t7Var2 != null) {
            t7Var2.setSearchFieldHint(ki6.M0((lqaVar != null && lqaVar.a() && tsaVar.getSelectedTab() == 11) ? 2131745508 : 2131745476, null));
        }
    }
}
