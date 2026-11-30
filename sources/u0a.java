// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u0a extends yk3 {
    public final /* synthetic */ mj3 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0a(mj3 mj3Var, ra9 ra9Var, Activity activity, int i, int i2) {
        super(ra9Var, activity, i, i2, false, null);
        this.l0 = mj3Var;
    }

    @Override // jdc
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        t0a t0aVar = this.l0.o0;
        t0aVar.e(this.c0 || this.d0 || (arrayList = this.W) == null || !arrayList.isEmpty(), z);
        t0aVar.d.setText(xd6.M0(2131747890, null));
        t0aVar.e.setVisibility(8);
    }
}
