// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class nma extends a2a {
    public final /* synthetic */ uoa J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nma(uoa uoaVar, Context context, e eVar, int i, long j, stb stbVar) {
        super(context, eVar, i, j, stbVar);
        this.J = uoaVar;
    }

    @Override // a2a
    public final void b(boolean z) {
        qma qmaVar = this.J.L0;
        qmaVar.setAlpha(1.0f - this.F);
        qmaVar.setPivotX(qmaVar.getWidth() / 2.0f);
        qmaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        qmaVar.setPivotY(ol.M(48.0f));
        qmaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override // a2a
    public final boolean f(fa9 fa9Var) {
        bna bnaVar;
        uoa uoaVar = this.J;
        r7 r7Var = uoaVar.q0;
        if (r7Var == null) {
            return false;
        }
        uoaVar.Z0 = fa9Var;
        String obj = r7Var.getSearchField().getText().toString();
        uoaVar.X0 = (obj.length() == 0 && uoaVar.Z0 == null) ? false : true;
        uoaVar.z1(false);
        int i = uoaVar.n0[0].F;
        if (i == 11) {
            goa goaVar = uoaVar.V;
            if (goaVar != null) {
                goaVar.E(uoaVar.Z0, obj);
            }
            ol.u1(r7Var.getSearchField());
            return true;
        }
        if (i == 12 && (bnaVar = uoaVar.W) != null) {
            iw1 iw1Var = bnaVar.a;
            zs1 zs1Var = iw1Var.D1;
            if (zs1Var != null) {
                zs1Var.e(fa9Var, true);
            }
            boolean z = (TextUtils.isEmpty(iw1Var.I3) && iw1Var.F3 == null) ? false : true;
            iw1Var.H3 = z;
            iw1Var.r0 = z;
            iw1Var.Pc(false);
            iw1Var.qd();
        }
        return true;
    }

    @Override // a2a
    public final void h(boolean z) {
        super.h(z);
        uoa uoaVar = this.J;
        nma nmaVar = uoaVar.M0;
        g(uoaVar.Y0 && (uoaVar.getSelectedTab() == 11 || uoaVar.getSelectedTab() == 12) && nmaVar.a());
        r7 r7Var = uoaVar.p0;
        if (r7Var != null) {
            int i = (a() && uoaVar.y1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            o79 o79Var = r7Var.y;
            if (o79Var != null && r7Var.E != i) {
                if (z) {
                    r7Var.E = i;
                    ol.M3(o79Var, i);
                } else {
                    r7Var.E = i;
                    o79Var.setImageResource(i);
                }
            }
        }
        r7 r7Var2 = uoaVar.q0;
        if (r7Var2 != null) {
            r7Var2.setSearchFieldHint(pf6.M0((nmaVar != null && nmaVar.a() && uoaVar.getSelectedTab() == 11) ? 2131745583 : 2131745551, null));
        }
    }
}
