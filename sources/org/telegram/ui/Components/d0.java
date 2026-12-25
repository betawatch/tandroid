package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d0 extends tn9 {
    public Context c;
    public ArrayList d;

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override // zn9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // zn9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        if (vo9Var.f == 0) {
            h8c h8cVar = (h8c) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = h8cVar.e == d7c.ye ? 0 : h8cVar.c();
            d4c d4cVar = (d4c) vo9Var.a;
            d4cVar.a.setText(nof.c(h8cVar.e));
            d4cVar.b = c;
            d4cVar.setWillNotDraw(c == 0);
            d4cVar.invalidate();
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View d4cVar;
        Context context = this.c;
        if (i != 0) {
            d4cVar = new View(context);
            d4cVar.setLayoutParams(new ho9(-1, cn.M(56.0f)));
        } else {
            d4cVar = new d4c(context);
            d4cVar.setLayoutParams(new ho9(-1, -2));
        }
        return new en9(d4cVar);
    }
}
