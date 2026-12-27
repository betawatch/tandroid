// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d0b extends ul3 {
    public final /* synthetic */ e0b e5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0b(e0b e0bVar, Context context, int i, bqd bqdVar) {
        super(null, context, true, i, bqdVar);
        this.e5 = e0bVar;
    }

    @Override // ul3
    public final boolean U() {
        return false;
    }

    @Override // ul3
    public final boolean getIsPinned() {
        e0b e0bVar = this.e5;
        ArrayList arrayList = e0bVar.f;
        cya cyaVar = e0bVar.s;
        if (cyaVar == null || cyaVar.getAdapter() != e0bVar) {
            return false;
        }
        e0bVar.s.getClass();
        int U = RecyclerView.U(this);
        if (U < 0 || U >= arrayList.size()) {
            return false;
        }
        return ((iaa) arrayList.get(U)).b;
    }
}
