// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e00 b;

    public /* synthetic */ sz(e00 e00Var, byte b) {
        this.a = b;
        this.b = e00Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        e00 e00Var = this.b;
        switch (b) {
            case 0:
                e00Var.dismiss();
                break;
            case 1:
                int value = e00Var.T1.getValue();
                int e = (int) e00Var.c2.e();
                if (value >= e) {
                    e00Var.W0(value);
                    break;
                } else {
                    bm.C3(e00Var.R1);
                    o40.w(ki6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new m41(e00Var.c, e00Var.H0), R.raw.info, 36);
                    break;
                }
            default:
                e00Var.T1.setValueAnimated((int) e00Var.c2.e());
                break;
        }
    }
}
