package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c0 extends xe9 {
    public Context c;
    public ArrayList d;

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override // df9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // df9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        if (zf9Var.f == 0) {
            jxb jxbVar = (jxb) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = jxbVar.e == jwb.Ee ? 0 : jxbVar.c();
            itb itbVar = (itb) zf9Var.a;
            itbVar.a.setText(j9f.c(jxbVar.e));
            itbVar.b = c;
            itbVar.setWillNotDraw(c == 0);
            itbVar.invalidate();
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View itbVar;
        Context context = this.c;
        if (i != 0) {
            itbVar = new View(context);
            itbVar.setLayoutParams(new lf9(-1, am.M(56.0f)));
        } else {
            itbVar = new itb(context);
            itbVar.setLayoutParams(new lf9(-1, -2));
        }
        return new ie9(itbVar);
    }
}
