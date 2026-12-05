// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tz b;

    public /* synthetic */ iz(tz tzVar, byte b) {
        this.a = b;
        this.b = tzVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        tz tzVar = this.b;
        switch (b) {
            case 0:
                tzVar.dismiss();
                break;
            case 1:
                int value = tzVar.T1.getValue();
                int e = (int) tzVar.c2.e();
                if (value >= e) {
                    tzVar.W0(value);
                    break;
                } else {
                    pl.B3(tzVar.R1);
                    a10.v(ag6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new c41(tzVar.c, tzVar.H0), R.raw.info, 36);
                    break;
                }
            default:
                tzVar.T1.setValueAnimated((int) tzVar.c2.e());
                break;
        }
    }
}
