// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fya extends fda {
    public final /* synthetic */ m0b M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fya(m0b m0bVar, Context context, e eVar, int i, long j, f6c f6cVar) {
        super(context, eVar, i, j, f6cVar);
        this.M = m0bVar;
    }

    @Override // fda
    public final void b(boolean z) {
        hya hyaVar = this.M.z0;
        hyaVar.setAlpha(1.0f - this.I);
        hyaVar.setPivotX(hyaVar.getWidth() / 2.0f);
        hyaVar.setScaleX(((1.0f - this.I) * 0.2f) + 0.8f);
        hyaVar.setPivotY(cm.M(48.0f));
        hyaVar.setScaleY(((1.0f - this.I) * 0.2f) + 0.8f);
    }

    @Override // fda
    public final boolean f(vk9 vk9Var) {
        rya ryaVar;
        m0b m0bVar = this.M;
        t7 t7Var = m0bVar.e0;
        if (t7Var == null) {
            return false;
        }
        m0bVar.N0 = vk9Var;
        String obj = t7Var.getSearchField().getText().toString();
        m0bVar.L0 = (obj.length() == 0 && m0bVar.N0 == null) ? false : true;
        m0bVar.C1(false);
        int i = m0bVar.b0[0].y;
        if (i == 11) {
            yza yzaVar = m0bVar.L;
            if (yzaVar != null) {
                yzaVar.E(m0bVar.N0, obj);
            }
            cm.w1(t7Var.getSearchField());
            return true;
        }
        if (i == 12 && (ryaVar = m0bVar.M) != null) {
            hx1 hx1Var = ryaVar.a;
            zt1 zt1Var = hx1Var.G1;
            if (zt1Var != null) {
                zt1Var.e(vk9Var, true);
            }
            boolean z = (TextUtils.isEmpty(hx1Var.L3) && hx1Var.I3 == null) ? false : true;
            hx1Var.K3 = z;
            hx1Var.u0 = z;
            hx1Var.Vc(false);
            hx1Var.yd();
        }
        return true;
    }

    @Override // fda
    public final void h(boolean z) {
        super.h(z);
        m0b m0bVar = this.M;
        fya fyaVar = m0bVar.A0;
        g(m0bVar.M0 && (m0bVar.getSelectedTab() == 11 || m0bVar.getSelectedTab() == 12) && fyaVar.a());
        t7 t7Var = m0bVar.d0;
        if (t7Var != null) {
            int i = (a() && m0bVar.i1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
            ei9 ei9Var = t7Var.y;
            if (ei9Var != null && t7Var.H != i) {
                if (z) {
                    t7Var.H = i;
                    cm.O3(ei9Var, i);
                } else {
                    t7Var.H = i;
                    ei9Var.setImageResource(i);
                }
            }
        }
        t7 t7Var2 = m0bVar.e0;
        if (t7Var2 != null) {
            t7Var2.setSearchFieldHint(on6.M0((fyaVar != null && fyaVar.a() && m0bVar.getSelectedTab() == 11) ? 2131745472 : 2131745440, null));
        }
    }
}
