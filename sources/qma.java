// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class qma extends tb9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final /* synthetic */ foa f;

    public qma(foa foaVar, Context context) {
        this.f = foaVar;
        this.c = context;
        E(false);
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    public final void E(boolean z) {
        foa foaVar = this.f;
        long j = foaVar.m1;
        e eVar = foaVar.y1;
        if (eVar != null) {
            if (bh3.y(j)) {
                TLRPC.Chat M0 = fg7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !ae2.V(M0)) {
                    return;
                }
            } else if (fg7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            hf7 L0 = fg7.s1(eVar.getCurrentAccount()).L0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (L0 != null) {
                ArrayList arrayList2 = L0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && ae2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !dgc.h(eVar.getCurrentAccount()).p()) {
                i = L0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override // cc9
    public final int b() {
        return this.d.size();
    }

    @Override // cc9
    public final int d(int i) {
        return (this.e <= 0 || i != this.d.size() + (-1)) ? 17 : 18;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        uz8 uz8Var;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 == 17) {
            if (!(view instanceof uz8)) {
                return;
            } else {
                uz8Var = (uz8) view;
            }
        } else if (i2 != 18) {
            uz8Var = null;
        } else if (!(view instanceof cna)) {
            return;
        } else {
            uz8Var = ((cna) view).b;
        }
        uz8 uz8Var2 = uz8Var;
        if (uz8Var2 != null) {
            ArrayList arrayList = this.d;
            uz8Var2.y(arrayList.get(i), null, null, null, false, false);
            uz8Var2.N = i != arrayList.size() - 1;
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View uz8Var;
        foa foaVar = this.f;
        if (i == 18) {
            e eVar = foaVar.y1;
            uz8Var = new cna(eVar == null ? dgc.t0 : eVar.getCurrentAccount(), this.c, foaVar.m1 > 0, foaVar.I1, new n0a(this, (byte) 28));
        } else {
            uz8Var = new uz8(this.c, foaVar.I1);
        }
        uz8Var.setLayoutParams(new lc9(-1, -2));
        return new eb9(uz8Var);
    }
}
