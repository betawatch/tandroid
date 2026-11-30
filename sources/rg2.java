// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg2 implements ed, efc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg2 b;

    public /* synthetic */ rg2(vg2 vg2Var, byte b) {
        this.a = b;
        this.b = vg2Var;
    }

    @Override // efc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.c0((tac) obj, (View) obj2);
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        vg2 vg2Var = this.b;
        switch (b) {
            case 0:
                vg2Var.d0();
                break;
            case 1:
                vg2Var.finishFragment();
                break;
            default:
                vg2Var.d0();
                break;
        }
    }
}
