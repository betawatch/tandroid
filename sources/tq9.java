// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class tq9 {
    public final /* synthetic */ kr9 a;

    public tq9(kr9 kr9Var) {
        this.a = kr9Var;
    }

    public final void a(wl0 wl0Var) {
        kr9 kr9Var = this.a;
        ArrayList arrayList = kr9Var.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        if (indexOf < 0 || !kr9.A3(wl0Var)) {
            return;
        }
        int T3 = kr9Var.T3(indexOf);
        if (T3 >= arrayList.size()) {
            T3 = arrayList.size() - 1;
        }
        yp9 yp9Var = kr9Var.S3;
        if (yp9Var != null) {
            yp9Var.d();
        }
        while (T3 >= indexOf) {
            arrayList.remove(T3);
            T3--;
        }
        wl0 wl0Var2 = null;
        wl0 wl0Var3 = indexOf > 0 ? (wl0) arrayList.get(indexOf - 1) : null;
        if (wl0Var3 != null && !wl0Var3.i && !kr9.A3(wl0Var3) && !kr9.H3(wl0Var3.b)) {
            wl0Var2 = wl0Var3;
        }
        if (arrayList.isEmpty()) {
            wl0Var2 = new wl0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(wl0Var2);
        }
        kr9Var.h3.O(false);
        yp9 yp9Var2 = kr9Var.S3;
        if (yp9Var2 != null) {
            yp9Var2.h();
        }
        if (wl0Var2 != null) {
            kr9Var.post(new gq9(kr9Var, wl0Var2, (byte) 23));
        }
    }
}
