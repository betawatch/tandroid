// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class m9c extends x9c {
    public final /* synthetic */ z9c q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m9c(z9c z9cVar, Context context) {
        super(z9cVar, context);
        this.q3 = z9cVar;
    }

    @Override // dg9
    public final boolean Y0() {
        ArrayList arrayList = this.q3.b;
        return (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((s9c) arrayList.get(0)).c == null || ((s9c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.q3.A0();
    }
}
