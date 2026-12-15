// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class u5a extends fn3 {
    public final /* synthetic */ ul3 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5a(ul3 ul3Var, ag9 ag9Var, Activity activity, int i, int i2) {
        super(ag9Var, activity, i, i2, false, null);
        this.l0 = ul3Var;
    }

    @Override // kjc
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        t5a t5aVar = this.l0.o0;
        t5aVar.e(this.c0 || this.d0 || (arrayList = this.W) == null || !arrayList.isEmpty(), z);
        t5aVar.d.setText(fi6.M0(2131747813, null));
        t5aVar.e.setVisibility(8);
    }
}
