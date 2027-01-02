// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lga extends fg3 {
    public final /* synthetic */ mga e5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lga(mga mgaVar, Context context, int i, ave aveVar) {
        super(null, context, true, i, aveVar);
        this.e5 = mgaVar;
    }

    @Override // fg3
    public final boolean S() {
        return false;
    }

    @Override // fg3
    public final boolean getIsPinned() {
        mga mgaVar = this.e5;
        ArrayList arrayList = mgaVar.f;
        ifa ifaVar = mgaVar.s;
        if (ifaVar == null || ifaVar.getAdapter() != mgaVar) {
            return false;
        }
        mgaVar.s.getClass();
        int U = RecyclerView.U(this);
        if (U < 0 || U >= arrayList.size()) {
            return false;
        }
        return ((gt9) arrayList.get(U)).b;
    }
}
