// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dja implements vkc, wkc, ty7 {
    public final /* synthetic */ mja a;

    public /* synthetic */ dja(mja mjaVar) {
        this.a = mjaVar;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        xv5 I0 = am.I0(kbdVar, false);
        int i = I0.d;
        mja mjaVar = this.a;
        mjaVar.e0 = i;
        int i2 = I0.b;
        if (mjaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = mjaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                mjaVar.Q.setLayoutParams(layoutParams);
            }
        }
        oh0.i(mjaVar.c, i2, i, am.M(12.0f), mjaVar.f0);
        return kbd.b;
    }

    @Override // wkc
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(ggcVar, view));
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((ggc) obj);
    }
}
