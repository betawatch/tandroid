// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dea implements pfc, qfc, st7 {
    public final /* synthetic */ mea a;

    public /* synthetic */ dea(mea meaVar) {
        this.a = meaVar;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        gs5 H0 = hm.H0(t5dVar, false);
        int i = H0.d;
        mea meaVar = this.a;
        meaVar.d0 = i;
        int i2 = H0.b;
        if (meaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = meaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                meaVar.Q.setLayoutParams(layoutParams);
            }
        }
        fh0.g(meaVar.c, i2, i, hm.L(12.0f), meaVar.e0);
        return t5d.b;
    }

    @Override // qfc
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(ebcVar, view));
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.i0((ebc) obj);
    }
}
