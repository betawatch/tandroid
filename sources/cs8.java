// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cs8 implements vd, xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ds8 b;

    public /* synthetic */ cs8(ds8 ds8Var, byte b) {
        this.a = b;
        this.b = ds8Var;
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        if (((iic) obj).d == 1) {
            cvb cvbVar = (cvb) view;
            boolean z = !cvbVar.e.h;
            ds8 ds8Var = this.b;
            ds8Var.n = z;
            cvbVar.setChecked(z);
            ds8Var.d.h3.O(true);
            ds8Var.a0(true);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        ds8 ds8Var = this.b;
        switch (b) {
            case 0:
                ds8Var.e0();
                break;
            default:
                ds8Var.finishFragment();
                break;
        }
    }
}
