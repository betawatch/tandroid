// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qna extends sh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ noa b;

    public /* synthetic */ qna(noa noaVar, byte b) {
        this.a = b;
        this.b = noaVar;
    }

    @Override // sh9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        t31 t31Var;
        byte b = this.a;
        noa noaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    noaVar.Q0();
                    noaVar.k2 = noaVar.j2;
                }
                o41 o41Var = o41.x;
                if (o41Var != null && (t31Var = o41Var.e) != null && (t31Var.getParent() instanceof View) && ((View) o41.x.e.getParent()).getParent() == noaVar.v1) {
                    o41.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    noaVar.Q0();
                    noaVar.k2 = noaVar.j2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    noaVar.Q0();
                    noaVar.k2 = noaVar.j2;
                    break;
                }
                break;
        }
    }
}
