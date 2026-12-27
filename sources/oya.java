// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oya extends nda {
    public final /* synthetic */ t0b M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oya(t0b t0bVar, Context context, e eVar, int i, long j, bqd bqdVar) {
        super(context, eVar, i, j, bqdVar);
        this.M = t0bVar;
    }

    @Override // nda
    public final void b(boolean z) {
        qya qyaVar = this.M.z0;
        qyaVar.setAlpha(1.0f - this.I);
        qyaVar.setPivotX(qyaVar.getWidth() / 2.0f);
        qyaVar.setScaleX(((1.0f - this.I) * 0.2f) + 0.8f);
        qyaVar.setPivotY(an.M(48.0f));
        qyaVar.setScaleY(((1.0f - this.I) * 0.2f) + 0.8f);
    }

    @Override // nda
    public final boolean f(kl9 kl9Var) {
        bza bzaVar;
        t0b t0bVar = this.M;
        t7 t7Var = t0bVar.e0;
        if (t7Var == null) {
            return false;
        }
        t0bVar.N0 = kl9Var;
        String obj = t7Var.getSearchField().getText().toString();
        t0bVar.L0 = (obj.length() == 0 && t0bVar.N0 == null) ? false : true;
        t0bVar.D1(false);
        int i = t0bVar.b0[0].y;
        if (i == 11) {
            f0b f0bVar = t0bVar.L;
            if (f0bVar != null) {
                f0bVar.E(t0bVar.N0, obj);
            }
            an.x1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (bzaVar = t0bVar.M) != null) {
            yx1 yx1Var = bzaVar.a;
            ou1 ou1Var = yx1Var.H1;
            if (ou1Var != null) {
                ou1Var.e(kl9Var, true);
            }
            boolean z = (TextUtils.isEmpty(yx1Var.M3) && yx1Var.J3 == null) ? false : true;
            yx1Var.L3 = z;
            yx1Var.v0 = z;
            yx1Var.fd(false);
            yx1Var.Jd();
        }
        return true;
    }

    @Override // nda
    public final void h(boolean z) {
        super.h(z);
        t0b t0bVar = this.M;
        oya oyaVar = t0bVar.A0;
        g(t0bVar.M0 && (t0bVar.getSelectedTab() == 11 || t0bVar.getSelectedTab() == 12) && oyaVar.a());
        t7 t7Var = t0bVar.d0;
        if (t7Var != null) {
            int i = (a() && t0bVar.k1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            ti9 ti9Var = t7Var.y;
            if (ti9Var != null && t7Var.H != i) {
                if (z) {
                    t7Var.H = i;
                    an.Q3(ti9Var, i);
                } else {
                    t7Var.H = i;
                    ti9Var.setImageResource(i);
                }
            }
        }
        t7 t7Var2 = t0bVar.e0;
        if (t7Var2 != null) {
            t7Var2.setSearchFieldHint(oo6.M0((oyaVar != null && oyaVar.a() && t0bVar.getSelectedTab() == 11) ? 2131745430 : 2131745398, null));
        }
    }
}
