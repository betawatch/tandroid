// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class e00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p00 b;

    public /* synthetic */ e00(p00 p00Var, byte b) {
        this.a = b;
        this.b = p00Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        p00 p00Var = this.b;
        switch (b) {
            case 0:
                p00Var.dismiss();
                break;
            case 1:
                int value = p00Var.W1.getValue();
                int e = (int) p00Var.f2.e();
                if (value >= e) {
                    p00Var.X0(value);
                    break;
                } else {
                    pm.E3(p00Var.U1);
                    c50.w(rf6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new j41(p00Var.c, p00Var.K0), R.raw.info, 36);
                    break;
                }
            default:
                p00Var.W1.setValueAnimated((int) p00Var.f2.e());
                break;
        }
    }
}
