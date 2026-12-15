// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rka implements xmc, ymc, wz7 {
    public final /* synthetic */ ala a;

    public /* synthetic */ rka(ala alaVar) {
        this.a = alaVar;
    }

    @Override // ymc
    public final Boolean i(iic iicVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(iicVar, view));
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((iic) obj);
    }

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        vw5 I0 = bm.I0(pddVar, false);
        int i = I0.d;
        ala alaVar = this.a;
        alaVar.e0 = i;
        int i2 = I0.b;
        if (alaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = alaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                alaVar.Q.setLayoutParams(layoutParams);
            }
        }
        oh0.i(alaVar.c, i2, i, bm.M(12.0f), alaVar.f0);
        return pdd.b;
    }
}
