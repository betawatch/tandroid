// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class iw0 extends yv1 {
    public final /* synthetic */ byte je = 1;
    public boolean ke;
    public final /* synthetic */ k2d le;
    public final /* synthetic */ long me;
    public final /* synthetic */ Object ne;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw0(Bundle bundle, k2d k2dVar, k2d[] k2dVarArr, long j) {
        super(bundle);
        this.le = k2dVar;
        this.ne = k2dVarArr;
        this.me = j;
    }

    @Override // yv1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        byte b = this.je;
        long j = this.me;
        Object obj = this.ne;
        k2d k2dVar = this.le;
        switch (b) {
            case 0:
                super.onBecomeFullyVisible();
                if (!this.ke) {
                    this.ke = true;
                    v41.b0(this).I(R.raw.contact_check, fj6.a0(null, null, 2131751662, faf.r(k2dVar)), nm.S2(fj6.a0(null, null, 2131751663, faf.r(((hx0) obj).b0)), -1, 0, new tu((Object) this, j, (byte) 3), null)).j();
                    break;
                }
                break;
            default:
                super.onBecomeFullyVisible();
                if (!this.ke) {
                    this.ke = true;
                    v41.b0(this).I(R.raw.contact_check, fj6.a0(null, null, 2131751662, faf.r(k2dVar)), nm.S2(fj6.a0(null, null, 2131751663, faf.r(((k2d[]) obj)[0])), -1, 0, new tu((Object) this, j, (byte) 18), null)).j();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw0(hx0 hx0Var, Bundle bundle, k2d k2dVar, long j) {
        super(bundle);
        this.ne = hx0Var;
        this.le = k2dVar;
        this.me = j;
    }
}
