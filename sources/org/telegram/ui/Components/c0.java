package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c0 extends be9 {
    public Context c;
    public ArrayList d;

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override // ie9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // ie9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        if (ef9Var.f == 0) {
            swb swbVar = (swb) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = swbVar.e == svb.Ee ? 0 : swbVar.c();
            rsb rsbVar = (rsb) ef9Var.a;
            rsbVar.a.setText(x8f.c(swbVar.e));
            rsbVar.b = c;
            rsbVar.setWillNotDraw(c == 0);
            rsbVar.invalidate();
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View rsbVar;
        Context context = this.c;
        if (i != 0) {
            rsbVar = new View(context);
            rsbVar.setLayoutParams(new qe9(-1, ul.M(56.0f)));
        } else {
            rsbVar = new rsb(context);
            rsbVar.setLayoutParams(new qe9(-1, -2));
        }
        return new md9(rsbVar);
    }
}
