// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hue extends sue {
    public final /* synthetic */ uue s3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hue(uue uueVar, Context context) {
        super(uueVar, context);
        this.s3 = uueVar;
    }

    @Override // kf9
    public final boolean Z0() {
        ArrayList arrayList = this.s3.b;
        return (getAdapter() == null || this.Z1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((nue) arrayList.get(0)).c == null || ((nue) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.s3.H0();
    }
}
