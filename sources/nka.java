// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nka implements omc, pmc, sz7 {
    public final /* synthetic */ wka a;

    public /* synthetic */ nka(wka wkaVar) {
        this.a = wkaVar;
    }

    @Override // pmc
    public final Boolean i(zhc zhcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(zhcVar, view));
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((zhc) obj);
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        sw5 I0 = bm.I0(eddVar, false);
        int i = I0.d;
        wka wkaVar = this.a;
        wkaVar.e0 = i;
        int i2 = I0.b;
        if (wkaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = wkaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                wkaVar.Q.setLayoutParams(layoutParams);
            }
        }
        oh0.i(wkaVar.c, i2, i, bm.M(12.0f), wkaVar.f0);
        return edd.b;
    }
}
