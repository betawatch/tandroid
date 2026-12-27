// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h3e extends s3e {
    public final /* synthetic */ u3e s3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3e(u3e u3eVar, Context context) {
        super(u3eVar, context);
        this.s3 = u3eVar;
    }

    @Override // oo9
    public final boolean Z0() {
        ArrayList arrayList = this.s3.b;
        return (getAdapter() == null || this.Z1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((n3e) arrayList.get(0)).c == null || ((n3e) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) ? false : true;
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.s3.H0();
    }
}
