// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class eka extends k99 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final /* synthetic */ sla f;

    public eka(sla slaVar, Context context) {
        this.f = slaVar;
        this.c = context;
        E(false);
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return true;
    }

    public final void E(boolean z) {
        sla slaVar = this.f;
        long j = slaVar.m1;
        e eVar = slaVar.y1;
        if (eVar != null) {
            if (fg3.y(j)) {
                TLRPC.Chat M0 = ce7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !fd2.V(M0)) {
                    return;
                }
            } else if (ce7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            ed7 L0 = ce7.s1(eVar.getCurrentAccount()).L0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (L0 != null) {
                ArrayList arrayList2 = L0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && fd2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !pdc.h(eVar.getCurrentAccount()).p()) {
                i = L0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override // r99
    public final int b() {
        return this.d.size();
    }

    @Override // r99
    public final int d(int i) {
        return (this.e <= 0 || i != this.d.size() + (-1)) ? 17 : 18;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        hx8 hx8Var;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 == 17) {
            if (!(view instanceof hx8)) {
                return;
            } else {
                hx8Var = (hx8) view;
            }
        } else if (i2 != 18) {
            hx8Var = null;
        } else if (!(view instanceof qka)) {
            return;
        } else {
            hx8Var = ((qka) view).b;
        }
        hx8 hx8Var2 = hx8Var;
        if (hx8Var2 != null) {
            ArrayList arrayList = this.d;
            hx8Var2.C(arrayList.get(i), null, null, null, false, false);
            hx8Var2.N = i != arrayList.size() - 1;
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View hx8Var;
        sla slaVar = this.f;
        if (i == 18) {
            e eVar = slaVar.y1;
            hx8Var = new qka(eVar == null ? pdc.t0 : eVar.getCurrentAccount(), this.c, slaVar.m1 > 0, slaVar.I1, new jz9(this, (byte) 24));
        } else {
            hx8Var = new hx8(this.c, slaVar.I1);
        }
        hx8Var.setLayoutParams(new z99(-1, -2));
        return new v89(hx8Var);
    }
}
