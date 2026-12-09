// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class s7c extends d8c {
    public final /* synthetic */ f8c q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7c(f8c f8cVar, Context context) {
        super(f8cVar, context);
        this.q3 = f8cVar;
    }

    @Override // hf9
    public final boolean X0() {
        ArrayList arrayList = this.q3.b;
        return (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((y7c) arrayList.get(0)).c == null || ((y7c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.q3.z0();
    }
}
