// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t00 b;

    public /* synthetic */ i00(t00 t00Var, byte b) {
        this.a = b;
        this.b = t00Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        t00 t00Var = this.b;
        switch (b) {
            case 0:
                t00Var.dismiss();
                break;
            case 1:
                int value = t00Var.W1.getValue();
                int e = (int) t00Var.f2.e();
                if (value >= e) {
                    t00Var.X0(value);
                    break;
                } else {
                    nm.E3(t00Var.U1);
                    h50.w(ki6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new u41(t00Var.c, t00Var.K0), R.raw.info, 36);
                    break;
                }
            default:
                t00Var.W1.setValueAnimated((int) t00Var.f2.e());
                break;
        }
    }
}
