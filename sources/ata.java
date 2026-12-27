// default package

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ata implements cge, dge, v68 {
    public final /* synthetic */ jta a;

    public /* synthetic */ ata(jta jtaVar) {
        this.a = jtaVar;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        r26 J0 = an.J0(h8fVar, false);
        int i = J0.d;
        jta jtaVar = this.a;
        jtaVar.g0 = i;
        int i2 = J0.b;
        if (jtaVar.T != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = jtaVar.T.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                jtaVar.T.setLayoutParams(layoutParams);
            }
        }
        wi0.i(jtaVar.c, i2, i, an.M(12.0f), jtaVar.h0);
        return h8f.b;
    }

    @Override // dge
    public final Boolean e(zae zaeVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.r0(zaeVar, view));
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.q0((zae) obj);
    }
}
