// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fcc extends qcc {
    public final /* synthetic */ scc p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fcc(scc sccVar, Context context) {
        super(sccVar, context);
        this.p3 = sccVar;
    }

    @Override // bi9
    public final boolean Z0() {
        ArrayList arrayList = this.p3.b;
        return (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((lcc) arrayList.get(0)).c == null || ((lcc) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.p3.A0();
    }
}
