// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class iw0 extends yv1 {
    public final /* synthetic */ byte je = 1;
    public boolean ke;
    public final /* synthetic */ qzc le;
    public final /* synthetic */ long me;
    public final /* synthetic */ Object ne;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw0(Bundle bundle, qzc qzcVar, qzc[] qzcVarArr, long j) {
        super(bundle);
        this.le = qzcVar;
        this.ne = qzcVarArr;
        this.me = j;
    }

    @Override // yv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        byte b = this.je;
        long j = this.me;
        Object obj = this.ne;
        qzc qzcVar = this.le;
        switch (b) {
            case 0:
                super.onBecomeFullyVisible();
                if (!this.ke) {
                    this.ke = true;
                    u41.b0(this).I(R.raw.contact_check, ki6.a0(null, null, 2131751662, n6f.r(qzcVar)), nm.S2(ki6.a0(null, null, 2131751663, n6f.r(((hx0) obj).b0)), -1, 0, new tu((Object) this, j, (byte) 3), null)).j();
                    break;
                }
                break;
            default:
                super.onBecomeFullyVisible();
                if (!this.ke) {
                    this.ke = true;
                    u41.b0(this).I(R.raw.contact_check, ki6.a0(null, null, 2131751662, n6f.r(qzcVar)), nm.S2(ki6.a0(null, null, 2131751663, n6f.r(((qzc[]) obj)[0])), -1, 0, new tu((Object) this, j, (byte) 18), null)).j();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw0(hx0 hx0Var, Bundle bundle, qzc qzcVar, long j) {
        super(bundle);
        this.ne = hx0Var;
        this.le = qzcVar;
        this.me = j;
    }
}
