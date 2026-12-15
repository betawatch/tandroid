package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class c0 extends zf9 {
    public Context c;
    public ArrayList d;

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override // fg9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // fg9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        if (bh9Var.f == 0) {
            zyb zybVar = (zyb) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = zybVar.e == vxb.ye ? 0 : zybVar.c();
            wub wubVar = (wub) bh9Var.a;
            wubVar.a.setText(fbf.c(zybVar.e));
            wubVar.b = c;
            wubVar.setWillNotDraw(c == 0);
            wubVar.invalidate();
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View wubVar;
        Context context = this.c;
        if (i != 0) {
            wubVar = new View(context);
            wubVar.setLayoutParams(new ng9(-1, bm.M(56.0f)));
        } else {
            wubVar = new wub(context);
            wubVar.setLayoutParams(new ng9(-1, -2));
        }
        return new kf9(wubVar);
    }
}
