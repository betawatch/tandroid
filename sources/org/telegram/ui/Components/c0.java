package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
            xub xubVar = (xub) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = xubVar.e == xtb.Ee ? 0 : xubVar.c();
            xqb xqbVar = (xqb) pd9Var.a;
            xqbVar.a.setText(z6f.c(xubVar.e));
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
            xqbVar.setLayoutParams(new bd9(-1, ol.M(56.0f)));
        } else {
            xqbVar = new xqb(context);
            xqbVar.setLayoutParams(new bd9(-1, -2));
        }
        return new wb9(xqbVar);
    }
}
