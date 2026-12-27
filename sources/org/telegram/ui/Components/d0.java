package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d0 extends no9 {
    public Context c;
    public ArrayList d;

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override // to9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // to9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        if (pp9Var.f == 0) {
            ssd ssdVar = (ssd) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = ssdVar.e == ord.ye ? 0 : ssdVar.c();
            ood oodVar = (ood) pp9Var.a;
            oodVar.a.setText(j9h.c(ssdVar.e));
            oodVar.b = c;
            oodVar.setWillNotDraw(c == 0);
            oodVar.invalidate();
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View oodVar;
        Context context = this.c;
        if (i != 0) {
            oodVar = new View(context);
            oodVar.setLayoutParams(new bp9(-1, an.M(56.0f)));
        } else {
            oodVar = new ood(context);
            oodVar.setLayoutParams(new bp9(-1, -2));
        }
        return new yn9(oodVar);
    }
}
