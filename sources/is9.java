// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class is9 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new is9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // jic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        js9 js9Var = (js9) view;
        wl0 wl0Var = (wl0) kicVar.H;
        fr9 fr9Var = (fr9) kicVar.I;
        ArrayList arrayList = js9Var.E;
        js9Var.a = wl0Var;
        js9Var.O = fr9Var;
        js9Var.c(wl0Var);
        if (wl0Var != null) {
            wl0 wl0Var2 = js9Var.a;
            if (wl0Var2 != null) {
                TL_iv.PageBlock pageBlock = wl0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (wl0Var.g == null) {
                wl0Var.g = new x67();
            }
        }
        js9Var.p();
        js9Var.w.b();
        if (js9Var.a0 >= arrayList.size()) {
            js9Var.a0 = Math.max(0, arrayList.size() - 1);
        }
        js9Var.b0 = 0.0f;
        js9Var.V.e(true, js9Var.n() ? 1.0f : 0.0f);
        js9Var.q(false);
        js9Var.requestLayout();
        js9Var.invalidate();
    }

    @Override // jic
    public final boolean c(kic kicVar, kic kicVar2) {
        return kicVar.d == kicVar2.d;
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        js9 js9Var = new js9(context, cybVar);
        js9Var.setBackground(new tp9(gyb.u0(gyb.X5, cybVar)));
        return js9Var;
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        return kicVar.d == kicVar2.d;
    }

    @Override // jic
    public final boolean f() {
        return false;
    }
}
