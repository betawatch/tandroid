package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d0 extends qb9 {
    public Context c;
    public ArrayList d;

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    @Override // vb9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // vb9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        if (rc9Var.f == 0) {
            dwe dweVar = (dwe) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = dweVar.e == ave.ye ? 0 : dweVar.c();
            yre yreVar = (yre) rc9Var.a;
            yreVar.a.setText(vci.c(dweVar.e));
            yreVar.b = c;
            yreVar.setWillNotDraw(c == 0);
            yreVar.invalidate();
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View yreVar;
        Context context = this.c;
        if (i != 0) {
            yreVar = new View(context);
            yreVar.setLayoutParams(new dc9(-1, pm.M(56.0f)));
        } else {
            yreVar = new yre(context);
            yreVar.setLayoutParams(new dc9(-1, -2));
        }
        return new bb9(yreVar);
    }
}
