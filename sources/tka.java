// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tka extends ue9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qla b;

    public /* synthetic */ tka(qla qlaVar, byte b) {
        this.a = b;
        this.b = qlaVar;
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        d31 d31Var;
        byte b = this.a;
        qla qlaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    qlaVar.P0();
                    qlaVar.h2 = qlaVar.g2;
                }
                z31 z31Var = z31.x;
                if (z31Var != null && (d31Var = z31Var.e) != null && (d31Var.getParent() instanceof View) && ((View) z31.x.e.getParent()).getParent() == qlaVar.s1) {
                    z31.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    qlaVar.P0();
                    qlaVar.h2 = qlaVar.g2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    qlaVar.P0();
                    qlaVar.h2 = qlaVar.g2;
                    break;
                }
                break;
        }
    }
}
