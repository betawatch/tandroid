// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class d5c extends p5c {
    public final /* synthetic */ r5c p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5c(r5c r5cVar, Context context) {
        super(r5cVar, context);
        this.p3 = r5cVar;
    }

    @Override // mc9
    public final boolean W0() {
        ArrayList arrayList = this.p3.b;
        return (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((j5c) arrayList.get(0)).c == null || ((j5c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.p3.z0();
    }
}
