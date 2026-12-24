// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class uta extends ii3 {
    public final /* synthetic */ vta a5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uta(vta vtaVar, Context context, int i, k0c k0cVar) {
        super(null, context, true, i, k0cVar);
        this.a5 = vtaVar;
    }

    @Override // ii3
    public final boolean W() {
        return false;
    }

    @Override // ii3
    public final boolean getIsPinned() {
        vta vtaVar = this.a5;
        ArrayList arrayList = vtaVar.f;
        tra traVar = vtaVar.s;
        if (traVar == null || traVar.getAdapter() != vtaVar) {
            return false;
        }
        vtaVar.s.getClass();
        int U = RecyclerView.U(this);
        if (U < 0 || U >= arrayList.size()) {
            return false;
        }
        return ((g4a) arrayList.get(U)).b;
    }
}
