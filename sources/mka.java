// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mka extends qb9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final /* synthetic */ tla f;

    public mka(tla tlaVar, Context context) {
        this.f = tlaVar;
        this.c = context;
        E(false);
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    public final void E(boolean z) {
        tla tlaVar = this.f;
        long j = tlaVar.c1;
        e eVar = tlaVar.k1;
        if (eVar != null) {
            if (nth.y(j)) {
                iqb O0 = gg7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j));
                if (O0 == null || !gd2.V(O0)) {
                    return;
                }
            } else if (gg7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j)) == null) {
                return;
            }
            hf7 N0 = gg7.w1(eVar.getCurrentAccount()).N0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (N0 != null) {
                ArrayList arrayList2 = N0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof iqb) && gd2.r0((iqb) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !zhf.h(eVar.getCurrentAccount()).p()) {
                i = N0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override // vb9
    public final int b() {
        return this.d.size();
    }

    @Override // vb9
    public final int d(int i) {
        return (this.e <= 0 || i != this.d.size() + (-1)) ? 17 : 18;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        f09 f09Var;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 17) {
            if (!(view instanceof f09)) {
                return;
            } else {
                f09Var = (f09) view;
            }
        } else if (i2 != 18) {
            f09Var = null;
        } else if (!(view instanceof yka)) {
            return;
        } else {
            f09Var = ((yka) view).b;
        }
        f09 f09Var2 = f09Var;
        if (f09Var2 != null) {
            ArrayList arrayList = this.d;
            f09Var2.v(arrayList.get(i), null, null, null, false, false);
            f09Var2.P = i != arrayList.size() - 1;
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        tla tlaVar = this.f;
        if (i == 18) {
            e eVar = tlaVar.k1;
            view = new yka(eVar == null ? zhf.w0 : eVar.getCurrentAccount(), this.c, tlaVar.c1 > 0, tlaVar.u1, new d5a(this, (byte) 20));
        } else {
            f09 f09Var = new f09(this.c, tlaVar.u1);
            f09Var.I0 = true;
            view = f09Var;
        }
        view.setLayoutParams(new dc9(-1, -2));
        return new bb9(view);
    }
}
