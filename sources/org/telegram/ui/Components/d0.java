package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d0 extends on9 {
    public Context c;
    public ArrayList d;

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    @Override // un9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // un9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        if (qo9Var.f == 0) {
            jrd jrdVar = (jrd) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = jrdVar.e == fqd.ye ? 0 : jrdVar.c();
            fnd fndVar = (fnd) qo9Var.a;
            fndVar.a.setText(v7h.c(jrdVar.e));
            fndVar.b = c;
            fndVar.setWillNotDraw(c == 0);
            fndVar.invalidate();
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View fndVar;
        Context context = this.c;
        if (i != 0) {
            fndVar = new View(context);
            fndVar.setLayoutParams(new co9(-1, an.M(56.0f)));
        } else {
            fndVar = new fnd(context);
            fndVar.setLayoutParams(new co9(-1, -2));
        }
        return new zm9(fndVar);
    }
}
