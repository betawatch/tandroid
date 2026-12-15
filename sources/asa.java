// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class asa extends ki3 {
    public final /* synthetic */ bsa a5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public asa(bsa bsaVar, Context context, int i, yxb yxbVar) {
        super(null, context, true, i, yxbVar);
        this.a5 = bsaVar;
    }

    @Override // ki3
    public final boolean X() {
        return false;
    }

    @Override // ki3
    public final boolean getIsPinned() {
        bsa bsaVar = this.a5;
        ArrayList arrayList = bsaVar.f;
        tpa tpaVar = bsaVar.s;
        if (tpaVar == null || tpaVar.getAdapter() != bsaVar) {
            return false;
        }
        bsaVar.s.getClass();
        int T = RecyclerView.T(this);
        if (T < 0 || T >= arrayList.size()) {
            return false;
        }
        return ((j2a) arrayList.get(T)).b;
    }
}
