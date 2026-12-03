// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class bja extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zja b;

    public /* synthetic */ bja(zja zjaVar, byte b) {
        this.a = b;
        this.b = zjaVar;
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        y21 y21Var;
        byte b = this.a;
        zja zjaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    zjaVar.P0();
                    zjaVar.h2 = zjaVar.g2;
                }
                u31 u31Var = u31.x;
                if (u31Var != null && (y21Var = u31Var.e) != null && (y21Var.getParent() instanceof View) && ((View) u31.x.e.getParent()).getParent() == zjaVar.s1) {
                    u31.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    zjaVar.P0();
                    zjaVar.h2 = zjaVar.g2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    zjaVar.P0();
                    zjaVar.h2 = zjaVar.g2;
                    break;
                }
                break;
        }
    }
}
