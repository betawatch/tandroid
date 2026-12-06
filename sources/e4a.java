// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class e4a extends pm3 {
    public final /* synthetic */ el3 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4a(el3 el3Var, ce9 ce9Var, Activity activity, int i, int i2) {
        super(ce9Var, activity, i, i2, false, null);
        this.l0 = el3Var;
    }

    @Override // hhc
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        d4a d4aVar = this.l0.o0;
        d4aVar.e(this.c0 || this.d0 || (arrayList = this.W) == null || !arrayList.isEmpty(), z);
        d4aVar.d.setText(fg6.M0(2131747846, null));
        d4aVar.e.setVisibility(8);
    }
}
