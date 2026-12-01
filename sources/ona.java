// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ona extends tg3 {
    public final /* synthetic */ pna b5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ona(pna pnaVar, Context context) {
        super(context, true);
        this.b5 = pnaVar;
    }

    @Override // tg3
    public final boolean X() {
        return false;
    }

    @Override // tg3
    public final boolean getIsPinned() {
        pna pnaVar = this.b5;
        ArrayList arrayList = pnaVar.f;
        jla jlaVar = pnaVar.s;
        if (jlaVar == null || jlaVar.getAdapter() != pnaVar) {
            return false;
        }
        pnaVar.s.getClass();
        int S = RecyclerView.S(this);
        if (S < 0 || S >= arrayList.size()) {
            return false;
        }
        return ((fy9) arrayList.get(S)).b;
    }
}
