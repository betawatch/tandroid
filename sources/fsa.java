// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fsa extends k7a {
    public final /* synthetic */ kua J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fsa(kua kuaVar, Context context, e eVar, int i, long j, k0c k0cVar) {
        super(context, eVar, i, j, k0cVar);
        this.J = kuaVar;
    }

    @Override // k7a
    public final void b(boolean z) {
        hsa hsaVar = this.J.w0;
        hsaVar.setAlpha(1.0f - this.F);
        hsaVar.setPivotX(hsaVar.getWidth() / 2.0f);
        hsaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        hsaVar.setPivotY(bm.M(48.0f));
        hsaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override // k7a
    public final boolean f(vf9 vf9Var) {
        rsa rsaVar;
        kua kuaVar = this.J;
        t7 t7Var = kuaVar.b0;
        if (t7Var == null) {
            return false;
        }
        kuaVar.K0 = vf9Var;
        String obj = t7Var.getSearchField().getText().toString();
        kuaVar.I0 = (obj.length() == 0 && kuaVar.K0 == null) ? false : true;
        kuaVar.D1(false);
        int i = kuaVar.V[0].y;
        if (i == 11) {
            wta wtaVar = kuaVar.I;
            if (wtaVar != null) {
                wtaVar.E(kuaVar.K0, obj);
            }
            bm.x1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (rsaVar = kuaVar.J) != null) {
            hw1 hw1Var = rsaVar.a;
            at1 at1Var = hw1Var.E1;
            if (at1Var != null) {
                at1Var.e(vf9Var, true);
            }
            boolean z = (TextUtils.isEmpty(hw1Var.J3) && hw1Var.G3 == null) ? false : true;
            hw1Var.I3 = z;
            hw1Var.s0 = z;
            hw1Var.Sc(false);
            hw1Var.vd();
        }
        return true;
    }

    @Override // k7a
    public final void h(boolean z) {
        super.h(z);
        kua kuaVar = this.J;
        fsa fsaVar = kuaVar.x0;
        g(kuaVar.J0 && (kuaVar.getSelectedTab() == 11 || kuaVar.getSelectedTab() == 12) && fsaVar.a());
        t7 t7Var = kuaVar.a0;
        if (t7Var != null) {
            int i = (a() && kuaVar.h1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            fd9 fd9Var = t7Var.y;
            if (fd9Var != null && t7Var.E != i) {
                if (z) {
                    t7Var.E = i;
                    bm.P3(fd9Var, i);
                } else {
                    t7Var.E = i;
                    fd9Var.setImageResource(i);
                }
            }
        }
        t7 t7Var2 = kuaVar.b0;
        if (t7Var2 != null) {
            t7Var2.setSearchFieldHint(wi6.M0((fsaVar != null && fsaVar.a() && kuaVar.getSelectedTab() == 11) ? 2131745458 : 2131745426, null));
        }
    }
}
