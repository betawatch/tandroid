// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ena extends kc9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final /* synthetic */ toa f;

    public ena(toa toaVar, Context context) {
        this.f = toaVar;
        this.c = context;
        E(false);
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return true;
    }

    public final void E(boolean z) {
        toa toaVar = this.f;
        long j = toaVar.m1;
        e eVar = toaVar.y1;
        if (eVar != null) {
            if (uh3.y(j)) {
                TLRPC.Chat M0 = yg7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !ne2.V(M0)) {
                    return;
                }
            } else if (yg7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            ag7 L0 = yg7.s1(eVar.getCurrentAccount()).L0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (L0 != null) {
                ArrayList arrayList2 = L0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && ne2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !xgc.h(eVar.getCurrentAccount()).p()) {
                i = L0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override // rc9
    public final int b() {
        return this.d.size();
    }

    @Override // rc9
    public final int d(int i) {
        return (this.e <= 0 || i != this.d.size() + (-1)) ? 17 : 18;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        k09 k09Var;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 == 17) {
            if (!(view instanceof k09)) {
                return;
            } else {
                k09Var = (k09) view;
            }
        } else if (i2 != 18) {
            k09Var = null;
        } else if (!(view instanceof qna)) {
            return;
        } else {
            k09Var = ((qna) view).b;
        }
        k09 k09Var2 = k09Var;
        if (k09Var2 != null) {
            ArrayList arrayList = this.d;
            k09Var2.y(arrayList.get(i), null, null, null, false, false);
            k09Var2.N = i != arrayList.size() - 1;
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View k09Var;
        toa toaVar = this.f;
        if (i == 18) {
            e eVar = toaVar.y1;
            k09Var = new qna(eVar == null ? xgc.t0 : eVar.getCurrentAccount(), this.c, toaVar.m1 > 0, toaVar.I1, new e1a(this, (byte) 27));
        } else {
            k09Var = new k09(this.c, toaVar.I1);
        }
        k09Var.setLayoutParams(new ad9(-1, -2));
        return new vb9(k09Var);
    }
}
