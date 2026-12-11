// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class m7c extends x7c {
    public final /* synthetic */ z7c q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7c(z7c z7cVar, Context context) {
        super(z7cVar, context);
        this.q3 = z7cVar;
    }

    @Override // ye9
    public final boolean X0() {
        ArrayList arrayList = this.q3.b;
        return (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((s7c) arrayList.get(0)).c == null || ((s7c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.q3.A0();
    }
}
