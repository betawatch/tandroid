// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class oaa implements vjf, wjf, vu7 {
    public final /* synthetic */ xaa a;

    public /* synthetic */ oaa(xaa xaaVar) {
        this.a = xaaVar;
    }

    @Override // wjf
    public final Boolean f(zef zefVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.r0(zefVar, view));
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.p0((zef) obj);
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        wr5 J0 = pm.J0(mbgVar, false);
        int i = J0.d;
        xaa xaaVar = this.a;
        xaaVar.g0 = i;
        int i2 = J0.b;
        if (xaaVar.T != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = xaaVar.T.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                xaaVar.T.setLayoutParams(layoutParams);
            }
        }
        wh0.i(xaaVar.c, i2, i, pm.M(12.0f), xaaVar.h0);
        return mbg.b;
    }
}
