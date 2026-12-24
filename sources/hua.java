// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hua implements iyc, jyc, x78 {
    public final /* synthetic */ rua a;

    public /* synthetic */ hua(rua ruaVar) {
        this.a = ruaVar;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        b36 J0 = cn.J0(rqdVar, false);
        int i = J0.d;
        rua ruaVar = this.a;
        ruaVar.h0 = i;
        int i2 = J0.b;
        if (ruaVar.T != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = ruaVar.T.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                ruaVar.T.setLayoutParams(layoutParams);
            }
        }
        zi0.i(ruaVar.c, i2, i, cn.M(12.0f), ruaVar.i0);
        return rqd.b;
    }

    @Override // jyc
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.q0(htcVar, view));
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.p0((htc) obj);
    }
}
