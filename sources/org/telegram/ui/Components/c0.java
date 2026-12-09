package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class c0 extends gf9 {
    public Context c;
    public ArrayList d;

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override // mf9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // mf9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        if (ig9Var.f == 0) {
            nxb nxbVar = (nxb) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = nxbVar.e == nwb.Ee ? 0 : nxbVar.c();
            ntb ntbVar = (ntb) ig9Var.a;
            ntbVar.a.setText(s9f.c(nxbVar.e));
            ntbVar.b = c;
            ntbVar.setWillNotDraw(c == 0);
            ntbVar.invalidate();
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View ntbVar;
        Context context = this.c;
        if (i != 0) {
            ntbVar = new View(context);
            ntbVar.setLayoutParams(new uf9(-1, bm.M(56.0f)));
        } else {
            ntbVar = new ntb(context);
            ntbVar.setLayoutParams(new uf9(-1, -2));
        }
        return new re9(ntbVar);
    }
}
