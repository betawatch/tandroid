// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c3c extends p3c {
    public final /* synthetic */ r3c p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3c(r3c r3cVar, Context context) {
        super(r3cVar, context);
        this.p3 = r3cVar;
    }

    @Override // ra9
    public final boolean V0() {
        ArrayList arrayList = this.p3.b;
        return (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((i3c) arrayList.get(0)).c == null || ((i3c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.p3.y0();
    }
}
