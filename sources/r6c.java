// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r6c extends d7c {
    public final /* synthetic */ f7c p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6c(f7c f7cVar, Context context) {
        super(f7cVar, context);
        this.p3 = f7cVar;
    }

    @Override // td9
    public final boolean W0() {
        ArrayList arrayList = this.p3.b;
        return (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((x6c) arrayList.get(0)).c == null || ((x6c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.p3.z0();
    }
}
