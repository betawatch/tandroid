// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fna extends lc9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final /* synthetic */ uoa f;

    public fna(uoa uoaVar, Context context) {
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
            if (uh3.y(j)) {
                TLRPC.Chat M0 = zg7.s1(eVar.getCurrentAccount()).M0(Long.valueOf(-j));
                if (M0 == null || !ne2.V(M0)) {
                    return;
                }
            } else if (zg7.s1(eVar.getCurrentAccount()).X1(Long.valueOf(j)) == null) {
                return;
            }
            bg7 L0 = zg7.s1(eVar.getCurrentAccount()).L0(j);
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
        l09 l09Var;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 17) {
            if (!(view instanceof l09)) {
                return;
            } else {
                l09Var = (l09) view;
            }
        } else if (i2 != 18) {
            l09Var = null;
        } else if (!(view instanceof rna)) {
            return;
        } else {
            l09Var = ((rna) view).b;
        }
        l09 l09Var2 = l09Var;
        if (l09Var2 != null) {
            ArrayList arrayList = this.d;
            l09Var2.y(arrayList.get(i), null, null, null, false, false);
            l09Var2.N = i != arrayList.size() - 1;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View l09Var;
        uoa uoaVar = this.f;
        if (i == 18) {
            e eVar = uoaVar.y1;
            l09Var = new rna(eVar == null ? ygc.t0 : eVar.getCurrentAccount(), this.c, uoaVar.m1 > 0, uoaVar.I1, new f1a(this, (byte) 27));
        } else {
            l09Var = new l09(this.c, uoaVar.I1);
        }
        l09Var.setLayoutParams(new bd9(-1, -2));
        return new wb9(l09Var);
    }
}
