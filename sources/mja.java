// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mja extends zy9 {
    public final /* synthetic */ sla J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mja(sla slaVar, Context context, e eVar, int i, long j, kqb kqbVar) {
        super(context, eVar, i, j, kqbVar);
        this.J = slaVar;
    }

    @Override // zy9
    public final void b(boolean z) {
        pja pjaVar = this.J.L0;
        pjaVar.setAlpha(1.0f - this.F);
        pjaVar.setPivotX(pjaVar.getWidth() / 2.0f);
        pjaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        pjaVar.setPivotY(gl.M(48.0f));
        pjaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override // zy9
    public final boolean f(e79 e79Var) {
        aka akaVar;
        sla slaVar = this.J;
        r7 r7Var = slaVar.q0;
        if (r7Var == null) {
            return false;
        }
        slaVar.Z0 = e79Var;
        String obj = r7Var.getSearchField().getText().toString();
        slaVar.X0 = (obj.length() == 0 && slaVar.Z0 == null) ? false : true;
        slaVar.z1(false);
        int i = slaVar.n0[0].F;
        if (i == 11) {
            ela elaVar = slaVar.V;
            if (elaVar != null) {
                elaVar.E(slaVar.Z0, obj);
            }
            gl.u1(r7Var.getSearchField());
            return true;
        }
        if (i == 12 && (akaVar = slaVar.W) != null) {
            jv1 jv1Var = akaVar.a;
            bs1 bs1Var = jv1Var.D1;
            if (bs1Var != null) {
                bs1Var.e(e79Var, true);
            }
            boolean z = (TextUtils.isEmpty(jv1Var.I3) && jv1Var.F3 == null) ? false : true;
            jv1Var.H3 = z;
            jv1Var.r0 = z;
            jv1Var.Oc(false);
            jv1Var.pd();
        }
        return true;
    }

    @Override // zy9
    public final void h(boolean z) {
        super.h(z);
        sla slaVar = this.J;
        mja mjaVar = slaVar.M0;
        g(slaVar.Y0 && (slaVar.getSelectedTab() == 11 || slaVar.getSelectedTab() == 12) && mjaVar.a());
        r7 r7Var = slaVar.p0;
        if (r7Var != null) {
            int i = (a() && slaVar.y1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            m49 m49Var = r7Var.y;
            if (m49Var != null && r7Var.E != i) {
                if (z) {
                    r7Var.E = i;
                    gl.M3(m49Var, i);
                } else {
                    r7Var.E = i;
                    m49Var.setImageResource(i);
                }
            }
        }
        r7 r7Var2 = slaVar.q0;
        if (r7Var2 != null) {
            r7Var2.setSearchFieldHint(sc6.M0((mjaVar != null && mjaVar.a() && slaVar.getSelectedTab() == 11) ? 2131745588 : 2131745556, null));
        }
    }
}
