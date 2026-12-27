// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nza extends mea {
    public final /* synthetic */ s1b M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nza(s1b s1bVar, Context context, e eVar, int i, long j, krd krdVar) {
        super(context, eVar, i, j, krdVar);
        this.M = s1bVar;
    }

    @Override // mea
    public final void b(boolean z) {
        pza pzaVar = this.M.z0;
        pzaVar.setAlpha(1.0f - this.I);
        pzaVar.setPivotX(pzaVar.getWidth() / 2.0f);
        pzaVar.setScaleX(((1.0f - this.I) * 0.2f) + 0.8f);
        pzaVar.setPivotY(an.M(48.0f));
        pzaVar.setScaleY(((1.0f - this.I) * 0.2f) + 0.8f);
    }

    @Override // mea
    public final boolean f(jm9 jm9Var) {
        a0b a0bVar;
        s1b s1bVar = this.M;
        t7 t7Var = s1bVar.e0;
        if (t7Var == null) {
            return false;
        }
        s1bVar.N0 = jm9Var;
        String obj = t7Var.getSearchField().getText().toString();
        s1bVar.L0 = (obj.length() == 0 && s1bVar.N0 == null) ? false : true;
        s1bVar.D1(false);
        int i = s1bVar.b0[0].y;
        if (i == 11) {
            e1b e1bVar = s1bVar.L;
            if (e1bVar != null) {
                e1bVar.E(s1bVar.N0, obj);
            }
            an.x1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (a0bVar = s1bVar.M) != null) {
            zx1 zx1Var = a0bVar.a;
            pu1 pu1Var = zx1Var.H1;
            if (pu1Var != null) {
                pu1Var.e(jm9Var, true);
            }
            boolean z = (TextUtils.isEmpty(zx1Var.M3) && zx1Var.J3 == null) ? false : true;
            zx1Var.L3 = z;
            zx1Var.v0 = z;
            zx1Var.fd(false);
            zx1Var.Jd();
        }
        return true;
    }

    @Override // mea
    public final void h(boolean z) {
        super.h(z);
        s1b s1bVar = this.M;
        nza nzaVar = s1bVar.A0;
        g(s1bVar.M0 && (s1bVar.getSelectedTab() == 11 || s1bVar.getSelectedTab() == 12) && nzaVar.a());
        t7 t7Var = s1bVar.d0;
        if (t7Var != null) {
            int i = (a() && s1bVar.k1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            tj9 tj9Var = t7Var.y;
            if (tj9Var != null && t7Var.H != i) {
                if (z) {
                    t7Var.H = i;
                    an.Q3(tj9Var, i);
                } else {
                    t7Var.H = i;
                    tj9Var.setImageResource(i);
                }
            }
        }
        t7 t7Var2 = s1bVar.e0;
        if (t7Var2 != null) {
            t7Var2.setSearchFieldHint(qo6.M0((nzaVar != null && nzaVar.a() && s1bVar.getSelectedTab() == 11) ? 2131745430 : 2131745398, null));
        }
    }
}
