package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class c0 extends cg9 {
    public Context c;
    public ArrayList d;

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    @Override // ig9
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override // ig9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        if (eh9Var.f == 0) {
            gzb gzbVar = (gzb) ((ArrayList) this.d.get(i - 1)).get(0);
            int c = gzbVar.e == cyb.ye ? 0 : gzbVar.c();
            dvb dvbVar = (dvb) eh9Var.a;
            dvbVar.a.setText(pbf.c(gzbVar.e));
            dvbVar.b = c;
            dvbVar.setWillNotDraw(c == 0);
            dvbVar.invalidate();
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View dvbVar;
        Context context = this.c;
        if (i != 0) {
            dvbVar = new View(context);
            dvbVar.setLayoutParams(new qg9(-1, bm.M(56.0f)));
        } else {
            dvbVar = new dvb(context);
            dvbVar.setLayoutParams(new qg9(-1, -2));
        }
        return new nf9(dvbVar);
    }
}
