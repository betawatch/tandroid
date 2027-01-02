// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pw9 extends vk3 {
    public final /* synthetic */ mj3 o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw9(mj3 mj3Var, a89 a89Var, Activity activity, int i, int i2) {
        super(a89Var, activity, i, i2, false, null);
        this.o0 = mj3Var;
    }

    @Override // jgf
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        ow9 ow9Var = this.o0.r0;
        ow9Var.e(this.f0 || this.g0 || (arrayList = this.Z) == null || !arrayList.isEmpty(), z);
        ow9Var.d.setText(md6.M0(2131747703, null));
        ow9Var.e.setVisibility(8);
    }
}
