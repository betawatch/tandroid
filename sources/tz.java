// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f00 b;

    public /* synthetic */ tz(f00 f00Var, byte b) {
        this.a = b;
        this.b = f00Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        f00 f00Var = this.b;
        switch (b) {
            case 0:
                f00Var.dismiss();
                break;
            case 1:
                int value = f00Var.T1.getValue();
                int e = (int) f00Var.c2.e();
                if (value >= e) {
                    f00Var.X0(value);
                    break;
                } else {
                    bm.D3(f00Var.R1);
                    o40.w(wi6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new j41(f00Var.c, f00Var.H0), R.raw.info, 36);
                    break;
                }
            default:
                f00Var.T1.setValueAnimated((int) f00Var.c2.e());
                break;
        }
    }
}
