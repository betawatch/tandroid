// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jqa extends m5a {
    public final /* synthetic */ rsa J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jqa(rsa rsaVar, Context context, e eVar, int i, long j, ayb aybVar) {
        super(context, eVar, i, j, aybVar);
        this.J = rsaVar;
    }

    @Override // m5a
    public final void b(boolean z) {
        mqa mqaVar = this.J.L0;
        mqaVar.setAlpha(1.0f - this.F);
        mqaVar.setPivotX(mqaVar.getWidth() / 2.0f);
        mqaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        mqaVar.setPivotY(bm.M(48.0f));
        mqaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override // m5a
    public final boolean f(yd9 yd9Var) {
        xqa xqaVar;
        rsa rsaVar = this.J;
        t7 t7Var = rsaVar.q0;
        if (t7Var == null) {
            return false;
        }
        rsaVar.Z0 = yd9Var;
        String obj = t7Var.getSearchField().getText().toString();
        rsaVar.X0 = (obj.length() == 0 && rsaVar.Z0 == null) ? false : true;
        rsaVar.E1(false);
        int i = rsaVar.n0[0].F;
        if (i == 11) {
            dsa dsaVar = rsaVar.V;
            if (dsaVar != null) {
                dsaVar.E(rsaVar.Z0, obj);
            }
            bm.w1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (xqaVar = rsaVar.W) != null) {
            ow1 ow1Var = xqaVar.a;
            ht1 ht1Var = ow1Var.D1;
            if (ht1Var != null) {
                ht1Var.e(yd9Var, true);
            }
            boolean z = (TextUtils.isEmpty(ow1Var.I3) && ow1Var.F3 == null) ? false : true;
            ow1Var.H3 = z;
            ow1Var.r0 = z;
            ow1Var.Oc(false);
            ow1Var.rd();
        }
        return true;
    }

    @Override // m5a
    public final void h(boolean z) {
        super.h(z);
        rsa rsaVar = this.J;
        jqa jqaVar = rsaVar.M0;
        g(rsaVar.Y0 && (rsaVar.getSelectedTab() == 11 || rsaVar.getSelectedTab() == 12) && jqaVar.a());
        t7 t7Var = rsaVar.p0;
        if (t7Var != null) {
            int i = (a() && rsaVar.y1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            hb9 hb9Var = t7Var.y;
            if (hb9Var != null && t7Var.E != i) {
                if (z) {
                    t7Var.E = i;
                    bm.O3(hb9Var, i);
                } else {
                    t7Var.E = i;
                    hb9Var.setImageResource(i);
                }
            }
        }
        t7 t7Var2 = rsaVar.q0;
        if (t7Var2 != null) {
            t7Var2.setSearchFieldHint(ii6.M0((jqaVar != null && jqaVar.a() && rsaVar.getSelectedTab() == 11) ? 2131745508 : 2131745476, null));
        }
    }
}
