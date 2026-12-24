// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n0b extends to9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public int e;
    public final /* synthetic */ a2b f;

    public n0b(a2b a2bVar, Context context) {
        this.f = a2bVar;
        this.c = context;
        E(false);
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    public final void E(boolean z) {
        a2b a2bVar = this.f;
        long j = a2bVar.c1;
        e eVar = a2bVar.k1;
        if (eVar != null) {
            if (km3.y(j)) {
                TLRPC.Chat N0 = pq7.v1(eVar.getCurrentAccount()).N0(Long.valueOf(-j));
                if (N0 == null || !hh2.V(N0)) {
                    return;
                }
            } else if (pq7.v1(eVar.getCurrentAccount()).a2(Long.valueOf(j)) == null) {
                return;
            }
            qp7 M0 = pq7.v1(eVar.getCurrentAccount()).M0(j);
            ArrayList arrayList = this.d;
            arrayList.clear();
            int i = 0;
            if (M0 != null) {
                ArrayList arrayList2 = M0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof TLRPC.Chat) && hh2.r0((TLRPC.Chat) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !hwc.h(eVar.getCurrentAccount()).p()) {
                i = M0.c;
            }
            this.e = i;
            if (z) {
                f();
            }
        }
    }

    @Override // zo9
    public final int b() {
        return this.d.size();
    }

    @Override // zo9
    public final int d(int i) {
        return (this.e <= 0 || i != this.d.size() + (-1)) ? 17 : 18;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        tc9 tc9Var;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 == 17) {
            if (!(view instanceof tc9)) {
                return;
            } else {
                tc9Var = (tc9) view;
            }
        } else if (i2 != 18) {
            tc9Var = null;
        } else if (!(view instanceof y0b)) {
            return;
        } else {
            tc9Var = ((y0b) view).b;
        }
        tc9 tc9Var2 = tc9Var;
        if (tc9Var2 != null) {
            ArrayList arrayList = this.d;
            tc9Var2.v(arrayList.get(i), null, null, null, false, false);
            tc9Var2.P = i != arrayList.size() - 1;
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        a2b a2bVar = this.f;
        byte b = 18;
        if (i == 18) {
            e eVar = a2bVar.k1;
            view = new y0b(eVar == null ? hwc.w0 : eVar.getCurrentAccount(), this.c, a2bVar.c1 > 0, a2bVar.u1, new fka(this, b));
        } else {
            tc9 tc9Var = new tc9(this.c, a2bVar.u1);
            tc9Var.I0 = true;
            view = tc9Var;
        }
        view.setLayoutParams(new hp9(-1, -2));
        return new eo9(view);
    }
}
