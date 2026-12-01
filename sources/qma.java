// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qma extends sb9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final /* synthetic */ eoa f;

    public qma(eoa eoaVar, Context context) {
        this.f = eoaVar;
        this.c = context;
        E(false);
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    public final void E(boolean z) {
        eoa eoaVar = this.f;
        long j = eoaVar.m1;
        e eVar = eoaVar.y1;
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
            if (!arrayList.isEmpty() && !bgc.h(eVar.getCurrentAccount()).p()) {
                i = L0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override // bc9
    public final int b() {
        return this.d.size();
    }

    @Override // bc9
    public final int d(int i) {
        return (this.e <= 0 || i != this.d.size() + (-1)) ? 17 : 18;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        tz8 tz8Var;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 == 17) {
            if (!(view instanceof tz8)) {
                return;
            } else {
                tz8Var = (tz8) view;
            }
        } else if (i2 != 18) {
            tz8Var = null;
        } else if (!(view instanceof cna)) {
            return;
        } else {
            tz8Var = ((cna) view).b;
        }
        tz8 tz8Var2 = tz8Var;
        if (tz8Var2 != null) {
            ArrayList arrayList = this.d;
            tz8Var2.y(arrayList.get(i), null, null, null, false, false);
            tz8Var2.N = i != arrayList.size() - 1;
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View tz8Var;
        eoa eoaVar = this.f;
        if (i == 18) {
            e eVar = eoaVar.y1;
            tz8Var = new cna(eVar == null ? bgc.t0 : eVar.getCurrentAccount(), this.c, eoaVar.m1 > 0, eoaVar.I1, new w0a(this, (byte) 26));
        } else {
            tz8Var = new tz8(this.c, eoaVar.I1);
        }
        tz8Var.setLayoutParams(new kc9(-1, -2));
        return new db9(tz8Var);
    }
}
