// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sz b;

    public /* synthetic */ hz(sz szVar, byte b) {
        this.a = b;
        this.b = szVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        sz szVar = this.b;
        switch (b) {
            case 0:
                szVar.dismiss();
                break;
            case 1:
                int value = szVar.T1.getValue();
                int e = (int) szVar.c2.e();
                if (value >= e) {
                    szVar.W0(value);
                    break;
                } else {
                    ol.A3(szVar.R1);
                    z00.v(of6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new b41(szVar.c, szVar.H0), R.raw.info, 36);
                    break;
                }
            default:
                szVar.T1.setValueAnimated((int) szVar.c2.e());
                break;
        }
    }
}
