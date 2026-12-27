// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gza extends on9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final /* synthetic */ t0b f;

    public gza(t0b t0bVar, Context context) {
        this.f = t0bVar;
        this.c = context;
        E(false);
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    public final void E(boolean z) {
        t0b t0bVar = this.f;
        long j = t0bVar.c1;
        e eVar = t0bVar.k1;
        if (eVar != null) {
            if (cm3.y(j)) {
                TLRPC.Chat O0 = wp7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j));
                if (O0 == null || !xg2.V(O0)) {
                    return;
                }
            } else if (wp7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j)) == null) {
                return;
            }
            xo7 N0 = wp7.w1(eVar.getCurrentAccount()).N0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (N0 != null) {
                ArrayList arrayList2 = N0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && xg2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !aee.h(eVar.getCurrentAccount()).p()) {
                i = N0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override // un9
    public final int b() {
        return this.d.size();
    }

    @Override // un9
    public final int d(int i) {
        return (this.e <= 0 || i != this.d.size() + (-1)) ? 17 : 18;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        qb9 qb9Var;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 == 17) {
            if (!(view instanceof qb9)) {
                return;
            } else {
                qb9Var = (qb9) view;
            }
        } else if (i2 != 18) {
            qb9Var = null;
        } else if (!(view instanceof rza)) {
            return;
        } else {
            qb9Var = ((rza) view).b;
        }
        qb9 qb9Var2 = qb9Var;
        if (qb9Var2 != null) {
            ArrayList arrayList = this.d;
            qb9Var2.t(arrayList.get(i), null, null, null, false, false);
            qb9Var2.P = i != arrayList.size() - 1;
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        t0b t0bVar = this.f;
        byte b = 18;
        if (i == 18) {
            e eVar = t0bVar.k1;
            view = new rza(eVar == null ? aee.w0 : eVar.getCurrentAccount(), this.c, t0bVar.c1 > 0, t0bVar.u1, new xia(this, b));
        } else {
            qb9 qb9Var = new qb9(this.c, t0bVar.u1);
            qb9Var.I0 = true;
            view = qb9Var;
        }
        view.setLayoutParams(new co9(-1, -2));
        return new zm9(view);
    }
}
