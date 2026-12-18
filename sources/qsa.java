// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qsa implements wvc, xvc, i68 {
    public final /* synthetic */ ata a;

    public /* synthetic */ qsa(ata ataVar) {
        this.a = ataVar;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        u16 I0 = cm.I0(codVar, false);
        int i = I0.d;
        ata ataVar = this.a;
        ataVar.h0 = i;
        int i2 = I0.b;
        if (ataVar.T != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = ataVar.T.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                ataVar.T.setLayoutParams(layoutParams);
            }
        }
        zh0.i(ataVar.c, i2, i, cm.M(12.0f), ataVar.i0);
        return cod.b;
    }

    @Override // xvc
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.q0(zqcVar, view));
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.p0((zqc) obj);
    }
}
