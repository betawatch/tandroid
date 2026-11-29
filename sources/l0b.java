// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ my0[] b;
    public final /* synthetic */ TL_stars.StarsTransaction c;
    public final /* synthetic */ long d;

    public /* synthetic */ l0b(my0[] my0VarArr, long j, TL_stars.StarsTransaction starsTransaction) {
        this.a = (byte) 3;
        this.b = my0VarArr;
        this.d = j;
        this.c = starsTransaction;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TL_stars.StarsTransaction starsTransaction = this.c;
        my0[] my0VarArr = this.b;
        switch (b) {
            case 0:
                my0VarArr[0].dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    if ((starsTransaction.flags & TLObject.FLAG_13) == 0) {
                        S.presentFragment(zv1.ha(j));
                        break;
                    } else {
                        S.presentFragment(zv1.ga(starsTransaction.giveaway_post_id, j));
                        break;
                    }
                }
                break;
            case 1:
                my0VarArr[0].dismiss();
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    if ((starsTransaction.flags & TLObject.FLAG_13) == 0) {
                        S2.presentFragment(zv1.ha(j));
                        break;
                    } else {
                        S2.presentFragment(zv1.ga(starsTransaction.giveaway_post_id, j));
                        break;
                    }
                }
                break;
            case 2:
                my0VarArr[0].dismiss();
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    if ((starsTransaction.flags & TLObject.FLAG_13) == 0) {
                        S3.presentFragment(zv1.ha(j));
                        break;
                    } else {
                        S3.presentFragment(zv1.ga(starsTransaction.giveaway_post_id, j));
                        break;
                    }
                }
                break;
            case 3:
                my0VarArr[0].dismiss();
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", -j);
                    bundle.putInt("message_id", starsTransaction.msg_id);
                    S4.presentFragment(new zv1(bundle));
                    break;
                }
                break;
            default:
                my0VarArr[0].dismiss();
                e S5 = LaunchActivity.S();
                if (S5 != null) {
                    if ((starsTransaction.flags & TLObject.FLAG_13) == 0) {
                        S5.presentFragment(zv1.ha(j));
                        break;
                    } else {
                        S5.presentFragment(zv1.ga(starsTransaction.giveaway_post_id, j));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ l0b(my0[] my0VarArr, TL_stars.StarsTransaction starsTransaction, long j, byte b) {
        this.a = b;
        this.b = my0VarArr;
        this.c = starsTransaction;
        this.d = j;
    }
}
