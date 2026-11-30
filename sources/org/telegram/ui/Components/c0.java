package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class c0 extends k99 {
    public Context c;
    public ArrayList d;

    @Override // k99
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override // r99
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // r99
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        if (na9Var.f == 0) {
            prb prbVar = (prb) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = prbVar.e == pqb.Ee ? 0 : prbVar.c();
            onb onbVar = (onb) na9Var.a;
            onbVar.a.setText(b3f.c(prbVar.e));
            onbVar.b = c;
            onbVar.setWillNotDraw(c == 0);
            onbVar.invalidate();
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View onbVar;
        Context context = this.c;
        if (i != 0) {
            onbVar = new View(context);
            onbVar.setLayoutParams(new z99(-1, gl.M(56.0f)));
        } else {
            onbVar = new onb(context);
            onbVar.setLayoutParams(new z99(-1, -2));
        }
        return new v89(onbVar);
    }
}
