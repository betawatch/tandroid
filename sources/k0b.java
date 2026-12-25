// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k0b extends am3 {
    public final /* synthetic */ l0b d5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0b(l0b l0bVar, Context context, int i, z6c z6cVar) {
        super(null, context, true, i, z6cVar);
        this.d5 = l0bVar;
    }

    @Override // am3
    public final boolean U() {
        return false;
    }

    @Override // am3
    public final boolean getIsPinned() {
        l0b l0bVar = this.d5;
        ArrayList arrayList = l0bVar.f;
        kya kyaVar = l0bVar.s;
        if (kyaVar == null || kyaVar.getAdapter() != l0bVar) {
            return false;
        }
        l0bVar.s.getClass();
        int U = RecyclerView.U(this);
        if (U < 0 || U >= arrayList.size()) {
            return false;
        }
        return ((paa) arrayList.get(U)).b;
    }
}
