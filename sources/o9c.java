// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class o9c extends z9c {
    public final /* synthetic */ bac q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9c(bac bacVar, Context context) {
        super(bacVar, context);
        this.q3 = bacVar;
    }

    @Override // eg9
    public final boolean Y0() {
        ArrayList arrayList = this.q3.b;
        return (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((u9c) arrayList.get(0)).c == null || ((u9c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.q3.A0();
    }
}
