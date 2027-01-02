// default package

import android.os.Bundle;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tv0 extends ku1 {
    public final /* synthetic */ byte je = 1;
    public boolean ke;
    public final /* synthetic */ w8d le;
    public final /* synthetic */ long me;
    public final /* synthetic */ Object ne;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv0(Bundle bundle, w8d w8dVar, w8d[] w8dVarArr, long j) {
        super(bundle);
        this.le = w8dVar;
        this.ne = w8dVarArr;
        this.me = j;
    }

    @Override // ku1, org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        byte b = this.je;
        long j = this.me;
        Object obj = this.ne;
        w8d w8dVar = this.le;
        switch (b) {
            case 0:
                super.onBecomeFullyVisible();
                if (!this.ke) {
                    this.ke = true;
                    d41.b0(this).I(R.raw.contact_check, md6.a0(null, null, 2131751662, hif.r(w8dVar)), pm.S2(md6.a0(null, null, 2131751663, hif.r(((sw0) obj).b0)), -1, 0, new uu((Object) this, j, (byte) 3), null)).j();
                    break;
                }
                break;
            default:
                super.onBecomeFullyVisible();
                if (!this.ke) {
                    this.ke = true;
                    d41.b0(this).I(R.raw.contact_check, md6.a0(null, null, 2131751662, hif.r(w8dVar)), pm.S2(md6.a0(null, null, 2131751663, hif.r(((w8d[]) obj)[0])), -1, 0, new uu((Object) this, j, (byte) 18), null)).j();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv0(sw0 sw0Var, Bundle bundle, w8d w8dVar, long j) {
        super(bundle);
        this.ne = sw0Var;
        this.le = w8dVar;
        this.me = j;
    }
}
