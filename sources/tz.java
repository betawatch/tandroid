// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e00 b;

    public /* synthetic */ tz(e00 e00Var, byte b) {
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
                    k10.v(kh6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new m41(e00Var.c, e00Var.H0), R.raw.info, 36);
                    break;
                }
            default:
                e00Var.T1.setValueAnimated((int) e00Var.c2.e());
                break;
        }
    }
}
