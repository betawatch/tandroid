// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty b;

    public /* synthetic */ iy(ty tyVar, byte b) {
        this.a = b;
        this.b = tyVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ty tyVar = this.b;
        switch (b) {
            case 0:
                tyVar.dismiss();
                break;
            case 1:
                int value = tyVar.X1.getValue();
                int e = (int) tyVar.g2.e();
                if (value >= e) {
                    tyVar.c1(value);
                    break;
                } else {
                    hl.A3(tyVar.V1);
                    b00.v(xd6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new e31(tyVar.c, tyVar.J0), R.raw.info, 36);
                    break;
                }
            default:
                tyVar.X1.setValueAnimated((int) tyVar.g2.e());
                break;
        }
    }
}
