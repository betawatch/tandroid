// default package

import android.os.Bundle;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j2b extends cv1 {
    public final /* synthetic */ boolean Kd;
    public final /* synthetic */ s2b Ld;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2b(s2b s2bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Ld = s2bVar;
        this.Kd = z;
    }

    @Override // cv1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Kd) {
            return;
        }
        this.Ld.show();
    }
}
