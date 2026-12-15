// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dsa extends ki3 {
    public final /* synthetic */ esa a5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dsa(esa esaVar, Context context, int i, cyb cybVar) {
        super(null, context, true, i, cybVar);
        this.a5 = esaVar;
    }

    @Override // ki3
    public final boolean X() {
        return false;
    }

    @Override // ki3
    public final boolean getIsPinned() {
        esa esaVar = this.a5;
        ArrayList arrayList = esaVar.f;
        wpa wpaVar = esaVar.s;
        if (wpaVar == null || wpaVar.getAdapter() != esaVar) {
            return false;
        }
        esaVar.s.getClass();
        int T = RecyclerView.T(this);
        if (T < 0 || T >= arrayList.size()) {
            return false;
        }
        return ((m2a) arrayList.get(T)).b;
    }
}
