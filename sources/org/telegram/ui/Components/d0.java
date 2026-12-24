package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class d0 extends to9 {
    public Context c;
    public ArrayList d;

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override // zo9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // zo9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        if (vp9Var.f == 0) {
            p9c p9cVar = (p9c) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = p9cVar.e == l8c.ye ? 0 : p9cVar.c();
            j5c j5cVar = (j5c) vp9Var.a;
            j5cVar.a.setText(tpf.c(p9cVar.e));
            j5cVar.b = c;
            j5cVar.setWillNotDraw(c == 0);
            j5cVar.invalidate();
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View j5cVar;
        Context context = this.c;
        if (i != 0) {
            j5cVar = new View(context);
            j5cVar.setLayoutParams(new hp9(-1, cn.M(56.0f)));
        } else {
            j5cVar = new j5c(context);
            j5cVar.setLayoutParams(new hp9(-1, -2));
        }
        return new eo9(j5cVar);
    }
}
