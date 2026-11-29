package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c0 extends t99 {
    public Context c;
    public ArrayList d;

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override // aa9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // aa9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        if (xa9Var.f == 0) {
            csb csbVar = (csb) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = csbVar.e == brb.Ee ? 0 : csbVar.c();
            aob aobVar = (aob) xa9Var.a;
            aobVar.a.setText(n3f.c(csbVar.e));
            aobVar.b = c;
            aobVar.setWillNotDraw(c == 0);
            aobVar.invalidate();
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View aobVar;
        Context context = this.c;
        if (i != 0) {
            aobVar = new View(context);
            aobVar.setLayoutParams(new ja9(-1, hm.L(56.0f)));
        } else {
            aobVar = new aob(context);
            aobVar.setLayoutParams(new ja9(-1, -2));
        }
        return new e99(aobVar);
    }
}
