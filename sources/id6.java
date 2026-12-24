// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class id6 extends zv1 {
    public boolean be;
    public final /* synthetic */ TLRPC.User ce;
    public final /* synthetic */ TLRPC.User[] de;
    public final /* synthetic */ long ee;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id6(Bundle bundle, TLRPC.User user, TLRPC.User[] userArr, long j) {
        super(bundle);
        this.ce = user;
        this.de = userArr;
        this.ee = j;
    }

    @Override // zv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.be) {
            return;
        }
        this.be = true;
        j41.b0(this).I(R.raw.contact_check, wi6.a0(null, null, 2131751695, moc.r(this.ce)), bm.R2(wi6.a0(null, null, 2131751696, moc.r(this.de[0])), -1, 0, new hu((Object) this, this.ee, (byte) 19), null)).j();
    }
}
