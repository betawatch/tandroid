// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bsa extends ki3 {
    public final /* synthetic */ csa a5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bsa(csa csaVar, Context context, int i, ayb aybVar) {
        super(null, context, true, i, aybVar);
        this.a5 = csaVar;
    }

    @Override // ki3
    public final boolean X() {
        return false;
    }

    @Override // ki3
    public final boolean getIsPinned() {
        csa csaVar = this.a5;
        ArrayList arrayList = csaVar.f;
        upa upaVar = csaVar.s;
        if (upaVar == null || upaVar.getAdapter() != csaVar) {
            return false;
        }
        csaVar.s.getClass();
        int T = RecyclerView.T(this);
        if (T < 0 || T >= arrayList.size()) {
            return false;
        }
        return ((k2a) arrayList.get(T)).b;
    }
}
