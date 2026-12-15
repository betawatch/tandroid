// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u99 implements vmc, wmc {
    public final /* synthetic */ z99 a;

    public /* synthetic */ u99(z99 z99Var) {
        this.a = z99Var;
    }

    @Override // wmc
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (gicVar.a == 16) {
            Object obj = gicVar.H;
            if (!(obj instanceof ca9) || !((ca9) obj).g) {
                this.a.j0(gicVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.h0((gic) obj, (View) obj2);
    }
}
