// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class my1 extends wu1 {
    public boolean je;
    public final /* synthetic */ s8d ke;
    public final /* synthetic */ s8d le;
    public final /* synthetic */ long me;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my1(Bundle bundle, s8d s8dVar, s8d s8dVar2, long j) {
        super(bundle);
        this.ke = s8dVar;
        this.le = s8dVar2;
        this.me = j;
    }

    @Override // wu1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.je) {
            return;
        }
        this.je = true;
        j41.b0(this).I(R.raw.contact_check, rf6.a0(null, null, 2131751662, iif.r(this.ke)), pm.S2(rf6.a0(null, null, 2131751663, iif.r(this.le)), -1, 0, new uu(this, this.me, (byte) 6), null)).j();
    }
}
