package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c0 extends sb9 {
    public Context c;
    public ArrayList d;

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override // bc9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // bc9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        if (yc9Var.f == 0) {
            cub cubVar = (cub) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = cubVar.e == ctb.Ee ? 0 : cubVar.c();
            cqb cqbVar = (cqb) yc9Var.a;
            cqbVar.a.setText(z5f.c(cubVar.e));
            cqbVar.b = c;
            cqbVar.setWillNotDraw(c == 0);
            cqbVar.invalidate();
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View cqbVar;
        Context context = this.c;
        if (i != 0) {
            cqbVar = new View(context);
            cqbVar.setLayoutParams(new kc9(-1, gl.M(56.0f)));
        } else {
            cqbVar = new cqb(context);
            cqbVar.setLayoutParams(new kc9(-1, -2));
        }
        return new db9(cqbVar);
    }
}
