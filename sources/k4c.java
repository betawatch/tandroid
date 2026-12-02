// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class k4c extends w4c {
    public final /* synthetic */ y4c p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4c(y4c y4cVar, Context context) {
        super(y4cVar, context);
        this.p3 = y4cVar;
    }

    @Override // ub9
    public final boolean W0() {
        ArrayList arrayList = this.p3.b;
        return (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((q4c) arrayList.get(0)).c == null || ((q4c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.p3.z0();
    }
}
