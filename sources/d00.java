// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class d00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o00 b;

    public /* synthetic */ d00(o00 o00Var, byte b) {
        this.a = b;
        this.b = o00Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        o00 o00Var = this.b;
        switch (b) {
            case 0:
                o00Var.dismiss();
                break;
            case 1:
                int value = o00Var.W1.getValue();
                int e = (int) o00Var.f2.e();
                if (value >= e) {
                    o00Var.X0(value);
                    break;
                } else {
                    pm.E3(o00Var.U1);
                    b50.w(md6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new d41(o00Var.c, o00Var.K0), R.raw.info, 36);
                    break;
                }
            default:
                o00Var.W1.setValueAnimated((int) o00Var.f2.e());
                break;
        }
    }
}
