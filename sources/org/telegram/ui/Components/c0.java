package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class c0 extends fg9 {
    public Context c;
    public ArrayList d;

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    @Override // lg9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // lg9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        if (hh9Var.f == 0) {
            kzb kzbVar = (kzb) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = kzbVar.e == gyb.ye ? 0 : kzbVar.c();
            hvb hvbVar = (hvb) hh9Var.a;
            hvbVar.a.setText(tbf.c(kzbVar.e));
            hvbVar.b = c;
            hvbVar.setWillNotDraw(c == 0);
            hvbVar.invalidate();
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View hvbVar;
        Context context = this.c;
        if (i != 0) {
            hvbVar = new View(context);
            hvbVar.setLayoutParams(new tg9(-1, bm.M(56.0f)));
        } else {
            hvbVar = new hvb(context);
            hvbVar.setLayoutParams(new tg9(-1, -2));
        }
        return new qf9(hvbVar);
    }
}
