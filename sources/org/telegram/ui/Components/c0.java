package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c0 extends sd9 {
    public Context c;
    public ArrayList d;

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override // yd9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // yd9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        if (ue9Var.f == 0) {
            lwb lwbVar = (lwb) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = lwbVar.e == lvb.Ee ? 0 : lwbVar.c();
            ksb ksbVar = (ksb) ue9Var.a;
            ksbVar.a.setText(s8f.c(lwbVar.e));
            ksbVar.b = c;
            ksbVar.setWillNotDraw(c == 0);
            ksbVar.invalidate();
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View ksbVar;
        Context context = this.c;
        if (i != 0) {
            ksbVar = new View(context);
            ksbVar.setLayoutParams(new ge9(-1, pl.M(56.0f)));
        } else {
            ksbVar = new ksb(context);
            ksbVar.setLayoutParams(new ge9(-1, -2));
        }
        return new dd9(ksbVar);
    }
}
