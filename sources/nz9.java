// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nz9 extends wk3 {
    public final /* synthetic */ kj3 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz9(kj3 kj3Var, l99 l99Var, Activity activity, int i, int i2) {
        super(l99Var, activity, i, i2, false, null);
        this.l0 = kj3Var;
    }

    @Override // ccc
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        mz9 mz9Var = this.l0.o0;
        mz9Var.e(this.c0 || this.d0 || (arrayList = this.W) == null || !arrayList.isEmpty(), z);
        mz9Var.d.setText(sc6.M0(2131747890, null));
        mz9Var.e.setVisibility(8);
    }
}
