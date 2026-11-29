// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tja extends iz9 {
    public final /* synthetic */ zla J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tja(zla zlaVar, Context context, e eVar, int i, long j, wqb wqbVar) {
        super(context, eVar, i, j, wqbVar);
        this.J = zlaVar;
    }

    @Override // iz9
    public final void b(boolean z) {
        wja wjaVar = this.J.L0;
        wjaVar.setAlpha(1.0f - this.F);
        wjaVar.setPivotX(wjaVar.getWidth() / 2.0f);
        wjaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        wjaVar.setPivotY(hm.L(48.0f));
        wjaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override // iz9
    public final boolean f(l79 l79Var) {
        hka hkaVar;
        zla zlaVar = this.J;
        r7 r7Var = zlaVar.q0;
        if (r7Var == null) {
            return false;
        }
        zlaVar.Z0 = l79Var;
        String obj = r7Var.getSearchField().getText().toString();
        zlaVar.X0 = (obj.length() == 0 && zlaVar.Z0 == null) ? false : true;
        zlaVar.z1(false);
        int i = zlaVar.n0[0].F;
        if (i == 11) {
            lla llaVar = zlaVar.V;
            if (llaVar != null) {
                llaVar.E(zlaVar.Z0, obj);
            }
            hm.t1(r7Var.getSearchField());
            return true;
        }
        if (i == 12 && (hkaVar = zlaVar.W) != null) {
            gw1 gw1Var = hkaVar.a;
            zs1 zs1Var = gw1Var.D1;
            if (zs1Var != null) {
                zs1Var.e(l79Var, true);
            }
            boolean z = (TextUtils.isEmpty(gw1Var.I3) && gw1Var.F3 == null) ? false : true;
            gw1Var.H3 = z;
            gw1Var.r0 = z;
            gw1Var.Qc(false);
            gw1Var.rd();
        }
        return true;
    }

    @Override // iz9
    public final void h(boolean z) {
        super.h(z);
        zla zlaVar = this.J;
        tja tjaVar = zlaVar.M0;
        g(zlaVar.Y0 && (zlaVar.getSelectedTab() == 11 || zlaVar.getSelectedTab() == 12) && tjaVar.a());
        r7 r7Var = zlaVar.p0;
        if (r7Var != null) {
            int i = (a() && zlaVar.y1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            t49 t49Var = r7Var.y;
            if (t49Var != null && r7Var.E != i) {
                if (z) {
                    r7Var.E = i;
                    hm.L3(t49Var, i);
                } else {
                    r7Var.E = i;
                    t49Var.setImageResource(i);
                }
            }
        }
        r7 r7Var2 = zlaVar.q0;
        if (r7Var2 != null) {
            r7Var2.setSearchFieldHint(nd6.M0((tjaVar != null && tjaVar.a() && zlaVar.getSelectedTab() == 11) ? 2131745564 : 2131745532, null));
        }
    }
}
