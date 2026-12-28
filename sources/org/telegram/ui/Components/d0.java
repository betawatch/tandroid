package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d0 extends jf9 {
    public Context c;
    public ArrayList d;

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    @Override // of9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // of9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        if (kg9Var.f == 0) {
            eke ekeVar = (eke) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = ekeVar.e == aje.ye ? 0 : ekeVar.c();
            age ageVar = (age) kg9Var.a;
            ageVar.a.setText(g0i.c(ekeVar.e));
            ageVar.b = c;
            ageVar.setWillNotDraw(c == 0);
            ageVar.invalidate();
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View ageVar;
        Context context = this.c;
        if (i != 0) {
            ageVar = new View(context);
            ageVar.setLayoutParams(new wf9(-1, nm.M(56.0f)));
        } else {
            ageVar = new age(context);
            ageVar.setLayoutParams(new wf9(-1, -2));
        }
        return new ue9(ageVar);
    }
}
