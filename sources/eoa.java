// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class eoa extends nh3 {
    public final /* synthetic */ foa b5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eoa(foa foaVar, Context context) {
        super(context, true);
        this.b5 = foaVar;
    }

    @Override // nh3
    public final boolean Z() {
        return false;
    }

    @Override // nh3
    public final boolean getIsPinned() {
        foa foaVar = this.b5;
        ArrayList arrayList = foaVar.f;
        zla zlaVar = foaVar.s;
        if (zlaVar == null || zlaVar.getAdapter() != foaVar) {
            return false;
        }
        foaVar.s.getClass();
        int S = RecyclerView.S(this);
        if (S < 0 || S >= arrayList.size()) {
            return false;
        }
        return ((wy9) arrayList.get(S)).b;
    }
}
