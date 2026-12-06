// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ioa extends r3a {
    public final /* synthetic */ oqa J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ioa(oqa oqaVar, Context context, e eVar, int i, long j, nvb nvbVar) {
        super(context, eVar, i, j, nvbVar);
        this.J = oqaVar;
    }

    @Override // r3a
    public final void b(boolean z) {
        loa loaVar = this.J.L0;
        loaVar.setAlpha(1.0f - this.F);
        loaVar.setPivotX(loaVar.getWidth() / 2.0f);
        loaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        loaVar.setPivotY(ul.M(48.0f));
        loaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override // r3a
    public final boolean f(wb9 wb9Var) {
        woa woaVar;
        oqa oqaVar = this.J;
        t7 t7Var = oqaVar.q0;
        if (t7Var == null) {
            return false;
        }
        oqaVar.Z0 = wb9Var;
        String obj = t7Var.getSearchField().getText().toString();
        oqaVar.X0 = (obj.length() == 0 && oqaVar.Z0 == null) ? false : true;
        oqaVar.E1(false);
        int i = oqaVar.n0[0].F;
        if (i == 11) {
            aqa aqaVar = oqaVar.V;
            if (aqaVar != null) {
                aqaVar.E(oqaVar.Z0, obj);
            }
            ul.v1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (woaVar = oqaVar.W) != null) {
            nw1 nw1Var = woaVar.a;
            ft1 ft1Var = nw1Var.D1;
            if (ft1Var != null) {
                ft1Var.e(wb9Var, true);
            }
            boolean z = (TextUtils.isEmpty(nw1Var.I3) && nw1Var.F3 == null) ? false : true;
            nw1Var.H3 = z;
            nw1Var.r0 = z;
            nw1Var.Qc(false);
            nw1Var.sd();
        }
        return true;
    }

    @Override // r3a
    public final void h(boolean z) {
        super.h(z);
        oqa oqaVar = this.J;
        ioa ioaVar = oqaVar.M0;
        g(oqaVar.Y0 && (oqaVar.getSelectedTab() == 11 || oqaVar.getSelectedTab() == 12) && ioaVar.a());
        t7 t7Var = oqaVar.p0;
        if (t7Var != null) {
            int i = (a() && oqaVar.y1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            g99 g99Var = t7Var.y;
            if (g99Var != null && t7Var.E != i) {
                if (z) {
                    t7Var.E = i;
                    ul.N3(g99Var, i);
                } else {
                    t7Var.E = i;
                    g99Var.setImageResource(i);
                }
            }
        }
        t7 t7Var2 = oqaVar.q0;
        if (t7Var2 != null) {
            t7Var2.setSearchFieldHint(fg6.M0((ioaVar != null && ioaVar.a() && oqaVar.getSelectedTab() == 11) ? 2131745541 : 2131745509, null));
        }
    }
}
