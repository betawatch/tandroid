// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class oma extends a2a {
    public final /* synthetic */ uoa J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oma(uoa uoaVar, Context context, e eVar, int i, long j, stb stbVar) {
        super(context, eVar, i, j, stbVar);
        this.J = uoaVar;
    }

    @Override // a2a
    public final void b(boolean z) {
        rma rmaVar = this.J.L0;
        rmaVar.setAlpha(1.0f - this.F);
        rmaVar.setPivotX(rmaVar.getWidth() / 2.0f);
        rmaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        rmaVar.setPivotY(pl.M(48.0f));
        rmaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override // a2a
    public final boolean f(ga9 ga9Var) {
        cna cnaVar;
        uoa uoaVar = this.J;
        r7 r7Var = uoaVar.q0;
        if (r7Var == null) {
            return false;
        }
        uoaVar.Z0 = ga9Var;
        String obj = r7Var.getSearchField().getText().toString();
        uoaVar.X0 = (obj.length() == 0 && uoaVar.Z0 == null) ? false : true;
        uoaVar.E1(false);
        int i = uoaVar.n0[0].F;
        if (i == 11) {
            goa goaVar = uoaVar.V;
            if (goaVar != null) {
                goaVar.E(uoaVar.Z0, obj);
            }
            pl.v1(r7Var.getSearchField());
            return true;
        }
        if (i == 12 && (cnaVar = uoaVar.W) != null) {
            jw1 jw1Var = cnaVar.a;
            at1 at1Var = jw1Var.D1;
            if (at1Var != null) {
                at1Var.e(ga9Var, true);
            }
            boolean z = (TextUtils.isEmpty(jw1Var.I3) && jw1Var.F3 == null) ? false : true;
            jw1Var.H3 = z;
            jw1Var.r0 = z;
            jw1Var.Oc(false);
            jw1Var.qd();
        }
        return true;
    }

    @Override // a2a
    public final void h(boolean z) {
        super.h(z);
        uoa uoaVar = this.J;
        oma omaVar = uoaVar.M0;
        g(uoaVar.Y0 && (uoaVar.getSelectedTab() == 11 || uoaVar.getSelectedTab() == 12) && omaVar.a());
        r7 r7Var = uoaVar.p0;
        if (r7Var != null) {
            int i = (a() && uoaVar.y1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            o79 o79Var = r7Var.y;
            if (o79Var != null && r7Var.E != i) {
                if (z) {
                    r7Var.E = i;
                    pl.N3(o79Var, i);
                } else {
                    r7Var.E = i;
                    o79Var.setImageResource(i);
                }
            }
        }
        r7 r7Var2 = uoaVar.q0;
        if (r7Var2 != null) {
            r7Var2.setSearchFieldHint(qf6.M0((omaVar != null && omaVar.a() && uoaVar.getSelectedTab() == 11) ? 2131745581 : 2131745549, null));
        }
    }
}
