// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class afa implements wjf, xjf, lx7 {
    public final /* synthetic */ jfa a;

    public /* synthetic */ afa(jfa jfaVar) {
        this.a = jfaVar;
    }

    @Override // lx7
    public final qbg V0(View view, qbg qbgVar) {
        ut5 J0 = pm.J0(qbgVar, false);
        int i = J0.d;
        jfa jfaVar = this.a;
        jfaVar.g0 = i;
        int i2 = J0.b;
        if (jfaVar.T != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = jfaVar.T.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                jfaVar.T.setLayoutParams(layoutParams);
            }
        }
        xh0.i(jfaVar.c, i2, i, pm.M(12.0f), jfaVar.h0);
        return qbg.b;
    }

    @Override // xjf
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.q0(affVar, view));
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.p0((aff) obj);
    }
}
