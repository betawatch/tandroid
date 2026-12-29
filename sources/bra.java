// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bra extends bh9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final /* synthetic */ nsa f;

    public bra(nsa nsaVar, Context context) {
        this.f = nsaVar;
        this.c = context;
        E(false);
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    public final void E(boolean z) {
        nsa nsaVar = this.f;
        long j = nsaVar.c1;
        e eVar = nsaVar.k1;
        if (eVar != null) {
            if (gj3.y(j)) {
                bxb O0 = mk7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j));
                if (O0 == null || !qe2.V(O0)) {
                    return;
                }
            } else if (mk7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j)) == null) {
                return;
            }
            nj7 N0 = mk7.w1(eVar.getCurrentAccount()).N0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (N0 != null) {
                ArrayList arrayList2 = N0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof bxb) && qe2.r0((bxb) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !t9f.h(eVar.getCurrentAccount()).p()) {
                i = N0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override // gh9
    public final int b() {
        return this.d.size();
    }

    @Override // gh9
    public final int d(int i) {
        return (this.e <= 0 || i != this.d.size() + (-1)) ? 17 : 18;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        l59 l59Var;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 == 17) {
            if (!(view instanceof l59)) {
                return;
            } else {
                l59Var = (l59) view;
            }
        } else if (i2 != 18) {
            l59Var = null;
        } else if (!(view instanceof nra)) {
            return;
        } else {
            l59Var = ((nra) view).b;
        }
        l59 l59Var2 = l59Var;
        if (l59Var2 != null) {
            ArrayList arrayList = this.d;
            l59Var2.w(arrayList.get(i), null, null, null, false, false);
            l59Var2.P = i != arrayList.size() - 1;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        nsa nsaVar = this.f;
        if (i == 18) {
            e eVar = nsaVar.k1;
            view = new nra(eVar == null ? t9f.w0 : eVar.getCurrentAccount(), this.c, nsaVar.c1 > 0, nsaVar.u1, new l8a(this, (byte) 23));
        } else {
            l59 l59Var = new l59(this.c, nsaVar.u1);
            l59Var.I0 = true;
            view = l59Var;
        }
        view.setLayoutParams(new oh9(-1, -2));
        return new mg9(view);
    }
}
