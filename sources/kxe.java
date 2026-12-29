// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kxe extends vxe {
    public final /* synthetic */ xxe s3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kxe(xxe xxeVar, Context context) {
        super(xxeVar, context);
        this.s3 = xxeVar;
    }

    @Override // ch9
    public final boolean Z0() {
        ArrayList arrayList = this.s3.b;
        return (getAdapter() == null || this.Z1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((qxe) arrayList.get(0)).c == null || ((qxe) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.s3.H0();
    }
}
