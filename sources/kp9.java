// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class kp9 {
    public final /* synthetic */ cq9 a;

    public kp9(cq9 cq9Var) {
        this.a = cq9Var;
    }

    public final void a(wl0 wl0Var) {
        cq9 cq9Var = this.a;
        ArrayList arrayList = cq9Var.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        if (indexOf < 0 || !cq9.A3(wl0Var)) {
            return;
        }
        int T3 = cq9Var.T3(indexOf);
        if (T3 >= arrayList.size()) {
            T3 = arrayList.size() - 1;
        }
        oo9 oo9Var = cq9Var.S3;
        if (oo9Var != null) {
            oo9Var.d();
        }
        while (T3 >= indexOf) {
            arrayList.remove(T3);
            T3--;
        }
        wl0 wl0Var2 = null;
        wl0 wl0Var3 = indexOf > 0 ? (wl0) arrayList.get(indexOf - 1) : null;
        if (wl0Var3 != null && !wl0Var3.i && !cq9.A3(wl0Var3) && !cq9.H3(wl0Var3.b)) {
            wl0Var2 = wl0Var3;
        }
        if (arrayList.isEmpty()) {
            wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(wl0Var2);
        }
        cq9Var.h3.O(false);
        oo9 oo9Var2 = cq9Var.S3;
        if (oo9Var2 != null) {
            oo9Var2.h();
        }
        if (wl0Var2 != null) {
            cq9Var.post(new vo9(cq9Var, wl0Var2, (byte) 23));
        }
    }
}
