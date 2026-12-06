// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class nz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yz b;

    public /* synthetic */ nz(yz yzVar, byte b) {
        this.a = b;
        this.b = yzVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        yz yzVar = this.b;
        switch (b) {
            case 0:
                yzVar.dismiss();
                break;
            case 1:
                int value = yzVar.T1.getValue();
                int e = (int) yzVar.c2.e();
                if (value >= e) {
                    yzVar.W0(value);
                    break;
                } else {
                    ul.B3(yzVar.R1);
                    f10.v(fg6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new h41(yzVar.c, yzVar.H0), R.raw.info, 36);
                    break;
                }
            default:
                yzVar.T1.setValueAnimated((int) yzVar.c2.e());
                break;
        }
    }
}
