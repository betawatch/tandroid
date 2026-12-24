// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ry0[] b;
    public final /* synthetic */ TL_stars.StarsTransaction c;
    public final /* synthetic */ long d;

    public /* synthetic */ h9b(ry0[] ry0VarArr, long j, TL_stars.StarsTransaction starsTransaction) {
        this.a = (byte) 3;
        this.b = ry0VarArr;
        this.d = j;
        this.c = starsTransaction;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TL_stars.StarsTransaction starsTransaction = this.c;
        ry0[] ry0VarArr = this.b;
        switch (b) {
            case 0:
                ry0VarArr[0].dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if ((starsTransaction.flags & TLObject.FLAG_13) == 0) {
                        T.presentFragment(zv1.fa(j));
                        break;
                    } else {
                        T.presentFragment(zv1.ea(starsTransaction.giveaway_post_id, j));
                        break;
                    }
                }
                break;
            case 1:
                ry0VarArr[0].dismiss();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    if ((starsTransaction.flags & TLObject.FLAG_13) == 0) {
                        T2.presentFragment(zv1.fa(j));
                        break;
                    } else {
                        T2.presentFragment(zv1.ea(starsTransaction.giveaway_post_id, j));
                        break;
                    }
                }
                break;
            case 2:
                ry0VarArr[0].dismiss();
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    if ((starsTransaction.flags & TLObject.FLAG_13) == 0) {
                        T3.presentFragment(zv1.fa(j));
                        break;
                    } else {
                        T3.presentFragment(zv1.ea(starsTransaction.giveaway_post_id, j));
                        break;
                    }
                }
                break;
            case 3:
                ry0VarArr[0].dismiss();
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", -j);
                    bundle.putInt("message_id", starsTransaction.msg_id);
                    T4.presentFragment(new zv1(bundle));
                    break;
                }
                break;
            default:
                ry0VarArr[0].dismiss();
                e T5 = LaunchActivity.T();
                if (T5 != null) {
                    if ((starsTransaction.flags & TLObject.FLAG_13) == 0) {
                        T5.presentFragment(zv1.fa(j));
                        break;
                    } else {
                        T5.presentFragment(zv1.ea(starsTransaction.giveaway_post_id, j));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ h9b(ry0[] ry0VarArr, TL_stars.StarsTransaction starsTransaction, long j, byte b) {
        this.a = b;
        this.b = ry0VarArr;
        this.c = starsTransaction;
        this.d = j;
    }
}
