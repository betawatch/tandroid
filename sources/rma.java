// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rma implements aqc, bqc, l18 {
    public final /* synthetic */ bna a;

    public /* synthetic */ rma(bna bnaVar) {
        this.a = bnaVar;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        hx5 J0 = bm.J0(bhdVar, false);
        int i = J0.d;
        bna bnaVar = this.a;
        bnaVar.e0 = i;
        int i2 = J0.b;
        if (bnaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = bnaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                bnaVar.Q.setLayoutParams(layoutParams);
            }
        }
        oh0.i(bnaVar.c, i2, i, bm.M(12.0f), bnaVar.f0);
        return bhd.b;
    }

    @Override // bqc
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(ykcVar, view));
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.i0((ykc) obj);
    }
}
