package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class c0 extends kc9 {
    public Context c;
    public ArrayList d;

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override // rc9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // rc9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        if (od9Var.f == 0) {
            wub wubVar = (wub) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = wubVar.e == wtb.Ee ? 0 : wubVar.c();
            wqb wqbVar = (wqb) od9Var.a;
            wqbVar.a.setText(y6f.c(wubVar.e));
            wqbVar.b = c;
            wqbVar.setWillNotDraw(c == 0);
            wqbVar.invalidate();
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View wqbVar;
        Context context = this.c;
        if (i != 0) {
            wqbVar = new View(context);
            wqbVar.setLayoutParams(new ad9(-1, ol.M(56.0f)));
        } else {
            wqbVar = new wqb(context);
            wqbVar.setLayoutParams(new ad9(-1, -2));
        }
        return new vb9(wqbVar);
    }
}
