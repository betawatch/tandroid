// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eia implements dkc, ekc, ux7 {
    public final /* synthetic */ nia a;

    public /* synthetic */ eia(nia niaVar) {
        this.a = niaVar;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        nu5 I0 = pl.I0(tadVar, false);
        int i = I0.d;
        nia niaVar = this.a;
        niaVar.d0 = i;
        int i2 = I0.b;
        if (niaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = niaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                niaVar.Q.setLayoutParams(layoutParams);
            }
        }
        dh0.i(niaVar.c, i2, i, pl.M(12.0f), niaVar.e0);
        return tad.b;
    }

    @Override // ekc
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(rfcVar, view));
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.i0((rfc) obj);
    }
}
