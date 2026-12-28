// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fqa extends xi3 {
    public final /* synthetic */ gqa e5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fqa(gqa gqaVar, Context context, int i, wie wieVar) {
        super(null, context, true, i, wieVar);
        this.e5 = gqaVar;
    }

    @Override // xi3
    public final boolean W() {
        return false;
    }

    @Override // xi3
    public final boolean getIsPinned() {
        gqa gqaVar = this.e5;
        ArrayList arrayList = gqaVar.f;
        roa roaVar = gqaVar.s;
        if (roaVar == null || roaVar.getAdapter() != gqaVar) {
            return false;
        }
        gqaVar.s.getClass();
        int U = RecyclerView.U(this);
        if (U < 0 || U >= arrayList.size()) {
            return false;
        }
        return ((r1a) arrayList.get(U)).b;
    }
}
