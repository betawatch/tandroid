// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qka implements vmc, wmc, vz7 {
    public final /* synthetic */ zka a;

    public /* synthetic */ qka(zka zkaVar) {
        this.a = zkaVar;
    }

    @Override // wmc
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(gicVar, view));
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((gic) obj);
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        uw5 I0 = bm.I0(nddVar, false);
        int i = I0.d;
        zka zkaVar = this.a;
        zkaVar.e0 = i;
        int i2 = I0.b;
        if (zkaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = zkaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                zkaVar.Q.setLayoutParams(layoutParams);
            }
        }
        oh0.i(zkaVar.c, i2, i, bm.M(12.0f), zkaVar.f0);
        return ndd.b;
    }
}
