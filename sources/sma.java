// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sma extends rg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qna b;

    public /* synthetic */ sma(qna qnaVar, byte b) {
        this.a = b;
        this.b = qnaVar;
    }

    @Override // rg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        i31 i31Var;
        byte b = this.a;
        qna qnaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    qnaVar.P0();
                    qnaVar.h2 = qnaVar.g2;
                }
                e41 e41Var = e41.x;
                if (e41Var != null && (i31Var = e41Var.e) != null && (i31Var.getParent() instanceof View) && ((View) e41.x.e.getParent()).getParent() == qnaVar.s1) {
                    e41.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    qnaVar.P0();
                    qnaVar.h2 = qnaVar.g2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    qnaVar.P0();
                    qnaVar.h2 = qnaVar.g2;
                    break;
                }
                break;
        }
    }
}
