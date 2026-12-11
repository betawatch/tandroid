// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class oqa extends xh3 {
    public final /* synthetic */ pqa a5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oqa(pqa pqaVar, Context context, int i, ewb ewbVar) {
        super(null, context, true, i, ewbVar);
        this.a5 = pqaVar;
    }

    @Override // xh3
    public final boolean W() {
        return false;
    }

    @Override // xh3
    public final boolean getIsPinned() {
        pqa pqaVar = this.a5;
        ArrayList arrayList = pqaVar.f;
        hoa hoaVar = pqaVar.s;
        if (hoaVar == null || hoaVar.getAdapter() != pqaVar) {
            return false;
        }
        pqaVar.s.getClass();
        int S = RecyclerView.S(this);
        if (S < 0 || S >= arrayList.size()) {
            return false;
        }
        return ((a1a) arrayList.get(S)).b;
    }
}
