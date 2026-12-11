// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ppa extends xe9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final /* synthetic */ era f;

    public ppa(era eraVar, Context context) {
        this.f = eraVar;
        this.c = context;
        E(false);
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    public final void E(boolean z) {
        era eraVar = this.f;
        long j = eraVar.m1;
        e eVar = eraVar.y1;
        if (eVar != null) {
            if (fi3.y(j)) {
                TLRPC.Chat M0 = li7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !ve2.V(M0)) {
                    return;
                }
            } else if (li7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            lh7 L0 = li7.s1(eVar.getCurrentAccount()).L0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (L0 != null) {
                ArrayList arrayList2 = L0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && ve2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !djc.h(eVar.getCurrentAccount()).p()) {
                i = L0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override // df9
    public final int b() {
        return this.d.size();
    }

    @Override // df9
    public final int d(int i) {
        return (this.e <= 0 || i != this.d.size() + (-1)) ? 17 : 18;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        b39 b39Var;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 == 17) {
            if (!(view instanceof b39)) {
                return;
            } else {
                b39Var = (b39) view;
            }
        } else if (i2 != 18) {
            b39Var = null;
        } else if (!(view instanceof bqa)) {
            return;
        } else {
            b39Var = ((bqa) view).b;
        }
        b39 b39Var2 = b39Var;
        if (b39Var2 != null) {
            ArrayList arrayList = this.d;
            b39Var2.x(arrayList.get(i), null, null, null, false, false);
            b39Var2.M = i != arrayList.size() - 1;
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        era eraVar = this.f;
        if (i == 18) {
            e eVar = eraVar.y1;
            view = new bqa(eVar == null ? djc.t0 : eVar.getCurrentAccount(), this.c, eraVar.m1 > 0, eraVar.I1, new jia(this, (byte) 6));
        } else {
            b39 b39Var = new b39(this.c, eraVar.I1);
            b39Var.F0 = true;
            view = b39Var;
        }
        view.setLayoutParams(new lf9(-1, -2));
        return new ie9(view);
    }
}
