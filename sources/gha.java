// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gha extends kb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dia b;

    public /* synthetic */ gha(dia diaVar, byte b) {
        this.a = b;
        this.b = diaVar;
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a21 a21Var;
        byte b = this.a;
        dia diaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    diaVar.V0();
                    diaVar.l2 = diaVar.k2;
                }
                w21 w21Var = w21.x;
                if (w21Var != null && (a21Var = w21Var.e) != null && (a21Var.getParent() instanceof View) && ((View) w21.x.e.getParent()).getParent() == diaVar.w1) {
                    w21.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    diaVar.V0();
                    diaVar.l2 = diaVar.k2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    diaVar.V0();
                    diaVar.l2 = diaVar.k2;
                    break;
                }
                break;
        }
    }
}
