// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class oz1 extends yv1 {
    public boolean je;
    public final /* synthetic */ k2d ke;
    public final /* synthetic */ k2d le;
    public final /* synthetic */ long me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz1(Bundle bundle, k2d k2dVar, k2d k2dVar2, long j) {
        super(bundle);
        this.ke = k2dVar;
        this.le = k2dVar2;
        this.me = j;
    }

    @Override // yv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je) {
            return;
        }
        this.je = true;
        v41.b0(this).I(R.raw.contact_check, fj6.a0(null, null, 2131751662, faf.r(this.ke)), nm.S2(fj6.a0(null, null, 2131751663, faf.r(this.le)), -1, 0, new tu(this, this.me, (byte) 6), null)).j();
    }
}
