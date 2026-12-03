package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class c0 extends lc9 {
    public Context c;
    public ArrayList d;

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override // sc9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // sc9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        if (pd9Var.f == 0) {
            wub wubVar = (wub) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = wubVar.e == wtb.Ee ? 0 : wubVar.c();
            xqb xqbVar = (xqb) pd9Var.a;
            xqbVar.a.setText(y6f.c(wubVar.e));
            xqbVar.b = c;
            xqbVar.setWillNotDraw(c == 0);
            xqbVar.invalidate();
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View xqbVar;
        Context context = this.c;
        if (i != 0) {
            xqbVar = new View(context);
            xqbVar.setLayoutParams(new bd9(-1, pl.M(56.0f)));
        } else {
            xqbVar = new xqb(context);
            xqbVar.setLayoutParams(new bd9(-1, -2));
        }
        return new wb9(xqbVar);
    }
}
