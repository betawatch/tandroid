// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u1e extends f2e {
    public final /* synthetic */ h2e s3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1e(h2e h2eVar, Context context) {
        super(h2eVar, context);
        this.s3 = h2eVar;
    }

    @Override // pn9
    public final boolean Z0() {
        ArrayList arrayList = this.s3.b;
        return (getAdapter() == null || this.Z1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((a2e) arrayList.get(0)).c == null || ((a2e) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.s3.H0();
    }
}
