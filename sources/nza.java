// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nza extends tn9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final /* synthetic */ a1b f;

    public nza(a1b a1bVar, Context context) {
        this.f = a1bVar;
        this.c = context;
        E(false);
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    public final void E(boolean z) {
        a1b a1bVar = this.f;
        long j = a1bVar.c1;
        e eVar = a1bVar.k1;
        if (eVar != null) {
            if (im3.y(j)) {
                TLRPC.Chat O0 = cq7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j));
                if (O0 == null || !fh2.V(O0)) {
                    return;
                }
            } else if (cq7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j)) == null) {
                return;
            }
            dp7 N0 = cq7.w1(eVar.getCurrentAccount()).N0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (N0 != null) {
                ArrayList arrayList2 = N0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && fh2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !yuc.h(eVar.getCurrentAccount()).p()) {
                i = N0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override // zn9
    public final int b() {
        return this.d.size();
    }

    @Override // zn9
    public final int d(int i) {
        return (this.e <= 0 || i != this.d.size() + (-1)) ? 17 : 18;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        ub9 ub9Var;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 == 17) {
            if (!(view instanceof ub9)) {
                return;
            } else {
                ub9Var = (ub9) view;
            }
        } else if (i2 != 18) {
            ub9Var = null;
        } else if (!(view instanceof yza)) {
            return;
        } else {
            ub9Var = ((yza) view).b;
        }
        ub9 ub9Var2 = ub9Var;
        if (ub9Var2 != null) {
            ArrayList arrayList = this.d;
            ub9Var2.v(arrayList.get(i), null, null, null, false, false);
            ub9Var2.P = i != arrayList.size() - 1;
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        a1b a1bVar = this.f;
        if (i == 18) {
            e eVar = a1bVar.k1;
            view = new yza(eVar == null ? yuc.w0 : eVar.getCurrentAccount(), this.c, a1bVar.c1 > 0, a1bVar.u1, new kia(this, (byte) 20));
        } else {
            ub9 ub9Var = new ub9(this.c, a1bVar.u1);
            ub9Var.I0 = true;
            view = ub9Var;
        }
        view.setLayoutParams(new ho9(-1, -2));
        return new en9(view);
    }
}
