package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d0 extends z79 {
    public Context c;
    public ArrayList d;

    @Override // z79
    public final boolean D(z89 z89Var) {
        return true;
    }

    @Override // d89
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // d89
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        if (z89Var.f == 0) {
            hwe hweVar = (hwe) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = hweVar.e == eve.ye ? 0 : hweVar.c();
            dse dseVar = (dse) z89Var.a;
            dseVar.a.setText(aei.c(hweVar.e));
            dseVar.b = c;
            dseVar.setWillNotDraw(c == 0);
            dseVar.invalidate();
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View dseVar;
        Context context = this.c;
        if (i != 0) {
            dseVar = new View(context);
            dseVar.setLayoutParams(new l89(-1, pm.M(56.0f)));
        } else {
            dseVar = new dse(context);
            dseVar.setLayoutParams(new l89(-1, -2));
        }
        return new k79(dseVar);
    }
}
