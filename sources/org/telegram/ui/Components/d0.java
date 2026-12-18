package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d0 extends an9 {
    public Context c;
    public ArrayList d;

    @Override // an9
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override // gn9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // gn9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        if (co9Var.f == 0) {
            o7c o7cVar = (o7c) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = o7cVar.e == j6c.ye ? 0 : o7cVar.c();
            i3c i3cVar = (i3c) co9Var.a;
            i3cVar.a.setText(gnf.c(o7cVar.e));
            i3cVar.b = c;
            i3cVar.setWillNotDraw(c == 0);
            i3cVar.invalidate();
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View i3cVar;
        Context context = this.c;
        if (i != 0) {
            i3cVar = new View(context);
            i3cVar.setLayoutParams(new on9(-1, cm.M(56.0f)));
        } else {
            i3cVar = new i3c(context);
            i3cVar.setLayoutParams(new on9(-1, -2));
        }
        return new lm9(i3cVar);
    }
}
