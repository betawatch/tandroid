// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class i4c extends u4c {
    public final /* synthetic */ w4c p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4c(w4c w4cVar, Context context) {
        super(w4cVar, context);
        this.p3 = w4cVar;
    }

    @Override // tb9
    public final boolean W0() {
        ArrayList arrayList = this.p3.b;
        return (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((o4c) arrayList.get(0)).c == null || ((o4c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.p3.y0();
    }
}
