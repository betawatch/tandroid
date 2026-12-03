// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class gna extends lc9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final /* synthetic */ uoa f;

    public gna(uoa uoaVar, Context context) {
        this.f = uoaVar;
        this.c = context;
        E(false);
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    public final void E(boolean z) {
        uoa uoaVar = this.f;
        long j = uoaVar.m1;
        e eVar = uoaVar.y1;
        if (eVar != null) {
            if (vh3.y(j)) {
                TLRPC.Chat M0 = ah7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !oe2.V(M0)) {
                    return;
                }
            } else if (ah7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            cg7 L0 = ah7.s1(eVar.getCurrentAccount()).L0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (L0 != null) {
                ArrayList arrayList2 = L0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && oe2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !ygc.h(eVar.getCurrentAccount()).p()) {
                i = L0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override // sc9
    public final int b() {
        return this.d.size();
    }

    @Override // sc9
    public final int d(int i) {
        return (this.e <= 0 || i != this.d.size() + (-1)) ? 17 : 18;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        m09 m09Var;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 17) {
            if (!(view instanceof m09)) {
                return;
            } else {
                m09Var = (m09) view;
            }
        } else if (i2 != 18) {
            m09Var = null;
        } else if (!(view instanceof rna)) {
            return;
        } else {
            m09Var = ((rna) view).b;
        }
        m09 m09Var2 = m09Var;
        if (m09Var2 != null) {
            ArrayList arrayList = this.d;
            m09Var2.y(arrayList.get(i), null, null, null, false, false);
            m09Var2.N = i != arrayList.size() - 1;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View m09Var;
        uoa uoaVar = this.f;
        if (i == 18) {
            e eVar = uoaVar.y1;
            m09Var = new rna(eVar == null ? ygc.t0 : eVar.getCurrentAccount(), this.c, uoaVar.m1 > 0, uoaVar.I1, new d1a(this, (byte) 28));
        } else {
            m09Var = new m09(this.c, uoaVar.I1);
        }
        m09Var.setLayoutParams(new bd9(-1, -2));
        return new wb9(m09Var);
    }
}
