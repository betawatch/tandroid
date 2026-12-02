// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class pna extends tg3 {
    public final /* synthetic */ qna b5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pna(qna qnaVar, Context context) {
        super(context, true);
        this.b5 = qnaVar;
    }

    @Override // tg3
    public final boolean X() {
        return false;
    }

    @Override // tg3
    public final boolean getIsPinned() {
        qna qnaVar = this.b5;
        ArrayList arrayList = qnaVar.f;
        jla jlaVar = qnaVar.s;
        if (jlaVar == null || jlaVar.getAdapter() != qnaVar) {
            return false;
        }
        qnaVar.s.getClass();
        int S = RecyclerView.S(this);
        if (S < 0 || S >= arrayList.size()) {
            return false;
        }
        return ((gy9) arrayList.get(S)).b;
    }
}
