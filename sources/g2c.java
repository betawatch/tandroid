// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g2c extends s2c {
    public final /* synthetic */ u2c p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2c(u2c u2cVar, Context context) {
        super(u2cVar, context);
        this.p3 = u2cVar;
    }

    @Override // u99
    public final boolean U0() {
        ArrayList arrayList = this.p3.b;
        return (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((m2c) arrayList.get(0)).c == null || ((m2c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.p3.z0();
    }
}
