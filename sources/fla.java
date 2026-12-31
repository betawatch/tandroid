// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fla extends hh3 {
    public final /* synthetic */ gla e5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fla(gla glaVar, Context context, int i, wue wueVar) {
        super(null, context, true, i, wueVar);
        this.e5 = glaVar;
    }

    @Override // hh3
    public final boolean V() {
        return false;
    }

    @Override // hh3
    public final boolean getIsPinned() {
        gla glaVar = this.e5;
        ArrayList arrayList = glaVar.f;
        yja yjaVar = glaVar.s;
        if (yjaVar == null || yjaVar.getAdapter() != glaVar) {
            return false;
        }
        glaVar.s.getClass();
        int U = RecyclerView.U(this);
        if (U < 0 || U >= arrayList.size()) {
            return false;
        }
        return ((ox9) arrayList.get(U)).b;
    }
}
