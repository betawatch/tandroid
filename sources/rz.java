// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d00 b;

    public /* synthetic */ rz(d00 d00Var, byte b) {
        this.a = b;
        this.b = d00Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        d00 d00Var = this.b;
        switch (b) {
            case 0:
                d00Var.dismiss();
                break;
            case 1:
                int value = d00Var.T1.getValue();
                int e = (int) d00Var.c2.e();
                if (value >= e) {
                    d00Var.W0(value);
                    break;
                } else {
                    am.C3(d00Var.R1);
                    j10.v(jh6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new m41(d00Var.c, d00Var.H0), R.raw.info, 36);
                    break;
                }
            default:
                d00Var.T1.setValueAnimated((int) d00Var.c2.e());
                break;
        }
    }
}
