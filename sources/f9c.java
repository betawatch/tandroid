// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class f9c extends q9c {
    public final /* synthetic */ s9c q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9c(s9c s9cVar, Context context) {
        super(s9cVar, context);
        this.q3 = s9cVar;
    }

    @Override // ag9
    public final boolean Y0() {
        ArrayList arrayList = this.q3.b;
        return (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((l9c) arrayList.get(0)).c == null || ((l9c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.q3.A0();
    }
}
