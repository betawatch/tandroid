// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cla extends xf3 {
    public final /* synthetic */ dla b5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cla(dla dlaVar, Context context) {
        super(context, true);
        this.b5 = dlaVar;
    }

    @Override // xf3
    public final boolean Y() {
        return false;
    }

    @Override // xf3
    public final boolean getIsPinned() {
        dla dlaVar = this.b5;
        ArrayList arrayList = dlaVar.f;
        xia xiaVar = dlaVar.s;
        if (xiaVar == null || xiaVar.getAdapter() != dlaVar) {
            return false;
        }
        dlaVar.s.getClass();
        int S = RecyclerView.S(this);
        if (S < 0 || S >= arrayList.size()) {
            return false;
        }
        return ((vv9) arrayList.get(S)).b;
    }
}
