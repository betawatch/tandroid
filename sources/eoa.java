// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
