// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class k1b extends cm3 {
    public final /* synthetic */ l1b d5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1b(l1b l1bVar, Context context, int i, h8c h8cVar) {
        super(null, context, true, i, h8cVar);
        this.d5 = l1bVar;
    }

    @Override // cm3
    public final boolean U() {
        return false;
    }

    @Override // cm3
    public final boolean getIsPinned() {
        l1b l1bVar = this.d5;
        ArrayList arrayList = l1bVar.f;
        kza kzaVar = l1bVar.s;
        if (kzaVar == null || kzaVar.getAdapter() != l1bVar) {
            return false;
        }
        l1bVar.s.getClass();
        int U = RecyclerView.U(this);
        if (U < 0 || U >= arrayList.size()) {
            return false;
        }
        return ((pba) arrayList.get(U)).b;
    }
}
