// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lpa extends mh3 {
    public final /* synthetic */ mpa b5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lpa(mpa mpaVar, Context context) {
        super(context, true);
        this.b5 = mpaVar;
    }

    @Override // mh3
    public final boolean X() {
        return false;
    }

    @Override // mh3
    public final boolean getIsPinned() {
        mpa mpaVar = this.b5;
        ArrayList arrayList = mpaVar.f;
        hna hnaVar = mpaVar.s;
        if (hnaVar == null || hnaVar.getAdapter() != mpaVar) {
            return false;
        }
        mpaVar.s.getClass();
        int S = RecyclerView.S(this);
        if (S < 0 || S >= arrayList.size()) {
            return false;
        }
        return ((d0a) arrayList.get(S)).b;
    }
}
