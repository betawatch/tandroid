// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ska extends g0a {
    public final /* synthetic */ yma J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ska(yma ymaVar, Context context, e eVar, int i, long j, trb trbVar) {
        super(context, eVar, i, j, trbVar);
        this.J = ymaVar;
    }

    @Override // g0a
    public final void b(boolean z) {
        vka vkaVar = this.J.L0;
        vkaVar.setAlpha(1.0f - this.F);
        vkaVar.setPivotX(vkaVar.getWidth() / 2.0f);
        vkaVar.setScaleX(((1.0f - this.F) * 0.2f) + 0.8f);
        vkaVar.setPivotY(hl.M(48.0f));
        vkaVar.setScaleY(((1.0f - this.F) * 0.2f) + 0.8f);
    }

    @Override // g0a
    public final boolean f(k89 k89Var) {
        gla glaVar;
        yma ymaVar = this.J;
        r7 r7Var = ymaVar.q0;
        if (r7Var == null) {
            return false;
        }
        ymaVar.Z0 = k89Var;
        String obj = r7Var.getSearchField().getText().toString();
        ymaVar.X0 = (obj.length() == 0 && ymaVar.Z0 == null) ? false : true;
        ymaVar.z1(false);
        int i = ymaVar.n0[0].F;
        if (i == 11) {
            kma kmaVar = ymaVar.V;
            if (kmaVar != null) {
                kmaVar.E(ymaVar.Z0, obj);
            }
            hl.u1(r7Var.getSearchField());
            return true;
        }
        if (i == 12 && (glaVar = ymaVar.W) != null) {
            jv1 jv1Var = glaVar.a;
            bs1 bs1Var = jv1Var.D1;
            if (bs1Var != null) {
                bs1Var.e(k89Var, true);
            }
            boolean z = (TextUtils.isEmpty(jv1Var.I3) && jv1Var.F3 == null) ? false : true;
            jv1Var.H3 = z;
            jv1Var.r0 = z;
            jv1Var.Oc(false);
            jv1Var.pd();
        }
        return true;
    }

    @Override // g0a
    public final void h(boolean z) {
        super.h(z);
        yma ymaVar = this.J;
        ska skaVar = ymaVar.M0;
        g(ymaVar.Y0 && (ymaVar.getSelectedTab() == 11 || ymaVar.getSelectedTab() == 12) && skaVar.a());
        r7 r7Var = ymaVar.p0;
        if (r7Var != null) {
            int i = (a() && ymaVar.y1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            s59 s59Var = r7Var.y;
            if (s59Var != null && r7Var.E != i) {
                if (z) {
                    r7Var.E = i;
                    hl.M3(s59Var, i);
                } else {
                    r7Var.E = i;
                    s59Var.setImageResource(i);
                }
            }
        }
        r7 r7Var2 = ymaVar.q0;
        if (r7Var2 != null) {
            r7Var2.setSearchFieldHint(xd6.M0((skaVar != null && skaVar.a() && ymaVar.getSelectedTab() == 11) ? 2131745588 : 2131745556, null));
        }
    }
}
