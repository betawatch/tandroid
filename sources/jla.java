// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jla extends xg3 {
    public final /* synthetic */ kla b5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jla(kla klaVar, Context context) {
        super(context, true);
        this.b5 = klaVar;
    }

    @Override // xg3
    public final boolean Z() {
        return false;
    }

    @Override // xg3
    public final boolean getIsPinned() {
        kla klaVar = this.b5;
        ArrayList arrayList = klaVar.f;
        eja ejaVar = klaVar.s;
        if (ejaVar == null || ejaVar.getAdapter() != klaVar) {
            return false;
        }
        klaVar.s.getClass();
        int S = RecyclerView.S(this);
        if (S < 0 || S >= arrayList.size()) {
            return false;
        }
        return ((fw9) arrayList.get(S)).b;
    }
}
