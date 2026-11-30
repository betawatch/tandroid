package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c0 extends qa9 {
    public Context c;
    public ArrayList d;

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override // xa9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // xa9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        if (ub9Var.f == 0) {
            xsb xsbVar = (xsb) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = xsbVar.e == xrb.Ee ? 0 : xsbVar.c();
            wob wobVar = (wob) ub9Var.a;
            wobVar.a.setText(w4f.c(xsbVar.e));
            wobVar.b = c;
            wobVar.setWillNotDraw(c == 0);
            wobVar.invalidate();
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View wobVar;
        Context context = this.c;
        if (i != 0) {
            wobVar = new View(context);
            wobVar.setLayoutParams(new gb9(-1, hl.M(56.0f)));
        } else {
            wobVar = new wob(context);
            wobVar.setLayoutParams(new gb9(-1, -2));
        }
        return new ba9(wobVar);
    }
}
