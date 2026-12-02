// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
