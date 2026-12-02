package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class c0 extends tb9 {
    public Context c;
    public ArrayList d;

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override // cc9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // cc9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        if (zc9Var.f == 0) {
            eub eubVar = (eub) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = eubVar.e == etb.Ee ? 0 : eubVar.c();
            eqb eqbVar = (eqb) zc9Var.a;
            eqbVar.a.setText(a6f.c(eubVar.e));
            eqbVar.b = c;
            eqbVar.setWillNotDraw(c == 0);
            eqbVar.invalidate();
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View eqbVar;
        Context context = this.c;
        if (i != 0) {
            eqbVar = new View(context);
            eqbVar.setLayoutParams(new lc9(-1, gl.M(56.0f)));
        } else {
            eqbVar = new eqb(context);
            eqbVar.setLayoutParams(new lc9(-1, -2));
        }
        return new eb9(eqbVar);
    }
}
