// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dkc extends okc {
    public final /* synthetic */ qkc s3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dkc(qkc qkcVar, Context context) {
        super(qkcVar, context);
        this.s3 = qkcVar;
    }

    @Override // uo9
    public final boolean Z0() {
        ArrayList arrayList = this.s3.b;
        return (getAdapter() == null || this.Z1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((jkc) arrayList.get(0)).c == null || ((jkc) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.s3.H0();
    }
}
