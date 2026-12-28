// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ipa extends jf9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final /* synthetic */ uqa f;

    public ipa(uqa uqaVar, Context context) {
        this.f = uqaVar;
        this.c = context;
        E(false);
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    public final void E(boolean z) {
        uqa uqaVar = this.f;
        long j = uqaVar.c1;
        e eVar = uqaVar.k1;
        if (eVar != null) {
            if (fj3.y(j)) {
                tub O0 = gj7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j));
                if (O0 == null || !pe2.V(O0)) {
                    return;
                }
            } else if (gj7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j)) == null) {
                return;
            }
            ii7 N0 = gj7.w1(eVar.getCurrentAccount()).N0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (N0 != null) {
                ArrayList arrayList2 = N0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof tub) && pe2.r0((tub) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !b6f.h(eVar.getCurrentAccount()).p()) {
                i = N0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override // of9
    public final int b() {
        return this.d.size();
    }

    @Override // of9
    public final int d(int i) {
        return (this.e <= 0 || i != this.d.size() + (-1)) ? 17 : 18;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        t39 t39Var;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 == 17) {
            if (!(view instanceof t39)) {
                return;
            } else {
                t39Var = (t39) view;
            }
        } else if (i2 != 18) {
            t39Var = null;
        } else if (!(view instanceof upa)) {
            return;
        } else {
            t39Var = ((upa) view).b;
        }
        t39 t39Var2 = t39Var;
        if (t39Var2 != null) {
            ArrayList arrayList = this.d;
            t39Var2.w(arrayList.get(i), null, null, null, false, false);
            t39Var2.P = i != arrayList.size() - 1;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        uqa uqaVar = this.f;
        if (i == 18) {
            e eVar = uqaVar.k1;
            view = new upa(eVar == null ? b6f.w0 : eVar.getCurrentAccount(), this.c, uqaVar.c1 > 0, uqaVar.u1, new i7a(this, (byte) 21));
        } else {
            t39 t39Var = new t39(this.c, uqaVar.u1);
            t39Var.I0 = true;
            view = t39Var;
        }
        view.setLayoutParams(new wf9(-1, -2));
        return new ue9(view);
    }
}
