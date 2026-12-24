package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class c0 extends ai9 {
    public Context c;
    public ArrayList d;

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override // gi9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // gi9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        if (cj9Var.f == 0) {
            t1c t1cVar = (t1c) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = t1cVar.e == p0c.ye ? 0 : t1cVar.c();
            nxb nxbVar = (nxb) cj9Var.a;
            nxbVar.a.setText(yef.c(t1cVar.e));
            nxbVar.b = c;
            nxbVar.setWillNotDraw(c == 0);
            nxbVar.invalidate();
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View nxbVar;
        Context context = this.c;
        if (i != 0) {
            nxbVar = new View(context);
            nxbVar.setLayoutParams(new oi9(-1, bm.M(56.0f)));
        } else {
            nxbVar = new nxb(context);
            nxbVar.setLayoutParams(new oi9(-1, -2));
        }
        return new lh9(nxbVar);
    }
}
