package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d0 extends bh9 {
    public Context c;
    public ArrayList d;

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    @Override // gh9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // gh9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        if (ci9Var.f == 0) {
            cne cneVar = (cne) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = cneVar.e == yle.ye ? 0 : cneVar.c();
            wie wieVar = (wie) ci9Var.a;
            wieVar.a.setText(y3i.c(cneVar.e));
            wieVar.b = c;
            wieVar.setWillNotDraw(c == 0);
            wieVar.invalidate();
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View wieVar;
        Context context = this.c;
        if (i != 0) {
            wieVar = new View(context);
            wieVar.setLayoutParams(new oh9(-1, nm.M(56.0f)));
        } else {
            wieVar = new wie(context);
            wieVar.setLayoutParams(new oh9(-1, -2));
        }
        return new mg9(wieVar);
    }
}
