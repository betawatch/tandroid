// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class nz1 extends yv1 {
    public boolean je;
    public final /* synthetic */ qzc ke;
    public final /* synthetic */ qzc le;
    public final /* synthetic */ long me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz1(Bundle bundle, qzc qzcVar, qzc qzcVar2, long j) {
        super(bundle);
        this.ke = qzcVar;
        this.le = qzcVar2;
        this.me = j;
    }

    @Override // yv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je) {
            return;
        }
        this.je = true;
        u41.b0(this).I(R.raw.contact_check, ki6.a0(null, null, 2131751662, n6f.r(this.ke)), nm.S2(ki6.a0(null, null, 2131751663, n6f.r(this.le)), -1, 0, new tu(this, this.me, (byte) 6), null)).j();
    }
}
