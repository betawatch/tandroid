// default package

import android.os.Bundle;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class k7b extends gw1 {
    public final /* synthetic */ boolean Vd;
    public final /* synthetic */ t7b Wd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7b(t7b t7bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Wd = t7bVar;
        this.Vd = z;
    }

    @Override // gw1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Vd) {
            return;
        }
        this.Wd.show();
    }
}
