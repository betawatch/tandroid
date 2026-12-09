// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uqa extends yh3 {
    public final /* synthetic */ vqa a5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uqa(vqa vqaVar, Context context, int i, iwb iwbVar) {
        super(null, context, true, i, iwbVar);
        this.a5 = vqaVar;
    }

    @Override // yh3
    public final boolean W() {
        return false;
    }

    @Override // yh3
    public final boolean getIsPinned() {
        vqa vqaVar = this.a5;
        ArrayList arrayList = vqaVar.f;
        ooa ooaVar = vqaVar.s;
        if (ooaVar == null || ooaVar.getAdapter() != vqaVar) {
            return false;
        }
        vqaVar.s.getClass();
        int S = RecyclerView.S(this);
        if (S < 0 || S >= arrayList.size()) {
            return false;
        }
        return ((j1a) arrayList.get(S)).b;
    }
}
