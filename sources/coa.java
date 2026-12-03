// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class coa extends mh3 {
    public final /* synthetic */ doa b5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public coa(doa doaVar, Context context) {
        super(context, true);
        this.b5 = doaVar;
    }

    @Override // mh3
    public final boolean Z() {
        return false;
    }

    @Override // mh3
    public final boolean getIsPinned() {
        doa doaVar = this.b5;
        ArrayList arrayList = doaVar.f;
        xla xlaVar = doaVar.s;
        if (xlaVar == null || xlaVar.getAdapter() != doaVar) {
            return false;
        }
        doaVar.s.getClass();
        int S = RecyclerView.S(this);
        if (S < 0 || S >= arrayList.size()) {
            return false;
        }
        return ((vy9) arrayList.get(S)).b;
    }
}
