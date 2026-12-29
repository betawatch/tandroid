// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lla implements sbf, tbf, t18 {
    public final /* synthetic */ ula a;

    public /* synthetic */ lla(ula ulaVar) {
        this.a = ulaVar;
    }

    @Override // tbf
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.r0(v6fVar, view));
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.q0((v6f) obj);
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        ex5 J0 = nm.J0(b4gVar, false);
        int i = J0.d;
        ula ulaVar = this.a;
        ulaVar.g0 = i;
        int i2 = J0.b;
        if (ulaVar.T != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = ulaVar.T.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                ulaVar.T.setLayoutParams(layoutParams);
            }
        }
        di0.i(ulaVar.c, i2, i, nm.M(12.0f), ulaVar.h0);
        return b4g.b;
    }
}
